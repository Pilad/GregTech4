package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeLogic;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_FluidUtil;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.InventoryHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTankInfo;

/** @author TheDarkDnKTv */
public abstract class BaseMultiFluidWorkable extends BaseMultiWorkable {

  public int MAX_FLUID_STACK = 16_000;
  protected final List<FluidStack> fluidInputs, fluidOutputs;

  public BaseMultiFluidWorkable(
      int aID, String aBasicName, RecipeMap<?> map, int fluidInputs, int fluidOutputs) {
    super(aID, aBasicName, map);
    this.fluidInputs = new InventoryHandler<>(fluidInputs);
    this.fluidOutputs = new InventoryHandler<>(fluidOutputs);
    recipeLogic = createRecipeLogic(map);
  }

  public BaseMultiFluidWorkable(RecipeMap<?> map, int fluidInputs, int fluidOutputs) {
    super(map);
    this.fluidInputs = new InventoryHandler<>(fluidInputs);
    this.fluidOutputs = new InventoryHandler<>(fluidOutputs);
    recipeLogic = createRecipeLogic(map);
  }

  /**
   * Recipe logic that can take fluid inputs from filled containers in the input slots as well as
   * from the internal tank, so cells, capsules and buckets work like pipes do.
   */
  protected RecipeLogic createRecipeLogic(RecipeMap<?> map) {
    return new RecipeLogic(map, this) {
      @Override
      protected void triggerMachine(boolean value) {}

      @Override
      protected Recipe findRecipe() {
        // Filled containers take priority over the tank, just like the old cell slot did.
        List<FluidStack> containerFluids = getContainerFluids();
        if (!containerFluids.isEmpty()) {
          Recipe result =
              recipeMap.findRecipe(
                  getMachine().getInputItems(), containerFluids, metadataVerifier);
          if (result != null) return result;
        }

        return recipeMap.findRecipe(
            getMachine().getInputItems(), getMatchingFluids(), metadataVerifier);
      }

      @Override
      protected boolean match(Recipe recipe) {
        return metadataVerifier.test(recipe)
            && recipe.matches(false, getMachine().getInputItems(), getMatchingFluids());
      }

      @Override
      protected boolean consumeInputs(Recipe recipe) {
        return consumeRecipeInputs(recipe);
      }
    };
  }

  @Override // Fuck this shit, called before i init fluid IO
  protected void initRecipeLogic(RecipeMap<?> map) {}

  @Override
  public boolean spaceForOutput(Recipe recipe) {
    for (FluidStack fluid : recipe.getFluidOutputs()) {
      int amount = fluid.amount;
      for (int i = 0; amount > 0 && i < fluidOutputs.size(); i++) {
        FluidStack stackInSlot = fluidOutputs.get(i);
        if (GT_FluidUtil.isFluidStackValid(stackInSlot) && stackInSlot.isFluidEqual(fluid)) {
          int tmp = Math.min(MAX_FLUID_STACK, stackInSlot.amount + fluid.amount);
          amount -= tmp - stackInSlot.amount;
        } else if (stackInSlot == null) amount = 0;
      }

      if (amount > 0) return false;
    }

    if (!super.spaceForOutput(recipe)) return false;

    // Empty containers from cells and the recipe products have to fit into the outputs together.
    FluidConsumptionPlan plan = planFluidConsumption(recipe);
    if (!plan.feasible) return false;
    List<ItemStack> required = new ArrayList<>(plan.emptyContainers);
    required.addAll(recipe.getAllOutputs());
    return canStoreOutputs(required);
  }

  @Override
  public void saveNBTData(NBTTagCompound aNBT) {
    super.saveNBTData(aNBT);
    if (!fluidInputs.isEmpty()) {
      NBTTagCompound data = new NBTTagCompound();
      for (int i = 0; i < fluidInputs.size(); i++) {
        FluidStack fluid = fluidInputs.get(i);
        NBTTagCompound flTag = fluid == null ? null : fluid.writeToNBT(new NBTTagCompound());
        data.setTag("fluid." + i, flTag);
      }

      aNBT.setTag("FluidInputs", data);
    }

    if (!fluidOutputs.isEmpty()) {
      NBTTagCompound data = new NBTTagCompound();
      for (int i = 0; i < fluidOutputs.size(); i++) {
        FluidStack fluid = fluidOutputs.get(i);
        NBTTagCompound flTag = fluid == null ? null : fluid.writeToNBT(new NBTTagCompound());
        data.setTag("fluid." + i, flTag);
      }

      aNBT.setTag("FluidOutputs", data);
    }
  }

  @Override
  public void loadNBTData(NBTTagCompound aNBT) {
    super.loadNBTData(aNBT);

    if (aNBT.hasKey("FluidInputs")) {
      NBTTagCompound data = aNBT.getCompoundTag("FluidInputs");
      for (int i = 0; i < fluidInputs.size(); i++) {
        NBTTagCompound fluid = data.hasKey("fluid." + i) ? data.getCompoundTag("fluid." + i) : null;
        if (fluid != null) {
          FluidStack stack = FluidStack.loadFluidStackFromNBT(fluid);
          // Old machines stored empty placeholder stacks, treat them as an empty tank.
          fluidInputs.set(i, GT_FluidUtil.isFluidStackValid(stack) ? stack : null);
        }
      }
    }

    if (aNBT.hasKey("FluidOutputs")) {
      NBTTagCompound data = aNBT.getCompoundTag("FluidOutputs");
      for (int i = 0; i < fluidOutputs.size(); i++) {
        NBTTagCompound fluid = data.hasKey("fluid." + i) ? data.getCompoundTag("fluid." + i) : null;
        if (fluid != null) {
          FluidStack stack = FluidStack.loadFluidStackFromNBT(fluid);
          fluidOutputs.set(i, GT_FluidUtil.isFluidStackValid(stack) ? stack : null);
        }
      }
    }
  }

  @Override
  public List<FluidStack> getFluidInputs() {
    return fluidInputs;
  }

  @Override
  public List<FluidStack> getFluidOutputs() {
    return fluidOutputs;
  }

  /** First non empty fluid input, used as the primary tank of this machine. */
  @Override
  public FluidStack getFluid() {
    for (int i = 0; i < fluidInputs.size(); i++) {
      FluidStack stack = fluidInputs.get(i);
      if (GT_FluidUtil.isFluidStackValid(stack)) return stack.copy();
    }

    return null;
  }

  @Override
  public int getFluidAmount() {
    int amount = 0;
    for (int i = 0; i < fluidInputs.size(); i++) {
      FluidStack stack = fluidInputs.get(i);
      if (stack != null) amount += stack.amount;
    }

    return amount;
  }

  /**
   * Reports every configured fluid slot, so scanners and covers see the contents of all of them
   * instead of the single tank from {@link MetaTileEntity#getTankInfo(ForgeDirection)}.
   */
  @Override
  public FluidTankInfo[] getTankInfo(ForgeDirection aSide) {
    if (getCapacity() <= 0 && !getBaseMetaTileEntity().hasSteamEngineUpgrade())
      return new FluidTankInfo[] {};

    int inputs = fluidInputs.size();
    FluidTankInfo[] tanks = new FluidTankInfo[inputs + fluidOutputs.size()];
    for (int i = 0; i < inputs; i++)
      tanks[i] = createTankInfo(fluidInputs.get(i), getCapacity());
    for (int i = 0; i < fluidOutputs.size(); i++)
      tanks[inputs + i] = createTankInfo(fluidOutputs.get(i), MAX_FLUID_STACK);

    return tanks;
  }

  protected FluidTankInfo createTankInfo(FluidStack aFluid, int aCapacity) {
    return new FluidTankInfo(
        GT_FluidUtil.isFluidStackValid(aFluid) ? aFluid.copy() : null, aCapacity);
  }

  /**
   * Fluid inputs available for recipe matching: the tank contents plus the fluids of filled
   * containers in the input slots.
   */
  protected List<FluidStack> getMatchingFluids() {
    List<FluidStack> result = new ArrayList<>();
    for (int i = 0; i < fluidInputs.size(); i++) {
      FluidStack stack = fluidInputs.get(i);
      if (GT_FluidUtil.isFluidStackValid(stack)) result.add(stack);
    }
    result.addAll(getContainerFluids());
    return result;
  }

  /** Fluids of all filled containers in the input slots, multiplied by their stack size. */
  protected List<FluidStack> getContainerFluids() {
    List<FluidStack> result = new ArrayList<>();
    List<ItemStack> inputs = getInputItems();
    for (int i = 0; i < inputs.size(); i++) {
      ItemStack stack = inputs.get(i);
      FluidStack fluid = GT_FluidUtil.getFluidForFilledItem(stack);
      if (!GT_FluidUtil.isFluidStackValid(fluid)) continue;
      if (GT_FluidUtil.getContainerForFilledItem(stack) == null) continue;
      FluidStack copy = fluid.copy();
      copy.amount = fluid.amount * stack.stackSize;
      result.add(copy);
    }

    return result;
  }

  /**
   * Where the fluids of a recipe will be taken from: the tank first, then filled containers. Also
   * collects empty containers, so output space can be reserved for them.
   */
  protected final class FluidConsumptionPlan {
    final int[] tankTake;
    final Map<Integer, Integer> containerTake = new LinkedHashMap<>();
    final List<ItemStack> emptyContainers = new ArrayList<>();
    final List<FluidStack> leftovers = new ArrayList<>();
    boolean feasible = true;

    private FluidConsumptionPlan() {
      tankTake = new int[fluidInputs.size()];
    }
  }

  protected FluidConsumptionPlan planFluidConsumption(Recipe recipe) {
    FluidConsumptionPlan plan = new FluidConsumptionPlan();
    int[] available = new int[fluidInputs.size()];
    for (int i = 0; i < fluidInputs.size(); i++) {
      FluidStack stack = fluidInputs.get(i);
      available[i] = GT_FluidUtil.isFluidStackValid(stack) ? stack.amount : 0;
    }

    List<ItemStack> inputs = getInputItems();
    int[] slotAvailable = new int[inputs.size()];
    for (int i = 0; i < inputs.size(); i++)
      slotAvailable[i] = inputs.get(i) == null ? 0 : inputs.get(i).stackSize;

    for (FluidStack requirement : recipe.getFluidInputs()) {
      int remaining = requirement.amount;
      for (int i = 0; i < available.length && remaining > 0; i++) {
        FluidStack stack = fluidInputs.get(i);
        if (!GT_FluidUtil.isFluidStackValid(stack) || !stack.isFluidEqual(requirement)) continue;
        int take = Math.min(remaining, available[i]);
        plan.tankTake[i] += take;
        available[i] -= take;
        remaining -= take;
      }

      for (int i = 0; i < inputs.size() && remaining > 0; i++) {
        if (slotAvailable[i] <= 0) continue;
        ItemStack stack = inputs.get(i);
        FluidStack fluid = GT_FluidUtil.getFluidForFilledItem(stack);
        if (!GT_FluidUtil.isFluidStackValid(fluid) || !fluid.isFluidEqual(requirement)) continue;
        ItemStack empty = GT_FluidUtil.getContainerForFilledItem(stack);
        if (empty == null) continue;

        int need = (remaining + fluid.amount - 1) / fluid.amount;
        int count = Math.min(need, slotAvailable[i]);
        plan.containerTake.merge(i, count, Integer::sum);
        for (int c = 0; c < count; c++) plan.emptyContainers.add(empty.copy());
        remaining -= count * fluid.amount;
        slotAvailable[i] -= count;
      }

      if (remaining < 0) plan.leftovers.add(new FluidStack(requirement.getFluid(), -remaining));
      if (remaining > 0) {
        plan.feasible = false;
        return plan;
      }
    }

    return plan;
  }

  /** Consumes the recipe fluids from the tank and from containers, then the item inputs. */
  protected boolean consumeRecipeInputs(Recipe recipe) {
    List<FluidStack> dummy = new ArrayList<>();
    for (FluidStack fluid : recipe.getFluidInputs()) dummy.add(fluid.copy());

    // Item inputs are still in place at this point, make sure the whole recipe can be applied.
    if (!recipe.matches(false, getInputItems(), dummy)) return false;

    FluidConsumptionPlan plan = planFluidConsumption(recipe);
    if (!plan.feasible || !canStoreOutputs(plan.emptyContainers)) return false;

    for (int i = 0; i < plan.tankTake.length; i++) {
      if (plan.tankTake[i] <= 0) continue;
      FluidStack stack = fluidInputs.get(i);
      stack.amount -= plan.tankTake[i];
      if (stack.amount <= 0) fluidInputs.set(i, null);
    }

    List<ItemStack> inputs = getInputItems();
    for (Map.Entry<Integer, Integer> entry : plan.containerTake.entrySet()) {
      int slot = entry.getKey(), count = entry.getValue();
      ItemStack stack = inputs.get(slot);
      ItemStack empty = GT_FluidUtil.getContainerForFilledItem(stack);
      if (stack.stackSize > count) stack.stackSize -= count;
      else inputs.set(slot, null);
      for (int c = 0; c < count; c++) addToOutput(empty.copy());
    }

    for (FluidStack leftover : plan.leftovers) fill(leftover, true);

    return recipe.matches(true, inputs, dummy);
  }

  /** Tries to put a single item stack into the output slots, returns false if there is no room. */
  protected boolean addToOutput(ItemStack aStack) {
    List<ItemStack> outputs = getOutputItems();
    for (int i = 0; i < outputs.size(); i++) {
      ItemStack slot = outputs.get(i);
      if (slot == null) {
        outputs.set(i, aStack.copy());
        return true;
      }
      if (GT_ItemStackUtil.areStacksEqual(slot, aStack)
          && slot.stackSize + aStack.stackSize <= slot.getMaxStackSize()) {
        slot.stackSize += aStack.stackSize;
        return true;
      }
    }

    return false;
  }

  /** Checks if the given stacks can all be stored in the output slots without changing them. */
  protected boolean canStoreOutputs(List<ItemStack> aStacks) {
    List<ItemStack> slots = new ArrayList<>();
    for (ItemStack stack : getOutputItems()) slots.add(stack == null ? null : stack.copy());

    for (ItemStack stack : aStacks) {
      boolean added = false;
      for (int i = 0; i < slots.size() && !added; i++) {
        ItemStack slot = slots.get(i);
        if (slot == null) {
          slots.set(i, stack.copy());
          added = true;
        } else if (GT_ItemStackUtil.areStacksEqual(slot, stack)
            && slot.stackSize + stack.stackSize <= slot.getMaxStackSize()) {
          slot.stackSize += stack.stackSize;
          added = true;
        }
      }

      if (!added) return false;
    }

    return true;
  }

  @Override
  public boolean canFill(ForgeDirection aSide, Fluid aFluid) {
    return fluidInputs.isEmpty() || fluidInputs.contains(new FluidStack(aFluid, 0));
  }

  @Override
  public boolean canDrain(ForgeDirection aSide, Fluid aFluid) {
    return fluidOutputs.contains(new FluidStack(aFluid, 0));
  }

  @Override
  public int fill(FluidStack resource, boolean doFill) {
    if (GT_FluidUtil.isFluidStackValid(resource)) {
      List<FluidStack> fluidInputs = this.getFluidInputs();
      for (int i = 0; i < fluidInputs.size(); i++) {
        FluidStack stackInSlot = fluidInputs.get(i);
        if (GT_FluidUtil.isFluidStackValid(stackInSlot)) {
          if (stackInSlot.isFluidEqual(resource)) {
            int space = getCapacity() - stackInSlot.amount;
            int toFill = resource.amount <= space ? resource.amount : space;
            if (doFill) {
              stackInSlot.amount += toFill;
            }

            return toFill;
          }
        } else {
          int amount = Math.min(getCapacity(), resource.amount);
          FluidStack copy = resource.copy();
          copy.amount = amount;
          if (doFill) fluidInputs.set(i, copy);

          return amount;
        }
      }
    }

    return 0;
  }

  @Override
  public FluidStack drain(ForgeDirection aSide, FluidStack aFluid, boolean doDrain) {
    if (GT_FluidUtil.isFluidStackValid(aFluid))
      for (int i = 0; i < fluidOutputs.size(); i++) {
        FluidStack stackInSlot = fluidOutputs.get(i);
        if (GT_FluidUtil.isFluidStackValid(stackInSlot) && aFluid.isFluidEqual(stackInSlot)) {
          int amount = Math.min(aFluid.amount, stackInSlot.amount);
          FluidStack result = stackInSlot.copy();
          result.amount = amount;
          if (doDrain) {
            if (stackInSlot.amount == amount) {
              fluidOutputs.set(i, null);
            } else stackInSlot.amount -= amount;
          }

          return result;
        }
      }

    return null;
  }

  @Override
  public FluidStack drain(ForgeDirection aSide, int maxDrain, boolean doDrain) {
    for (int i = 0; i < fluidOutputs.size(); i++) {
      FluidStack stackInSlot = fluidOutputs.get(i);
      if (GT_FluidUtil.isFluidStackValid(stackInSlot)) {
        int amount = Math.min(maxDrain, stackInSlot.amount);
        FluidStack result = stackInSlot.copy();
        result.amount = amount;
        if (doDrain) {
          if (stackInSlot.amount == amount) {
            fluidOutputs.set(i, null);
          } else stackInSlot.amount -= amount;
        }

        return result;
      }
    }

    return null;
  }
}

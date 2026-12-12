package gregtechmod.api.util;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.GT_ToolDictNames;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidContainerRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidContainerItem;

/** FluidStack and fluid-container related utility functions extracted from {@link GT_Utility}. */
public class GT_FluidUtil {

  public static int hashFluidStack(FluidStack stack) {
    int code = 1;
    code = 31 * code + hashFluid(stack.getFluid());
    code = 31 * code + stack.amount;
    if (stack.tag != null) code = 31 * code + stack.tag.hashCode();
    return code;
  }

  public static int hashFluid(Fluid fluid) {
    int code = 1;
    code = 31 * code + fluid.getName().hashCode();
    if (fluid.getUnlocalizedName() != null)
      code = 31 * code + fluid.getUnlocalizedName().hashCode();
    code = 31 * code + fluid.getColor();
    code +=
        fluid.getDensity()
            + fluid.getLuminosity()
            + fluid.getTemperature()
            + fluid.getViscosity()
            + (fluid.isGaseous() ? 1 : 0);
    return code;
  }

  public static String getFluidName(Fluid aFluid, boolean aLocalized) {
    if (aFluid == null) return "";
    String rName =
        aLocalized
            ? aFluid.getLocalizedName(new FluidStack(aFluid, 1))
            : aFluid.getUnlocalizedName();
    if (rName.contains("."))
      return GT_Utility.capitalizeString(
          rName.replaceFirst("fluid\\.", "").replaceFirst("tile\\.", ""));
    return rName;
  }

  public static String getFluidName(FluidStack aFluid, boolean aLocalized) {
    if (aFluid == null) return "";
    return getFluidName(aFluid.getFluid(), aLocalized);
  }

  public static boolean areFluidStackSame(FluidStack f1, FluidStack f2) {
    return f1 == null && f2 == null
        ? true
        : (f1 != null && f2 != null ? f1.isFluidEqual(f2) && f1.amount == f2.amount : false);
  }

  public static ItemStack fillFluidContainer(FluidStack aFluid, ItemStack aStack) {
    if (GT_ItemStackUtil.isStackInvalid(aStack) || aFluid == null) return null;
    if (aStack.getItem() instanceof IFluidContainerItem
        && ((IFluidContainerItem) aStack.getItem()).getFluid(aStack) == null
        && ((IFluidContainerItem) aStack.getItem()).getCapacity(aStack) <= aFluid.amount) {
      ((IFluidContainerItem) aStack.getItem())
          .fill(aStack = GT_ItemStackUtil.copyAmount(1, aStack), aFluid, true);
      return aStack;
    }
    return FluidContainerRegistry.fillFluidContainer(aFluid, aStack);
  }

  public static boolean containsFluid(ItemStack aStack, FluidStack aFluid) {
    if (GT_ItemStackUtil.isStackInvalid(aStack) || aFluid == null) return false;
    if (aStack.getItem() instanceof IFluidContainerItem) {
      return FluidStack.areFluidStackTagsEqual(
          aFluid,
          ((IFluidContainerItem) aStack.getItem())
              .getFluid(aStack = GT_ItemStackUtil.copyAmount(1, aStack)));
    }

    FluidStack tFluid = FluidContainerRegistry.getFluidForFilledItem(aStack);
    return tFluid != null && tFluid.amount <= aFluid.amount && tFluid.isFluidEqual(aFluid);
  }

  public static FluidStack getFluidForFilledItem(ItemStack aStack) {
    if (GT_ItemStackUtil.isStackInvalid(aStack)) return null;
    if (aStack.getItem() instanceof IFluidContainerItem)
      return ((IFluidContainerItem) aStack.getItem()).drain(aStack, Integer.MAX_VALUE, false);
    FluidStack rFluid = FluidContainerRegistry.getFluidForFilledItem(aStack);
    if (rFluid != null) return rFluid.copy();
    return null;
  }

  public static ItemStack getContainerForFilledItem(ItemStack aStack) {
    if (GT_ItemStackUtil.isStackInvalid(aStack)) return null;
    if (FluidContainerRegistry.isContainer(aStack))
      return FluidContainerRegistry.drainFluidContainer(aStack);
    else if (aStack.getItem() instanceof IFluidContainerItem) {
      ((IFluidContainerItem) aStack.getItem())
          .drain(aStack = GT_ItemStackUtil.copyAmount(1, aStack), Integer.MAX_VALUE, true);
      return aStack;
    }

    return null;
  }

  public static int getFilledContainerCapacity(ItemStack container) {
    if (container.getItem() instanceof IFluidContainerItem) {
      return ((IFluidContainerItem) container.getItem()).getFluid(container).amount;
    } else {
      return FluidContainerRegistry.getContainerCapacity(container);
    }
  }

  @SuppressWarnings("deprecation")
  public static ItemStack getContainerItem(ItemStack aStack) {
    if (GT_ItemStackUtil.isStackInvalid(aStack)) return null;
    if (aStack.getItem().hasContainerItem()) return aStack.getItem().getContainerItem(aStack);
    /**
     * These are all special Cases, in which it is intended to have only GT Blocks outputting those
     * Container Items
     */
    if (GT_Items.Cell_Empty.isStackEqual(aStack, false, true)) return null;

    int tCapsuleCount = GT_ModHandler.getCapsuleCellContainerCount(aStack);
    if (tCapsuleCount > 0) return GT_Items.Cell_Empty.get(tCapsuleCount);

    if (GT_OreDictUnificator.isItemStackInstanceOf(aStack, GT_ToolDictNames.craftingToolForgeHammer)
        || GT_OreDictUnificator.isItemStackInstanceOf(
            aStack, GT_ToolDictNames.craftingToolWireCutter)) {
      return GT_ItemStackUtil.copyMetaData(Items.feather.getDamage(aStack) + 1, aStack);
    }

    return null;
  }

  public static int fluidStackToInt(FluidStack fluid) {
    int code = 1;
    code = 31 * code + fluid.getFluid().hashCode();
    if (fluid.tag != null) code = 31 * code + fluid.tag.hashCode();
    return code < 0 ? code : -code;
  }

  public static boolean isFluidStackValid(FluidStack fluid) {
    return fluid != null && fluid.getFluid() != null && fluid.amount > 0;
  }

  public static FluidStack copy(FluidStack fluid, int amount) {
    fluid = fluid.copy();
    fluid.amount = amount;
    return fluid;
  }
}

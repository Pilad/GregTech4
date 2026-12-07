package gregtechmod.api.util;

import ic2.api.recipe.IRecipeInput;
import ic2.api.recipe.RecipeInputItemStack;
import ic2.api.recipe.RecipeInputOreDict;
import ic2.api.recipe.RecipeOutput;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

/** Compatibility helpers for IC2 recipe maps, extracted from {@link GT_Utility}. */
public class GT_IC2Compat {

  public static boolean removeSimpleIC2MachineRecipe(
      ItemStack aInput, Map<IRecipeInput, RecipeOutput> aRecipeList, ItemStack aOutput) {
    if ((GT_ItemStackUtil.isStackInvalid(aInput) && GT_ItemStackUtil.isStackInvalid(aOutput))
        || aRecipeList == null) return false;
    boolean rReturn = false;
    Iterator<Map.Entry<IRecipeInput, RecipeOutput>> tIterator = aRecipeList.entrySet().iterator();
    while (tIterator.hasNext()) {
      Map.Entry<IRecipeInput, RecipeOutput> tEntry = tIterator.next();
      if (aInput == null || tEntry.getKey().matches(aInput)) {
        List<ItemStack> tList = tEntry.getValue().items;
        if (tList != null)
          for (ItemStack tOutput : tList)
            if (aOutput == null || aOutput.isItemEqual(tOutput)) {
              tIterator.remove();
              rReturn = true;
              break;
            }
      }
    }
    return rReturn;
  }

  public static boolean addSimpleIC2MachineRecipe(
      ItemStack aInput,
      Map<IRecipeInput, RecipeOutput> aRecipeList,
      NBTTagCompound aNBT,
      Object... aOutput) {
    if (GT_ItemStackUtil.isStackInvalid(aInput) || aOutput.length == 0 || aRecipeList == null)
      return false;
    String tOreName = GT_OreDictUnificator.getAssociation(aInput);
    IRecipeInput in =
        GT_Utility.isStringValid(tOreName)
            ? new RecipeInputOreDict(tOreName, aInput.stackSize)
            : new RecipeInputItemStack(GT_ItemStackUtil.copy(aInput), aInput.stackSize);
    return addSimpleIC2MachineRecipe(
        in, aRecipeList, aNBT, GT_OreDictUnificator.getStackArray(true, aOutput));
  }

  public static boolean addSimpleIC2MachineRecipe(
      IRecipeInput input,
      Map<IRecipeInput, RecipeOutput> aRecipeList,
      NBTTagCompound meta,
      ItemStack... outputs) {
    outputs = Arrays.stream(outputs).filter(val -> val != null).toArray(i -> new ItemStack[i]);
    if (input == null || outputs.length == 0 || aRecipeList == null) return false;
    return aRecipeList.put(input, new RecipeOutput(meta, outputs)) != null;
  }
}

package gregtechmod.integration.crafttweaker;

import gregtechmod.api.util.GT_IC2Compat;
import gregtechmod.api.util.GT_ModHandler;
import ic2.api.recipe.IRecipeInput;
import ic2.api.recipe.RecipeOutput;
import java.util.Map;
import minetweaker.api.item.IItemStack;
import minetweaker.api.minecraft.MineTweakerMC;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;

@ZenClass("mods.gregtechmod.IC2Util")
public class IC2Util {

  @ZenMethod
  public static boolean removeExtractorRecipe(IItemStack input, @Optional IItemStack output) {
    return removeIC2Recipe(input, GT_ModHandler.getExtractorRecipeList(), output);
  }

  @ZenMethod
  public static boolean removeCompressorRecipe(IItemStack input, @Optional IItemStack output) {
    return removeIC2Recipe(input, GT_ModHandler.getCompressorRecipeList(), output);
  }

  @ZenMethod
  public static boolean removeThermalCentrifugeRecipe(
      IItemStack input, @Optional IItemStack output) {
    return removeIC2Recipe(input, GT_ModHandler.getThermalCentrifugeRecipeList(), output);
  }

  @ZenMethod
  public static boolean removeOreWashingRecipe(IItemStack input, @Optional IItemStack output) {
    return removeIC2Recipe(input, GT_ModHandler.getOreWashingRecipeList(), output);
  }

  @ZenMethod
  public static boolean removeMaceratorRecipe(IItemStack input, @Optional IItemStack output) {
    return removeIC2Recipe(input, GT_ModHandler.getMaceratorRecipeList(), output);
  }

  private static boolean removeIC2Recipe(
      IItemStack input, Map<IRecipeInput, RecipeOutput> recipeList, IItemStack output) {
    return GT_IC2Compat.removeSimpleIC2MachineRecipe(
        MineTweakerMC.getItemStack(input), recipeList, MineTweakerMC.getItemStack(output));
  }
}

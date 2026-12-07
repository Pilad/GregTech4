package gregtechmod.loaders.postload;

import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class LatheRecipes {

  private LatheRecipes() {}

  public static void load() {
    RecipeMaps.LATHE
        .factory()
        .EUt(8)
        .duration(300)
        .input(OrePrefixes.block, Materials.Iron)
        .output(GT_ModHandler.getIC2Item("ironshaft", 1))
        .output(GT_OreDictUnificator.get(OrePrefixes.dustSmall, Materials.Iron, 6))
        .buildAndRegister();
    RecipeMaps.LATHE
        .factory()
        .EUt(8)
        .duration(300)
        .input(OrePrefixes.block, Materials.Steel)
        .output(GT_ModHandler.getIC2Item("steelshaft", 1))
        .output(GT_OreDictUnificator.get(OrePrefixes.dustSmall, Materials.Steel, 6))
        .buildAndRegister();
  }
}

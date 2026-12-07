package gregtechmod.loaders.postload;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class DistillationRecipes {

  private DistillationRecipes() {}

  public static void load() {
    RecipeMaps.DISTILLATION
        .factory()
        .EUt(64)
        .duration(4000)
        .setShaped(true)
        .input(OrePrefixes.cell, Materials.Oil, 16)
        .input(GT_Items.Cell_Empty.get(32))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Fuel, 16L),
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.SulfuricAcid, 16L),
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Glyceryl, 1L),
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 15L))
        .buildAndRegister();
    RecipeMaps.DISTILLATION
        .factory()
        .EUt(64)
        .duration(500)
        .setShaped(true)
        .input(OrePrefixes.cell, Materials.Biomass, 3)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Ethanol, 1L),
            GT_Items.Cell_Water.get(1L),
            GT_Items.Cell_Empty.get(1L),
            GT_Items.IC2_Fertilizer.get(1L))
        .buildAndRegister();
  }
}

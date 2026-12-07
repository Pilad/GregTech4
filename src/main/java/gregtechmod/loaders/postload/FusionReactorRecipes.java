package gregtechmod.loaders.postload;

import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_FluidUtil;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class FusionReactorRecipes {

  private FusionReactorRecipes() {}

  public static void load() {
    RecipeMaps.FUSION_REACTOR
        .factory()
        .EUt(4096)
        .startEU(40000000)
        .duration(128)
        .inputs(
            GT_FluidUtil.copy(Materials.Deuterium.mGas, 1000),
            GT_FluidUtil.copy(Materials.Tritium.mGas, 1000))
        .output(GT_FluidUtil.copy(Materials.Helium.mPlasma, 1000))
        .buildAndRegister();
    RecipeMaps.FUSION_REACTOR
        .factory()
        .EUt(2048)
        .startEU(60000000)
        .duration(128)
        .inputs(
            GT_FluidUtil.copy(Materials.Deuterium.mGas, 1000),
            GT_FluidUtil.copy(Materials.Helium_3.mGas, 1000))
        .output(GT_FluidUtil.copy(Materials.Helium.mPlasma, 1000))
        .buildAndRegister();
    RecipeMaps.FUSION_REACTOR
        .factory()
        .EUt(32768)
        .startEU(150000000)
        .duration(512)
        .inputs(
            GT_FluidUtil.copy(Materials.Lithium.mFluid, 1000),
            GT_FluidUtil.copy(Materials.Tungsten.mSolid, 1000))
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Iridium, 1L))
        .buildAndRegister();
    RecipeMaps.FUSION_REACTOR
        .factory()
        .EUt(32768)
        .startEU(100000000)
        .duration(512)
        .inputs(
            GT_FluidUtil.copy(Materials.Beryllium.mSolid, 1000),
            GT_FluidUtil.copy(Materials.Tungsten.mSolid, 1000))
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Platinum, 1L))
        .buildAndRegister();
  }
}

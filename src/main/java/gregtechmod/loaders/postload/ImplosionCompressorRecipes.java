package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class ImplosionCompressorRecipes {

  private ImplosionCompressorRecipes() {}

  public static void load() {
    RecipeMaps.IMPLOSION_COMPRESSOR
        .factory()
        .EUt(30)
        .duration(20)
        .setShaped(true)
        .input(GregTech_API.getGregTechMaterial(4, 1))
        .input(GT_ModHandler.getIC2Item("industrialTnt", 8))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.plateAlloy, Materials.Iridium, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4L))
        .buildAndRegister();
    RecipeMaps.IMPLOSION_COMPRESSOR
        .factory()
        .EUt(30)
        .duration(20)
        .setShaped(true)
        .input(GT_Items.IC2_Compressed_Coal_Chunk.get(1))
        .input(GT_ModHandler.getIC2Item("industrialTnt", 8))
        .outputs(
            GT_Items.IC2_Industrial_Diamond.get(1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4L))
        .buildAndRegister();
  }
}

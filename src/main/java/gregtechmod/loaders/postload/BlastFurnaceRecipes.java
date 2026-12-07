package gregtechmod.loaders.postload;

import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class BlastFurnaceRecipes {

  private BlastFurnaceRecipes() {}

  public static void load() {
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1000)
        .EUt(120)
        .duration(500)
        .input(OrePrefixes.ingot, Materials.Iron)
        .input(OrePrefixes.gem, Materials.Coal, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2L))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1100)
        .EUt(120)
        .duration(500)
        .input(OrePrefixes.ingot, Materials.ShadowIron, 1)
        .input(OrePrefixes.gem, Materials.Coal, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.ShadowSteel, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2L))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1200)
        .EUt(120)
        .duration(500)
        .input(OrePrefixes.ingot, Materials.MeteoricIron, 1)
        .input(OrePrefixes.gem, Materials.Coal, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.MeteoricSteel, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2L))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1700)
        .EUt(120)
        .duration(800)
        .input(OrePrefixes.dust, Materials.Ilmenite, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Iron, 1L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Titanium, 1L))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1000)
        .EUt(120)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Magnetite, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Iron, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1000)
        .EUt(120)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Magnetite, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Iron, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(3000)
        .EUt(500)
        .duration(500)
        .input(OrePrefixes.ingot, Materials.Tungsten)
        .input(OrePrefixes.ingot, Materials.Steel)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingotHot, Materials.TungstenSteel, 2L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4L))
        .buildAndRegister();
    RecipeMaps.BLAST_FURNACE
        .factory()
        .minTemperature(1500)
        .EUt(120)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Galena, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Silver, 1L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Lead, 1L))
        .buildAndRegister();
  }
}

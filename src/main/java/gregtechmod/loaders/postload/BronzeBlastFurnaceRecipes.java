package gregtechmod.loaders.postload;

import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraftforge.oredict.OreDictionary;

public final class BronzeBlastFurnaceRecipes {

  private BronzeBlastFurnaceRecipes() {}

  public static void load() {
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(7200)
        .input(OrePrefixes.ingot, Materials.Iron)
        .input(OrePrefixes.gem, Materials.Coal, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(7200)
        .input(OrePrefixes.dust, Materials.Iron)
        .input(OrePrefixes.gem, Materials.Coal, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(64800)
        .input(OrePrefixes.ingot, Materials.Iron, 9)
        .input(OrePrefixes.block, Materials.Coal, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 36))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(64800)
        .input(OrePrefixes.dust, Materials.Iron, 9)
        .input(OrePrefixes.block, Materials.Coal, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 36))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(3600)
        .input(OrePrefixes.dust, Materials.Steel)
        .input(OrePrefixes.gem, Materials.Coal, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(32400)
        .input(OrePrefixes.dust, Materials.Steel, 9)
        .input(OrePrefixes.block, Materials.Coal, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 18))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(64800)
        .input(OrePrefixes.block, Materials.Iron)
        .input(OrePrefixes.gem, Materials.Coal, 36)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 36))
        .buildAndRegister();
    RecipeMaps.BRONZE_BLAST_FURNACE
        .factory()
        .EUt(1)
        .duration(64800)
        .input(OrePrefixes.block, Materials.Iron)
        .input(OrePrefixes.block, Materials.Coal, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 36))
        .buildAndRegister();
    if (OreDictionary.doesOreNameExist("fuelCoke")) {
      RecipeMaps.BRONZE_BLAST_FURNACE
          .factory()
          .EUt(1)
          .duration(4800)
          .input(OrePrefixes.ingot, Materials.Iron)
          .input("fuelCoke", 2)
          .outputs(
              GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
              GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4))
          .buildAndRegister();
      RecipeMaps.BRONZE_BLAST_FURNACE
          .factory()
          .EUt(1)
          .duration(4800)
          .input(OrePrefixes.dust, Materials.Iron)
          .input("fuelCoke", 2)
          .outputs(
              GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
              GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 4))
          .buildAndRegister();
      RecipeMaps.BRONZE_BLAST_FURNACE
          .factory()
          .EUt(1)
          .duration(2400)
          .input(OrePrefixes.dust, Materials.Steel)
          .input("fuelCoke")
          .outputs(
              GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 1),
              GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 2))
          .buildAndRegister();
      RecipeMaps.BRONZE_BLAST_FURNACE
          .factory()
          .EUt(1)
          .duration(43200)
          .input(OrePrefixes.block, Materials.Iron)
          .input("fuelCoke", 18)
          .outputs(
              GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Steel, 9),
              GT_OreDictUnificator.get(OrePrefixes.dust, Materials.DarkAsh, 36))
          .buildAndRegister();
    }
  }
}

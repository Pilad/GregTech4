package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_IC2Compat;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.UnifierRecipeEntry;
import ic2.api.recipe.Recipes;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class MiscMachineRecipes {

  private MiscMachineRecipes() {}

  public static void load() {
    try {
      GT_IC2Compat.removeSimpleIC2MachineRecipe(
          null, Recipes.metalformerExtruding.getRecipes(), GT_Items.Cell_Empty.get(3L));
      GT_IC2Compat.removeSimpleIC2MachineRecipe(
          new ItemStack(Items.gunpowder), Recipes.extractor.getRecipes(), null);
    } catch (Throwable t) {
    }

    GT_ModHandler.addSmeltingRecipe(
        GT_Items.Food_Potato_On_Stick.get(1L), GT_Items.Food_Potato_On_Stick_Roasted.get(1L));
    GT_ModHandler.addSmeltingRecipe(new ItemStack(Items.slime_ball, 1), GT_Items.IC2_Resin.get(1L));
    GT_ModHandler.addSmeltingRecipe(
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.HydratedCoal, 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Coal, 1L));
    GT_ModHandler.addExtractionRecipe(
        new ItemStack(Items.slime_ball, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Rubber, 2L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.IC2_Resin.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Rubber, 3L));
    GT_ModHandler.addExtractionRecipe(
        GT_ModHandler.getIC2Item("rubberSapling", 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Rubber, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_ModHandler.getIC2Item("rubberLeaves", 16L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Rubber, 1L));
    GT_ModHandler.addExtractionRecipe(GT_Items.Cell_Air.get(1L), GT_Items.Cell_Empty.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_LV_SulfuricAcid.get(1L), GT_Items.Battery_Hull_LV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_LV_Mercury.get(1L), GT_Items.Battery_Hull_LV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_MV_SulfuricAcid.get(1L), GT_Items.Battery_Hull_MV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_MV_Mercury.get(1L), GT_Items.Battery_Hull_MV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_LV_Lithium.get(1L), GT_Items.Battery_Hull_LV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_LV_Sodium.get(1L), GT_Items.Battery_Hull_LV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_MV_Lithium.get(1L), GT_Items.Battery_Hull_MV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_MV_Sodium.get(1L), GT_Items.Battery_Hull_MV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_HV_SulfuricAcid.get(1L), GT_Items.Battery_Hull_HV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_SU_HV_Mercury.get(1L), GT_Items.Battery_Hull_HV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_HV_Lithium.get(1L), GT_Items.Battery_Hull_HV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Battery_RE_HV_Sodium.get(1L), GT_Items.Battery_Hull_HV.get(1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Plumbilia.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Lead, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Argentia.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Silver, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Indigo.get(1L), GregTech_API.getGregTechMaterial(9, 1));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Ferru.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Iron, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Aurelia.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Gold, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_BobsYerUncleRanks.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Emerald, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_MilkWart.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Milk, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Coppon.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Copper, 1L));
    GT_ModHandler.addExtractionRecipe(
        GT_Items.Crop_Drop_Tine.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Tin, 1L));

    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Plumbilia.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Argentia.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Indigo.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Ferru.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Aurelia.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_OilBerry.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_BobsYerUncleRanks.get(8L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Coppon.get(4L), new ItemStack(Blocks.wool, 1, 1));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.Crop_Drop_Tine.get(4L), GT_ModHandler.getIC2Item("plantBall", 1L));
    GT_ModHandler.addCompressionRecipe(
        GT_Items.IC2_Compressed_Coal_Chunk.get(1L), GT_Items.IC2_Industrial_Diamond.get(1L));

    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dust, Materials.Wood, 8),
        GT_OreDictUnificator.get(OrePrefixes.plank, Materials.Wood, 8L));
    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dust, Materials.Uranium, 1),
        GT_ModHandler.getIC2Item("Uran238", 1L));
    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dust, Materials.Uranium235, 1),
        GT_ModHandler.getIC2Item("Uran235", 1L));
    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dust, Materials.Plutonium, 1),
        GT_ModHandler.getIC2Item("Plutonium", 1L));
    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dustTiny, Materials.Uranium235, 1),
        GT_ModHandler.getIC2Item("smallUran235", 1L));
    GT_ModHandler.addCompressionRecipe(
        new UnifierRecipeEntry(OrePrefixes.dustTiny, Materials.Plutonium, 1),
        GT_ModHandler.getIC2Item("smallPlutonium", 1L));

    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.dye, 1, 3),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Chocolate, 1L));
    GT_ModHandler.addPulverisationRecipe(
        GT_Items.Crop_Drop_Tine.get(1L),
        GT_OreDictUnificator.get(OrePrefixes.dustSmall, Materials.Wood, 2L));
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.blaze_rod, 1),
        new ItemStack(Items.blaze_powder, 3),
        new ItemStack(Items.blaze_powder, 1),
        50,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.ice, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Ice, 1L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.glowstone, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Glowstone, 4L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.redstone_lamp, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Glowstone, 4L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Redstone, 4L),
        90,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.lit_redstone_lamp, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Glowstone, 4L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Redstone, 4L),
        90,
        false);
    GT_ModHandler.addPulverisationRecipe(
        GT_ModHandler.getRCItem("cube.crushed.obsidian", 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Obsidian, 1L),
        null,
        0,
        true);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.reeds, 1), new ItemStack(Items.sugar, 2), null, 0, false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.clay, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Clay, 2L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.hardened_clay, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Clay, 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Clay, 1L),
        50,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.stained_hardened_clay, 1),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Clay, 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Clay, 1L),
        50,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.snow, 1), new ItemStack(Items.snowball, 4), null, 0, false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.stick, 1),
        GT_OreDictUnificator.get(OrePrefixes.dustSmall, Materials.Wood, 2L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.melon_block, 1, 0),
        new ItemStack(Items.melon, 8, 0),
        new ItemStack(Items.melon_seeds, 1),
        80,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.pumpkin, 1, 0),
        new ItemStack(Items.pumpkin_seeds, 4, 0),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.melon, 1, 0), new ItemStack(Items.melon_seeds, 16, 0), null, 0, false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.wheat, 1, 0),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Wheat, 1L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        GT_ModHandler.getIC2Item("plantBall", 1L),
        new ItemStack(Blocks.dirt, 1, 0),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        GT_ModHandler.getIC2Item("crop", 1L),
        GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Wood, 1L),
        null,
        0,
        false);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Items.flint, 1),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Flint, 4L),
        GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Flint, 1L),
        40,
        true);
    GT_ModHandler.addPulverisationRecipe(
        new ItemStack(Blocks.wool, 1, 32767),
        new ItemStack(Items.string, 2),
        new ItemStack(Items.string, 1),
        50,
        false);
  }

  public static void removeObsoleteRecipes() {
    GT_ModHandler.removeRecipeByOutput(GT_Items.IC2_Fertilizer.get(1L));
    GT_ModHandler.removeRecipe(new ItemStack(Items.lava_bucket), GT_Items.Cell_Empty.get(1L));
    GT_ModHandler.removeRecipe(new ItemStack(Items.water_bucket), GT_Items.Cell_Empty.get(1L));
    GT_ModHandler.removeFurnaceSmelting(GT_Items.IC2_Resin.get(1L));
  }
}

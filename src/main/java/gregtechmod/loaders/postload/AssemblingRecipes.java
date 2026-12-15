package gregtechmod.loaders.postload;

import gregtechmod.GT_Mod;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.items.GT_MetaItem_Component;
import gregtechmod.api.enums.GT_ConfigCategories;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class AssemblingRecipes {

  private AssemblingRecipes() {}

  public static void load() {
    if (!GregTech_API.sRecipeFile.get(
        GT_ConfigCategories.Recipes.disabledrecipes, "torchesFromCoal", false)) {
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(400)
          .input(OrePrefixes.stick, Materials.Wood)
          .input(OrePrefixes.gem, Materials.Coal)
          .output(new ItemStack(Blocks.torch, 4))
          .buildAndRegister();
    }

    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(200)
        .inputs(new ItemStack(Items.string, 4, 32767), new ItemStack(Items.slime_ball, 1, 32767))
        .output(new ItemStack(Items.lead, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .inputs(GT_Items.IC2_Compressed_Coal_Ball.get(8L), new ItemStack(Blocks.brick_block, 1))
        .output(GT_Items.IC2_Compressed_Coal_Chunk.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .inputs(GregTech_API.getGregTechComponent(49, 1), GregTech_API.getGregTechComponent(24, 2))
        .output(GT_Items.Circuit_Advanced.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .inputs(GregTech_API.getGregTechComponent(50, 1), GregTech_API.getGregTechComponent(3, 1))
        .output(GregTech_API.getGregTechComponent(1, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .inputs(
            GregTech_API.getGregTechComponent(50, 1),
            GT_ModHandler.getIC2Item("lapotronCrystal", 1, 32767))
        .output(GregTech_API.getGregTechComponent(0, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(12800)
        .inputs(GregTech_API.getGregTechComponent(1, 1), GregTech_API.getGregTechComponent(3, 8))
        .output(GT_Items.Tool_DataOrb.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(6400)
        .inputs(
            new ItemStack(GregTech_API.sBlockList[1], 1, 6),
            GregTech_API.getGregTechComponent(3, 4))
        .output(GT_Items.Tool_Sonictron.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(6400)
        .input(GT_ModHandler.getIC2Item("waterMill", 2L))
        .output(GT_ModHandler.getIC2Item("generator", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .input(GT_Items.Armor_LithiumPack.getWildcard(1L))
        .output(GT_Items.Battery_RE_LV_Lithium.get(6L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(GT_ModHandler.getIC2Item("batPack", 1, 32767))
        .output(GT_ModHandler.getIC2Item("reBattery", 6L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .inputs(
            GT_ModHandler.getIC2Item("hvTransformer", 1L),
            GT_ModHandler.getIC2Item("transformerUpgrade", 1L))
        .output(GregTech_API.getGregTechComponent(GT_MetaItem_Component.TRANSFORMER_UPGRADE_HV, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .inputs(
            GregTech_API.getGregTechComponent(GT_MetaItem_Component.TRANSFORMER_UPGRADE_HV, 1),
            GT_ModHandler.getIC2Item("evTransformer", 1L))
        .output(GregTech_API.getGregTechComponent(GT_MetaItem_Component.TRANSFORMER_UPGRADE_EV, 1))
        .buildAndRegister();

    if (GT_Mod.RC_loaded) {
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(8)
          .duration(128)
          .inputs(new ItemStack(Blocks.stone_slab, 3, 0), GT_ModHandler.getRCItem("part.rebar", 1L))
          .output(GT_ModHandler.getRCItem("part.tie.stone", 1L))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(8)
          .duration(128)
          .inputs(new ItemStack(Blocks.stone_slab, 3, 7), GT_ModHandler.getRCItem("part.rebar", 1L))
          .output(GT_ModHandler.getRCItem("part.tie.stone", 1L))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(800)
          .input(GT_ModHandler.getRCItem("part.tie.wood", 4L))
          .output(GT_ModHandler.getRCItem("part.railbed.wood", 1L))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(800)
          .input(GT_ModHandler.getRCItem("part.tie.stone", 4L))
          .output(GT_ModHandler.getRCItem("part.railbed.stone", 1L))
          .buildAndRegister();

      ItemStack tStack2 = GT_ModHandler.getRCItem("part.railbed.wood", 1L);
      ItemStack tStack3;

      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(1600)
          .inputs(tStack2, tStack3 = GT_ModHandler.getRCItem("part.rail.wood", 6L))
          .output(
              GT_ModHandler.getRecipeOutput(
                  tStack3, null, tStack3, tStack3, tStack2, tStack3, tStack3, null, tStack3))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(1600)
          .inputs(tStack2, tStack3 = GT_ModHandler.getRCItem("part.rail.standard", 6L))
          .output(
              GT_ModHandler.getRecipeOutput(
                  tStack3, null, tStack3, tStack3, tStack2, tStack3, tStack3, null, tStack3))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(1600)
          .inputs(tStack2, tStack3 = GT_ModHandler.getRCItem("part.rail.advanced", 6L))
          .output(
              GT_ModHandler.getRecipeOutput(
                  tStack3,
                  null,
                  tStack3,
                  tStack3,
                  tStack2,
                  tStack3,
                  tStack3,
                  new ItemStack(Items.redstone),
                  tStack3))
          .buildAndRegister();
      tStack2 = GT_ModHandler.getRCItem("part.railbed.stone", 1L);
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(1600)
          .inputs(tStack2, tStack3 = GT_ModHandler.getRCItem("part.rail.reinforced", 6L))
          .output(
              GT_ModHandler.getRecipeOutput(
                  tStack3, null, tStack3, tStack3, tStack2, tStack3, tStack3, null, tStack3))
          .buildAndRegister();
      RecipeMaps.ASSEMBLING
          .factory()
          .EUt(1)
          .duration(1600)
          .inputs(tStack2, tStack3 = GT_ModHandler.getRCItem("part.rail.speed", 6L))
          .output(
              GT_ModHandler.getRecipeOutput(
                  tStack3, null, tStack3, tStack3, tStack2, tStack3, tStack3, null, tStack3))
          .buildAndRegister();
    }

    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .inputs(GregTech_API.getGregTechComponent(5, 1), GregTech_API.getGregTechComponent(6, 1))
        .output(GregTech_API.getGregTechComponent(8, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .inputs(GT_ModHandler.getIC2Item("carbonFiber", 2L))
        .output(GT_ModHandler.getIC2Item("carbonMesh", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(1600)
        .inputs(GT_ModHandler.getIC2Item("carbonMesh", 16L))
        .output(GT_Items.Component_LavaFilter.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .inputs(
            GT_Items.Circuit_Basic.get(1L), GT_ModHandler.getIC2Item("frequencyTransmitter", 1L))
        .output(GT_Items.NC_SensorKit.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .inputs(GT_Items.NC_SensorCard.getWithDamage(1L, 0L))
        .output(GT_Items.Circuit_Basic.get(2L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(GT_ModHandler.getIC2Item("pump", 1L))
        .output(GregTech_API.getGregTechComponent(6, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(new ItemStack(Blocks.heavy_weighted_pressure_plate, 1, 32767))
        .output(GregTech_API.getGregTechComponent(11, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(new ItemStack(Blocks.light_weighted_pressure_plate, 1, 32767))
        .output(GregTech_API.getGregTechComponent(10, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(GT_ModHandler.getIC2Item("ecMeter", 1L))
        .output(GregTech_API.getGregTechComponent(15, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 2)
        .input(new ItemStack(Blocks.iron_bars, 2))
        .output(GregTech_API.getGregTechComponent(9, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(new ItemStack(Blocks.lever, 1))
        .output(GregTech_API.getGregTechComponent(31, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(new ItemStack(Blocks.crafting_table, 1))
        .output(GregTech_API.getGregTechComponent(64, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(GT_ModHandler.getIC2Item("energyCrystal", 1L, 32767))
        .output(GregTech_API.getGregTechComponent(12, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(3200)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(GT_ModHandler.getIC2Item("lapotronCrystal", 1L, 32767))
        .output(GregTech_API.getGregTechComponent(13, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(GT_Items.Energy_LapotronicOrb.get(1L))
        .output(GregTech_API.getGregTechComponent(14, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 2)
        .input(GT_Items.Circuit_Basic.get(1L))
        .output(GregTech_API.getGregTechComponent(22, 3))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Aluminium, 4)
        .input(GT_ModHandler.getIC2Item("generator", 1L))
        .output(GT_ModHandler.getIC2Item("waterMill", 2L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.plate, Materials.RedAlloy, 2)
        .output(GT_Items.Circuit_Board_Basic.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.plate, Materials.Electrum, 2)
        .output(GT_Items.Circuit_Board_Basic.get(2L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.dust, Materials.Plastic, 2)
        .output(GregTech_API.getGregTechComponent(89, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.dust, Materials.Wood, 2)
        .output(GregTech_API.getGregTechComponent(89, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.plate, Materials.Iridium, 1)
        .output(GregTech_API.getGregTechComponent(88, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 1)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .output(GregTech_API.getGregTechComponent(86, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Aluminium, 2)
        .input(new ItemStack(Items.iron_door, 1))
        .output(GregTech_API.getGregTechComponent(69, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 5)
        .input(new ItemStack(Blocks.chest, 1, 32767))
        .output(new ItemStack(Blocks.hopper))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 5)
        .input(new ItemStack(Blocks.trapped_chest, 1, 32767))
        .output(new ItemStack(Blocks.hopper))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(GT_ModHandler.getIC2Item("pump", 1))
        .output(GregTech_API.getGregTechComponent(6, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(new ItemStack(Blocks.heavy_weighted_pressure_plate, 1, 32767))
        .output(GregTech_API.getGregTechComponent(11, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(new ItemStack(Blocks.light_weighted_pressure_plate, 1, 32767))
        .output(GregTech_API.getGregTechComponent(10, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(GT_ModHandler.getIC2Item("ecMeter", 1L))
        .output(GregTech_API.getGregTechComponent(15, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 2)
        .input(new ItemStack(Blocks.iron_bars, 2))
        .output(GregTech_API.getGregTechComponent(9, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(new ItemStack(Items.comparator, 1))
        .output(GregTech_API.getGregTechComponent(30, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(new ItemStack(Blocks.lever, 1))
        .output(GregTech_API.getGregTechComponent(31, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(new ItemStack(Blocks.crafting_table, 1))
        .output(GregTech_API.getGregTechComponent(64, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(GT_ModHandler.getIC2Item("energyCrystal", 1L, 32767))
        .output(GregTech_API.getGregTechComponent(12, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(3200)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(GT_ModHandler.getIC2Item("lapotronCrystal", 1L, 32767))
        .output(GregTech_API.getGregTechComponent(13, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(GT_Items.Energy_LapotronicOrb.get(1))
        .output(GregTech_API.getGregTechComponent(14, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 2)
        .input(GT_Items.Circuit_Basic.get(1))
        .output(GregTech_API.getGregTechComponent(22, 4))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.plate, Materials.RedAlloy, 2)
        .output(GT_Items.Circuit_Board_Basic.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.plate, Materials.Electrum, 2)
        .output(GT_Items.Circuit_Board_Basic.get(2L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.dust, Materials.Plastic, 2)
        .output(GregTech_API.getGregTechComponent(89, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.dust, Materials.Wood, 2)
        .output(GregTech_API.getGregTechComponent(89, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.plate, Materials.Iridium, 1)
        .output(GregTech_API.getGregTechComponent(88, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .output(GregTech_API.getGregTechComponent(86, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(800)
        .input(OrePrefixes.plate, Materials.Iron, 2)
        .input(new ItemStack(Items.iron_door, 1))
        .output(GregTech_API.getGregTechComponent(69, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Electrum, 2)
        .input(GT_Items.Circuit_Basic.get(1L))
        .output(GT_Items.Circuit_Board_Advanced.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Electrum, 4)
        .input(OrePrefixes.plate, Materials.Silicon, 1)
        .output(GT_Items.Circuit_Board_Advanced.get(2L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(3200)
        .input(OrePrefixes.plate, Materials.Platinum, 1)
        .input(GT_Items.Circuit_Advanced.get(1L))
        .output(GT_Items.Circuit_Board_Elite.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Magnalium, 2)
        .input(GT_ModHandler.getIC2Item("generator", 1L))
        .output(GT_ModHandler.getIC2Item("windMill", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.plate, Materials.TungstenSteel, 1)
        .input(GT_ModHandler.getIC2Item("reinforcedStone", 1L))
        .output(new ItemStack(GregTech_API.sBlockList[4], 1, 8))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.plate, Materials.TungstenSteel, 1)
        .input(new ItemStack(GregTech_API.sBlockList[0], 1, 2))
        .output(new ItemStack(GregTech_API.sBlockList[4], 1, 9))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Iridium, 1)
        .input(GT_ModHandler.getIC2Item("reinforcedStone", 1L))
        .output(new ItemStack(GregTech_API.sBlockList[0], 1, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Iridium, 1)
        .input(new ItemStack(GregTech_API.sBlockList[4], 1, 8))
        .output(new ItemStack(GregTech_API.sBlockList[4], 1, 9))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(32)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Steel, 2)
        .input(
            GT_ModHandler.getRCItem(
                "machine.beta.engine.steam.high", 1L, GregTech_API.getGregTechBlock(1, 1, 34)))
        .output(GregTech_API.getGregTechComponent(80, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(32)
        .duration(1600)
        .input(OrePrefixes.plate, Materials.Steel, 2)
        .input(new ItemStack(Blocks.glass_pane, 1, 32767))
        .output(GregTech_API.getGregTechComponent(81, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Emerald, 8)
        .input(GT_Items.Circuit_Advanced.get(1L))
        .output(GregTech_API.getGregTechComponent(3, 4))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(6400)
        .input(OrePrefixes.plate, Materials.Olivine, 8)
        .input(GT_Items.Circuit_Advanced.get(1L))
        .output(GregTech_API.getGregTechComponent(3, 4))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.gem, Materials.EnderPearl, 1)
        .input(new ItemStack(Items.blaze_powder, 1, 0))
        .output(new ItemStack(Items.ender_eye, 1, 0))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(2500)
        .input(OrePrefixes.gem, Materials.EnderPearl, 6)
        .input(new ItemStack(Items.blaze_rod, 1, 0))
        .output(new ItemStack(Items.ender_eye, 6, 0))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Aluminium, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(32, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Bronze, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(33, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Brass, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(34, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Steel, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(35, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Titanium, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(36, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.Iron, 8)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GT_ModHandler.getIC2Item("machine", 1L, GregTech_API.getGregTechComponent(37, 1)))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.TungstenSteel, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(38, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(8)
        .duration(400)
        .input(OrePrefixes.plate, Materials.StainlessSteel, 6)
        .input(GregTech_API.getGregTechComponent(22, 1))
        .output(GregTech_API.getGregTechComponent(39, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.gear, Materials.Gold, 1)
        .input(OrePrefixes.gem, Materials.Diamond, 4)
        .output(GT_OreDictUnificator.get(OrePrefixes.gear, Materials.Diamond, 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.gear, Materials.Gold, 1)
        .input(OrePrefixes.plate, Materials.Diamond, 4)
        .output(GT_OreDictUnificator.get(OrePrefixes.gear, Materials.Diamond, 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.dust, Materials.Flint, 5)
        .input(new ItemStack(Blocks.tnt, 3, 32767))
        .output(GT_ModHandler.getIC2Item("industrialTnt", 5L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Gunpowder, 4)
        .input(new ItemStack(Blocks.sand, 4, 32767))
        .output(new ItemStack(Blocks.tnt, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.dust, Materials.Glowstone, 1)
        .input(OrePrefixes.dust, Materials.Lapis, 1)
        .output(GregTech_API.getGregTechComponent(24, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.dust, Materials.Glowstone, 1)
        .input(OrePrefixes.dust, Materials.Lazurite, 1)
        .output(GregTech_API.getGregTechComponent(24, 2))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(800)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .input(GT_Items.Cell_Empty.get(1L))
        .output(GregTech_API.getGregTechComponent(56, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Redstone, 4)
        .input(OrePrefixes.dust, Materials.Glowstone, 4)
        .output(new ItemStack(Blocks.redstone_lamp, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Blocks.redstone_torch, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .input(OrePrefixes.ingot, Materials.Iron, 4)
        .output(new ItemStack(Items.compass, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Redstone, 1)
        .input(OrePrefixes.ingot, Materials.Gold, 4)
        .output(new ItemStack(Items.clock, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(1)
        .duration(400)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .input(GT_Items.IC2_Resin.get(1L))
        .output(new ItemStack(Blocks.torch, 6))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Coal, 8)
        .input(new ItemStack(Items.flint, 1))
        .output(GT_Items.IC2_Compressed_Coal_Ball.get(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(100)
        .inputs(GT_ModHandler.getIC2Item("tinCableItem", 1L))
        .input(OrePrefixes.ingot, Materials.Rubber, 1)
        .output(GT_ModHandler.getIC2Item("insulatedTinCableItem", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(100)
        .inputs(GT_ModHandler.getIC2Item("copperCableItem", 1L))
        .input(OrePrefixes.ingot, Materials.Rubber, 1)
        .output(GT_ModHandler.getIC2Item("insulatedCopperCableItem", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(200)
        .inputs(GT_ModHandler.getIC2Item("goldCableItem", 1L))
        .input(OrePrefixes.ingot, Materials.Rubber, 2)
        .output(GT_ModHandler.getIC2Item("insulatedGoldCableItem", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(2)
        .duration(300)
        .inputs(GT_ModHandler.getIC2Item("ironCableItem", 1L))
        .input(OrePrefixes.ingot, Materials.Rubber, 3)
        .output(GT_ModHandler.getIC2Item("insulatedIronCableItem", 1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Wood, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Items.wooden_sword, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Stone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Items.stone_sword, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Items.iron_sword, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Gold, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Items.golden_sword, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Diamond, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(new ItemStack(Items.diamond_sword, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_Sword_Bronze.getUndamaged(1L))
        .buildAndRegister();
    //        RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).input(OrePrefixes.toolHeadSword,
    // Materials.Flint, 1).input(OrePrefixes.stick, Materials.Wood,
    // 1).output(GT_Items.Tool_Sword_Flint.getUndamaged(1L)).buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 1)
        .output(GT_Items.Tool_Sword_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSword, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 1)
        .output(GT_Items.Tool_Sword_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Wood, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.wooden_pickaxe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Stone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.stone_pickaxe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.iron_pickaxe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Gold, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.golden_pickaxe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Diamond, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.diamond_pickaxe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(GT_Items.Tool_Pickaxe_Bronze.getUndamaged(1L))
        .buildAndRegister();
    //
    // RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).input(OrePrefixes.toolHeadPickaxe,
    // Materials.Flint, 1).input(OrePrefixes.stick, Materials.Wood,
    // 2).output(GT_Items.Tool_Pickaxe_Flint.getUndamaged(1L)).buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 2)
        .output(GT_Items.Tool_Pickaxe_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadPickaxe, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 2)
        .output(GT_Items.Tool_Pickaxe_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Wood, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.wooden_shovel, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Stone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.stone_shovel, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.iron_shovel, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Gold, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.golden_shovel, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Diamond, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.diamond_shovel, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(GT_Items.Tool_Shovel_Bronze.getUndamaged(1L))
        .buildAndRegister();
    //
    // RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).input(OrePrefixes.toolHeadShovel,
    // Materials.Flint, 1).input(OrePrefixes.stick, Materials.Wood,
    // 2).output(GT_Items.Tool_Shovel_Flint.getUndamaged(1L)).buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 2)
        .output(GT_Items.Tool_Shovel_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadShovel, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 2)
        .output(GT_Items.Tool_Shovel_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Wood, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.wooden_axe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Stone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.stone_axe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.iron_axe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Gold, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.golden_axe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Diamond, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.diamond_axe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(GT_Items.Tool_Axe_Bronze.getUndamaged(1L))
        .buildAndRegister();
    //        RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).input(OrePrefixes.toolHeadAxe,
    // Materials.Flint, 1).input(OrePrefixes.stick, Materials.Wood,
    // 2).output(GT_Items.Tool_Axe_Flint.getUndamaged(1L)).buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 2)
        .output(GT_Items.Tool_Axe_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadAxe, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 2)
        .output(GT_Items.Tool_Axe_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Wood, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.wooden_hoe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Stone, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.stone_hoe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.iron_hoe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Gold, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.golden_hoe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Diamond, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(new ItemStack(Items.diamond_hoe, 1))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 2)
        .output(GT_Items.Tool_Hoe_Bronze.getUndamaged(1L))
        .buildAndRegister();
    //        RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).input(OrePrefixes.toolHeadHoe,
    // Materials.Flint, 1).input(OrePrefixes.stick, Materials.Wood,
    // 2).output(GT_Items.Tool_Hoe_Flint.getUndamaged(1L)).buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 2)
        .output(GT_Items.Tool_Hoe_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHoe, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 2)
        .output(GT_Items.Tool_Hoe_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSaw, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 4)
        .output(GT_Items.Tool_Saw_Iron.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSaw, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 4)
        .output(GT_Items.Tool_Saw_Bronze.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSaw, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 4)
        .output(GT_Items.Tool_Saw_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadSaw, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 4)
        .output(GT_Items.Tool_Saw_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_Hammer_Iron.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_Hammer_Bronze.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.Rubber, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_Hammer_Rubber.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.Plastic, 1)
        .input(OrePrefixes.stick, Materials.Iron, 1)
        .output(GT_Items.Tool_Hammer_Plastic.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 1)
        .output(GT_Items.Tool_Hammer_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadHammer, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 1)
        .output(GT_Items.Tool_Hammer_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadFile, Materials.Iron, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_File_Iron.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadFile, Materials.Bronze, 1)
        .input(OrePrefixes.stick, Materials.Wood, 1)
        .output(GT_Items.Tool_File_Bronze.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadFile, Materials.Steel, 1)
        .input(OrePrefixes.stick, Materials.Iron, 1)
        .output(GT_Items.Tool_File_Steel.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.toolHeadFile, Materials.TungstenSteel, 1)
        .input(OrePrefixes.stick, Materials.Steel, 1)
        .output(GT_Items.Tool_File_TungstenSteel.getUndamaged(1L))
        .buildAndRegister();
    //
    // RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).inputs(GT_OreDictUnificator.get(OrePrefixes.toolHeadScrewdriver, Materials.Iron, 1L), GT_OreDictUnificator.get(OrePrefixes.stick, Materials.Wood, 1L)).output(GT_Items.Tool_Screwdriver_Iron.getUndamaged(1L)).buildAndRegister();
    //
    // RecipeMaps.ASSEMBLING.factory().EUt(16).duration(100).inputs(GT_OreDictUnificator.get(OrePrefixes.toolHeadScrewdriver, Materials.TungstenSteel, 1L), GT_OreDictUnificator.get(OrePrefixes.stick, Materials.Steel, 1L)).output(GT_Items.Tool_Screwdriver_TungstenSteel.getUndamaged(1L)).buildAndRegister();

    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(4)
        .duration(300)
        .input(OrePrefixes.stick, Materials.Iron, 3)
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 3))
        .output(new ItemStack(Blocks.iron_bars, 4))
        .buildAndRegister();
    RecipeMaps.ASSEMBLING
        .factory()
        .EUt(6)
        .duration(260)
        .input(OrePrefixes.plate, Materials.Iron, 7)
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 7))
        .output(new ItemStack(Items.cauldron, 1))
        .buildAndRegister();
  }
}

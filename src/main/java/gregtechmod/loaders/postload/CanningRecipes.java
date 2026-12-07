package gregtechmod.loaders.postload;

import com.google.common.collect.Lists;
import gregtechmod.api.enums.Dyes;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_FluidUtil;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeEntry;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class CanningRecipes {

  private CanningRecipes() {}

  public static void load() {
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.cell, Materials.SulfuricAcid, 1)
        .input(GT_Items.Battery_Hull_LV.get(1))
        .outputs(
            GT_Items.Battery_SU_LV_SulfuricAcid.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.cell, Materials.Mercury, 1)
        .input(GT_Items.Battery_Hull_LV.get(1))
        .outputs(
            GT_Items.Battery_SU_LV_Mercury.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.cell, Materials.SulfuricAcid, 4)
        .inputs(GT_Items.Battery_Hull_MV.get(1))
        .outputs(
            GT_Items.Battery_SU_MV_SulfuricAcid.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(4))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.cell, Materials.Mercury, 4)
        .inputs(GT_Items.Battery_Hull_MV.get(1))
        .outputs(
            GT_Items.Battery_SU_MV_Mercury.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(4))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.cell, Materials.Nitrogen, 16)
        .inputs(GT_Items.Spray_Empty.get(1))
        .outputs(GT_Items.Spray_Ice.get(1), GT_Items.Cell_Empty.get(16))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .inputs(GT_Items.Cell_Water.get(16), GT_Items.Spray_Empty.get(1))
        .outputs(GT_Items.Spray_Hydration.get(1), GT_Items.Cell_Empty.get(16))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.cell, Materials.ConstructionFoam, 40)
        .input(GT_Items.Spray_Empty.get(1))
        .outputs(GT_Items.Spray_CFoam.get(1), GT_Items.Cell_Empty.get(40))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.dust, Materials.Lithium, 2)
        .input(GT_Items.Battery_Hull_LV.get(1))
        .output(GT_Items.Battery_RE_LV_Lithium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.dust, Materials.Sodium, 2)
        .input(GT_Items.Battery_Hull_LV.get(1))
        .output(GT_Items.Battery_RE_LV_Sodium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Lithium, 8)
        .input(GT_Items.Battery_Hull_MV.get(1))
        .output(GT_Items.Battery_RE_MV_Lithium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Sodium, 8)
        .input(GT_Items.Battery_Hull_MV.get(1))
        .output(GT_Items.Battery_RE_MV_Sodium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.cell, Materials.SulfuricAcid, 16)
        .inputs(GT_Items.Battery_Hull_HV.get(1))
        .outputs(
            GT_Items.Battery_SU_HV_SulfuricAcid.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(16))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.cell, Materials.Mercury, 16)
        .inputs(GT_Items.Battery_Hull_HV.get(1))
        .outputs(
            GT_Items.Battery_SU_HV_Mercury.getWithCharge(1, Integer.MAX_VALUE),
            GT_Items.Cell_Empty.get(16))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.dust, Materials.Lithium, 32)
        .input(GT_Items.Battery_Hull_HV.get(1))
        .output(GT_Items.Battery_RE_HV_Lithium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .input(OrePrefixes.dust, Materials.Sodium, 32)
        .input(GT_Items.Battery_Hull_HV.get(1))
        .output(GT_Items.Battery_RE_HV_Sodium.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(1600)
        .inputs(new ItemStack(Blocks.sand, 16, 0), GT_Items.Spray_Empty.get(1))
        .output(GT_Items.Spray_Hardener.get(1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.dust, Materials.Redstone, 2)
        .input(GT_Items.Battery_Hull_LV.get(1))
        .output(GT_ModHandler.getIC2Item("reBattery", 1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(1)
        .duration(800)
        .inputs(GT_Items.IC2_Grin_Powder.get(1), GT_Items.Spray_Empty.get(1))
        .output(GT_ModHandler.getIC2Item("weedEx", 1L))
        .buildAndRegister();
    for (final Dyes tDye : Dyes.values())
      if (tDye != Dyes._NULL) {
        for (final ItemStack tIteratedStack : GT_OreDictUnificator.getOres(tDye.toString())) {
          if (tIteratedStack.getMaxStackSize() >= 16
              && GT_FluidUtil.getContainerItem(tIteratedStack) == null) {
            RecipeMaps.CANNING
                .factory()
                .EUt(1)
                .duration(800)
                .inputs(
                    GT_ItemStackUtil.copyAmount(16, tIteratedStack), GT_Items.Spray_Empty.get(1L))
                .output(GT_Items.SPRAY_CAN_DYES[tDye.mColor].get(1))
                .buildAndRegister();
          }
        }
      }
    RecipeMaps.CANNING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(GT_Items.Crop_Drop_OilBerry.get(4L), GT_Items.Cell_Empty.get(1L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Oil, 1L))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(GT_ModHandler.getIC2Item("plantBall", 1L), GT_Items.Cell_Empty.get(1L))
        .output(GT_ModHandler.getIC2Item("biomassCell", 1L))
        .buildAndRegister();
    //
    // RecipeMaps.CANINNING.factory().EUt(1).duration(50).inputs(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.BioFuel, 1L), GT_Items.Fuel_Can_Plastic_Empty.get(1L)).outputs(GT_ModHandler.setFuelValue(GT_Items.Fuel_Can_Plastic_Filled.get(1L), (short)(Materials.BioFuel.mFuelPower * 400)), GT_Items.Cell_Empty.get(1L)).buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(new ItemStack(Items.lava_bucket), GT_Items.Cell_Empty.get(1L))
        .outputs(GT_Items.Cell_Lava.get(1L), new ItemStack(Items.bucket, 1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(new ItemStack(Items.water_bucket), GT_Items.Cell_Empty.get(1L))
        .outputs(GT_Items.Cell_Water.get(1L), new ItemStack(Items.bucket, 1))
        .buildAndRegister();

    RecipeMaps.CANNING
        .factory()
        .EUt(8)
        .duration(100)
        .inputs(GT_Items.IC2_Fuel_Rod_Empty.get(1), GT_ModHandler.getIC2Item("UranFuel", 1))
        .output(GT_ModHandler.getIC2Item("reactorUraniumSimple", 1, 1))
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(8)
        .duration(100)
        .inputs(GT_Items.IC2_Fuel_Rod_Empty.get(1), GT_ModHandler.getIC2Item("MOXFuel", 1))
        .output(GT_ModHandler.getIC2Item("reactorMOXSimple", 1, 1))
        .buildAndRegister();

    ItemStack constCell =
        GT_FluidUtil.fillFluidContainer(
            GT_FluidUtil.copy(Materials.ConstructionFoam.mFluid, 1000), GT_Items.Cell_Empty.get(1));
    RecipeEntry entry =
        RecipeEntry.fromStacks(
            10,
            Lists.newArrayList(
                GT_ModHandler.getIC2Item("ironScaffold", 1),
                GT_Items.Frame_Aluminium.get(1),
                GT_Items.Frame_Iron.get(1),
                GT_Items.Frame_StainlessSteel.get(1),
                GT_Items.Frame_Steel.get(1),
                GT_Items.Frame_TungstenSteel.get(1)));

    RecipeMaps.CANNING
        .factory()
        .EUt(4)
        .duration(200)
        .input(GT_Items.Cell_Water.get(1))
        .input(GT_ModHandler.getIC2Item("constructionFoamPowder", 1))
        .output(constCell)
        .buildAndRegister();
    RecipeMaps.CANNING
        .factory()
        .EUt(8)
        .duration(100)
        .input(constCell)
        .input(entry)
        .outputs(GT_ModHandler.getIC2Item("reinforcedStone", 10), GT_Items.Cell_Empty.get(1))
        .buildAndRegister();
  }
}

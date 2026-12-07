package gregtechmod.loaders.load;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.recipe.RecipeFactory;
import gregtechmod.api.util.GT_FluidUtil;
import gregtechmod.api.util.GT_Log;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.GT_FluidRegistry;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidContainerRegistry;
import net.minecraftforge.fluids.FluidContainerRegistry.FluidContainerData;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidContainerItem;

public class GT_LiquidAndFuelLoader implements Runnable {
  @Override
  public void run() {
    GT_Log.log.info(
        "Grabbing Liquids of other Mods to register Liquid Cells, and adding Liquid Transposer Recipes for them");

    ItemStack tStack = GT_ModHandler.getRCItem("fluid.creosote.cell", 1);
    FluidStack tLiquid = GT_FluidUtil.getFluidForFilledItem(tStack);
    ;

    if (tLiquid != null) {
      tLiquid = tLiquid.copy();
      tLiquid.amount = 1000;
      Materials.Creosote.mFluid = tLiquid;
    }

    Materials.Water.mFluid = Materials.Ice.mFluid = GT_ModHandler.getWater(1000);
    Materials.Lava.mFluid = GT_ModHandler.getLava(1000);
    Materials.ConstructionFoam.mFluid =
        GT_FluidUtil.getFluidForFilledItem(GT_ModHandler.getIC2Item("CFCell", 1));
    Materials.UUMatter.mFluid =
        GT_FluidUtil.getFluidForFilledItem(GT_ModHandler.getIC2Item("uuMatterCell", 1));

    if (null != (tLiquid = FluidRegistry.getFluidStack("oil", 1000))) {
      Materials.Oil.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Oil, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "oil", null, Materials.Oil, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("fuel", 1000))) {
      Materials.Fuel.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Fuel, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "fuel", null, Materials.Fuel, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("bioethanol", 1000))) {
      Materials.Ethanol.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Ethanol, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "bioethanol",
          null,
          Materials.Ethanol,
          OrePrefixes.cell,
          1,
          GT_ModHandler.getEmptyCell(1));
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("biomass", 1000))) {
      Materials.Biomass.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Biomass, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "biomass",
          null,
          Materials.Biomass,
          OrePrefixes.cell,
          1,
          GT_ModHandler.getEmptyCell(1));
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("ice", 1000))) {
      Materials.Water.mSolid = Materials.Ice.mSolid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Ice, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("seedoil", 1000))) {
      Materials.SeedOil.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.SeedOil, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "seedoil",
          null,
          Materials.SeedOil,
          OrePrefixes.cell,
          1,
          GT_ModHandler.getEmptyCell(1));
    }
    if (null != (tLiquid = FluidRegistry.getFluidStack("creosote", 1000))) {
      Materials.Creosote.mFluid = tLiquid.copy();
      FluidContainerRegistry.registerFluidContainer(
          new FluidContainerData(
              tLiquid,
              tStack = GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Creosote, 1),
              GT_ModHandler.getEmptyCell(1)));
      GT_ModHandler.addLiquidTransposerRecipe(GT_ModHandler.getEmptyCell(1), tLiquid, tStack, 160);
    } else {
      GT_FluidRegistry.addFluid(
          "creosote",
          null,
          Materials.Creosote,
          OrePrefixes.cell,
          1,
          GT_ModHandler.getEmptyCell(1));
    }

    GT_FluidRegistry.addFluid(
        "heliumplasma",
        null,
        Materials.Helium,
        OrePrefixes.cellPlasma,
        3,
        GT_ModHandler.getEmptyCell(1));

    GT_FluidRegistry.addFluid(
        "hydrogen", null, Materials.Hydrogen, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "deuterium", null, Materials.Deuterium, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "tritium", null, Materials.Tritium, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "helium", null, Materials.Helium, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "helium-3", null, Materials.Helium_3, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "methane", null, Materials.Methane, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "nitrogen", null, Materials.Nitrogen, OrePrefixes.cell, 2, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "nitrogendioxide",
        null,
        Materials.NitrogenDioxide,
        OrePrefixes.cell,
        2,
        GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid("steam", null, Materials.Water, 2, null, null);

    Materials.Ice.mGas = Materials.Water.mGas;

    GT_FluidRegistry.addFluid(
        "wolframium", null, Materials.Tungsten, OrePrefixes.cell, 0, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "lithium", null, Materials.Lithium, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "silicon", null, Materials.Silicon, OrePrefixes.cell, 0, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "berylium", null, Materials.Beryllium, OrePrefixes.cell, 0, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "calcium", null, Materials.Calcium, OrePrefixes.cell, 0, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "sodium", null, Materials.Sodium, OrePrefixes.cell, 0, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "chlorine", null, Materials.Chlorine, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "potassium", null, Materials.Potassium, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "mercury", null, Materials.Mercury, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "nitrofuel", null, Materials.NitroFuel, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "sodiumpersulfate",
        null,
        Materials.SodiumPersulfate,
        OrePrefixes.cell,
        1,
        GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "calciumcarbonate",
        null,
        Materials.Calcite,
        OrePrefixes.cell,
        0,
        GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "glyceryl", null, Materials.Glyceryl, OrePrefixes.cell, 1, GT_ModHandler.getEmptyCell(1));
    GT_FluidRegistry.addFluid(
        "nitrocoalfuel",
        null,
        Materials.NitroCoalFuel,
        OrePrefixes.cell,
        1,
        GT_ModHandler.getEmptyCell(1));

    GT_Log.log.info("Initializing various Fuels.");
    RecipeMaps.HOT_FUELS
        .factory()
        .EUt(20)
        .duration(1000)
        .input(new FluidStack(FluidRegistry.LAVA, 1000))
        .buildAndRegister();
    RecipeMaps.HOT_FUELS
        .factory()
        .EUt(20)
        .duration(1000)
        .input(FluidRegistry.getFluidStack("ic2hotcoolant", 1000))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_ModHandler.getIC2Item("coolantCell", 1))
        .buildAndRegister(); // TODO change thermal generator UI for output fluid slot
    RecipeMaps.MAGIC_FUELS
        .factory()
        .EUt(20)
        .duration(500)
        .input(new ItemStack(Items.experience_bottle, 1))
        .buildAndRegister();
    RecipeMaps.MAGIC_FUELS
        .factory()
        .EUt(24)
        .duration(3125)
        .input(new ItemStack(Items.ghast_tear, 1))
        .buildAndRegister();
    RecipeMaps.MAGIC_FUELS
        .factory()
        .EUt(20)
        .duration(Materials.NetherStar.mFuelPower * 2 / 20)
        .input(new ItemStack(Blocks.beacon, 1))
        .buildAndRegister();

    FluidStack steam = null;
    if ((steam = GT_ModHandler.getSteam(2)) != null)
      RecipeMaps.STEAM_FUELS.factory().EUt(1).duration(1).input(steam).buildAndRegister();
    if ((steam = GT_ModHandler.getIC2Steam(2)) != null)
      RecipeMaps.STEAM_FUELS.factory().EUt(1).duration(1).input(steam).buildAndRegister();

    // GT cells only become FluidContainerRegistry containers here, after ore
    // processing already ran, so ProcessingCell registered them as solid item
    // fuels. Register the missing fluid-path recipes for those materials.
    for (Materials material : Materials.values()) {
      if (material.mFuelPower <= 0) continue;

      FluidStack fuel = null;
      boolean hasContainerCell = false;
      for (ItemStack cell : GT_OreDictUnificator.getOres(OrePrefixes.cell, material)) {
        if (cell.getItem() instanceof IFluidContainerItem) {
          hasContainerCell = true;
          break;
        }
        if (fuel == null) fuel = GT_FluidUtil.getFluidForFilledItem(cell);
      }
      if (hasContainerCell || fuel == null) continue;

      RecipeFactory<?> factory;
      switch (material.mFuelType) {
        case 0:
          factory = RecipeMaps.DIESEL_FUELS.factory();
          break;
        case 1:
          factory = RecipeMaps.TURBINE_FUELS.factory();
          break;
        case 2:
          factory = RecipeMaps.HOT_FUELS.factory();
          break;
        case 4:
          factory = RecipeMaps.PLASMA_FUELS.factory();
          break;
        case 5:
          factory = RecipeMaps.MAGIC_FUELS.factory();
          break;
        default:
          factory = RecipeMaps.DENSE_FUELS.factory();
          break;
      }

      factory.input(new FluidStack(fuel, 1)).duration(material.mFuelPower).EUt(1).buildAndRegister();
    }

    GT_ModHandler.addBoilerFuel(
        GT_FluidUtil.getFluidForFilledItem(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.NitroCoalFuel)),
        18000);
    GT_ModHandler.addBoilerFuel(
        GT_FluidUtil.getFluidForFilledItem(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Lithium)),
        24000);
  }
}

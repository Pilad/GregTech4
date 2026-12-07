package gregtechmod.loaders.postload;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

public final class CentrifugeRecipes {

  private CentrifugeRecipes() {}

  public static void load() {
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(40)
        .input(OrePrefixes.cell, Materials.Ice, 1)
        .outputs(new ItemStack(Blocks.ice, 1), GT_Items.Cell_Empty.get(1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(500)
        .input(new ItemStack(Items.magma_cream, 1))
        .outputs(new ItemStack(Items.blaze_powder, 1), new ItemStack(Items.slime_ball, 1))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(3000)
        .input(OrePrefixes.cell, Materials.Hydrogen, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Deuterium, 1L),
            GT_Items.Cell_Empty.get(3L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(10000)
        .input(OrePrefixes.cell, Materials.Helium, 16)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Helium_3, 1L),
            GT_Items.Cell_Empty.get(15L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(3000)
        .input(OrePrefixes.cell, Materials.Deuterium, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Tritium, 1L),
            GT_Items.Cell_Empty.get(3L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(50000)
        .input(OrePrefixes.dust, Materials.Uranium, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Uranium235, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Plutonium, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(100000)
        .input(OrePrefixes.dust, Materials.Plutonium, 4)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Plutonium241, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Uranium, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(1650)
        .input(new ItemStack(Blocks.mycelium, 8))
        .outputs(
            new ItemStack((Block) Blocks.brown_mushroom, 2),
            new ItemStack((Block) Blocks.red_mushroom, 2),
            new ItemStack(Items.clay_ball, 1),
            new ItemStack(Blocks.sand, 4))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(10000)
        .setShaped(true)
        .input(new ItemStack(Items.golden_apple, 1, 1))
        .input(GT_Items.Cell_Empty.get(2))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 2L),
            new ItemStack(Items.gold_ingot, 64))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(10000)
        .setShaped(true)
        .input(new ItemStack(Items.golden_apple, 1, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L),
            new ItemStack(Items.gold_ingot, 7))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(10000)
        .setShaped(true)
        .input(new ItemStack(Items.golden_carrot, 1, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L),
            new ItemStack(Items.gold_nugget, 6))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(10000)
        .setShaped(true)
        .input(new ItemStack(Items.speckled_melon, 1, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L),
            new ItemStack(Items.gold_nugget, 6))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.apple, 32, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.mushroom_stew, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.bread, 64, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.porkchop, 12, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cooked_porkchop, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.beef, 12, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cooked_beef, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.fish, 12, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cooked_fished, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.chicken, 12, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cooked_chicken, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.melon, 64, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.melon_block, 1))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.pumpkin, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.rotten_flesh, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.spider_eye, 32, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.carrot, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.potato, 16, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.poisonous_potato, 12, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.baked_potato, 24, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cookie, 64, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.cake, 8, 0))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.brown_mushroom_block, 12, 32767))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.red_mushroom_block, 12, 32767))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.brown_mushroom, 32, 32767))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Blocks.red_mushroom, 32, 32767))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(new ItemStack(Items.nether_wart, 32, 32767))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .setShaped(true)
        .input(GT_ModHandler.getIC2Item("terraWart", 16L))
        .input(GT_Items.Cell_Empty.get(1))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(1300)
        .input(GT_Items.IC2_Resin.get(4L))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Rubber, 12L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Plastic, 6L),
            GT_ModHandler.getIC2Item("plantBall", 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(2500)
        .setShaped(true)
        .input(new ItemStack(Blocks.soul_sand, 16))
        .input(GT_Items.Cell_Empty.get(1))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Oil, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Saltpeter, 4L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Coal, 1L),
            new ItemStack(Blocks.sand, 10))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(5000)
        .input(new FluidStack(FluidRegistry.LAVA, 8000))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.nugget, Materials.Electrum, 4L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Copper, 2L),
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Tungsten, 1L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Tin, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(6000)
        .input(OrePrefixes.cell, Materials.Lava, 8)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.nugget, Materials.Electrum, 4L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Copper, 2L),
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Tungsten, 1L),
            GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Tin, 17L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(2400)
        .input(OrePrefixes.dust, Materials.Netherrack, 16)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Redstone, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Sulfur, 4L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Coal, 1L),
            GT_OreDictUnificator.get(OrePrefixes.nugget, Materials.Gold, 1L))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(4800)
        .setShaped(true)
        .input(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Endstone, 16L))
        .input(GT_Items.Cell_Empty.get(2))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Helium_3, 1L),
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Helium, 1L),
            GT_OreDictUnificator.get(OrePrefixes.dustTiny, Materials.Tungsten, 1L),
            new ItemStack(Blocks.sand, 12))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(250)
        .input(OrePrefixes.dust, Materials.DarkAsh, 2)
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Ash, 1L),
            GT_Items.TE_Slag.get(1L, GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Ash, 1L)))
        .buildAndRegister();
    RecipeMaps.CENTRIFUGE
        .factory()
        .EUt(5)
        .duration(25000)
        .setShaped(true)
        .input(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Glowstone, 16L))
        .input(GT_Items.Cell_Empty.get(1))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Redstone, 8L),
            GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Gold, 8L),
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Helium, 1L))
        .buildAndRegister();
  }
}

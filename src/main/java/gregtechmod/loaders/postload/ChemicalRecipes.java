package gregtechmod.loaders.postload;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class ChemicalRecipes {

  private ChemicalRecipes() {}

  public static void load() {
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(500)
        .input(OrePrefixes.dust, Materials.NetherQuartz, 3)
        .input(OrePrefixes.dust, Materials.Sodium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.gem, Materials.NetherQuartz, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(500)
        .input(OrePrefixes.dust, Materials.CertusQuartz, 3)
        .input(OrePrefixes.dust, Materials.Sodium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.gem, Materials.CertusQuartz, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(500)
        .input(OrePrefixes.dust, Materials.Quartzite, 3)
        .input(OrePrefixes.dust, Materials.Sodium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.gem, Materials.Quartzite, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1000)
        .input(OrePrefixes.dust, Materials.Uraninite, 1)
        .input(OrePrefixes.dust, Materials.Aluminium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Uranium, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1000)
        .input(OrePrefixes.dust, Materials.Uraninite, 1)
        .input(OrePrefixes.dust, Materials.Magnesium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Uranium, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(250)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.Carbon, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Calcite, 2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Calcite, 1)
        .input(OrePrefixes.dust, Materials.Sulfur, 1)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Calcite, 1)
        .input(OrePrefixes.dust, Materials.Phosphorus, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Calcite, 1)
        .input(OrePrefixes.dust, Materials.Phosphate, 1)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(100)
        .input(OrePrefixes.dust, Materials.Calcite, 1)
        .input(OrePrefixes.dust, Materials.Ash, 3)
        .output(GT_Items.IC2_Fertilizer.get(1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(100)
        .input(OrePrefixes.dust, Materials.Calcite, 1)
        .input(OrePrefixes.dust, Materials.DarkAsh, 1)
        .output(GT_Items.IC2_Fertilizer.get(1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.Sulfur, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.Phosphorus, 1)
        .output(GT_Items.IC2_Fertilizer.get(4L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.Phosphate, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.Ash, 3)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Calcium, 1)
        .input(OrePrefixes.dust, Materials.DarkAsh, 1)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Apatite, 1)
        .input(OrePrefixes.dust, Materials.Sulfur, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Apatite, 1)
        .input(OrePrefixes.dust, Materials.Phosphorus, 1)
        .output(GT_Items.IC2_Fertilizer.get(4L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Apatite, 1)
        .input(OrePrefixes.dust, Materials.Phosphate, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Apatite, 1)
        .input(OrePrefixes.dust, Materials.Ash, 3)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Apatite, 1)
        .input(OrePrefixes.dust, Materials.DarkAsh, 1)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(300)
        .input(OrePrefixes.dust, Materials.Glauconite, 1)
        .input(OrePrefixes.dust, Materials.Sulfur, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Glauconite, 1)
        .input(OrePrefixes.dust, Materials.Phosphorus, 1)
        .output(GT_Items.IC2_Fertilizer.get(4L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Glauconite, 1)
        .input(OrePrefixes.dust, Materials.Phosphate, 1)
        .output(GT_Items.IC2_Fertilizer.get(3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Glauconite, 1)
        .input(OrePrefixes.dust, Materials.Ash, 3)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(200)
        .input(OrePrefixes.dust, Materials.Glauconite, 1)
        .input(OrePrefixes.dust, Materials.DarkAsh, 1)
        .output(GT_Items.IC2_Fertilizer.get(2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.nugget, Materials.Gold, 8)
        .input(new ItemStack(Items.melon, 1, 32767))
        .output(new ItemStack(Items.speckled_melon, 1, 0))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.nugget, Materials.Gold, 8)
        .input(new ItemStack(Items.carrot, 1, 32767))
        .output(new ItemStack(Items.golden_carrot, 1, 0))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.ingot, Materials.Gold, 8)
        .input(new ItemStack(Items.apple, 1, 32767))
        .output(new ItemStack(Items.golden_apple, 1, 0))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.block, Materials.Gold, 8)
        .input(new ItemStack(Items.apple, 1, 32767))
        .output(new ItemStack(Items.golden_apple, 1, 1))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.dust, Materials.Blaze, 1)
        .input(OrePrefixes.gem, Materials.EnderPearl, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.gem, Materials.EnderEye, 1L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(50)
        .input(OrePrefixes.dust, Materials.Blaze, 1)
        .input(new ItemStack(Items.slime_ball, 1, 32767))
        .output(new ItemStack(Items.magma_cream, 1, 0))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(3500)
        .input(OrePrefixes.cell, Materials.Carbon, 1)
        .input(OrePrefixes.cell, Materials.Hydrogen, 4)
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Methane, 5L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1500)
        .input(OrePrefixes.cell, Materials.Nitrogen, 1)
        .input(OrePrefixes.cell, Materials.Carbon, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.NitroCarbon, 2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1000)
        .input(OrePrefixes.cell, Materials.Glyceryl, 1)
        .input(OrePrefixes.cell, Materials.Fuel, 4)
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.NitroFuel, 5L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1250)
        .input(OrePrefixes.cell, Materials.Nitrogen, 1)
        .input(GT_Items.Cell_Air.get(1L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.NitrogenDioxide, 2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(4000)
        .input(OrePrefixes.cell, Materials.SodiumSulfide, 2)
        .input(GT_Items.Cell_Air.get(2L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.SodiumPersulfate, 4L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1750)
        .input(OrePrefixes.cell, Materials.NitroCarbon, 3)
        .input(GT_Items.Cell_Water.get(3L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Glyceryl, 6L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(100)
        .input(OrePrefixes.cell, Materials.Sulfur, 1)
        .input(OrePrefixes.cell, Materials.Sodium, 1)
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.SodiumSulfide, 2L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(1150)
        .input(OrePrefixes.cell, Materials.Sulfur, 1)
        .input(GT_Items.Cell_Water.get(2L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.SulfuricAcid, 3L))
        .buildAndRegister();
    RecipeMaps.CHEMICAL
        .factory()
        .EUt(30)
        .duration(10)
        .input(OrePrefixes.cell, Materials.Hydrogen, 4)
        .input(GT_Items.Cell_Air.get(1L))
        .output(GT_Items.Cell_Water.get(5L))
        .buildAndRegister();
  }
}

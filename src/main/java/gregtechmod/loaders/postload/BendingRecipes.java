package gregtechmod.loaders.postload;

import gregtechmod.GT_Mod;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class BendingRecipes {

  private BendingRecipes() {}

  public static void load() {
    RecipeMaps.BENDING
        .factory()
        .EUt(8)
        .duration(100)
        .setShaped(true)
        .input(GT_Items.IC2_Mixed_Metal_Ingot.get(1))
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 1))
        .output(GT_OreDictUnificator.get(OrePrefixes.plateAlloy, Materials.Advanced, 1L))
        .buildAndRegister();
    if (GT_Mod.RC_loaded) {
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(200)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Aluminium, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 2L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(400)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Iron, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 4L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(300)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Bronze, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 3L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(800)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Steel, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 8L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(1200)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.StainlessSteel, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 12L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(1600)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Titanium, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.standard", 16L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(30)
          .duration(2400)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.TungstenSteel, 6)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 6))
          .output(GT_ModHandler.getRCItem("part.rail.reinforced", 24L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(200)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Aluminium, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 4L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(400)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Iron, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 8L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(400)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Bronze, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 8L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(800)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Steel, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 16L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(1200)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.StainlessSteel, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 24L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(1600)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.Titanium, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 32L))
          .buildAndRegister();
      RecipeMaps.BENDING
          .factory()
          .EUt(15)
          .duration(2400)
          .setShaped(true)
          .input(OrePrefixes.stick, Materials.TungstenSteel, 12)
          .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
          .output(GT_ModHandler.getRCItem("part.rebar", 48L))
          .buildAndRegister();
    }
    RecipeMaps.BENDING
        .factory()
        .EUt(8)
        .duration(1200)
        .setShaped(true)
        .input(OrePrefixes.plate, Materials.Tin, 12)
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
        .output(GT_Items.Cell_Empty.get(6L))
        .buildAndRegister();
    RecipeMaps.BENDING
        .factory()
        .EUt(4)
        .duration(800)
        .setShaped(true)
        .input(OrePrefixes.plate, Materials.Iron, 12)
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 12))
        .output(new ItemStack(Items.bucket, 4, 0))
        .buildAndRegister();
    RecipeMaps.BENDING
        .factory()
        .EUt(8)
        .duration(100)
        .setShaped(true)
        .input(GT_ModHandler.getIC2Item("casingiron", 2L))
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 2))
        .output(GT_ModHandler.getIC2Item("fuelRod", 1L))
        .buildAndRegister();
    RecipeMaps.BENDING
        .factory()
        .EUt(8)
        .duration(100)
        .setShaped(true)
        .input(GT_ModHandler.getIC2Item("casingtin", 1L))
        .nonConsumable(GT_Items.Circuit_Integrated.getWithDamage(0, 1))
        .output(GT_Items.IC2_Food_Can_Empty.get(1L))
        .buildAndRegister();
  }
}

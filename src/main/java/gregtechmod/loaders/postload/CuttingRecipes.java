package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

public final class CuttingRecipes {

  private CuttingRecipes() {}

  public static void load() {
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input("glowstone")
        .output(GT_OreDictUnificator.get(OrePrefixes.plate, Materials.Glowstone, 4L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input("blockGlass", 3)
        .output(new ItemStack(Blocks.glass_pane, 8, 0))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(new ItemStack(Blocks.wooden_slab, 1, 0))
        .output(GregTech_API.getGregTechMaterial(60, 2))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(new ItemStack(Blocks.wooden_slab, 1, 1))
        .output(GregTech_API.getGregTechMaterial(61, 2))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(new ItemStack(Blocks.wooden_slab, 1, 2))
        .output(GregTech_API.getGregTechMaterial(62, 2))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(new ItemStack(Blocks.wooden_slab, 1, 3))
        .output(GregTech_API.getGregTechMaterial(63, 2))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Iron, 1)
        .output(GT_ModHandler.getIC2Item("casingiron", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Gold, 1)
        .output(GT_ModHandler.getIC2Item("casinggold", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Bronze, 1)
        .output(GT_ModHandler.getIC2Item("casingbronze", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Copper, 1)
        .output(GT_ModHandler.getIC2Item("casingcopper", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Tin, 1)
        .output(GT_ModHandler.getIC2Item("casingtin", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Lead, 1)
        .output(GT_ModHandler.getIC2Item("casinglead", 2L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Cupronickel, 1)
        .output(GT_Items.Credit_Greg_Cupronickel.get(4L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Brass, 1)
        .output(GT_Items.Coin_Doge.get(4L))
        .buildAndRegister();
    RecipeMaps.CUTTING
        .factory()
        .EUt(16)
        .duration(100)
        .input(OrePrefixes.plate, Materials.Steel, 1)
        .output(GT_ModHandler.getIC2Item("casingadviron", 2L))
        .buildAndRegister();
  }
}

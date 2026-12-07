package gregtechmod.loaders.postload;

import gregtechmod.GT_Mod;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class PrinterRecipes {

  private PrinterRecipes() {}

  public static void load() {
    RecipeMaps.PRINTER
        .factory()
        .EUt(1)
        .duration(200)
        .setShaped(true)
        .input(new ItemStack(Items.reeds))
        .output(new ItemStack(Items.paper))
        .buildAndRegister();
    RecipeMaps.PRINTER
        .factory()
        .EUt(1)
        .duration(200)
        .setShaped(true)
        .input(OrePrefixes.dust, Materials.Wood)
        .output(new ItemStack(Items.paper))
        .buildAndRegister();
    RecipeMaps.PRINTER
        .factory()
        .EUt(2)
        .duration(400)
        .setShaped(true)
        .input(new ItemStack(Items.paper, 3))
        .input(new ItemStack(Items.leather))
        .output(new ItemStack(Items.book))
        .buildAndRegister();
    RecipeMaps.PRINTER
        .factory()
        .EUt(2)
        .duration(400)
        .setShaped(true)
        .input(new ItemStack(Items.paper, 8))
        .input(new ItemStack(Items.compass))
        .output(new ItemStack(Items.map))
        .buildAndRegister();
    if (GT_Mod.AM2_loaded) {
      RecipeMaps.PRINTER
          .factory()
          .EUt(2)
          .duration(400)
          .setShaped(true)
          .input("paperEmpty", 8)
          .input(OrePrefixes.stick, Materials.Wood, 2)
          .output(GT_OreDictUnificator.getFirstOre("paperArsSpellParchment", 1))
          .buildAndRegister();
    }
  }
}

package gregtechmod.loaders.postload;

import com.google.common.base.Optional;
import gregtechmod.GT_Mod;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class ElectrolyzerRecipes {

  private ElectrolyzerRecipes() {}

  public static void load() {
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(120)
        .duration(215)
        .input(GT_ModHandler.getIC2Item("electrolyzedWaterCell", 6L))
        .outputs(
            GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Hydrogen, 4L),
            GT_Items.Cell_Air.get(1L),
            GT_Items.Cell_Empty.get(1L))
        .buildAndRegister();
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(120)
        .duration(215)
        .input(GT_Items.Cell_Empty.get(1L))
        .input(GT_ModHandler.getWater(1000))
        .output(GT_ModHandler.getIC2Item("electrolyzedWaterCell", 1L))
        .buildAndRegister();
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(120)
        .duration(215)
        .input(GT_Items.Cell_Water.get(1L))
        .output(GT_ModHandler.getIC2Item("electrolyzedWaterCell", 1L))
        .buildAndRegister();
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(120)
        .duration(215)
        .inputs(new ItemStack(Items.water_bucket, 1), GT_Items.Cell_Empty.get(1))
        .output(GT_ModHandler.getIC2Item("electrolyzedWaterCell", 1L))
        .output(new ItemStack(Items.bucket))
        .buildAndRegister();
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(106)
        .duration(24)
        .input(new ItemStack(Items.dye, 3, 15))
        .output(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.Calcium, 1))
        .buildAndRegister();
    RecipeMaps.ELECTROLYZER
        .factory()
        .EUt(25)
        .duration(500)
        .input("sand", 8)
        .outputs(GT_OreDictUnificator.get(OrePrefixes.dust, Materials.SiliconDioxide, 1L))
        .buildAndRegister();

    if (GT_Mod.AE2_loaded) {
      Optional<ItemStack> chargedCrystal =
          appeng.api.AEApi.instance()
              .definitions()
              .materials()
              .certusQuartzCrystalCharged()
              .maybeStack(1);

      if (chargedCrystal.isPresent()) {
        RecipeMaps.ELECTROLYZER
            .factory()
            .EUt(30)
            .duration(200)
            .input(OrePrefixes.gem, Materials.CertusQuartz, 1)
            .outputs(chargedCrystal.get())
            .buildAndRegister();
      }
    }
  }
}

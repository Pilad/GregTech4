package gregtechmod.loaders.postload;

import gregtechmod.GT_Mod;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.MaterialStack;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class AlloySmelterRecipes {

  private static final MaterialStack[][] ALLOY_SMELTER_LIST =
      new MaterialStack[][] {
        {
          new MaterialStack(Materials.Tetrahedrite, 3L),
          new MaterialStack(Materials.Tin, 1L),
          new MaterialStack(Materials.Bronze, 3L)
        },
        {
          new MaterialStack(Materials.Tetrahedrite, 3L),
          new MaterialStack(Materials.Zinc, 1L),
          new MaterialStack(Materials.Brass, 3L)
        },
        {
          new MaterialStack(Materials.Copper, 3L),
          new MaterialStack(Materials.Tin, 1L),
          new MaterialStack(Materials.Bronze, 4L)
        },
        {
          new MaterialStack(Materials.Copper, 3L),
          new MaterialStack(Materials.Zinc, 1L),
          new MaterialStack(Materials.Brass, 4L)
        },
        {
          new MaterialStack(Materials.Copper, 1L),
          new MaterialStack(Materials.Nickel, 1L),
          new MaterialStack(Materials.Cupronickel, 2L)
        },
        {
          new MaterialStack(Materials.Iron, 2L),
          new MaterialStack(Materials.Nickel, 1L),
          new MaterialStack(Materials.Invar, 3L)
        },
        {
          new MaterialStack(Materials.Chrome, 1L),
          new MaterialStack(Materials.Nickel, 4L),
          new MaterialStack(Materials.Nichrome, 5L)
        },
        {
          new MaterialStack(Materials.Tin, 9L),
          new MaterialStack(Materials.Antimony, 1L),
          new MaterialStack(Materials.SolderingAlloy, 10L)
        },
        {
          new MaterialStack(Materials.Lead, 4L),
          new MaterialStack(Materials.Antimony, 1L),
          new MaterialStack(Materials.BatteryAlloy, 5L)
        },
        {
          new MaterialStack(Materials.Gold, 1L),
          new MaterialStack(Materials.Silver, 1L),
          new MaterialStack(Materials.Electrum, 2L)
        },
        {
          new MaterialStack(Materials.Magnesium, 1L),
          new MaterialStack(Materials.Aluminium, 2L),
          new MaterialStack(Materials.Magnalium, 3L)
        },
        {
          new MaterialStack(Materials.Copper, 1L),
          new MaterialStack(Materials.Redstone, 4L),
          new MaterialStack(Materials.RedAlloy, 1L)
        },
        {
          new MaterialStack(Materials.Silver, 1L),
          new MaterialStack(Materials.Nikolite, 4L),
          new MaterialStack(Materials.BlueAlloy, 1L)
        },
        {
          new MaterialStack(Materials.Iron, 1L),
          new MaterialStack(Materials.Electrotine, 8L),
          new MaterialStack(Materials.ElectrotineAlloy, 1L)
        }
      };

  private AlloySmelterRecipes() {}

  public static void load() {
    RecipeMaps.ALLOY_SMELTING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(new ItemStack(Items.water_bucket, 1, 0))
        .output(new ItemStack(Items.bucket, 1, 0))
        .buildAndRegister();
    RecipeMaps.ALLOY_SMELTING
        .factory()
        .EUt(1)
        .duration(100)
        .inputs(new ItemStack(Items.milk_bucket, 1, 0))
        .output(new ItemStack(Items.bucket, 1, 0))
        .buildAndRegister();
    if (GT_Mod.TE_loaded) {
      RecipeMaps.ALLOY_SMELTING
          .factory()
          .EUt(16)
          .duration(200)
          .input(OrePrefixes.dust, Materials.Lead, 1)
          .input(OrePrefixes.dust, Materials.Obsidian, 2)
          .output(GT_Items.TE_Hardened_Glass.get(2L))
          .buildAndRegister();
      RecipeMaps.ALLOY_SMELTING
          .factory()
          .EUt(16)
          .duration(200)
          .input(OrePrefixes.ingot, Materials.Lead, 1)
          .input(OrePrefixes.dust, Materials.Obsidian, 2)
          .output(GT_Items.TE_Hardened_Glass.get(2L))
          .buildAndRegister();
    }
  }

  public static void loadAlloys() {
    for (final MaterialStack[] tMats : ALLOY_SMELTER_LIST) {
      final ItemStack tOutputIngot =
          GT_OreDictUnificator.get(OrePrefixes.ingot, tMats[2].mMaterial, tMats[2].mAmount);
      final ItemStack tDust1 =
          GT_OreDictUnificator.get(OrePrefixes.dust, tMats[0].mMaterial, tMats[0].mAmount);
      final ItemStack tDust2 =
          GT_OreDictUnificator.get(OrePrefixes.dust, tMats[1].mMaterial, tMats[1].mAmount);
      final ItemStack tIngot1 =
          GT_OreDictUnificator.get(OrePrefixes.ingot, tMats[0].mMaterial, tMats[0].mAmount);
      final ItemStack tIngot2 =
          GT_OreDictUnificator.get(OrePrefixes.ingot, tMats[1].mMaterial, tMats[1].mAmount);

      if (tOutputIngot != null) {
        int dur = (int) tMats[2].mAmount * 50;
        GT_ModHandler.addInductionSmelterRecipe(tDust1, tDust2, tOutputIngot, null, dur * 32, 0);
        RecipeMaps.ALLOY_SMELTING
            .factory()
            .EUt(16)
            .duration(dur)
            .input(OrePrefixes.dust, tMats[0].mMaterial, (int) tMats[0].mAmount)
            .input(OrePrefixes.dust, tMats[1].mMaterial, (int) tMats[1].mAmount)
            .output(tOutputIngot)
            .buildAndRegister();

        if (tIngot1 != null && tIngot2 != null) {
          GT_ModHandler.addInductionSmelterRecipe(
              tIngot1, tIngot2, tOutputIngot, null, dur * 32, 0);
          RecipeMaps.ALLOY_SMELTING
              .factory()
              .EUt(16)
              .duration(dur)
              .input(OrePrefixes.ingot, tMats[0].mMaterial, (int) tMats[0].mAmount)
              .input(OrePrefixes.ingot, tMats[1].mMaterial, (int) tMats[1].mAmount)
              .output(tOutputIngot)
              .buildAndRegister();
        }

        if (tIngot2 != null) {
          GT_ModHandler.addInductionSmelterRecipe(tDust1, tIngot2, tOutputIngot, null, dur * 32, 0);
          RecipeMaps.ALLOY_SMELTING
              .factory()
              .EUt(16)
              .duration(dur)
              .input(OrePrefixes.dust, tMats[0].mMaterial, (int) tMats[0].mAmount)
              .input(OrePrefixes.ingot, tMats[1].mMaterial, (int) tMats[1].mAmount)
              .output(tOutputIngot)
              .buildAndRegister();
        }

        if (tIngot1 != null) {
          GT_ModHandler.addInductionSmelterRecipe(tIngot1, tDust2, tOutputIngot, null, dur * 32, 0);
          RecipeMaps.ALLOY_SMELTING
              .factory()
              .EUt(16)
              .duration(dur)
              .input(OrePrefixes.ingot, tMats[0].mMaterial, (int) tMats[0].mAmount)
              .input(OrePrefixes.dust, tMats[1].mMaterial, (int) tMats[1].mAmount)
              .output(tOutputIngot)
              .buildAndRegister();
        }

        //
        //                GT_ModHandler.addAlloySmelterRecipe(tIngot1, tDust2, tOutputIngot,
        // (int)tMats[2].mAmount * 50, 16, false);
        //                GT_ModHandler.addAlloySmelterRecipe(tIngot1, tIngot2, tOutputIngot,
        // (int)tMats[2].mAmount * 50, 16, false);
        //                GT_ModHandler.addAlloySmelterRecipe(tDust1, tIngot2, tOutputIngot,
        // (int)tMats[2].mAmount * 50, 16, false);
        //                GT_ModHandler.addAlloySmelterRecipe(tDust1, tDust2, tOutputIngot,
        // (int)tMats[2].mAmount * 50, 16, false);
      }
    }
  }
}

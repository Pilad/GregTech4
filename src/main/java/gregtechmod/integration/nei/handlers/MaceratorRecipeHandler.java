package gregtechmod.integration.nei.handlers;

import gregtechmod.api.util.GT_Colors;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.recipe.Ingredient;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_FluidUtil;
import gregtechmod.api.util.GT_Log;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.gui.GUI_UniversalMacerator;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.integration.nei.GT_RecipeHandler;
import java.awt.Rectangle;
import java.util.ArrayList;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.FluidStack;
import org.apache.commons.lang3.tuple.Pair;

public class MaceratorRecipeHandler extends GT_RecipeHandler {

  @Override
  public void loadTransferRects() {
    try {
      transferRects.add(
          new RecipeTransferRect(
              new Rectangle(78 - sOffsetX, 24 - sOffsetY, 28, 18), getRecipeId()));

      ArrayList<Class<? extends GuiContainer>> guis =
          new ArrayList<Class<? extends GuiContainer>>();
      ArrayList<RecipeTransferRect> transferRects2 = new ArrayList<RecipeTransferRect>();
      guis.add(GUI_UniversalMacerator.class);
      transferRects2.add(
          new RecipeTransferRect(
              new Rectangle(78 - 5, 24 - 11, 28, 18), getRecipeId(), new Object[0]));
      RecipeTransferRectHandler.registerRectsToGuis(guis, transferRects2);
    } catch (Throwable e) {
      GT_Log.log.catching(e);
    }
  }

  @Override
  public String getRecipeName() {
    return StatCollector.translateToLocal("nei.macerator.title");
  }

  @Override
  public String getRecipeId() {
    return "gregtech.Macerator";
  }

  @Override
  public String getGuiTexture() {
    return GregTech_API.GUI_PATH + "NEIMacerator.png";
  }

  @Override
  public String getOverlayIdentifier() {
    return "gregtech.Macerator";
  }

  @Override
  public RecipeMap<?> getRecipeList() {
    return RecipeMaps.PULVERIZING;
  }

  private boolean isNeiRecipe(Recipe recipe) {
    Object tier = recipe.getMeta("gt.macerator.tier");
    return tier == null || !(tier instanceof Integer) || ((Integer) tier).intValue() == 0;
  }

  @Override
  public void loadCraftingRecipes(String outputId, Object... results) {
    if (outputId.equals(getRecipeId())) {
      for (Recipe irecipe : getRecipeList().getRecipes()) {
        if (isNeiRecipe(irecipe)) arecipes.add(getRecipe(irecipe, null, false));
      }
    } else {
      super.loadCraftingRecipes(outputId, results);
    }
  }

  @Override
  public void loadCraftingRecipes(ItemStack result) {
    FluidStack fluid = GT_FluidUtil.getFluidForFilledItem(result);
    for (Recipe irecipe : getRecipeList().getRecipes()) {
      if (!isNeiRecipe(irecipe)) continue;
      CachedGT_Recipe recipe = getRecipe(irecipe, result, true);
      if (recipe.contains(recipe.products, result) || irecipe.getFluidOutputs().contains(fluid)) {
        arecipes.add(recipe);
      }
    }
  }

  @Override
  public void loadUsageRecipes(ItemStack ingredient) {
    FluidStack fluid = GT_FluidUtil.getFluidForFilledItem(ingredient);
    for (Recipe irecipe : getRecipeList().getRecipes()) {
      if (!isNeiRecipe(irecipe)) continue;
      CachedGT_Recipe recipe = getRecipe(irecipe, ingredient, false);
      if (recipe.contains(recipe.resources, ingredient)
          || irecipe.getFluidInputs().contains(fluid)) {
        arecipes.add(recipe);
      }
    }
  }

  public void loadUsageRecipes(FluidStack ingredient) {
    for (Recipe irecipe : getRecipeList().getRecipes()) {
      if (!isNeiRecipe(irecipe)) continue;
      if (irecipe.getFluidInputs().contains(ingredient)) {
        arecipes.add(getRecipe(irecipe, null, false));
        continue;
      }

      for (Ingredient ingr : irecipe.getInputs()) {
        ItemStack cell = GT_FluidUtil.fillFluidContainer(ingredient, GT_Items.Cell_Empty.get(1));
        if (ingr.match(cell)) {
          arecipes.add(getRecipe(irecipe, cell, false));
        }
      }
    }
  }

  public void loadCraftingRecipes(FluidStack result) {
    for (Recipe irecipe : getRecipeList().getRecipes()) {
      if (!isNeiRecipe(irecipe)) continue;
      if (irecipe.getFluidOutputs().contains(result)) {
        arecipes.add(getRecipe(irecipe, null, true));
        continue;
      }

      for (ItemStack stack : irecipe.getAllOutputs()) {
        FluidStack stack1 = GT_FluidUtil.getFluidForFilledItem(stack);
        if (stack1 != null && result.isFluidEqual(stack1)) {
          arecipes.add(getRecipe(irecipe, stack, true));
        }
      }
    }
  }

  @Override
  public CachedGT_Recipe getRecipe(Recipe irecipe, ItemStack activatedStack, boolean crafting) {
    return new CachedGT_Recipe(irecipe, activatedStack, crafting) {
      @Override
      protected Pair<Integer, Integer> getInputAligment(int itemIdx) {
        return Pair.of(35 - sOffsetX + (18 * itemIdx), 25 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getOutputAligment(int itemIdx) {
        return Pair.of(
            107 - sOffsetX + (18 * (itemIdx % 2)), 16 - sOffsetY + (18 * (itemIdx / 2)));
      }

      @Override
      protected Pair<Integer, Integer> getFluidInputAligment(int itemIdx) {
        return Pair.of(34 - sOffsetX, 34 - sOffsetY + (18 * itemIdx));
      }

      @Override
      protected Pair<Integer, Integer> getFluidOutputAligment(int itemIdx) {
        return Pair.of(86 - sOffsetX + (18 * itemIdx), 25 - sOffsetY);
      }
    };
  }

  @Override
  public void drawExtras(int recipe) {
    CachedGT_Recipe rec = (CachedGT_Recipe) arecipes.get(recipe);
    drawText(
        30,
        80,
        StatCollector.translateToLocalFormatted(
            "nei.extras.eu_total", GT_Utility.parseNumberToString(rec.mDuration * rec.mEUt)),
        GT_Colors.ARGB_BLACK,
        false);
    drawText(
        30,
        90,
        StatCollector.translateToLocalFormatted(
            "nei.extras.time", GT_Utility.parseNumberToString(rec.mDuration * 1.0D / 20.0D)),
        GT_Colors.ARGB_BLACK,
        false);
    drawText(
        30,
        100,
        StatCollector.translateToLocalFormatted("nei.extras.eut", GT_Utility.parseNumberToString(rec.mEUt)),
        GT_Colors.ARGB_BLACK,
        false);
  }
}

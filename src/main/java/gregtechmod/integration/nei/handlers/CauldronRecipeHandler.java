package gregtechmod.integration.nei.handlers;

import codechicken.nei.PositionedStack;
import codechicken.nei.recipe.GuiRecipe;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.integration.nei.GT_RecipeHandler;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import org.apache.commons.lang3.tuple.Pair;

/** NEI handler for the fake Cauldron washing recipes. */
public class CauldronRecipeHandler extends GT_RecipeHandler {

  @Override
  public void loadTransferRects() {
    transferRects.add(
        new RecipeTransferRect(
            new Rectangle(70 - sOffsetX, 24 - sOffsetY, 36, 18), getRecipeId()));
  }

  @Override
  public String getRecipeName() {
    return StatCollector.translateToLocal("nei.cauldron.title");
  }

  @Override
  public String getRecipeId() {
    return "gregtech.Cauldron";
  }

  @Override
  public String getGuiTexture() {
    return GregTech_API.GUI_PATH + "NEICauldron.png";
  }

  @Override
  public String getOverlayIdentifier() {
    return "gregtech.cauldron";
  }

  @Override
  public RecipeMap<?> getRecipeList() {
    return RecipeMaps.CAULDRON;
  }

  @Override
  public CachedGT_Recipe getRecipe(Recipe irecipe, ItemStack activatedStack, boolean crafting) {
    return new CachedGT_Recipe(irecipe, activatedStack, crafting) {
      @Override
      protected Pair<Integer, Integer> getInputAligment(int itemIdx) {
        return Pair.of(35 - sOffsetX, 25 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getFluidInputAligment(int itemIdx) {
        return Pair.of(35 - sOffsetX + 18, 25 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getOutputAligment(int itemIdx) {
        return Pair.of(107 - sOffsetX, 25 - sOffsetY);
      }
    };
  }

  @Override
  public void loadUsageRecipes(ItemStack ingredient) {
    if (ingredient != null && ingredient.getItem() == Items.cauldron) {
      for (Recipe irecipe : getRecipeList().getRecipes()) {
        arecipes.add(getRecipe(irecipe, null, false));
      }
      return;
    }
    super.loadUsageRecipes(ingredient);
  }

  @Override
  public void drawExtras(int recipe) {
    CachedGT_Recipe rec = (CachedGT_Recipe) arecipes.get(recipe);
    int stackSize = (cycleticks / 20) % 2 == 0 ? 1 : 64;
    for (PositionedStack stack : rec.resources) {
      if (stack.item != null) stack.item.stackSize = stackSize;
    }
    for (PositionedStack stack : rec.products) {
      if (stack.item != null) stack.item.stackSize = stackSize;
    }
  }

  @Override
  public List<String> handleItemTooltip(
      GuiRecipe gui, ItemStack stack, List<String> currenttip, int recipeId) {
    List<String> tip = super.handleItemTooltip(gui, stack, currenttip, recipeId);
    if (arecipes.get(recipeId) instanceof CachedGT_Recipe
        && GT_ItemStackUtil.isStackValid(stack)) {
      tip.add(EnumChatFormatting.GRAY + StatCollector.translateToLocal("nei.cauldron.any_stack"));
    }
    return tip;
  }
}

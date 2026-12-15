package gregtechmod.integration.nei.handlers;

import gregtechmod.api.util.GT_Colors;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.integration.nei.GT_RecipeHandler;
import java.awt.Rectangle;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import org.apache.commons.lang3.tuple.Pair;

public class ElectricCokeOvenRecipeHandler extends GT_RecipeHandler {

  @Override
  public void loadTransferRects() {
    try {
      // The arrow between the input and output slots in NEICokeOven.png opens the full recipe list
      // of this machine, just like the Blast Furnace handler does.
      transferRects.add(
          new RecipeTransferRect(
              new Rectangle(56 - sOffsetX, 26 - sOffsetY, 24, 15), getRecipeId()));
    } catch (Throwable e) {
      gregtechmod.api.util.GT_Log.log.catching(e);
    }
  }

  @Override
  public String getRecipeName() {
    return StatCollector.translateToLocal("nei.electric_coke_oven.title");
  }

  @Override
  public String getRecipeId() {
    return "gregtech.ElectricCokeOven";
  }

  @Override
  public String getGuiTexture() {
    return GregTech_API.GUI_PATH + "NEICokeOven.png";
  }

  @Override
  public String getOverlayIdentifier() {
    return "gregtech.ElectricCokeOven";
  }

  @Override
  public RecipeMap<?> getRecipeList() {
    return RecipeMaps.ELECTRIC_COKE_OVEN;
  }

  @Override
  public CachedGT_Recipe getRecipe(Recipe irecipe, ItemStack activatedStack, boolean crafting) {
    return new CachedGT_Recipe(irecipe, activatedStack, crafting) {
      @Override
      protected Pair<Integer, Integer> getInputAligment(int itemIdx) {
        return Pair.of(34 - sOffsetX, 25 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getOutputAligment(int itemIdx) {
        return Pair.of(86 - sOffsetX + (18 * itemIdx), 25 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getFluidOutputAligment(int itemIdx) {
        return Pair.of(104 - sOffsetX, 25 - sOffsetY);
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
        StatCollector.translateToLocalFormatted(
            "nei.extras.eut", GT_Utility.parseNumberToString(rec.mEUt)),
        GT_Colors.ARGB_BLACK,
        false);
  }
}

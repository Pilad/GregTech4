package gregtechmod.api.util;

import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeLogic;
import java.util.ArrayList;

/** Localized debug-info lines for getDebugInfo/getSpecialDebugInfo output. */
public class GT_DebugUtil {

  /** Appends the standard localized "Recipe Logic" block used by workable machines. */
  public static void addRecipeLogicInfo(ArrayList<String> aList, RecipeLogic aLogic) {
    aList.add("§4§l-- " + GT_LanguageUtil.tr("gt.debug.recipe_logic") + " --§r");
    aList.add(" §c" + GT_LanguageUtil.tr("gt.debug.active") + "§r " + aLogic.isActive());
    if (aLogic.isActive()) {
      Recipe tRecipe = aLogic.getCurrentRecipe();
      aList.add(
          " §c"
              + GT_LanguageUtil.tr("gt.debug.progress")
              + "§r "
              + aLogic.getProgressTime()
              + " / "
              + aLogic.getMaxProgressTime());
      aList.add(" §c" + GT_LanguageUtil.tr("gt.debug.required_eut") + "§r " + aLogic.getEUt());
      aList.add("  §c" + GT_LanguageUtil.tr("gt.debug.item_inputs") + "§r " + tRecipe.getInputs());
      aList.add(
          "  §c" + GT_LanguageUtil.tr("gt.debug.fluid_inputs") + "§r " + tRecipe.getFluidInputs());
      aList.add("  §c" + GT_LanguageUtil.tr("gt.debug.item_outputs") + "§r " + tRecipe.getOutputs());
      aList.add(
          "  §c"
              + GT_LanguageUtil.tr("gt.debug.item_chanced_outputs")
              + "§r "
              + tRecipe.getChancedOutputs());
      aList.add(
          "  §c" + GT_LanguageUtil.tr("gt.debug.fluid_outputs") + "§r " + tRecipe.getFluidOutputs());
    }
  }
}

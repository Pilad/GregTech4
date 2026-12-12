package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.items.GT_MetaGenerated_Item;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import net.minecraft.item.ItemStack;

/**
 * Registers fake recipes for washing items in a water Cauldron. These recipes are only used by
 * NEI (and CraftTweaker); the actual washing is handled by {@link
 * GT_MetaGenerated_Item#getCauldronWashingResult}.
 */
public class CauldronRecipes {

  private static final OrePrefixes[] WASHABLE_PREFIXES = {
    OrePrefixes.crushed, OrePrefixes.dustImpure, OrePrefixes.dustRefined, OrePrefixes.dustDirty
  };

  private static final int WATER_PER_WASH = 333;

  public static void load() {
    for (Materials material : GregTech_API.sGeneratedMaterials) {
      if (material == null || material == Materials.Empty || material == Materials._NULL) continue;
      for (OrePrefixes prefix : WASHABLE_PREFIXES) {
        ItemStack input = GT_OreDictUnificator.get(prefix, material, 1L);
        ItemStack output = GT_MetaGenerated_Item.getCauldronWashingResult(prefix, material, 1);
        if (GT_ItemStackUtil.isStackInvalid(input)
            || GT_ItemStackUtil.isStackInvalid(output)) continue;
        RecipeMaps.CAULDRON
            .factory()
            .EUt(1)
            .duration(1)
            .input(input)
            .input(GT_ModHandler.getWater(WATER_PER_WASH))
            .output(output)
            .buildAndRegister();
      }
    }
  }
}

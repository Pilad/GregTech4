package gregtechmod.loaders.oreprocessing;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.enums.SubTag;
import gregtechmod.api.interfaces.IOreRecipeRegistrator;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.api.util.GT_Shapeless_Recipe;
import gregtechmod.api.util.OreDictEntry;
import gregtechmod.common.RecipeHandler;
import gregtechmod.common.recipe.RecipeEntry;
import gregtechmod.common.recipe.RecipeEntry.Match;
import gregtechmod.common.recipe.RecipeMaps;
import java.util.List;
import net.minecraft.item.ItemStack;

public class ProcessingDustTiny implements IOreRecipeRegistrator {

  public ProcessingDustTiny() {
    OrePrefixes.dustTiny.add(this);
  }

  public void registerOre(OrePrefixes aPrefix, List<OreDictEntry> entries) {
    for (OreDictEntry entry : entries) {
      Materials aMaterial = this.getMaterial(aPrefix, entry);
      if (this.isExecutable(aPrefix, aMaterial)) {
        ItemStack ingot;
        RecipeHandler.executeOnFinish(
            () ->
                GameRegistry.addRecipe(
                    new GT_Shapeless_Recipe(
                        GT_OreDictUnificator.get(OrePrefixes.dust, aMaterial, 1L),
                        new Object[] {
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName,
                          entry.oreDictName
                        })));
        if (!aMaterial.contains(SubTag.NO_SMELTING)
            && !aMaterial.mBlastFurnaceRequired
            && (ingot = GT_OreDictUnificator.get(OrePrefixes.ingot, aMaterial, 1L)) != null) {
          RecipeMaps.ALLOY_SMELTING
              .factory()
              .EUt(3)
              .duration(130)
              .input(RecipeEntry.fromStacks(9, entry.ores, Match.STRICT))
              .output(ingot)
              .buildAndRegister();

          GT_ModHandler.addInductionSmelterRecipe(
              GT_ItemStackUtil.copyAmount(9L, entry.ores.get(0)),
              null,
              ingot,
              null,
              130 * 3 * 2,
              0);

          for (ItemStack stack : entry.ores) {
            RecipeHandler.executeOnFinish(
                () -> {
                  GT_ModHandler.addSmeltingRecipe(
                      GT_ItemStackUtil.copyAmount(1, stack),
                      GT_OreDictUnificator.get(OrePrefixes.nugget, aMaterial, 1L));
                });
          }
        }
      }
    }
  }
}

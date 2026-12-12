package gregtechmod.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.common.recipe.RecipeEntry;
import gregtechmod.common.recipe.RecipeEntry.Match;
import gregtechmod.common.recipe.factory.SimpleRecipeFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.junit.Test;

/** Checks that a chanced output and recipe metadata survive the recipe factory. */
public class ChancedRecipeTest {

  @Test
  public void chancedOutputAndMetadataSurviveBuild() {
    Item oreItem = new Item();
    Item primaryItem = new Item();
    Item byItem = new Item();

    ItemStack ore = new ItemStack(oreItem, 1);
    ItemStack primary = new ItemStack(primaryItem, 2);
    ItemStack by = new ItemStack(byItem, 1);

    RecipeMap<SimpleRecipeFactory> map =
        new RecipeMap<>(1, 2, 1, 4, 0, 1, 0, 0, new SimpleRecipeFactory());

    Recipe recipe =
        map.factory()
            .EUt(2)
            .duration(400)
            .input(RecipeEntry.fromStacks(Collections.singletonList(ore), Match.STRICT))
            .output(primary)
            .chanced(by, 500)
            .withMeta("gt.macerator.tier", 1)
            .build();

    assertNotNull(recipe);
    assertEquals("metadata is lost while building the recipe", 1, recipe.getMeta("gt.macerator.tier"));
    assertTrue(
        "recipe does not match a machine input",
        recipe.matches(
            false,
            Arrays.asList(new ItemStack(oreItem, 1), null),
            Collections.emptyList()));

    Random random = new Random(1234567L);
    int drops = 0;
    for (int i = 0; i < 100_000; i++) {
      List<ItemStack> results = recipe.getResults(random);
      for (ItemStack stack : results)
        if (stack.getItem() == byItem) {
          drops++;
          break;
        }
    }

    assertTrue("5% chance is not applied, drops=" + drops, drops > 4500 && drops < 5500);
  }
}

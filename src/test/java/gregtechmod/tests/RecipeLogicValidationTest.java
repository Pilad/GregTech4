package gregtechmod.tests;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IRecipeWorkable;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeLogic;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.common.recipe.factory.SimpleRecipeFactory;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import org.junit.Test;

/** Recipe maps of hatch-based multiblocks can only be validated once their structure is formed. */
public class RecipeLogicValidationTest {

  private abstract static class TestWorkable implements IRecipeWorkable {
    @Override
    public IGregTechTileEntity getBaseMetaTileEntity() {
      return null;
    }

    @Override
    public int getMinimumStoredEU() {
      return 0;
    }

    @Override
    public void startProcess() {}

    @Override
    public void endProcess() {}

    @Override
    public void stutterProcess() {}

    @Override
    public boolean allowToCheckRecipe() {
      return true;
    }

    @Override
    public boolean spaceForOutput(Recipe recipe) {
      return true;
    }

    @Override
    public ItemStack getStackIn(int slotIdx) {
      return null;
    }

    @Override
    public List<ItemStack> getInputItems() {
      return Collections.emptyList();
    }

    @Override
    public List<ItemStack> getOutputItems() {
      return Collections.emptyList();
    }

    @Override
    public List<FluidStack> getFluidInputs() {
      return Collections.emptyList();
    }

    @Override
    public List<FluidStack> getFluidOutputs() {
      return Collections.emptyList();
    }
  }

  @Test
  public void dynamicMultiblockSkipsValidationBeforeStructureIsFormed() {
    RecipeMap<SimpleRecipeFactory> map =
        new RecipeMap<>(1, 1, 1, 2, new SimpleRecipeFactory());

    IRecipeWorkable machine =
        new TestWorkable() {
          @Override
          public boolean hasDynamicInventory() {
            return true;
          }
        };

    assertNotNull(new RecipeLogic(map, machine));
  }

  @Test
  public void staticMachineStillFailsOnInvalidMap() {
    RecipeMap<SimpleRecipeFactory> map =
        new RecipeMap<>(1, 1, 1, 2, new SimpleRecipeFactory());

    IRecipeWorkable machine = new TestWorkable() {};

    try {
      new RecipeLogic(map, machine);
      fail("Expected IllegalArgumentException for a machine with a mismatching recipe map");
    } catch (IllegalArgumentException expected) {
      // expected
    }
  }
}

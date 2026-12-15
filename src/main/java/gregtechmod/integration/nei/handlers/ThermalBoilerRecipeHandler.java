package gregtechmod.integration.nei.handlers;

import gregtechmod.api.util.GT_Colors;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.recipe.ChancedOutput;
import gregtechmod.api.recipe.Ingredient;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_Log;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.recipe.ChancedStack;
import gregtechmod.common.recipe.RecipeEntry;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.common.recipe.factory.SimpleRecipeFactory;
import gregtechmod.integration.nei.GT_RecipeHandler;
import gregtechmod.integration.nei.PositionedFluidStack;
import codechicken.nei.recipe.GuiRecipe;
import java.awt.Rectangle;
import java.awt.Point;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import org.apache.commons.lang3.tuple.Pair;

/**
 * NEI page for the Thermal Boiler.
 *
 * <p>The machine consumes a hot fuel fluid (from HOT_FUELS) plus water, and produces steam. If a
 * Lava Filter is installed in the controller's component slot and the hot fuel is lava, the filter
 * loses durability and the machine additionally rolls for copper/tin/electrum in the output bus.
 * That runtime logic is not represented by the HOT_FUELS recipe itself, so this handler builds
 * display-only recipes with the water input, steam output and the filter bonus outputs.
 */
public class ThermalBoilerRecipeHandler extends GT_RecipeHandler {

  private static final int MAX_EU_OUTPUT = 400;

  private RecipeMap<?> displayMap;

  @Override
  public void loadTransferRects() {
    try {
      transferRects.add(
          new RecipeTransferRect(
              new Rectangle(56 - sOffsetX, 26 - sOffsetY, 24, 15), getRecipeId()));
    } catch (Throwable e) {
      GT_Log.log.catching(e);
    }
  }

  @Override
  public String getRecipeName() {
    return StatCollector.translateToLocal("nei.thermal_boiler.title");
  }

  @Override
  public String getRecipeId() {
    return "gregtech.ThermalBoiler";
  }

  @Override
  public String getGuiTexture() {
    return GregTech_API.GUI_PATH + "NEIThermalBoiler.png";
  }

  @Override
  public String getOverlayIdentifier() {
    return "gregtech.ThermalBoiler";
  }

  @Override
  public RecipeMap<?> getRecipeList() {
    if (displayMap == null) displayMap = buildDisplayMap();
    return displayMap;
  }

  /**
   * Builds NEI-only recipes from HOT_FUELS. For each hot fuel:
   *
   * <ul>
   *   <li>hot fuel + water -> steam
   *   <li>lava + water + Lava Filter -> steam + chanced copper/tin/electrum
   * </ul>
   */
  private RecipeMap<?> buildDisplayMap() {
    RecipeMap<SimpleRecipeFactory> map =
        new RecipeMap<>(0, 1, 0, 3, 0, 2, 0, 1, new SimpleRecipeFactory());

    for (Recipe fuel : RecipeMaps.HOT_FUELS.getRecipes()) {
      if (fuel.getFluidInputs().isEmpty()) continue;
      FluidStack hotFuel = fuel.getFluidInputs().get(0).copy();

      long totalEU = (long) fuel.getEUt() * fuel.getDuration();
      int ticks = 0;
      int water = 0;
      for (long left = totalEU; left > 0; ) {
        int eu = (int) Math.min(MAX_EU_OUTPUT, left);
        water += (eu + 160) / 160;
        left -= eu;
        ticks++;
      }
      if (ticks <= 0) continue;

      int steam = (int) Math.min(Integer.MAX_VALUE, totalEU * 2L);
      FluidStack steamStack = GT_ModHandler.getSteam(steam);
      if (steamStack == null) steamStack = GT_ModHandler.getIC2Steam(steam);
      if (steamStack == null) continue;

      List<FluidStack> fluidInputs =
          Arrays.asList(hotFuel, GT_ModHandler.getWater(water));
      List<FluidStack> fluidOutputs = Collections.singletonList(steamStack);

      Recipe normal =
          new Recipe(
              0,
              fuel.getEUt(),
              ticks,
              false,
              Collections.emptyList(),
              Collections.emptyList(),
              Collections.emptyList(),
              fluidInputs,
              fluidOutputs,
              Collections.emptyMap());
      map.register(normal);

      if (hotFuel.getFluid() == FluidRegistry.LAVA) {
        List<Ingredient> itemInputs =
            Collections.singletonList(
                RecipeEntry.singleton(
                    GT_Items.Component_LavaFilter.get(1), 0, RecipeEntry.Match.DAMAGE));
        List<ChancedOutput> chanced =
            Arrays.asList(
                new ChancedStack(
                    GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Copper), 100),
                new ChancedStack(
                    GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Tin), 56),
                new ChancedStack(
                    GT_OreDictUnificator.get(OrePrefixes.ingot, Materials.Electrum), 29));

        Recipe withFilter =
            new Recipe(
                0,
                fuel.getEUt(),
                ticks,
                false,
                itemInputs,
                Collections.emptyList(),
                chanced,
                fluidInputs,
                fluidOutputs,
                Collections.emptyMap());
        map.register(withFilter);
      }
    }

    return map;
  }

  @Override
  public CachedGT_Recipe getRecipe(Recipe irecipe, ItemStack activatedStack, boolean crafting) {
    return new CachedGT_Recipe(irecipe, activatedStack, crafting) {
      @Override
      protected Pair<Integer, Integer> getInputAligment(int itemIdx) {
        // Lava Filter slot is the small grey slot below the water slot.
        return Pair.of(34 - sOffsetX, 43 - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getOutputAligment(int itemIdx) {
        // Three grey item slots on the right: top-left, top-right, bottom-left.
        int x = itemIdx == 1 ? 104 : 86;
        int y = itemIdx == 0 || itemIdx == 1 ? 25 : 43;
        return Pair.of(x - sOffsetX, y - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getFluidInputAligment(int itemIdx) {
        // Left column: top-left dark slot = hot fuel (lava), top-right = water.
        int x = itemIdx == 0 ? 16 : 34;
        int y = 25;
        return Pair.of(x - sOffsetX, y - sOffsetY);
      }

      @Override
      protected Pair<Integer, Integer> getFluidOutputAligment(int itemIdx) {
        // Bottom-right dark slot = steam.
        return Pair.of(104 - sOffsetX, 43 - sOffsetY);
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
            "nei.extras.time", GT_Utility.parseNumberToString(rec.mDuration * 1.0D / 20.0D)),
        GT_Colors.ARGB_BLACK,
        false);
  }

  @Override
  protected void provideTooltip(
      GuiRecipe gui,
      ItemStack stack,
      List<String> currenttip,
      CachedGT_Recipe recipe,
      Point relMouse) {
    for (PositionedFluidStack fluid : recipe.fluidResources) {
      if (fluid.fits(relMouse)) addFluidTooltip(currenttip, fluid, recipe);
    }
    for (PositionedFluidStack fluid : recipe.fluidProducts) {
      if (fluid.fits(relMouse)) addFluidTooltip(currenttip, fluid, recipe);
    }
  }

  private void addFluidTooltip(
      List<String> currenttip, PositionedFluidStack fluid, CachedGT_Recipe recipe) {
    currenttip.add(fluid.fluid.getLocalizedName());
    long perTick = Math.round(fluid.fluid.amount / (double) Math.max(1, recipe.mDuration));
    currenttip.add(
        StatCollector.translateToLocalFormatted(
            "metatileentity.fluid.amount_per_tick",
            GT_Utility.parseNumberToString(perTick)));
  }
}

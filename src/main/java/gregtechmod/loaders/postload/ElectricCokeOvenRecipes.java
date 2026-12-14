package gregtechmod.loaders.postload;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_Log;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

/**
 * Recipes for the Electric Coke Oven:
 *
 * <ul>
 *   <li>any wood log -> charcoal + 125 mB creosote
 *   <li>coal -> coal coke + 250 mB creosote
 * </ul>
 *
 * Railcraft's coal coke and creosote are used when present; otherwise the GT coal coke item and
 * the GT creosote fluid registered by {@code GT_LiquidAndFuelLoader} are used.
 */
public final class ElectricCokeOvenRecipes {

  private ElectricCokeOvenRecipes() {}

  public static void load() {
    FluidStack creosote = Materials.Creosote.mFluid;
    if (creosote == null) {
      GT_Log.log.warn("Creosote fluid is not registered; Electric Coke Oven recipes are skipped.");
      return;
    }

    ItemStack charcoal = GT_OreDictUnificator.get("charcoal", 1);
    if (charcoal == null) charcoal = new ItemStack(Items.coal, 1, 1);

    RecipeMaps.ELECTRIC_COKE_OVEN
        .factory()
        .EUt(64)
        .duration(25 * 20)
        .input("logWood", 1)
        .output(charcoal)
        .output(new FluidStack(creosote.getFluid(), 125))
        .buildAndRegister();

    RecipeMaps.ELECTRIC_COKE_OVEN
        .factory()
        .EUt(64)
        .duration(25 * 20)
        .input("coal", 1)
        .output(getCoalCoke())
        .output(new FluidStack(creosote.getFluid(), 250))
        .buildAndRegister();

    GT_Log.log.info(
        "Registered Electric Coke Oven recipes: "
            + RecipeMaps.ELECTRIC_COKE_OVEN.getRecipes().size());
  }

  /** Prefer Railcraft's coal coke if it is installed, otherwise use GT's own item. */
  private static ItemStack getCoalCoke() {
    ItemStack gtCoke = GT_Items.Coke.get(1);
    List<ItemStack> ores = OreDictionary.getOres("fuelCoke");
    for (ItemStack stack : ores) {
      if (GT_ItemStackUtil.isStackInvalid(stack)) continue;
      if (gtCoke != null && GT_ItemStackUtil.areStacksEqual(stack, gtCoke)) continue;
      return GT_ItemStackUtil.copyAmount(1, stack);
    }
    return gtCoke;
  }
}

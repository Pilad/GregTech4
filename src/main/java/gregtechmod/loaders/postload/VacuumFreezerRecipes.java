package gregtechmod.loaders.postload;

import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.recipe.RecipeMaps;

public final class VacuumFreezerRecipes {

  private VacuumFreezerRecipes() {}

  public static void load() {
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(100)
        .input(GT_ModHandler.getIC2Item("reactorCoolantSimple", 1, 32767))
        .output(GT_ModHandler.getIC2Item("reactorCoolantSimple", 1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(300)
        .input(GT_ModHandler.getIC2Item("reactorCoolantTriple", 1L, 32767))
        .output(GT_ModHandler.getIC2Item("reactorCoolantTriple", 1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(600)
        .input(GT_ModHandler.getIC2Item("reactorCoolantSix", 1L, 32767))
        .output(GT_ModHandler.getIC2Item("reactorCoolantSix", 1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(700)
        .input(GT_Items.Reactor_Coolant_He_1.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_He_1.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(2000)
        .input(GT_Items.Reactor_Coolant_He_3.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_He_3.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(3900)
        .input(GT_Items.Reactor_Coolant_He_6.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_He_6.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(500)
        .input(GT_Items.Reactor_Coolant_NaK_1.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_NaK_1.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(1500)
        .input(GT_Items.Reactor_Coolant_NaK_3.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_NaK_3.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(3000)
        .input(GT_Items.Reactor_Coolant_NaK_6.getWildcard(1L))
        .output(GT_Items.Reactor_Coolant_NaK_6.getUndamaged(1L))
        .buildAndRegister();
    RecipeMaps.VACUUM_FREEZER
        .factory()
        .EUt(120)
        .duration(50)
        .input(GT_Items.Cell_Water.get(1L))
        .output(GT_OreDictUnificator.get(OrePrefixes.cell, Materials.Ice, 1L))
        .buildAndRegister();
  }
}

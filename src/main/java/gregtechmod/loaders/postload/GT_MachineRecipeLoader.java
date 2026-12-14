package gregtechmod.loaders.postload;

import gregtechmod.api.util.GT_Log;

/**
 * Registers all non-OreDict machine recipes. The actual recipes live in the per-machine classes
 * next to this file, each named after the RecipeMap it fills.
 */
public class GT_MachineRecipeLoader implements Runnable {
  @Override
  public void run() {

    GT_Log.log.info("Adding non-OreDict Machine Recipes.");

    MiscMachineRecipes.load();
    BlastFurnaceRecipes.load();
    BronzeBlastFurnaceRecipes.load();
    CanningRecipes.load();
    FusionReactorRecipes.load();
    ImplosionCompressorRecipes.load();
    DistillationRecipes.load();
    ElectricCokeOvenRecipes.load();
    ElectrolyzerRecipes.load();
    MiscMachineRecipes.removeObsoleteRecipes();
    ChemicalRecipes.load();
    BendingRecipes.load();
    VacuumFreezerRecipes.load();
    AlloySmelterRecipes.load();
    CuttingRecipes.load();
    WiremillRecipes.load();
    AssemblingRecipes.load();
    CentrifugeRecipes.load();
    PrinterRecipes.load();
    LatheRecipes.load();
    AlloySmelterRecipes.loadAlloys();
    CauldronRecipes.load();
  }
}

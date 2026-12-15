package gregtechmod.common.tileentities.energy.production;

import gregtechmod.api.enums.GT_ConfigCategories;
import gregtechmod.api.enums.GT_GUIIDs;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_BasicGenerator;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_Config;
import net.minecraft.entity.player.EntityPlayer;

public class GT_MetaTileEntity_PlasmaGenerator extends GT_MetaTileEntity_BasicGenerator {
  public static int sEnergyPerTick = 2048;

  public GT_MetaTileEntity_PlasmaGenerator(
      int aID, String aName, RecipeMap<?> recipeMap, int efficiency) {
    super(aID, aName, recipeMap, efficiency);
  }

  public GT_MetaTileEntity_PlasmaGenerator(RecipeMap<?> recipeMap, int efficiency) {
    super(recipeMap, efficiency);
  }

  @Override
  public boolean isFacingValid(byte aFacing) {
    return true;
  }

  @Override
  public int maxEUOutput() {
    return this.getBaseMetaTileEntity().isAllowedToWork() ? sEnergyPerTick : 0;
  }

  @Override
  public void onConfigLoad(GT_Config aConfig) {
    sEnergyPerTick =
        aConfig.get(GT_ConfigCategories.machineconfig, "PlasmaGenerator.EnergyPerTick", 2048);
  }

  @Override
  public void onRightclick(EntityPlayer aPlayer) {
    this.getBaseMetaTileEntity().openGUI(aPlayer, GT_GUIIDs.PLASMA_GENERATOR.ID);
  }

  @Override
  public boolean isOutputFacing(byte aSide) {
    return aSide == this.getBaseMetaTileEntity().getFrontFacing();
  }

  @Override
  public int maxEUStore() {
    return 1000000000;
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_PlasmaGenerator(recipeLogic.recipeMap, efficiency);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return aSide == aFacing ? 18 : (aActive ? 20 : 19);
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_PlasmaGenerator.tooltip";
  }
}

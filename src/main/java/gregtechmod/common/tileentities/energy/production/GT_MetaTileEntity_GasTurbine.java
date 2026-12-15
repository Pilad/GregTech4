package gregtechmod.common.tileentities.energy.production;

import gregtechmod.api.enums.GT_ConfigCategories;
import gregtechmod.api.enums.GT_GUIIDs;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_BasicGenerator;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_Config;
import net.minecraft.entity.player.EntityPlayer;

public class GT_MetaTileEntity_GasTurbine extends GT_MetaTileEntity_BasicGenerator {
  public static int sEnergyPerTick = 32;

  public GT_MetaTileEntity_GasTurbine(
      int aID, String aName, RecipeMap<?> recipeMap, int efficiency) {
    super(aID, aName, recipeMap, efficiency);
  }

  public GT_MetaTileEntity_GasTurbine(RecipeMap<?> recipeMap, int efficiency) {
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
        aConfig.get(GT_ConfigCategories.machineconfig, "GasTurbine.EnergyPerTick", 32);
  }

  @Override
  public void onRightclick(EntityPlayer aPlayer) {
    this.getBaseMetaTileEntity().openGUI(aPlayer, GT_GUIIDs.GAS_TURBINE.ID);
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_GasTurbine(recipeLogic.recipeMap, efficiency);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return aSide == 0 ? 82 : (aSide == 1 ? 81 : 40);
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_GasTurbine.tooltip";
  }
}

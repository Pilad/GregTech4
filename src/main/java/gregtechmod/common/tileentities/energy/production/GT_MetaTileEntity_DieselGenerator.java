package gregtechmod.common.tileentities.energy.production;

import gregtechmod.api.enums.GT_ConfigCategories;
import gregtechmod.api.enums.GT_GUIIDs;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_BasicGenerator;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_Config;
import net.minecraft.entity.player.EntityPlayer;

public class GT_MetaTileEntity_DieselGenerator extends GT_MetaTileEntity_BasicGenerator {
  public static int sEnergyPerTick = 32;

  public GT_MetaTileEntity_DieselGenerator(
      int aID, String aName, RecipeMap<?> recipeMap, int efficiency) {
    super(aID, aName, recipeMap, efficiency);
  }

  public GT_MetaTileEntity_DieselGenerator(RecipeMap<?> recipeMap, int efficiency) {
    super(recipeMap, efficiency);
  }

  @Override
  public boolean isFacingValid(byte aFacing) {
    return aFacing > 1;
  }

  @Override
  public int maxEUOutput() {
    return this.getBaseMetaTileEntity().isAllowedToWork() ? sEnergyPerTick : 0;
  }

  @Override
  public void onConfigLoad(GT_Config aConfig) {
    sEnergyPerTick =
        aConfig.get(GT_ConfigCategories.machineconfig, "DieselGenerator.EnergyPerTick", 32);
  }

  @Override
  public void onRightclick(EntityPlayer aPlayer) {
    this.getBaseMetaTileEntity().openGUI(aPlayer, GT_GUIIDs.DIESEL_GENERATOR.ID);
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_DieselGenerator(recipeLogic.recipeMap, efficiency);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return aSide == 0
        ? 38
        : (aSide != 1
            ? 36
            : (aFacing != 2 && aFacing != 3 ? (aActive ? 303 : 302) : (aActive ? 281 : 80)));
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_DieselGenerator.tooltip";
  }
}

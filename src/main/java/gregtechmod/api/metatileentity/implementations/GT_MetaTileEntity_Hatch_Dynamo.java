package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class GT_MetaTileEntity_Hatch_Dynamo extends MetaTileEntity {
  /** Voltage tier used for the block texture: 0 = LV ... 7 = Ultimate. */
  public byte mTier = 0;

  public GT_MetaTileEntity_Hatch_Dynamo(int aID, String aName) {
    super(aID, aName);
  }

  public GT_MetaTileEntity_Hatch_Dynamo() {}

  @Override
  public boolean isTransformerUpgradable() {
    return true;
  }

  @Override
  public boolean isBatteryUpgradable() {
    return true;
  }

  @Override
  public boolean isTransformingLowEnergy() {
    // Transformer upgrades must raise the output voltage, not turn it into extra amps.
    return false;
  }

  @Override
  public boolean isSimpleMachine() {
    return true;
  }

  @Override
  public boolean isFacingValid(byte aFacing) {
    return true;
  }

  @Override
  public boolean isAccessAllowed(EntityPlayer aPlayer) {
    return true;
  }

  @Override
  public boolean isEnetOutput() {
    return true;
  }

  @Override
  public boolean isOutputFacing(byte aSide) {
    return aSide == getBaseMetaTileEntity().getFrontFacing();
  }

  @Override
  public int getInvSize() {
    return 0;
  }

  @Override
  public int getMinimumStoredEU() {
    return 512;
  }

  @Override
  public int maxEUOutput() {
    // The base tile multiplies this by 4^transformerUpgrades.
    return GregTech_API.VOLTAGE_LOW;
  }

  @Override
  public int maxEUStore() {
    int voltage = getBaseMetaTileEntity().getOutputVoltage();
    return Math.max(GregTech_API.VOLTAGE_LOW * 4, voltage * 4) + getMinimumStoredEU();
  }

  @Override
  public String getSpecialVoltageToolTip() {
    return "metatileentity.TileEntity_EUp_OUT.Dynamo_Hatch.tooltip";
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_Hatch_Dynamo();
  }

  @Override
  public void saveNBTData(NBTTagCompound aNBT) {
    aNBT.setByte("mTier", mTier);
    saveCasingData(aNBT);
  }

  @Override
  public void loadNBTData(NBTTagCompound aNBT) {
    mTier = aNBT.getByte("mTier");
    loadCasingData(aNBT);
  }

  @Override
  public void onPreTick() {
    if (getBaseMetaTileEntity().isServerSide()) {
      int tier = GT_Utility.getTier(getBaseMetaTileEntity().getOutputVoltage()) - 1;
      mTier = (byte) Math.max(0, Math.min(7, tier));
    }
  }

  @Override
  public void onValueUpdate(byte aValue) {
    super.onValueUpdate(aValue);
    mTier = unpackTier(aValue);
  }

  @Override
  public byte getUpdateData() {
    return packTierAndCasing(mTier, mCasingCode);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    if (aSide == aFacing) {
      switch (mTier) {
        case 0:
          return 282; // machine_top_lv_out
        case 1:
          return 272; // machine_top_mv_out
        case 2:
          return 273; // machine_top_hv_out
        case 3:
          return 274; // machine_top_ev_out
        case 4:
          return 311; // IV: high_adv_machine_qev_out
        case 5:
          return GT_BlockMetaID_Machine.ICON_ENERGY_OUT_LUDICROUS;
        case 6:
          return GT_BlockMetaID_Machine.ICON_ENERGY_OUT_ZPM;
        default:
          return GT_BlockMetaID_Machine.ICON_ENERGY_OUT_ULTIMATE;
      }
    }
    if (mTier <= 0) {
      if (aSide == 0) return 32;
      if (aSide == 1) return 29;
      return 40;
    }
    if (mTier == 1) return 9;
    return 16;
  }

  @Override
  protected net.minecraft.util.IIcon getHatchOverlayIcon(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return GT_BlockMetaID_Machine.mHatchOverlays[
        GT_BlockMetaID_Machine.HATCH_OVERLAY_ENERGY_OUT];
  }

  @Override
  public int getHatchOverlayColor(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return GT_BlockMetaID_Machine.ENERGY_HATCH_OVERLAY_COLORS[
        Math.max(0, Math.min(GT_BlockMetaID_Machine.ENERGY_HATCH_OVERLAY_COLORS.length - 1, mTier))];
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_Dynamo_Hatch.tooltip";
  }

  @Override
  public boolean allowPullStack(int aIndex, byte aSide, ItemStack aStack) {
    return false;
  }

  @Override
  public boolean allowPutStack(int aIndex, byte aSide, ItemStack aStack) {
    return false;
  }
}

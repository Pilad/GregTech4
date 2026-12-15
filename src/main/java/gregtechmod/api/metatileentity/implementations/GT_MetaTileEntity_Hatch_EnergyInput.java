package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class GT_MetaTileEntity_Hatch_EnergyInput extends MetaTileEntity {
  /** Voltage tier used for the block texture: 0 = LV ... 7 = Ultimate. */
  public byte mTier = 0;

  public GT_MetaTileEntity_Hatch_EnergyInput(int aID, String aName) {
    super(aID, aName);
  }

  public GT_MetaTileEntity_Hatch_EnergyInput() {}

  @Override
  public boolean isTransformerUpgradable() {
    return true;
  }

  @Override
  public boolean isBatteryUpgradable() {
    return true;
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
  public boolean isEnetInput() {
    return true;
  }

  @Override
  public boolean isInputFacing(byte aSide) {
    return aSide == getBaseMetaTileEntity().getFrontFacing();
  }

  @Override
  public int getInvSize() {
    return 0;
  }

  @Override
  public int maxEUInput() {
    return GregTech_API.VOLTAGE_LOW;
  }

  @Override
  public int maxEUStore() {
    int voltage = getBaseMetaTileEntity().getInputVoltage();
    return Math.max(GregTech_API.VOLTAGE_LOW * 4, voltage * 4) + 512;
  }

  @Override
  public int maxRFStore() {
    return maxEUStore();
  }

  @Override
  public int maxSteamStore() {
    return maxEUStore();
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_Hatch_EnergyInput();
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
      int tier = GT_Utility.getTier(getBaseMetaTileEntity().getInputVoltage()) - 1;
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
          return 275; // machine_top_lv_in
        case 1:
          return 276; // machine_top_mv_in
        case 2:
          return 277; // machine_top_hv_in
        case 3:
          return 278; // machine_top_ev_in
        case 4:
          return 311; // IV: high_adv_machine_qev_out (no separate IV input texture)
        case 5:
          return GT_BlockMetaID_Machine.ICON_ENERGY_IN_LUDICROUS;
        case 6:
          return GT_BlockMetaID_Machine.ICON_ENERGY_IN_ZPM;
        default:
          return GT_BlockMetaID_Machine.ICON_ENERGY_IN_ULTIMATE;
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
        GT_BlockMetaID_Machine.HATCH_OVERLAY_ENERGY_IN];
  }

  @Override
  public int getHatchOverlayColor(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return GT_BlockMetaID_Machine.ENERGY_HATCH_OVERLAY_COLORS[
        Math.max(0, Math.min(GT_BlockMetaID_Machine.ENERGY_HATCH_OVERLAY_COLORS.length - 1, mTier))];
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_Energy_Hatch.tooltip";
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

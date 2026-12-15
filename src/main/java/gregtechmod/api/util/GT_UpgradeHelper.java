package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;

/**
 * Upgrade state handling for {@link BaseMetaTileEntity}. The upgrade fields stay on the tile entity
 * (NBT, packets, energy capacities and right-click handling read them directly); this helper
 * implements the {@link gregtechmod.api.interfaces.IUpgradableMachine} logic on top of them.
 */
public class GT_UpgradeHelper {
  private final BaseMetaTileEntity mTile;

  public GT_UpgradeHelper(BaseMetaTileEntity aTile) {
    mTile = aTile;
  }

  public int getUpgradeCount() {
    return (mTile.mMuffler ? 1 : 0)
        + (mTile.mLockUpgrade ? 1 : 0)
        + (mTile.mRFConverter ? 1 : 0)
        + (mTile.mSteamConverter ? 1 : 0)
        + mTile.mSteamTanks
        + mTile.mTransformers
        + mTile.mOverclockers
        + mTile.mOtherUpgrades
        + mTile.mRSEnergyCells;
  }

  public boolean isUpgradable() {
    return mTile.hasValidMetaTileEntity() && getUpgradeCount() < 16;
  }

  public boolean isRFConverterUpgradable() {
    return isUpgradable()
        && mTile.mMetaTileEntity.isElectric()
        && !hasRFConverterUpgrade()
        && mTile.getRFCapacity() > 0;
  }

  public boolean isOverclockerUpgradable() {
    return isUpgradable()
        && mTile.mMetaTileEntity.isOverclockerUpgradable()
        && mTile.mOverclockers < 4;
  }

  public boolean isTransformerUpgradable() {
    return isUpgradable()
        && mTile.mMetaTileEntity.isElectric()
        && mTile.mMetaTileEntity.isTransformerUpgradable()
        && mTile.getInputVoltage() < GregTech_API.VOLTAGE_ULTIMATE
        && mTile.getOutputVoltage() * mTile.getOutputAmperage() < GregTech_API.VOLTAGE_ULTIMATE;
  }

  public boolean isBatteryUpgradable(int aStorage, byte aTier) {
    int voltage = Math.max(mTile.getInputVoltage(), mTile.getOutputVoltage());
    return isUpgradable()
        && mTile.mMetaTileEntity.isElectric()
        && mTile.mMetaTileEntity.isBatteryUpgradable()
        && GT_Utility.getTier(voltage) >= aTier
        && aStorage + mTile.getEUCapacity() > 0;
  }

  public boolean hasRFConverterUpgrade() {
    if (mTile.hasValidMetaTileEntity() && mTile.mMetaTileEntity.isPneumatic()) return true;
    return mTile.mRFConverter;
  }

  public byte getOverclockerUpgradeCount() {
    return mTile.mOverclockers;
  }

  public byte getTransformerUpgradeCount() {
    return mTile.mTransformers;
  }

  public int getUpgradeStorageVolume() {
    return mTile.mUpgradedStorage;
  }

  public boolean isSteamEngineUpgradable() {
    return isUpgradable() && !hasSteamEngineUpgrade() && mTile.getSteamCapacity() > 0;
  }

  public boolean addSteamEngineUpgrade() {
    if (isSteamEngineUpgradable()) {
      mTile.issueBlockUpdate();
      mTile.mSteamConverter = true;
      return true;
    }
    return false;
  }

  public boolean hasSteamEngineUpgrade() {
    if (mTile.hasValidMetaTileEntity() && mTile.mMetaTileEntity.isSteampowered()) return true;
    return mTile.mSteamConverter;
  }

  public boolean hasMufflerUpgrade() {
    return mTile.mMuffler;
  }

  public boolean isMufflerUpgradable() {
    return isUpgradable() && !hasMufflerUpgrade();
  }

  public boolean addMufflerUpgrade() {
    if (isMufflerUpgradable()) {
      mTile.issueBlockUpdate();
      return mTile.mMuffler = true;
    }
    return false;
  }

  public boolean addRFConverterUpgrade() {
    if (isRFConverterUpgradable()) {
      mTile.getWorld().markBlockForUpdate(mTile.xCoord, mTile.yCoord, mTile.zCoord);
      mTile.issueBlockUpdate();
      return mTile.mRFConverter = true;
    }
    return false;
  }

  public boolean addOverclockerUpgrade() {
    if (isOverclockerUpgradable()) {
      mTile.issueBlockUpdate();
      mTile.mOverclockers++;
      return true;
    }
    return false;
  }

  public boolean addTransformerUpgrade() {
    if (isTransformerUpgradable()) {
      mTile.issueBlockUpdate();
      mTile.mTransformers++;
      return true;
    }
    return false;
  }

  public boolean addBatteryUpgrade(int aStorage, byte aTier) {
    mTile.mNeedsBatteryUpgrade = false;
    if (isBatteryUpgradable(aStorage, aTier)) {
      mTile.issueBlockUpdate();
      mTile.mUpgradedStorage += aStorage;
      mTile.mOtherUpgrades++;
      return true;
    }
    return false;
  }
}

package gregtechmod.api.util;

import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Energy storage, voltage and EU-network logic for {@link BaseMetaTileEntity}. The tile entity
 * keeps one-line delegates for all of these methods.
 */
public class GT_EnergyHelper {
  private final BaseMetaTileEntity mTile;

  public GT_EnergyHelper(BaseMetaTileEntity aTile) {
    mTile = aTile;
  }

  public void chargeItem(ItemStack aStack) {
    mTile.decreaseStoredEU(
        (int)
            GT_ModHandler.chargeElectricItem(
                aStack, mTile.getStoredEU(), mTile.mMetaTileEntity.getOutputTier(), false, false),
        true);
  }

  public void dischargeItem(ItemStack aStack) {
    mTile.increaseStoredEnergyUnits(
        (int)
            GT_ModHandler.dischargeElectricItem(
                aStack,
                mTile.getEUCapacity() - mTile.getStoredEU(),
                mTile.mMetaTileEntity.getInputTier(),
                false,
                false,
                false,
                false),
        true);
  }

  public boolean decreaseStoredEnergyUnits(int aEnergy, boolean aIgnoreTooLessEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.getUniversalEnergyCapacity() < aEnergy) mTile.mNeedsBatteryUpgrade = true;
    return mTile.mHasEnoughEnergy =
        decreaseStoredRF(aEnergy * 8, false)
            || decreaseStoredSteam(aEnergy, false)
            || decreaseStoredEU(aEnergy, aIgnoreTooLessEnergy)
            || (aIgnoreTooLessEnergy
                && (decreaseStoredRF(aEnergy * 8, true) || decreaseStoredSteam(aEnergy, true)));
  }

  public boolean increaseStoredEnergyUnits(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.getStoredEU() < mTile.getEUCapacity() || aIgnoreTooMuchEnergy) {
      setStoredEU(mTile.mMetaTileEntity.getEUVar() + aEnergy);
      return true;
    }
    return false;
  }

  public boolean inputEnergyFrom(byte aSide) {
    if (aSide == 6) return true;
    if (mTile.isServerSide())
      return (aSide >= 0 && aSide < 6 ? mTile.mActiveEUInputs[aSide] : false)
          && !mTile.mReleaseEnergy;
    return isEnergyInputSide(aSide);
  }

  public boolean outputsEnergyTo(byte aSide) {
    if (aSide == 6) return true;
    if (mTile.isServerSide())
      return (aSide >= 0 && aSide < 6 ? mTile.mActiveEUOutputs[aSide] : false)
          || mTile.mReleaseEnergy;
    return isEnergyOutputSide(aSide);
  }

  public int getOutputAmperage() {
    if (mTile.hasValidMetaTileEntity() && mTile.mMetaTileEntity.isElectric())
      return mTile.mMetaTileEntity.maxEUPulses() == 1
              && mTile.mMetaTileEntity.isTransformingLowEnergy()
              && mTile.mTransformers > 0
          ? 4
          : mTile.mMetaTileEntity.maxEUPulses();
    return 0;
  }

  public int getOutputVoltage() {
    if (mTile.hasValidMetaTileEntity()
        && mTile.mMetaTileEntity.isElectric()
        && mTile.mMetaTileEntity.isEnetOutput())
      return mTile.mMetaTileEntity.maxEUOutput()
          * (mTile.mTransformers > 0
              ? (int)
                  Math.pow(
                      4,
                      mTile.mTransformers
                          - (mTile.mMetaTileEntity.isTransformingLowEnergy() ? 1 : 0))
              : 1);
    return 0;
  }

  public int getInputVoltage() {
    if (mTile.hasValidMetaTileEntity() && mTile.mMetaTileEntity.isElectric())
      return mTile.mMetaTileEntity.maxEUInput() * (int) Math.pow(4, mTile.mTransformers);
    return mTile.mMetaTileEntity.isElectric() ? Integer.MAX_VALUE : 0;
  }

  public boolean increaseStoredRF(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.mMetaTileEntity.getRFVar() < mTile.getRFCapacity() || aIgnoreTooMuchEnergy) {
      setStoredRF(mTile.mMetaTileEntity.getRFVar() + aEnergy);
      return true;
    }
    return false;
  }

  public boolean increaseStoredSteam(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.mMetaTileEntity.getSteamVar() < mTile.getSteamCapacity() || aIgnoreTooMuchEnergy) {
      setStoredSteam(mTile.mMetaTileEntity.getSteamVar() + aEnergy);
      return true;
    }
    return false;
  }

  public int getUniversalEnergyStored() {
    return Math.max(Math.max(getStoredEU(), getStoredRF()), getStoredSteam());
  }

  public int getUniversalEnergyCapacity() {
    return Math.max(
        Math.max(mTile.getEUCapacity(), mTile.getRFCapacity()), mTile.getSteamCapacity());
  }

  public int getStoredRF() {
    if (mTile.hasValidMetaTileEntity())
      return Math.min(mTile.mMetaTileEntity.getRFVar(), mTile.getRFCapacity());
    return 0;
  }

  public int getRFCapacity() {
    if (mTile.hasValidMetaTileEntity())
      return mTile.mMetaTileEntity.maxRFStore() + mTile.mRSEnergyCells * 100000;
    return 0;
  }

  public int getStoredEU() {
    if (mTile.hasValidMetaTileEntity())
      return Math.min(mTile.mMetaTileEntity.getEUVar(), mTile.getEUCapacity());
    return 0;
  }

  public int getEUCapacity() {
    if (mTile.hasValidMetaTileEntity())
      return mTile.mMetaTileEntity.maxEUStore() + mTile.getUpgradeStorageVolume();
    return 0;
  }

  public int getStoredSteam() {
    if (mTile.hasValidMetaTileEntity())
      return Math.min(mTile.mMetaTileEntity.getSteamVar(), mTile.getSteamCapacity());
    return 0;
  }

  public int getSteamCapacity() {
    if (mTile.hasValidMetaTileEntity())
      return mTile.mMetaTileEntity.maxSteamStore() + mTile.mSteamTanks * 32000;
    return 0;
  }

  public boolean isEnergyInputSide(byte aSide) {
    if (aSide >= 0 && aSide < 6) {
      if (!mTile
          .getCoverBehaviorAtSide(aSide)
          .letsEnergyIn(
              aSide, mTile.getCoverIDAtSide(aSide), mTile.getCoverDataAtSide(aSide), mTile))
        return false;
      if (mTile.isInvalid() || mTile.mReleaseEnergy) return false;
      if (mTile.hasValidMetaTileEntity()
          && mTile.mMetaTileEntity.isElectric()
          && mTile.mMetaTileEntity.isEnetInput()) return mTile.mMetaTileEntity.isInputFacing(aSide);
    }
    return false;
  }

  public boolean isEnergyOutputSide(byte aSide) {
    if (aSide >= 0 && aSide < 6) {
      if (!mTile
          .getCoverBehaviorAtSide(aSide)
          .letsEnergyOut(
              aSide, mTile.getCoverIDAtSide(aSide), mTile.getCoverDataAtSide(aSide), mTile))
        return false;
      if (mTile.isInvalid() || mTile.mReleaseEnergy) return mTile.mReleaseEnergy;
      if (mTile.hasValidMetaTileEntity()
          && mTile.mMetaTileEntity.isElectric()
          && mTile.mMetaTileEntity.isEnetOutput())
        return mTile.mMetaTileEntity.isOutputFacing(aSide);
    }
    return false;
  }

  public boolean setStoredEU(int aEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (aEnergy < 0) aEnergy = 0;
    mTile.mMetaTileEntity.setEUVar(aEnergy);
    return true;
  }

  public boolean setStoredRF(int aEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (aEnergy < 0) aEnergy = 0;
    mTile.mMetaTileEntity.setRFVar(aEnergy);
    return true;
  }

  public boolean setStoredSteam(int aEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (aEnergy < 0) aEnergy = 0;
    mTile.mMetaTileEntity.setSteamVar(aEnergy);
    return true;
  }

  public boolean decreaseStoredEU(int aEnergy, boolean aIgnoreTooLessEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.mMetaTileEntity.getEUVar() - aEnergy >= 0 || aIgnoreTooLessEnergy) {
      setStoredEU(mTile.mMetaTileEntity.getEUVar() - aEnergy);
      if (mTile.mMetaTileEntity.getEUVar() < 0) {
        setStoredEU(0);
        return false;
      }
      return true;
    }
    return false;
  }

  public boolean decreaseStoredRF(int aEnergy, boolean aIgnoreTooLessEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.mMetaTileEntity.getRFVar() - aEnergy >= 0 || aIgnoreTooLessEnergy) {
      setStoredRF(mTile.mMetaTileEntity.getRFVar() - aEnergy);
      if (mTile.mMetaTileEntity.getRFVar() < 0) {
        setStoredRF(0);
        return false;
      }
      return true;
    }
    return false;
  }

  public boolean decreaseStoredSteam(int aEnergy, boolean aIgnoreTooLessEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return false;
    if (mTile.mMetaTileEntity.getSteamVar() - aEnergy >= 0 || aIgnoreTooLessEnergy) {
      setStoredSteam(mTile.mMetaTileEntity.getSteamVar() - aEnergy);
      if (mTile.mMetaTileEntity.getSteamVar() < 0) {
        setStoredSteam(0);
        return false;
      }
      return true;
    }
    return false;
  }

  public void doEnergyExplosion() {
    if (mTile.getUniversalEnergyCapacity() > 0
        && mTile.getUniversalEnergyStored() >= mTile.mMetaTileEntity.getMinimumStoredEU())
      mTile.doExplosion(
          getOutputVoltage()
              * (mTile.getUniversalEnergyStored() >= mTile.getUniversalEnergyCapacity()
                  ? 4
                  : mTile.getUniversalEnergyStored() >= mTile.getUniversalEnergyCapacity() / 2
                      ? 2
                      : 1));
  }

  public int getAverageElectricInput() {
    int rEU = 0;
    for (int tEU : mTile.mAverageEUInput) rEU += tEU;
    return rEU / mTile.mAverageEUInput.length;
  }

  public int getAverageElectricOutput() {
    int rEU = 0;
    for (int tEU : mTile.mAverageEUOutput) rEU += tEU;
    return rEU / mTile.mAverageEUOutput.length;
  }

  public boolean injectEnergyUnits(byte aSide, int aVoltage, double aAmperage) {
    if (!mTile.hasValidMetaTileEntity()
        || !mTile.mMetaTileEntity.isElectric()
        || !inputEnergyFrom(aSide)) return false;
    if (aVoltage > getInputVoltage()) {
      mTile.doExplosion(aVoltage);
      return true;
    }
    if (increaseStoredEnergyUnits((int) Math.abs(aVoltage * aAmperage), true)) {
      mTile.mAverageEUInput[mTile.mAverageEUInputIndex] += aVoltage * aAmperage;
      return true;
    }
    return false;
  }

  public boolean drainEnergyUnits(byte aSide, int aVoltage, int aAmperage) {
    if (!mTile.hasValidMetaTileEntity()
        || !mTile.mMetaTileEntity.isElectric()
        || !outputsEnergyTo(aSide)
        || getStoredEU() - (aVoltage * aAmperage) < mTile.mMetaTileEntity.getMinimumStoredEU())
      return false;
    if (decreaseStoredEU(aVoltage * aAmperage, false)) {
      mTile.mAverageEUOutput[mTile.mAverageEUOutputIndex] += aVoltage * aAmperage;
      return true;
    }
    return false;
  }

  public double getOutputEnergyUnitsPerTick() {
    return getOutputVoltage();
  }

  public double demandedEnergyUnits() {
    if (mTile.mReleaseEnergy
        || !mTile.hasValidMetaTileEntity()
        || !mTile.mMetaTileEntity.isEnetInput()) return 0;
    return mTile.getEUCapacity() - getStoredEU();
  }

  public double injectEnergyUnits(ForgeDirection aDirection, double aAmount) {
    return injectEnergyUnits((byte) aDirection.ordinal(), (int) aAmount, 1) ? 0 : aAmount;
  }

  public boolean acceptsEnergyFrom(TileEntity aEmitter, ForgeDirection aDirection) {
    return inputEnergyFrom((byte) aDirection.ordinal());
  }

  public boolean emitsEnergyTo(TileEntity aReceiver, ForgeDirection aDirection) {
    return outputsEnergyTo((byte) aDirection.ordinal());
  }

  public double getOfferedEnergy() {
    return (mTile.hasValidMetaTileEntity()
            && getStoredEU() - mTile.mMetaTileEntity.getMinimumStoredEU() >= getOutputVoltage())
        ? Math.max(0, getOutputVoltage())
        : 0;
  }

  public void drawEnergy(double amount) {
    mTile.mAverageEUOutput[mTile.mAverageEUOutputIndex] += amount;
    decreaseStoredEU((int) amount, true);
  }

  public int addEnergy(int aEnergy) {
    if (!mTile.hasValidMetaTileEntity()) return 0;
    if (aEnergy > 0) increaseStoredEnergyUnits(aEnergy, true);
    else decreaseStoredEU(-aEnergy, true);
    return mTile.mMetaTileEntity.getEUVar();
  }

  public boolean isAddedToEnergyNet() {
    return mTile.mIsAddedToEnet;
  }

  public void setStored(int aEU) {
    if (mTile.hasValidMetaTileEntity()) setStoredEU(aEU);
  }

  public double getDemandedEnergy() {
    if (mTile.mReleaseEnergy
        || !mTile.hasValidMetaTileEntity()
        || !mTile.mMetaTileEntity.isEnetInput()) return 0;
    return getCapacity() - getStored();
  }

  public int getCapacity() {
    if (mTile.hasValidMetaTileEntity())
      return mTile.getEUCapacity() + mTile.mMetaTileEntity.getMaxEnergyInItems();
    return 0;
  }

  public int getStored() {
    if (mTile.hasValidMetaTileEntity())
      return Math.min(
          getStoredEU() + mTile.mMetaTileEntity.getStoredEnergyInItems(), getCapacity());
    return Math.min(getStoredEU(), getCapacity());
  }

  public int getMaxSafeInput() {
    return getInputVoltage();
  }

  public int getMaxEnergyOutput() {
    if (mTile.mReleaseEnergy) return Integer.MAX_VALUE;
    return getOutput();
  }

  public int getOutput() {
    return getOutputVoltage();
  }

  public boolean isUniversalEnergyStored(int aEnergyAmount) {
    if (getUniversalEnergyStored() >= aEnergyAmount) return true;
    mTile.mHasEnoughEnergy = false;
    return false;
  }

  public int getSinkTier() {
    return mTile.mMetaTileEntity.getInputTier();
  }

  public int getSourceTier() {
    return mTile.mMetaTileEntity.getOutputTier();
  }
}

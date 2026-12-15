package gregtechmod.common.covers;

import gregtechmod.common.gui.GT_GUICoverEUMeter;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import gregtechmod.api.util.GT_CoverBehavior;
import gregtechmod.api.util.GT_NetworkUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;

public class GT_Cover_EUMeter extends GT_CoverBehavior {

  public GT_Cover_EUMeter(ItemStack aStack) {
    super(aStack);
  }

  @Override
  public int doCoverThings(
      byte aSide, byte aInputRedstone, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    int tScale = 0;
    if (aCoverVariable < 2) {
      tScale = aTileEntity.getUniversalEnergyCapacity() / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getUniversalEnergyStored() / tScale)
                : (byte) (15 - (aTileEntity.getUniversalEnergyStored() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 4) {
      tScale = aTileEntity.getEUCapacity() / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getStoredEU() / tScale)
                : (byte) (15 - (aTileEntity.getStoredEU() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 6) {
      tScale = aTileEntity.getRFCapacity() / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getStoredRF() / tScale)
                : (byte) (15 - (aTileEntity.getStoredRF() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 8) {
      tScale = aTileEntity.getSteamCapacity() / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getStoredSteam() / tScale)
                : (byte) (15 - (aTileEntity.getStoredSteam() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 10) {
      tScale = aTileEntity.getInputVoltage() / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getAverageElectricInput() / tScale)
                : (byte) (15 - (aTileEntity.getAverageElectricInput() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 12) {
      tScale = (aTileEntity.getOutputVoltage() * aTileEntity.getOutputAmperage()) / 15;
      if (tScale > 0) {
        aTileEntity.setOutputRedstoneSignal(
            aSide,
            aCoverVariable % 2 == 0
                ? (byte) (aTileEntity.getAverageElectricOutput() / tScale)
                : (byte) (15 - (aTileEntity.getAverageElectricOutput() / tScale)));
      } else {
        aTileEntity.setOutputRedstoneSignal(aSide, aCoverVariable % 2 == 0 ? (byte) 0 : 15);
      }
    } else if (aCoverVariable < 14) {
      long tScaleLong = getCapacityWithBatteries(aTileEntity) / 15L;
      long tStored = getStoredWithBatteries(aTileEntity);
      int tSignal = tScaleLong > 0L ? (int) Math.min(15L, tStored / tScaleLong) : 0;
      aTileEntity.setOutputRedstoneSignal(
          aSide, (byte) (aCoverVariable % 2 == 0 ? tSignal : 15 - tSignal));
    }
    return aCoverVariable;
  }

  private static long getStoredWithBatteries(ICoverable aTileEntity) {
    if (aTileEntity instanceof BaseMetaTileEntity) {
      return ((BaseMetaTileEntity) aTileEntity).getStored();
    }
    return aTileEntity.getStoredEU();
  }

  private static long getCapacityWithBatteries(ICoverable aTileEntity) {
    if (aTileEntity instanceof BaseMetaTileEntity) {
      return ((BaseMetaTileEntity) aTileEntity).getCapacity();
    }
    return aTileEntity.getEUCapacity();
  }

  @Override
  public int onCoverScrewdriverclick(
      byte aSide,
      int aCoverID,
      int aCoverVariable,
      ICoverable aTileEntity,
      EntityPlayer aPlayer,
      float aX,
      float aY,
      float aZ) {
    aCoverVariable = (aCoverVariable + 1) % 14;
    GT_NetworkUtil.sendChatToPlayer(
        aPlayer,
        new ChatComponentTranslation("metatileentity.cover.drain.eu_meter." + aCoverVariable));
    return aCoverVariable;
  }

  @Override
  public boolean letsEnergyIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsEnergyOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsLiquidIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsLiquidOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsItemsIn(byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsItemsOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean manipulatesSidedRedstoneOutput(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public short getTickRate(byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return 5;
  }

  @Override
  public boolean hasCoverGUI() {
    return true;
  }

  @Override
  public int getCoverGUIModeCount(
      byte aSide, int aCoverID, int aCoverVariable, gregtechmod.api.interfaces.ICoverable aTileEntity) {
    return 14;
  }


  @Override
  public Object getClientGUI(
      byte aSide, int aCoverID, int aCoverVariable, gregtechmod.api.interfaces.ICoverable aTileEntity) {
    return new GT_GUICoverEUMeter(aTileEntity, aSide);
  }

}

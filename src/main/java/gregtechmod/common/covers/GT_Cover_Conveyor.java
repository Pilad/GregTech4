package gregtechmod.common.covers;

import gregtechmod.common.gui.GT_GUICoverTransfer;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.interfaces.IMachineProgress;
import gregtechmod.api.util.GT_CoverBehavior;
import gregtechmod.api.util.GT_NetworkUtil;
import gregtechmod.api.util.GT_PipeUtil;
import gregtechmod.api.util.GT_Utility;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;

public class GT_Cover_Conveyor extends GT_CoverBehavior {

  public GT_Cover_Conveyor(ItemStack aStack) {
    super(aStack);
  }

  @Override
  public int doCoverThings(
      byte aSide, byte aInputRedstone, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    if (aCoverVariable % 6 > 1
        && aTileEntity instanceof IMachineProgress
        && (((IMachineProgress) aTileEntity).isAllowedToWork() != (aCoverVariable % 6 < 4)))
      return aCoverVariable;
    IInventory tTileEntity = aTileEntity.getIInventoryAtSide(aSide);
    if (tTileEntity == null) {
      /*
      if (aTileEntity.getEnergyCapacity() >= 128) {
      	if (aTileEntity.getEnergyStored() >= 128) {
      		aTileEntity.decreaseStoredEnergyUnits(GT_PipeUtil.moveOneItemStack(aCoverVariable%2==0?aTileEntity:tTileEntity, aCoverVariable%2!=0?aTileEntity:tTileEntity, (byte)(aCoverVariable%2!=0?ForgeDirection.getOrientation(aSide).getOpposite().ordinal():aSide), (byte)(aCoverVariable%2==0?ForgeDirection.getOrientation(aSide).getOpposite().ordinal():aSide), null, false, (byte)64, (byte)1, (byte)64, (byte)1), true);
      	}
      } else {
      	GT_PipeUtil.moveOneItemStack(aCoverVariable%2==0?aTileEntity:tTileEntity, aCoverVariable%2!=0?aTileEntity:tTileEntity, aSide, (byte)ForgeDirection.getOrientation(aSide).getOpposite().ordinal(), null, false, (byte)64, (byte)1, (byte)64, (byte)1);
      }
      */
    } else {
      if (!(aCoverVariable % 2 == 1 && aSide == 1)
          && !(aCoverVariable % 2 == 0 && aSide == 0)
          && aTileEntity.getUniversalEnergyCapacity() >= 128) {
        if (aTileEntity.getUniversalEnergyStored() >= 128) {
          aTileEntity.decreaseStoredEnergyUnits(
              GT_PipeUtil.moveOneItemStack(
                  aCoverVariable % 2 == 0 ? aTileEntity : tTileEntity,
                  aCoverVariable % 2 != 0 ? aTileEntity : tTileEntity,
                  (byte) (aCoverVariable % 2 != 0 ? GT_Utility.getOppositeSide(aSide) : aSide),
                  (byte) (aCoverVariable % 2 == 0 ? GT_Utility.getOppositeSide(aSide) : aSide),
                  null,
                  false,
                  (byte) 64,
                  (byte) 1,
                  (byte) 64,
                  (byte) 1),
              true);
        }
      } else {
        GT_PipeUtil.moveOneItemStack(
            aCoverVariable % 2 == 0 ? aTileEntity : tTileEntity,
            aCoverVariable % 2 != 0 ? aTileEntity : tTileEntity,
            aCoverVariable % 2 != 0 ? GT_Utility.getOppositeSide(aSide) : aSide,
            aCoverVariable % 2 != 0 ? aSide : GT_Utility.getOppositeSide(aSide),
            null,
            false,
            (byte) 64,
            (byte) 1,
            (byte) 64,
            (byte) 1);
      }
    }
    return aCoverVariable;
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
    aCoverVariable = (aCoverVariable + 1) % 12;
    GT_NetworkUtil.sendChatToPlayer(
        aPlayer, new ChatComponentTranslation("metatileentity.cover.io." + aCoverVariable));
    return aCoverVariable;
  }

  @Override
  public boolean letsRedstoneGoIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean letsRedstoneGoOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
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
    return aCoverVariable >= 6 || aCoverVariable % 2 != 0;
  }

  @Override
  public boolean letsItemsOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return aCoverVariable >= 6 || aCoverVariable % 2 == 0;
  }

  @Override
  public short getTickRate(byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return 10;
  }

  @Override
  public boolean hasCoverGUI() {
    return true;
  }

  @Override
  public int getCoverGUIModeCount(
      byte aSide, int aCoverID, int aCoverVariable, gregtechmod.api.interfaces.ICoverable aTileEntity) {
    return 12;
  }


  @Override
  public Object getClientGUI(
      byte aSide, int aCoverID, int aCoverVariable, gregtechmod.api.interfaces.ICoverable aTileEntity) {
    return new GT_GUICoverTransfer(aTileEntity, aSide);
  }


  @Override
  public boolean alwaysLookConnected(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

}

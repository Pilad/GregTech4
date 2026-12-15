package gregtechmod.common.covers;

import gregtechmod.common.gui.GT_GUICoverShutter;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.interfaces.IMachineProgress;
import gregtechmod.api.util.GT_CoverBehavior;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

/**
 * Shutter cover: controls whether the covered side lets redstone, energy, fluids and items pass.
 *
 * <p>Modes: 0 = open while the machine is allowed to work, 1 = open while disabled, 2 = output only,
 * 3 = input only. The 4-mode cycle matches the GT5 cover behavior.
 */
public class GT_Cover_Shutter extends GT_CoverBehavior {

  public GT_Cover_Shutter(ItemStack aStack) {
    super(aStack);
  }

  private boolean isOpen(byte aSide, int aVariable, ICoverable aTileEntity, boolean output) {
    if (aVariable >= 2) return output ? aVariable == 2 : aVariable == 3;
    if (aTileEntity instanceof IMachineProgress) {
      boolean working = ((IMachineProgress) aTileEntity).isAllowedToWork();
      return working ? aVariable % 2 == 0 : aVariable % 2 != 0;
    }
    return true;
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
    aCoverVariable = (aCoverVariable + (aPlayer.isSneaking() ? -1 : 1)) % 4;
    if (aCoverVariable < 0) aCoverVariable = 3;
    return aCoverVariable;
  }

  @Override
  public boolean letsRedstoneGoIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, false);
  }

  @Override
  public boolean letsRedstoneGoOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, true);
  }

  @Override
  public boolean letsEnergyIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, false);
  }

  @Override
  public boolean letsEnergyOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, true);
  }

  @Override
  public boolean letsLiquidIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, false);
  }

  @Override
  public boolean letsLiquidOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, true);
  }

  @Override
  public boolean letsItemsIn(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, false);
  }

  @Override
  public boolean letsItemsOut(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return isOpen(aSide, aCoverVariable, aTileEntity, true);
  }

  @Override
  public boolean alwaysLookConnected(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return true;
  }

  @Override
  public boolean hasCoverGUI() {
    return true;
  }

  @Override
  public int getCoverGUIModeCount(
      byte aSide, int aCoverID, int aCoverVariable, ICoverable aTileEntity) {
    return 4;
  }

  @Override
  public Object getClientGUI(
      byte aSide, int aCoverID, int aCoverVariable, gregtechmod.api.interfaces.ICoverable aTileEntity) {
    return new GT_GUICoverShutter(aTileEntity, aSide);
  }

}

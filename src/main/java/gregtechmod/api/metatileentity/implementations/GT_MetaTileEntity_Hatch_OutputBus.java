package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class GT_MetaTileEntity_Hatch_OutputBus extends MetaTileEntity {
  public GT_MetaTileEntity_Hatch_OutputBus(int aID, String aName) {
    super(aID, aName);
  }

  public GT_MetaTileEntity_Hatch_OutputBus() {}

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
  public int getInvSize() {
    return 9;
  }

  @Override
  public void onRightclick(EntityPlayer aPlayer) {
    getBaseMetaTileEntity().openGUI(aPlayer, 98, GregTech_API.gregtechmod);
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_Hatch_OutputBus();
  }

  @Override
  public void saveNBTData(NBTTagCompound aNBT) {
    saveCasingData(aNBT);
  }

  @Override
  public void loadNBTData(NBTTagCompound aNBT) {
    loadCasingData(aNBT);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    if (aSide == aFacing) {
      if (aSide == 0) return 38;
      if (aSide == 1) return 79;
      return 36;
    }
    if (aSide == 0) return 32;
    if (aSide == 1) return 29;
    return 40;
  }

  @Override
  protected net.minecraft.util.IIcon getHatchOverlayIcon(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return GT_BlockMetaID_Machine.mHatchOverlays[
        GT_BlockMetaID_Machine.HATCH_OVERLAY_OUTPUT_ITEM];
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_Output_Bus.tooltip";
  }

  @Override
  public boolean allowPullStack(int aIndex, byte aSide, ItemStack aStack) {
    return aSide == getBaseMetaTileEntity().getFrontFacing();
  }

  @Override
  public boolean allowPutStack(int aIndex, byte aSide, ItemStack aStack) {
    return false;
  }
}

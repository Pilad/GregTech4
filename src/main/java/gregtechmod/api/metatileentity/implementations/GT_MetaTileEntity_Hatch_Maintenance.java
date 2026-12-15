package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class GT_MetaTileEntity_Hatch_Maintenance extends MetaTileEntity {
  private static final int DUCT_TAPE_BIT = 4;

  public boolean mDuctTape = false,
      mWrench = false,
      mScrewdriver = false,
      mSoftHammer = false,
      mHardHammer = false,
      mSolderingTool = false,
      mCrowbar = false;

  public GT_MetaTileEntity_Hatch_Maintenance(int aID, String aName) {
    super(aID, aName);
  }

  public GT_MetaTileEntity_Hatch_Maintenance() {}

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
  public boolean isValidSlot(int aIndex) {
    return aIndex > 0;
  }

  @Override
  public int getInvSize() {
    return 4;
  }

  @Override
  public boolean onRightclick(EntityPlayer aPlayer, byte aSide, float aX, float aY, float aZ) {
    if (aSide == getBaseMetaTileEntity().getFrontFacing())
      getBaseMetaTileEntity().openGUI(aPlayer, 155, GregTech_API.gregtechmod);
    return true;
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_Hatch_Maintenance();
  }

  @Override
  public void saveNBTData(NBTTagCompound aNBT) {
    aNBT.setBoolean("mDuctTape", mDuctTape);
    saveCasingData(aNBT);
  }

  @Override
  public void loadNBTData(NBTTagCompound aNBT) {
    mDuctTape = aNBT.getBoolean("mDuctTape");
    loadCasingData(aNBT);
  }

  @Override
  public void onValueUpdate(byte aValue) {
    super.onValueUpdate(aValue);
    mDuctTape = (aValue & DUCT_TAPE_BIT) != 0;
  }

  @Override
  public byte getUpdateData() {
    return (byte) ((mDuctTape ? DUCT_TAPE_BIT : 0) | (mCasingCode & CASING_CODE_MASK));
  }

  @Override
  protected net.minecraft.util.IIcon getHatchOverlayIcon(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    return GT_BlockMetaID_Machine.mHatchOverlays[
        GT_BlockMetaID_Machine.HATCH_OVERLAY_MAINTENANCE];
  }

  public void onToolClick(ItemStack aStack, EntityLivingBase aPlayer) {
    if (aStack == null || aPlayer == null) return;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sWrenchList, true)
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mWrench = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sScrewdriverList, true)
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mScrewdriver = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sSoftHammerList, true)
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mSoftHammer = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sHardHammerList, true)
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mHardHammer = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sCrowbarList, true)
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mCrowbar = true;
    if (GT_ModHandler.useSolderingIron(aStack, aPlayer)) mSolderingTool = true;
    if (GT_OreDictUnificator.isItemStackInstanceOf(aStack, "craftingDuctTape")) {
      mDuctTape =
          mWrench = mScrewdriver = mSoftHammer = mHardHammer = mCrowbar = mSolderingTool = true;
      aStack.stackSize--;
    }
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    if (aSide == aFacing) return mDuctTape ? 295 : 294;
    if (aSide == 0) return 32;
    if (aSide == 1) return 29;
    return 40;
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_Maintenance_Hatch.tooltip";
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

package gregtechmod.api.metatileentity.implementations;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_GUIIDs;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import ic2.core.IHasGui;
import ic2.core.item.ItemToolbox;
import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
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
    if (getBaseMetaTileEntity().isClientSide()) return true;
    if (aSide == getBaseMetaTileEntity().getFrontFacing()) {
      ItemStack stack = aPlayer.getCurrentEquippedItem();
      if (stack != null) {
        if (stack.getItem() instanceof ItemToolbox) {
          applyToolbox(stack, aPlayer);
        } else if (GT_OreDictUnificator.isItemStackInstanceOf(stack, "craftingDuctTape")) {
          applyDuctTape(stack, aPlayer);
        } else {
          getBaseMetaTileEntity()
              .openGUI(aPlayer, GT_GUIIDs.MAINTENANCE_HATCH.ID, GregTech_API.gregtechmod);
        }
      } else {
        getBaseMetaTileEntity()
            .openGUI(aPlayer, GT_GUIIDs.MAINTENANCE_HATCH.ID, GregTech_API.gregtechmod);
      }
    }
    return true;
  }

  private void applyDuctTape(ItemStack aStack, EntityPlayer aPlayer) {
    mDuctTape = mWrench = mScrewdriver = mSoftHammer = mHardHammer = mCrowbar = mSolderingTool = true;
    if (--aStack.stackSize <= 0) {
      aPlayer.inventory.setInventorySlotContents(aPlayer.inventory.currentItem, null);
    }
  }

  private void applyToolbox(ItemStack aStack, EntityPlayer aPlayer) {
    if (!(aStack.getItem() instanceof ItemToolbox)) return;
    IHasGui toolbox = ((ItemToolbox) aStack.getItem()).getInventory(aPlayer, aStack);
    if (toolbox == null) return;
    for (int i = 0; i < toolbox.getSizeInventory(); i++) {
      ItemStack tool = toolbox.getStackInSlot(i);
      if (tool != null) {
        onToolClick(tool, aPlayer, toolbox);
        if (tool.stackSize <= 0) toolbox.setInventorySlotContents(i, null);
      }
    }
    toolbox.markDirty();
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

  @Override
  public net.minecraft.util.IIcon[] getTextureLayers(
      byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    net.minecraft.util.IIcon[] layers = super.getTextureLayers(aSide, aFacing, aActive, aRedstone);
    if (aSide != aFacing) return layers;
    if (layers == null) {
      if (!mDuctTape) return null;
      return new net.minecraft.util.IIcon[] {
        GT_BlockMetaID_Machine.mIcons[294],
        GT_BlockMetaID_Machine.mHatchOverlays[GT_BlockMetaID_Machine.HATCH_OVERLAY_DUCTTAPE]
      };
    }
    if (!mDuctTape) return layers;
    net.minecraft.util.IIcon[] result = Arrays.copyOf(layers, layers.length + 1);
    result[layers.length] =
        GT_BlockMetaID_Machine.mHatchOverlays[GT_BlockMetaID_Machine.HATCH_OVERLAY_DUCTTAPE];
    return result;
  }

  public void onToolClick(ItemStack aStack, EntityLivingBase aPlayer) {
    onToolClick(aStack, aPlayer, null);
  }

  public void onToolClick(ItemStack aStack, EntityLivingBase aPlayer, IInventory aToolboxInventory) {
    if (aStack == null || aPlayer == null) return;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sWrenchList, true)
        && !mWrench
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mWrench = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sScrewdriverList, true)
        && !mScrewdriver
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mScrewdriver = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sSoftHammerList, true)
        && !mSoftHammer
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mSoftHammer = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sHardHammerList, true)
        && !mHardHammer
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mHardHammer = true;
    if (GT_ItemStackUtil.isItemStackInList(aStack, GregTech_API.sCrowbarList, true)
        && !mCrowbar
        && GT_ModHandler.damageOrDechargeItem(aStack, 1, 1000, aPlayer)) mCrowbar = true;
    if (!mSolderingTool
        && GT_ModHandler.useSolderingIron(aStack, aPlayer, aToolboxInventory)) mSolderingTool = true;
    if (GT_OreDictUnificator.isItemStackInstanceOf(aStack, "craftingDuctTape")) {
      mDuctTape = mWrench = mScrewdriver = mSoftHammer = mHardHammer = mCrowbar = mSolderingTool = true;
      aStack.stackSize--;
    }
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    if (aSide == aFacing) return 294;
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

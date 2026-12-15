package gregtechmod.api.metatileentity;

import gregtechmod.api.util.GT_Colors;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.api.util.GT_CoverBehavior;
import gregtechmod.api.util.GT_CoverHelper;
import gregtechmod.api.util.GT_EnergyHelper;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_LanguageUtil;
import gregtechmod.api.util.GT_Log;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_NetworkUtil;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.api.util.GT_SoundUtil;
import gregtechmod.api.util.GT_UpgradeHelper;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.covers.GT_Cover_None;
import gregtechmod.common.items.GT_MetaItem_Component;
import gregtechmod.common.network.packet.GT_TileEntityPacket;
import gregtechmod.common.network.GT_NetworkHandler;
import gregtechmod.common.network.packet.GT_CoverOpenGuiPacket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IIcon;
import net.minecraft.world.EnumSkyBlock;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTankInfo;

/**
 * NEVER INCLUDE THIS FILE IN YOUR MOD!!!
 *
 * <p>This is the main TileEntity for EVERYTHING.
 */
public class BaseMetaTileEntity extends BaseTileEntity implements IGregTechTileEntity {
  public static volatile int VERSION = 417;

  public MetaTileEntity mMetaTileEntity;
  protected int mStoredRF = 0, mStoredEnergy = 0, mStoredSteam = 0;
  public int mAverageEUInputIndex = 0, mAverageEUOutputIndex = 0;
  public boolean mIsAddedToEnet = false, mReleaseEnergy = false;
  public int[] mAverageEUInput = new int[] {0, 0, 0, 0, 0},
      mAverageEUOutput = new int[] {0, 0, 0, 0, 0};

  private byte[] mSidedRedstone = new byte[] {15, 15, 15, 15, 15, 15};
  public boolean[] mActiveEUInputs = new boolean[] {false, false, false, false, false, false},
      mActiveEUOutputs = new boolean[] {false, false, false, false, false, false};
  public boolean mHasEnoughEnergy = true;
  private int[] mTimeStatistics = new int[GregTech_API.TICKS_FOR_LAG_AVERAGING];
  private final GT_CoverHelper mCovers = new GT_CoverHelper(this);
  private final GT_UpgradeHelper mUpgrades = new GT_UpgradeHelper(this);
  private final GT_EnergyHelper mEnergy = new GT_EnergyHelper(this);
  private boolean mRunningThroughTick = false,
      mInputDisabled = false,
      mOutputDisabled = false,
      mActive = false,
      mRedstone = false,
      mWorkUpdate = false,
      mInventoryChanged = false,
      mWorks = true,
      mNeedsUpdate = true,
      mNeedsBlockUpdate = true,
      mSendClientData = false,
      oRedstone = false;
  public boolean mNeedsBatteryUpgrade = false,
      mMuffler = false,
      mLockUpgrade = false,
      mSteamConverter = false,
      mRFConverter = false;
  private byte mColor = 0,
      oColor = 0,
      mStrongRedstone = 0,
      oRedstoneData = 63,
      oTextureData = 0,
      oUpdateData = 0,
      oLightValueClient = 0,
      oLightValue = 0,
      mLightValue = 0,
      mFacing = 0,
      oFacing = 0,
      mWorkData = 0;
  public byte mRSEnergyCells = 0,
      mSteamTanks = 0,
      mOverclockers = 0,
      mTransformers = 0,
      mOtherUpgrades = 0;
  private int mDisplayErrorCode = 0,
      oOutput = 0,
      oX = 0,
      oY = 0,
      oZ = 0,
      mTimeStatisticsIndex = 0,
      mLagWarningCount = 0;
  public int mUpgradedStorage = 0;
  private short mID = 0;
  private long mTickTimer = 0;
  private String mOwnerName = "";

  public BaseMetaTileEntity() {}

  @Override
  public void writeToNBT(NBTTagCompound aNBT) {
    try {
      super.writeToNBT(aNBT);
    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered CRITICAL ERROR while saving MetaTileEntity, the Chunk whould've been corrupted by now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }
    try {
      aNBT.setInteger("mID", mID);
      aNBT.setInteger("mStoredRF", mStoredRF);
      aNBT.setInteger("mStoredSteam", mStoredSteam);
      aNBT.setInteger("mStoredEnergy", mStoredEnergy);
      aNBT.setInteger("mUpgradedStorage", mUpgradedStorage);
      aNBT.setIntArray("mCoverData", mCovers.getCoverData());
      aNBT.setIntArray("mCoverSides", mCovers.getCoverSides());
      aNBT.setByteArray("mRedstoneSided", mSidedRedstone);
      aNBT.setByte("mColor", mColor);
      aNBT.setByte("mLightValue", mLightValue);
      aNBT.setByte("mOverclockers", mOverclockers);
      aNBT.setByte("mTransformers", mTransformers);
      aNBT.setByte("mRSEnergyCells", mRSEnergyCells);
      aNBT.setByte("mSteamTanks", mSteamTanks);
      aNBT.setByte("mOtherUpgrades", mOtherUpgrades);
      aNBT.setByte("mWorkData", mWorkData);
      aNBT.setByte("mStrongRedstone", mStrongRedstone);
      aNBT.setShort("mFacing", getFrontFacing());
      aNBT.setString("mOwnerName", mOwnerName);
      aNBT.setBoolean("mLockUpgrade", mLockUpgrade);
      aNBT.setBoolean("mMuffler", mMuffler);
      aNBT.setBoolean("mRFConverter", mRFConverter);
      aNBT.setBoolean("mSteamConverter", mSteamConverter);
      aNBT.setBoolean("mActive", mActive);
      aNBT.setBoolean("mRedstone", mRedstone);
      aNBT.setBoolean("mWorks", !mWorks);
      aNBT.setBoolean("mInputDisabled", mInputDisabled);
      aNBT.setBoolean("mOutputDisabled", mOutputDisabled);
    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered CRITICAL ERROR while saving MetaTileEntity, the Chunk whould've been corrupted by now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }
    try {
      if (hasValidMetaTileEntity()) {
        NBTTagList tItemList = new NBTTagList();
        for (int i = 0; i < mMetaTileEntity.getRealInventory().length; i++) {
          ItemStack tStack = mMetaTileEntity.getRealInventory()[i];
          if (tStack != null) {
            NBTTagCompound tTag = new NBTTagCompound();
            tTag.setInteger("IntSlot", i);
            tStack.writeToNBT(tTag);
            tItemList.appendTag(tTag);
          }
        }
        aNBT.setTag("Inventory", tItemList);

        try {
          mMetaTileEntity.saveNBTData(aNBT);
        } catch (Throwable e) {
          GT_Log.log.error(
              "Encountered CRITICAL ERROR while saving MetaTileEntity, the Chunk whould've been corrupted by now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
          GT_Log.log.catching(e);
        }
      }
    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered CRITICAL ERROR while saving MetaTileEntity, the Chunk whould've been corrupted by now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }
  }

  @Override
  public void readFromNBT(NBTTagCompound aNBT) {
    super.readFromNBT(aNBT);
    setInitialValuesAsNBT(aNBT, (short) 0);
  }

  @Override
  public void setInitialValuesAsNBT(NBTTagCompound aNBT, short aID) {
    if (aNBT == null) {
      if (aID > 0) mID = aID;
      else mID = mID > 0 ? mID : 0;
      if (mID != 0) createNewMetatileEntity(mID);
      mSidedRedstone =
          (hasValidMetaTileEntity() && mMetaTileEntity.hasSidedRedstoneOutputBehavior()
              ? new byte[] {0, 0, 0, 0, 0, 0}
              : new byte[] {15, 15, 15, 15, 15, 15});
    } else {
      if (aID <= 0) mID = (short) aNBT.getInteger("mID");
      else mID = aID;
      mStoredRF = aNBT.getInteger("mStoredRF");
      mStoredSteam = aNBT.getInteger("mStoredSteam");
      mStoredEnergy = aNBT.getInteger("mStoredEnergy");
      mUpgradedStorage =
          aNBT.getInteger("mUpgradedStorage")
              + aNBT.getByte("mBatteries") * 10000
              + aNBT.getByte("mLiBatteries") * 100000;
      mColor = aNBT.getByte("mColor");
      mLightValue = aNBT.getByte("mLightValue");
      mSteamTanks = aNBT.getByte("mSteamTanks");
      mRSEnergyCells = aNBT.getByte("mRSEnergyCells");
      mOverclockers = aNBT.getByte("mOverclockers");
      mTransformers = aNBT.getByte("mTransformers");
      mWorkData = aNBT.getByte("mWorkData");
      mStrongRedstone = aNBT.getByte("mStrongRedstone");
      mFacing = oFacing = (byte) aNBT.getShort("mFacing");
      mOwnerName = aNBT.getString("mOwnerName");
      mLockUpgrade = aNBT.getBoolean("mLockUpgrade");
      mMuffler = aNBT.getBoolean("mMuffler");
      mRFConverter = aNBT.getBoolean("mRFConverter");
      mSteamConverter = aNBT.getBoolean("mSteamConverter");
      mActive = aNBT.getBoolean("mActive");
      mRedstone = aNBT.getBoolean("mRedstone");
      mWorks = !aNBT.getBoolean("mWorks");
      mInputDisabled = aNBT.getBoolean("mInputDisabled");
      mOutputDisabled = aNBT.getBoolean("mOutputDisabled");
      mOtherUpgrades =
          (byte)
              (aNBT.getByte("mOtherUpgrades")
                  + aNBT.getByte("mBatteries")
                  + aNBT.getByte("mLiBatteries"));
      mCovers.setCoverSides(aNBT.getIntArray("mCoverSides"));
      mCovers.setCoverData(aNBT.getIntArray("mCoverData"));
      mSidedRedstone = aNBT.getByteArray("mRedstoneSided");
      if (mSidedRedstone.length != 6)
        if (hasValidMetaTileEntity() && mMetaTileEntity.hasSidedRedstoneOutputBehavior())
          mSidedRedstone = new byte[] {0, 0, 0, 0, 0, 0};
        else mSidedRedstone = new byte[] {15, 15, 15, 15, 15, 15};

      if (mID != 0 && createNewMetatileEntity(mID)) {
        NBTTagList tItemList = aNBT.getTagList("Inventory", 10);
        for (int i = 0; i < tItemList.tagCount(); i++) {
          NBTTagCompound tTag = tItemList.getCompoundTagAt(i);
          int tSlot = tTag.getInteger("IntSlot");
          if (tSlot >= 0 && tSlot < mMetaTileEntity.getRealInventory().length) {
            mMetaTileEntity.getRealInventory()[tSlot] = GT_ItemStackUtil.loadItem(tTag);
          }
        }

        try {
          mMetaTileEntity.loadNBTData(aNBT);
        } catch (Throwable e) {
          GT_Log.log.error(
              "Encountered Exception while loading MetaTileEntity, the Server should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
          GT_Log.log.catching(e);
        }
      }
    }

    if (mSidedRedstone.length != 6)
      if (hasValidMetaTileEntity() && mMetaTileEntity.hasSidedRedstoneOutputBehavior())
        mSidedRedstone = new byte[] {0, 0, 0, 0, 0, 0};
      else mSidedRedstone = new byte[] {15, 15, 15, 15, 15, 15};
  }

  private boolean createNewMetatileEntity(short aID) {
    if (aID < 16
        || aID >= GregTech_API.MAXIMUM_METATILE_IDS
        || GregTech_API.mMetaTileList[aID] == null) {
      GT_Log.log.error("MetaID " + aID + " not loadable => locking TileEntity!");
    } else {
      if (aID != 0) {
        if (hasValidMetaTileEntity()) mMetaTileEntity.setBaseMetaTileEntity(null);
        GregTech_API.mMetaTileList[aID].newMetaEntity(this).setBaseMetaTileEntity(this);
        mTickTimer = 0;
        mID = aID;
        return true;
      }
    }
    return false;
  }

  /**
   * Used for ticking special BaseMetaTileEntities, which need that for Energy Conversion It's
   * called right before onPostTick()
   */
  public void updateStatus() {
    //
  }

  /** Called when trying to charge Items */
  public void chargeItem(ItemStack aStack) {
    mEnergy.chargeItem(aStack);
  }

  /** Called when trying to discharge Items */
  public void dischargeItem(ItemStack aStack) {
    mEnergy.dischargeItem(aStack);
  }

  @Override
  public void updateEntity() {

    if (!hasValidMetaTileEntity()) {
      if (mMetaTileEntity == null) return;
      mMetaTileEntity.setBaseMetaTileEntity(this);
    }

    mRunningThroughTick = true;
    long tTime = System.currentTimeMillis();

    try {

      if (hasValidMetaTileEntity()) {
        if (mTickTimer++ == 0) {
          if (!firstTickInit()) {
            mRunningThroughTick = false;
            return;
          }
        }

        if (isClientSide()) clientTick();

        if (isServerSide()) serverPreTick();

        try {
          mMetaTileEntity.onPreTick();
        } catch (Throwable e) {
          GT_Log.log.error(
              "Encountered Exception while ticking MetaTileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
          GT_Log.log.catching(e);
        }

        if (!hasValidMetaTileEntity()) {
          mRunningThroughTick = false;
          return;
        }

        if (isServerSide() && !serverMainTick()) {
          mRunningThroughTick = false;
          return;
        }

        try {
          updateStatus();
        } catch (Throwable e) {
          GT_Log.log.error("Encountered Exception in Cross Mod Energy Systems");
          GT_Log.log.catching(e);
        }

        if (!hasValidMetaTileEntity()) {
          mRunningThroughTick = false;
          return;
        }

        try {
          mMetaTileEntity.onPostTick();
        } catch (Throwable e) {
          GT_Log.log.error(
              "Encountered Exception while ticking MetaTileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
          GT_Log.log.catching(e);
        }

        if (!hasValidMetaTileEntity()) {
          mRunningThroughTick = false;
          return;
        }

        if (isServerSide()) serverSyncTick();
      }

    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered Exception while ticking TileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }

    if (isServerSide() && hasValidMetaTileEntity()) {
      tTime = System.currentTimeMillis() - tTime;
      if (mTimeStatistics.length > 0)
        mTimeStatistics[
                mTimeStatisticsIndex = (mTimeStatisticsIndex + 1) % mTimeStatistics.length] =
            (int) tTime;
      if (tTime > 0
          && tTime > GregTech_API.MILLISECOND_THRESHOLD_UNTIL_LAG_WARNING
          && mTickTimer > 1000
          && getMetaTileEntity().doTickProfilingMessageDuringThisTick()
          && mLagWarningCount++ < 10)
        GT_Log.log.warn(
            "WARNING: Possible Lag Source at ["
                + xCoord
                + ", "
                + yCoord
                + ", "
                + zCoord
                + "] in Dimension "
                + worldObj.provider.dimensionId
                + " with "
                + tTime
                + "ms caused by an instance of "
                + getMetaTileEntity().getClass());
    }

    mWorkUpdate = mInventoryChanged = mRunningThroughTick = false;
  }

  /** First tick: caches coords, drops disallowed covers, calls onFirstTick. */
  private boolean firstTickInit() {
    oX = xCoord;
    oY = yCoord;
    oZ = zCoord;
    if (isServerSide())
      for (byte i = 0; i < 6; i++)
        if (getCoverIDAtSide(i) != 0)
          if (!mMetaTileEntity.allowCoverOnSide(i, getCoverIDAtSide(i))) dropCover(i, i, true);

    try {
      mMetaTileEntity.onFirstTick();
    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered Exception while ticking MetaTileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }
    return hasValidMetaTileEntity();
  }

  /** Client-side visual sync (color, light, block update). */
  private void clientTick() {
    if (mColor != oColor) {
      oColor = mColor;
      issueTextureUpdate();
    }

    if (mLightValue != oLightValueClient) {
      worldObj.setLightValue(EnumSkyBlock.Block, xCoord, yCoord, zCoord, mLightValue);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord + 1, yCoord, zCoord);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord - 1, yCoord, zCoord);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord + 1, zCoord);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord - 1, zCoord);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord + 1);
      worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord - 1);
      oLightValueClient = mLightValue;
      issueTextureUpdate();
    }

    if (mNeedsUpdate) {
      worldObj.markBlockForUpdate(xCoord, yCoord, zCoord);
      mNeedsUpdate = false;
    }
  }

  /** Server-side cover ticking and EU average reset. */
  private void serverPreTick() {
    mCovers.tickCovers();

    if (++mAverageEUInputIndex >= mAverageEUInput.length) mAverageEUInputIndex = 0;
    if (++mAverageEUOutputIndex >= mAverageEUOutput.length) mAverageEUOutputIndex = 0;

    mAverageEUInput[mAverageEUInputIndex] = 0;
    mAverageEUOutput[mAverageEUOutputIndex] = 0;
  }

  /**
   * Server-side main tick: redstone/facing sync, enet sides, energy output, explosions, item
   * charge. Returns false if the MTE became invalid.
   */
  private boolean serverMainTick() {
    if (mRedstone != oRedstone || mTickTimer == 10) {
      oRedstone = mRedstone;
      issueBlockUpdate();
    }

    if (xCoord != oX || yCoord != oY || zCoord != oZ) {
      oX = xCoord;
      oY = yCoord;
      oZ = zCoord;
      issueClientUpdate();
    }

    if (mFacing != oFacing) {
      oFacing = mFacing;
      for (byte i = 0; i < 6; i++)
        if (getCoverIDAtSide(i) != 0)
          if (!mMetaTileEntity.allowCoverOnSide(i, getCoverIDAtSide(i))) dropCover(i, i, true);
      issueBlockUpdate();
    }

    if (getOutputVoltage() != oOutput) {
      oOutput = getOutputVoltage();
    }

    if (mMetaTileEntity.isElectric()
        && (mMetaTileEntity.isEnetOutput() || mMetaTileEntity.isEnetInput())) {
      for (byte i = 0; i < 6; i++) {
        boolean temp = mEnergy.isEnergyInputSide(i);
        if (temp != mActiveEUInputs[i]) {
          mActiveEUInputs[i] = temp;
          if (mIsAddedToEnet) {
            mIsAddedToEnet = !GT_ModHandler.removeTileFromEnet(worldObj, this);
          }
        }
        temp = mEnergy.isEnergyOutputSide(i);
        if (temp != mActiveEUOutputs[i]) {
          mActiveEUOutputs[i] = temp;
          if (mIsAddedToEnet) {
            mIsAddedToEnet = !GT_ModHandler.removeTileFromEnet(worldObj, this);
          }
        }
      }
      if (!mIsAddedToEnet) mIsAddedToEnet = GT_ModHandler.addTileToEnet(worldObj, this);
    }

    if (mIsAddedToEnet
        && mMetaTileEntity.isElectric()
        && mMetaTileEntity.isEnetOutput()
        && getOutputVoltage() > 0) {
      for (int i = 0;
          i < getOutputAmperage()
              && getStoredEU() >= getOutputVoltage() + mMetaTileEntity.getMinimumStoredEU();
          i++) {
        int tEU =
            GT_ModHandler.emitEnergyToEnet(getOutputVoltage(), worldObj, this) - getOutputVoltage();
        mAverageEUOutput[mAverageEUOutputIndex] -= tEU;
        decreaseStoredEU(-tEU, true);
      }
    }

    try {
      if (getEUCapacity() > 0) {
        if (GregTech_API.sMachineFireExplosions && getRandomNumber(1000) == 0) {
          Block tBlock = getBlockAtSide((byte) getRandomNumber(6));
          if (tBlock != null && (tBlock == Blocks.fire || tBlock instanceof BlockFire))
            doEnergyExplosion();
        }

        if (!hasValidMetaTileEntity()) {
          mRunningThroughTick = false;
          return false;
        }

        if (getRandomNumber(1000) == 0) {
          if ((getCoverIDAtSide((byte) 1) == 0
                  && worldObj.getPrecipitationHeight(xCoord, zCoord) - 2 < yCoord)
              || (getCoverIDAtSide((byte) 2) == 0
                  && worldObj.getPrecipitationHeight(xCoord, zCoord - 1) - 1 < yCoord)
              || (getCoverIDAtSide((byte) 3) == 0
                  && worldObj.getPrecipitationHeight(xCoord, zCoord + 1) - 1 < yCoord)
              || (getCoverIDAtSide((byte) 4) == 0
                  && worldObj.getPrecipitationHeight(xCoord - 1, zCoord) - 1 < yCoord)
              || (getCoverIDAtSide((byte) 5) == 0
                  && worldObj.getPrecipitationHeight(xCoord + 1, zCoord) - 1 < yCoord)) {
            if (GregTech_API.sMachineRainExplosions
                && worldObj.isRaining()
                && getBiome().rainfall > 0) {
              if (getRandomNumber(10) == 0) doEnergyExplosion();
              else setOnFire();
            }
            if (!hasValidMetaTileEntity()) {
              mRunningThroughTick = false;
              return false;
            }
            if (GregTech_API.sMachineThunderExplosions
                && worldObj.isThundering()
                && getRandomNumber(3) == 0) {
              doEnergyExplosion();
            }
          }
        }
      }
    } catch (Throwable e) {
      GT_Log.log.error("Encountered Exception while checking for Explosion conditions");
      GT_Log.log.catching(e);
    }

    if (!hasValidMetaTileEntity()) {
      mRunningThroughTick = false;
      return false;
    }

    try {
      if (mMetaTileEntity.dechargerSlotCount() > 0 && getStoredEU() < getEUCapacity()) {
        for (int j = 0, l = mMetaTileEntity.getDechargeCyles(); j < l; j++) {
          for (int i = mMetaTileEntity.dechargerSlotStartIndex(),
                  k = mMetaTileEntity.dechargerSlotCount() + i;
              i < k;
              i++) {
            if (mMetaTileEntity.mInventory[i] != null && getStoredEU() < getEUCapacity()) {
              dischargeItem(mMetaTileEntity.mInventory[i]);
              if (mMetaTileEntity.mInventory[i].stackSize <= 0)
                mMetaTileEntity.mInventory[i] = null;
              mInventoryChanged = true;
            }
          }
        }
      }

      if (mMetaTileEntity.rechargerSlotCount() > 0 && getStoredEU() > 0) {
        for (int j = 0, l = mMetaTileEntity.getChargeCyles(); j < l; j++) {
          for (int i = mMetaTileEntity.rechargerSlotStartIndex(),
                  k = mMetaTileEntity.rechargerSlotCount() + i;
              i < k;
              i++) {
            if (getStoredEU() > 0 && mMetaTileEntity.mInventory[i] != null) {
              chargeItem(mMetaTileEntity.mInventory[i]);
              if (mMetaTileEntity.mInventory[i].stackSize <= 0)
                mMetaTileEntity.mInventory[i] = null;
              mInventoryChanged = true;
            }
          }
        }
      }
    } catch (Throwable e) {
      GT_Log.log.error("Encountered Exception while charging/decharging Items");
      GT_Log.log.catching(e);
    }
    return true;
  }

  /** Server-side sync: packets, block events, light updates, neighbor notification. */
  private void serverSyncTick() {
    if (mTickTimer % 10 == 0) {
      if (mSendClientData) {
        GT_NetworkUtil.sendPacketToAllPlayersInRange(
            worldObj, getMetaTileEntityData(), xCoord, zCoord);
        mSendClientData = false;
      }
    }

    if (mTickTimer > 10) {
      byte tData =
          (byte)
              ((getFrontFacing() & 7)
                  | (mActive ? 8 : 0)
                  | (mRedstone ? 16 : 0)
                  | (mLockUpgrade ? 32 : 0));
      if (tData != oTextureData) sendBlockEvent((byte) 0, oTextureData = tData);
      tData = mMetaTileEntity.getUpdateData();
      if (tData != oUpdateData) sendBlockEvent((byte) 1, oUpdateData = tData);
      if (mColor != oColor) sendBlockEvent((byte) 2, oColor = mColor);
      tData =
          (byte)
              (((mSidedRedstone[0] > 0) ? 1 : 0)
                  | ((mSidedRedstone[1] > 0) ? 2 : 0)
                  | ((mSidedRedstone[2] > 0) ? 4 : 0)
                  | ((mSidedRedstone[3] > 0) ? 8 : 0)
                  | ((mSidedRedstone[4] > 0) ? 16 : 0)
                  | ((mSidedRedstone[5] > 0) ? 32 : 0));
      if (tData != oRedstoneData) sendBlockEvent((byte) 3, oRedstoneData = tData);
      if (mLightValue != oLightValue) {
        worldObj.setLightValue(EnumSkyBlock.Block, xCoord, yCoord, zCoord, mLightValue);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord + 1, yCoord, zCoord);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord - 1, yCoord, zCoord);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord + 1, zCoord);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord - 1, zCoord);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord + 1);
        worldObj.updateLightByType(EnumSkyBlock.Block, xCoord, yCoord, zCoord - 1);
        issueTextureUpdate();
        sendBlockEvent((byte) 7, oLightValue = mLightValue);
      }
    }

    if (mNeedsBlockUpdate) {
      worldObj.notifyBlocksOfNeighborChange(xCoord, yCoord, zCoord, getBlockOffset(0, 0, 0));
      mNeedsBlockUpdate = false;
    }
  }

  @Override
  public void onDataPacket(NetworkManager manager, S35PacketUpdateTileEntity packet) {
    NBTTagCompound data = packet.func_148857_g();
    mRFConverter = data.getBoolean("oRFUpgrade");
    this.receiveMetaTileEntityData(
        data.getShort("mID"),
        data.getIntArray("mCoverSides"),
        data.getIntArray("mCoverData"),
        data.getByte("oTextureData"),
        data.getByte("oUpdateData"),
        data.getByte("oRedstoneData"),
        data.getByte("oColor"));
  }

  @Override
  public Packet getDescriptionPacket() {
    NBTTagCompound data = new NBTTagCompound();
    data.setShort("mID", mID);
    data.setIntArray("mCoverSides", mCovers.getCoverSides());
    data.setIntArray("mCoverData", mCovers.getCoverData());
    data.setByte(
        "oTextureData",
        oTextureData =
            (byte)
                ((getFrontFacing() & 7)
                    | (mActive ? 8 : 0)
                    | (mRedstone ? 16 : 0)
                    | (mLockUpgrade ? 32 : 0)));
    data.setByte(
        "oUpdateData",
        oUpdateData = hasValidMetaTileEntity() ? mMetaTileEntity.getUpdateData() : 0);
    data.setByte("oColor", oColor = mColor);
    data.setBoolean("oRFUpgrade", mRFConverter);
    data.setByte(
        "oRedstoneData",
        oRedstoneData =
            (byte)
                (((mSidedRedstone[0] > 0) ? 1 : 0)
                    | ((mSidedRedstone[1] > 0) ? 2 : 0)
                    | ((mSidedRedstone[2] > 0) ? 4 : 0)
                    | ((mSidedRedstone[3] > 0) ? 8 : 0)
                    | ((mSidedRedstone[4] > 0) ? 16 : 0)
                    | ((mSidedRedstone[5] > 0) ? 32 : 0)));
    oLightValue = oLightValueClient = -1;

    return new S35PacketUpdateTileEntity(getXCoord(), getYCoord(), getZCoord(), 0, data);
  }

  public final GT_TileEntityPacket getMetaTileEntityData() {
    GT_TileEntityPacket tOut = new GT_TileEntityPacket();
    tOut.aX = getXCoord();
    tOut.aY = getYCoord();
    tOut.aZ = getZCoord();
    tOut.aID = mID;
    tOut.aCovers = mCovers.getCoverSides();
    tOut.aCoverData = mCovers.getCoverData();
    tOut.aTextureData =
        (byte)
            ((getFrontFacing() & 7)
                | (mActive ? 8 : 0)
                | (mRedstone ? 16 : 0)
                | (mLockUpgrade ? 32 : 0));
    tOut.aUpdateData =
        (oUpdateData = hasValidMetaTileEntity() ? mMetaTileEntity.getUpdateData() : 0);
    tOut.aRedstoneData =
        ((byte)
            (((mSidedRedstone[0] > 0) ? 1 : 0)
                | ((mSidedRedstone[1] > 0) ? 2 : 0)
                | ((mSidedRedstone[2] > 0) ? 4 : 0)
                | ((mSidedRedstone[3] > 0) ? 8 : 0)
                | ((mSidedRedstone[4] > 0) ? 16 : 0)
                | ((mSidedRedstone[5] > 0) ? 32 : 0)));
    tOut.aColorData = (oColor = mColor);
    tOut.aRFUpgrade = mRFConverter;
    oLightValue = oLightValueClient = -1;
    return tOut;
  }

  public final void receiveMetaTileEntityData(
      short aID,
      int[] aCovers,
      byte aTextureData,
      byte aUpdateData,
      byte aRedstoneData,
      byte aColorData) {
    issueTextureUpdate();
    if (mID != aID && aID > 0) {
      mID = aID;
      createNewMetatileEntity(mID);
    }

    mCovers.setCoverSides(aCovers);

    receiveClientEvent(0, aTextureData);
    receiveClientEvent(1, aUpdateData);
    receiveClientEvent(3, aRedstoneData);
    receiveClientEvent(2, aColorData);
  }

  public final void receiveMetaTileEntityData(
      short aID,
      int[] aCovers,
      int[] aCoverData,
      byte aTextureData,
      byte aUpdateData,
      byte aRedstoneData,
      byte aColorData) {
    receiveMetaTileEntityData(
        aID, aCovers, aTextureData, aUpdateData, aRedstoneData, aColorData);
    if (aCoverData != null && aCoverData.length == 6) mCovers.setCoverData(aCoverData);
  }

  @Override
  public boolean receiveClientEvent(int aEventID, int aValue) {
    super.receiveClientEvent(aEventID, aValue);

    if (hasValidMetaTileEntity()) {
      try {
        mMetaTileEntity.receiveClientEvent((byte) aEventID, (byte) aValue);
      } catch (Throwable e) {
        GT_Log.log.error(
            "Encountered Exception while receiving Data from the Server, the Client should've been crashed by now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
        GT_Log.log.catching(e);
      }
    }

    if (isClientSide()) {
      issueTextureUpdate();
      switch (aEventID) {
        case 0:
          mFacing = (byte) (aValue & 7);
          mActive = ((aValue & 8) != 0);
          mRedstone = ((aValue & 16) != 0);
          mLockUpgrade = ((aValue & 32) != 0);
          break;
        case 1:
          if (hasValidMetaTileEntity()) mMetaTileEntity.onValueUpdate((byte) aValue);
          break;
        case 2:
          mColor = (byte) aValue;
          break;
        case 3:
          mSidedRedstone[0] = (byte) ((aValue & 1) > 0 ? 15 : 0);
          mSidedRedstone[1] = (byte) ((aValue & 2) > 0 ? 15 : 0);
          mSidedRedstone[2] = (byte) ((aValue & 4) > 0 ? 15 : 0);
          mSidedRedstone[3] = (byte) ((aValue & 8) > 0 ? 15 : 0);
          mSidedRedstone[4] = (byte) ((aValue & 16) > 0 ? 15 : 0);
          mSidedRedstone[5] = (byte) ((aValue & 32) > 0 ? 15 : 0);
          break;
        case 4:
          if (hasValidMetaTileEntity())
            mMetaTileEntity.doSound((byte) aValue, xCoord + 0.5, yCoord + 0.5, zCoord + 0.5);
          break;
        case 5:
          if (hasValidMetaTileEntity())
            mMetaTileEntity.startSoundLoop((byte) aValue, xCoord + 0.5, yCoord + 0.5, zCoord + 0.5);
          break;
        case 6:
          if (hasValidMetaTileEntity())
            mMetaTileEntity.stopSoundLoop((byte) aValue, xCoord + 0.5, yCoord + 0.5, zCoord + 0.5);
          break;
        case 7:
          mLightValue = (byte) aValue;
          break;
      }
    }
    return true;
  }

  public ArrayList<String> getDebugInfo(EntityPlayer aPlayer, int aLogLevel) {
    ArrayList<String> tList = new ArrayList<String>();
    if (aLogLevel > 2) {
      tList.add(
          GT_LanguageUtil.tr(
              "gt.debug.meta_id",
              mID,
              hasValidMetaTileEntity()
                  ? GT_LanguageUtil.tr("gt.debug.valid")
                  : GT_LanguageUtil.tr("gt.debug.invalid"),
              mMetaTileEntity == null
                  ? " " + GT_LanguageUtil.tr("gt.debug.null_mte")
                  : ""));
    }
    if (aLogLevel > 1) {
      if (mTimeStatistics.length > 0) {
        double tAverageTime = 0;
        for (int tTime : mTimeStatistics) tAverageTime += tTime;
        tList.add(
            GT_LanguageUtil.tr(
                "gt.debug.cpu_load",
                tAverageTime / mTimeStatistics.length,
                mTimeStatistics.length));
      }
      if (mLagWarningCount > 0) {
        tList.add(
            mLagWarningCount >= 10
                ? GT_LanguageUtil.tr(
                    "gt.debug.lag_warning_many",
                    GregTech_API.MILLISECOND_THRESHOLD_UNTIL_LAG_WARNING)
                : GT_LanguageUtil.tr(
                    "gt.debug.lag_warning",
                    mLagWarningCount,
                    GregTech_API.MILLISECOND_THRESHOLD_UNTIL_LAG_WARNING));
      }
      tList.add(
          GT_LanguageUtil.tr(
              mMetaTileEntity.isAccessAllowed(aPlayer)
                  ? "gt.debug.accessible"
                  : "gt.debug.not_accessible"));
    }
    if (aLogLevel > 0) {
      if (getRFCapacity() > 0 && hasRFConverterUpgrade())
        tList.add(
            GT_LanguageUtil.tr(
                "gt.debug.rf_stored", getStoredRF(), getRFCapacity()));
      if (getSteamCapacity() > 0 && hasSteamEngineUpgrade())
        tList.add(
            GT_LanguageUtil.tr(
                "gt.debug.steam_stored", getStoredSteam(), getSteamCapacity()));
      tList.add(
          GT_LanguageUtil.tr(
              mActive ? "gt.debug.machine_active" : "gt.debug.machine_inactive"));
      tList.add(
          GT_LanguageUtil.tr(
              mWorks ? "gt.debug.working_enabled" : "gt.debug.working_disabled"));
      if (mNeedsBatteryUpgrade && isBatteryUpgradable(10000, (byte) 1))
        tList.add(GT_LanguageUtil.tr("gt.debug.battery_warning"));
      if (!mHasEnoughEnergy) {
        tList.add(GT_LanguageUtil.tr("gt.debug.energy_attention"));
        tList.add(GT_LanguageUtil.tr("gt.debug.energy_attention2"));
      }
    }

    return aLogLevel > 2 ? mMetaTileEntity.getSpecialDebugInfo(aPlayer, aLogLevel, tList) : tList;
  }

  @Override
  public void issueTextureUpdate() {
    mNeedsUpdate = true;
  }

  @Override
  public void issueBlockUpdate() {
    mNeedsBlockUpdate = true;
  }

  @Override
  public void issueClientUpdate() {
    mSendClientData = true;
  }

  @Override
  public void issueCoverUpdate(byte aSide) {
    issueClientUpdate();
  }

  @Override
  public byte getStrongestRedstone() {
    return (byte)
        Math.max(
            getInternalInputRedstoneSignal((byte) 0),
            Math.max(
                getInternalInputRedstoneSignal((byte) 1),
                Math.max(
                    getInternalInputRedstoneSignal((byte) 2),
                    Math.max(
                        getInternalInputRedstoneSignal((byte) 3),
                        Math.max(
                            getInternalInputRedstoneSignal((byte) 4),
                            getInternalInputRedstoneSignal((byte) 5))))));
  }

  @Override
  public boolean getRedstone() {
    return getRedstone((byte) 0)
        || getRedstone((byte) 1)
        || getRedstone((byte) 2)
        || getRedstone((byte) 3)
        || getRedstone((byte) 4)
        || getRedstone((byte) 5);
  }

  @Override
  public boolean getRedstone(byte aSide) {
    return getInternalInputRedstoneSignal(aSide) > 0;
  }

  public IIcon getCoverTexture(byte aSide) {
    return GregTech_API.sCovers.get(getCoverIDAtSide(aSide));
  }

  @Override
  public boolean isGivingInformation() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.isGivingInformation();
    return false;
  }

  @Override
  public boolean isValidFacing(byte aSide) {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.isFacingValid(aSide);
    return false;
  }

  @Override
  public byte getBackFacing() {
    return GT_Utility.getOppositeSide(getFrontFacing());
  }

  @Override
  public byte getFrontFacing() {
    return mFacing;
  }

  @Override
  public void setFrontFacing(byte aFacing) {
    if (isValidFacing(aFacing)) {
      mFacing = aFacing;
      mMetaTileEntity.onFacingChange();
      onMachineBlockUpdate();
    }
  }

  @Override
  public int getSizeInventory() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getSizeInventory();
    return 0;
  }

  @Override
  public ItemStack getStackInSlot(int aIndex) {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getStackInSlot(aIndex);
    return null;
  }

  @Override
  public void setInventorySlotContents(int aIndex, ItemStack aStack) {
    mInventoryChanged = true;
    if (hasValidMetaTileEntity()) mMetaTileEntity.setInventorySlotContents(aIndex, aStack);
  }

  @Override
  public String getInventoryName() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getInventoryName();
    if (GregTech_API.mMetaTileList[mID] != null)
      return GregTech_API.mMetaTileList[mID].getInventoryName();
    return "";
  }

  @Override
  public int getInventoryStackLimit() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getInventoryStackLimit();
    return 64;
  }

  @Override
  public void openInventory() {
    if (hasValidMetaTileEntity()) mMetaTileEntity.onOpenGUI();
  }

  @Override
  public void closeInventory() {
    if (hasValidMetaTileEntity()) mMetaTileEntity.onCloseGUI();
  }

  @Override
  public boolean isUseableByPlayer(EntityPlayer aPlayer) {
    return hasValidMetaTileEntity()
        && playerOwnsThis(aPlayer, false)
        && getTileEntityOffset(0, 0, 0) == this
        && aPlayer.getDistanceSq(xCoord + 0.5, yCoord + 0.5, zCoord + 0.5) < 64
        && mMetaTileEntity.isAccessAllowed(aPlayer);
  }

  @Override
  public void validate() {
    super.validate();
    mTickTimer = 0;
  }

  @Override
  public void invalidate() {
    tileEntityInvalid = false;
    if (hasValidMetaTileEntity()) {
      mMetaTileEntity.onRemoval();
      mMetaTileEntity.setBaseMetaTileEntity(null);
    }
    if (isServerSide()) {
      GT_ModHandler.removeTileFromEnet(worldObj, this);
      mIsAddedToEnet = false;
    }
    super.invalidate();
  }

  @Override
  public void onChunkUnload() {
    if (isServerSide()) {
      GT_ModHandler.removeTileFromEnet(worldObj, this);
      mIsAddedToEnet = false;
    }
    super.onChunkUnload();
  }

  @Override
  public boolean hasCustomInventoryName() {
    return false;
  }

  @Override
  public ItemStack getStackInSlotOnClosing(int slot) {
    ItemStack stack = getStackInSlot(slot);
    if (stack != null) setInventorySlotContents(slot, null);
    return stack;
  }

  @Override
  public void onMachineBlockUpdate() {
    if (hasValidMetaTileEntity()) mMetaTileEntity.onMachineBlockUpdate();
  }

  @Override
  public int getProgress() {
    return hasValidMetaTileEntity()
        ? mMetaTileEntity.getRecipeLogic() != null
            ? mMetaTileEntity.getRecipeLogic().getProgressTime()
            : 0
        : 0;
  }

  @Override
  public int getMaxProgress() {
    return hasValidMetaTileEntity()
        ? mMetaTileEntity.getRecipeLogic() != null
            ? mMetaTileEntity.getRecipeLogic().getMaxProgressTime()
            : 0
        : 0;
  }

  @Override
  public boolean increaseProgress(int aProgressAmountInTicks) {
    return hasValidMetaTileEntity()
        ? mMetaTileEntity.increaseProgress(aProgressAmountInTicks) != aProgressAmountInTicks
        : false;
  }

  @Override
  public boolean hasThingsToDo() {
    return getMaxProgress() > 0;
  }

  @Override
  public void enableWorking() {
    if (!mWorks) mWorkUpdate = true;
    mWorks = true;
  }

  @Override
  public void disableWorking() {
    mWorks = false;
  }

  @Override
  public boolean isAllowedToWork() {
    return mWorks;
  }

  @Override
  public boolean hasWorkJustBeenEnabled() {
    return mWorkUpdate;
  }

  @Override
  public void setWorkDataValue(byte aValue) {
    mWorkData = aValue;
  }

  @Override
  public byte getWorkDataValue() {
    return mWorkData;
  }

  @Override
  public int getMetaTileID() {
    return mID;
  }

  @Override
  public int setMetaTileID(short aID) {
    return mID = aID;
  }

  @Override
  public boolean isActive() {
    return mActive;
  }

  @Override
  public void setActive(boolean aActive) {
    mActive = aActive;
  }

  @Override
  public long getTimer() {
    return mTickTimer;
  }

  @Override
  public boolean decreaseStoredEnergyUnits(int aEnergy, boolean aIgnoreTooLessEnergy) {
    return mEnergy.decreaseStoredEnergyUnits(aEnergy, aIgnoreTooLessEnergy);
  }

  @Override
  public boolean increaseStoredEnergyUnits(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    return mEnergy.increaseStoredEnergyUnits(aEnergy, aIgnoreTooMuchEnergy);
  }

  @Override
  public boolean inputEnergyFrom(byte aSide) {
    return mEnergy.inputEnergyFrom(aSide);
  }

  @Override
  public boolean outputsEnergyTo(byte aSide) {
    return mEnergy.outputsEnergyTo(aSide);
  }

  @Override
  public int getOutputAmperage() {
    return mEnergy.getOutputAmperage();
  }

  @Override
  public int getOutputVoltage() {
    return mEnergy.getOutputVoltage();
  }

  @Override
  public int getInputVoltage() {
    return mEnergy.getInputVoltage();
  }

  @Override
  public boolean increaseStoredRF(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    return mEnergy.increaseStoredRF(aEnergy, aIgnoreTooMuchEnergy);
  }

  @Override
  public boolean increaseStoredSteam(int aEnergy, boolean aIgnoreTooMuchEnergy) {
    return mEnergy.increaseStoredSteam(aEnergy, aIgnoreTooMuchEnergy);
  }

  @Override
  public String getDescription() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getDescription();
    return "";
  }

  @Override
  public boolean isValidSlot(int aIndex) {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.isValidSlot(aIndex);
    return false;
  }

  @Override
  public int getUniversalEnergyStored() {
    return mEnergy.getUniversalEnergyStored();
  }

  @Override
  public int getUniversalEnergyCapacity() {
    return mEnergy.getUniversalEnergyCapacity();
  }

  @Override
  public int getStoredRF() {
    return mEnergy.getStoredRF();
  }

  @Override
  public int getRFCapacity() {
    return mEnergy.getRFCapacity();
  }

  @Override
  public int getStoredEU() {
    return mEnergy.getStoredEU();
  }

  @Override
  public int getEUCapacity() {
    return mEnergy.getEUCapacity();
  }

  @Override
  public int getStoredSteam() {
    return mEnergy.getStoredSteam();
  }

  @Override
  public int getSteamCapacity() {
    return mEnergy.getSteamCapacity();
  }

  @Override
  public int getTextureIndex(byte aSide, byte aMeta) {
    if (hasValidMetaTileEntity())
      return mMetaTileEntity.getTextureIndex(
          aSide, getFrontFacing(), mActive, getOutputRedstoneSignal(aSide) > 0);
    return -2;
  }

  @Override
  public IIcon getTextureIcon(byte aSide, byte aMeta) {
    IIcon rIcon = getCoverTexture(aSide);
    if (rIcon != null) return rIcon;
    if (hasValidMetaTileEntity())
      return mMetaTileEntity.getTextureIcon(
          aSide, getFrontFacing(), mActive, getOutputRedstoneSignal(aSide) > 0);
    return null;
  }

  @Override
  public IIcon[] getTextureLayers(byte aSide, byte aMeta) {
    if (hasValidMetaTileEntity()) {
      IIcon[] layers =
          mMetaTileEntity.getTextureLayers(
              aSide, getFrontFacing(), mActive, getOutputRedstoneSignal(aSide) > 0);
      IIcon cover = getCoverTexture(aSide);
      if (cover != null && layers != null) {
        IIcon[] result = Arrays.copyOf(layers, layers.length + 1);
        result[layers.length] = cover;
        return result;
      }
      return layers;
    }
    return null;
  }

  @Override
  public int getTextureLayerColor(byte aSide, byte aMeta, int aLayer) {
    if (hasValidMetaTileEntity()) {
      if (getCoverTexture(aSide) != null) {
        IIcon[] layers =
            mMetaTileEntity.getTextureLayers(
                aSide, getFrontFacing(), mActive, getOutputRedstoneSignal(aSide) > 0);
        if (layers != null && aLayer == layers.length) return GT_Colors.WHITE;
      }
      return mMetaTileEntity.getHatchOverlayColor(
          aSide, getFrontFacing(), mActive, getOutputRedstoneSignal(aSide) > 0);
    }
    return GT_Colors.WHITE;
  }

  public boolean hasValidMetaTileEntity() {
    return mMetaTileEntity != null && mMetaTileEntity.getBaseMetaTileEntity() == this;
  }

  public boolean setStoredEU(int aEnergy) {
    return mEnergy.setStoredEU(aEnergy);
  }

  public boolean setStoredRF(int aEnergy) {
    return mEnergy.setStoredRF(aEnergy);
  }

  public boolean setStoredSteam(int aEnergy) {
    return mEnergy.setStoredSteam(aEnergy);
  }

  public boolean decreaseStoredEU(int aEnergy, boolean aIgnoreTooLessEnergy) {
    return mEnergy.decreaseStoredEU(aEnergy, aIgnoreTooLessEnergy);
  }

  public boolean decreaseStoredRF(int aEnergy, boolean aIgnoreTooLessEnergy) {
    return mEnergy.decreaseStoredRF(aEnergy, aIgnoreTooLessEnergy);
  }

  public boolean decreaseStoredSteam(int aEnergy, boolean aIgnoreTooLessEnergy) {
    return mEnergy.decreaseStoredSteam(aEnergy, aIgnoreTooLessEnergy);
  }

  public boolean playerOwnsThis(EntityPlayer aPlayer, boolean aCheckPrecicely) {
    if (!hasValidMetaTileEntity()) return false;
    if (aCheckPrecicely || unbreakable() || privateAccess() || mOwnerName.equals(""))
      if (mOwnerName.equals("") && isServerSide()) setOwnerName(aPlayer.getDisplayName());
      else if (privateAccess()
          && !aPlayer.getDisplayName().equals("Player")
          && !mOwnerName.equals("Player")
          && !mOwnerName.equals(aPlayer.getDisplayName())) return false;
    return true;
  }

  public boolean privateAccess() {
    if (!hasValidMetaTileEntity()) return mLockUpgrade;
    return mLockUpgrade || mMetaTileEntity.ownerControl();
  }

  public boolean unbreakable() {
    if (!hasValidMetaTileEntity()) return mLockUpgrade;
    return mLockUpgrade || mMetaTileEntity.unbreakable();
  }

  public void doEnergyExplosion() {
    mEnergy.doEnergyExplosion();
  }

  @Override
  public void doExplosion(int aAmount) {
    if (mIsAddedToEnet
        && GregTech_API.sMachineWireFire
        && hasValidMetaTileEntity()
        && mMetaTileEntity.isElectric()) {
      try {
        mReleaseEnergy = true;

        GT_ModHandler.removeTileFromEnet(worldObj, this);
        GT_ModHandler.addTileToEnet(worldObj, this);
        GT_ModHandler.emitEnergyToEnet(GregTech_API.VOLTAGE_LOW, worldObj, this);
        GT_ModHandler.emitEnergyToEnet(GregTech_API.VOLTAGE_MEDIUM, worldObj, this);
        GT_ModHandler.emitEnergyToEnet(GregTech_API.VOLTAGE_HIGH, worldObj, this);
        GT_ModHandler.emitEnergyToEnet(GregTech_API.VOLTAGE_EXTREME, worldObj, this);
        GT_ModHandler.emitEnergyToEnet(GregTech_API.VOLTAGE_INSANE, worldObj, this);
      } catch (Exception e) {
        /*Do nothing*/
      }
    }
    mReleaseEnergy = false;
    if (hasValidMetaTileEntity()) mMetaTileEntity.onExplosion();
    float tStrength =
        aAmount < GregTech_API.VOLTAGE_ULTRALOW
            ? 1.0F
            : aAmount < GregTech_API.VOLTAGE_LOW
                ? 2.0F
                : aAmount < GregTech_API.VOLTAGE_MEDIUM
                    ? 3.0F
                    : aAmount < GregTech_API.VOLTAGE_HIGH
                        ? 4.0F
                        : aAmount < GregTech_API.VOLTAGE_EXTREME
                            ? 5.0F
                            : aAmount < GregTech_API.VOLTAGE_EXTREME * 2
                                ? 6.0F
                                : aAmount < GregTech_API.VOLTAGE_INSANE
                                    ? 7.0F
                                    : aAmount < GregTech_API.VOLTAGE_LUDICROUS
                                        ? 8.0F
                                        : aAmount < GregTech_API.VOLTAGE_ULTIMATE ? 9.0F : 10.0F;
    int tX = xCoord, tY = yCoord, tZ = zCoord;
    GT_SoundUtil.sendSoundToPlayers(
        worldObj, GregTech_API.sSoundList.get(209), 1.0F, -1, tX, tY, tZ);
    worldObj.setBlock(tX, tY, tZ, Blocks.air);
    if (GregTech_API.sMachineExplosions)
      worldObj.createExplosion(null, tX + 0.5, tY + 0.5, tZ + 0.5, tStrength, true);
  }

  private ItemStack getDrop() {
    ItemStack rStack = new ItemStack(GregTech_API.sBlockList[1], 1, mID);
    NBTTagCompound tNBT = new NBTTagCompound();
    if (mMuffler) tNBT.setBoolean("mMuffler", mMuffler);
    if (mLockUpgrade) tNBT.setBoolean("mLockUpgrade", mLockUpgrade);
    if (mRFConverter) tNBT.setBoolean("mRFConverter", mRFConverter);
    if (mSteamConverter) tNBT.setBoolean("mSteamConverter", mSteamConverter);
    if (mColor > 0) tNBT.setByte("mColor", mColor);
    if (mTransformers > 0) tNBT.setByte("mTransformers", mTransformers);
    if (mOverclockers > 0) tNBT.setByte("mOverclockers", mOverclockers);
    if (mRSEnergyCells > 0) tNBT.setByte("mRSEnergyCells", mRSEnergyCells);
    if (mSteamTanks > 0) tNBT.setByte("mSteamTanks", mSteamTanks);
    if (mOtherUpgrades > 0) tNBT.setByte("mOtherUpgrades", mOtherUpgrades);
    if (mUpgradedStorage > 0) tNBT.setInteger("mUpgradedStorage", mUpgradedStorage);
    if (mStrongRedstone > 0) tNBT.setByte("mStrongRedstone", mStrongRedstone);
    for (byte i = 0; i < mCovers.getCoverSides().length; i++) {
      if (mCovers.getCoverSides()[i] != 0) {
        tNBT.setIntArray("mCoverData", mCovers.getCoverData());
        tNBT.setIntArray("mCoverSides", mCovers.getCoverSides());
        break;
      }
    }
    if (hasValidMetaTileEntity()) mMetaTileEntity.setItemNBT(tNBT);
    if (!tNBT.hasNoTags()) rStack.setTagCompound(tNBT);
    return rStack;
  }

  public int getUpgradeCount() {
    return mUpgrades.getUpgradeCount();
  }

  @Override
  public boolean onRightclick(EntityPlayer aPlayer, byte aSide, float aX, float aY, float aZ) {
    byte tCoverSide =
        (getCoverIDAtSide(aSide) == 0)
            ? GT_Utility.determineWrenchingSide(aSide, aX, aY, aZ)
            : aSide;
    GT_CoverBehavior tCover =
        tCoverSide < 0 ? null : getCoverBehaviorAtSide(tCoverSide);
    ItemStack tCurrentItem = aPlayer.inventory.getCurrentItem();
    boolean tCoverConfigItem =
        tCurrentItem == null
            || GT_ItemStackUtil.isItemStackInIntList(tCurrentItem, GregTech_API.sCovers.keySet())
            || GT_ItemStackUtil.isItemStackInList(
                tCurrentItem, GregTech_API.sScrewdriverList, true);
    if (aPlayer.isSneaking()
        && tCoverConfigItem
        && tCover != null
        && getCoverIDAtSide(tCoverSide) != 0
        && tCover.hasCoverGUI()) {
      if (isServerSide() && aPlayer instanceof EntityPlayerMP) {
        GT_NetworkHandler.sendPacket(
            new GT_CoverOpenGuiPacket(xCoord, yCoord, zCoord, tCoverSide),
            (EntityPlayerMP) aPlayer);
      }
      return true;
    }
    if (aPlayer.isSneaking() && aPlayer.inventory.getCurrentItem() == null) return false;
    if (aPlayer.isSneaking()
        && tCurrentItem != null
        && GT_ItemStackUtil.isItemStackInIntList(tCurrentItem, GregTech_API.sCovers.keySet())) {
      return false;
    }
    if (isClientSide()) {
      GT_CoverBehavior cover = this.getCoverBehaviorAtSide(aSide);
      if (!(cover instanceof GT_Cover_None)) {
        return cover.onCoverRightclickClient(aSide, this, aPlayer, aX, aY, aZ);
      }
    }

    if (isServerSide()) {
      if (!unbreakable() || aPlayer.getDisplayName().equalsIgnoreCase(getOwnerName())) {
        if (tryResetColor(aPlayer)) return true;
        if (tryWrench(aPlayer, aSide, aX, aY, aZ)) return true;
        if (tryScrewdriver(aPlayer, aSide, aX, aY, aZ)) return true;
        if (tryHardHammer(aPlayer)) return true;
        if (trySoftHammer(aPlayer)) return true;
        if (trySolderingIron(aPlayer, aSide, aX, aY, aZ)) return true;
        if (tryCoverInteraction(aSide, aPlayer, aX, aY, aZ)) return true;

        if (getCoverBehaviorAtSide(aSide)
            .onCoverRightclick(
                aSide,
                getCoverIDAtSide(aSide),
                getCoverDataAtSide(aSide),
                this,
                aPlayer,
                aX,
                aY,
                aZ)) return true;

        if (!getCoverBehaviorAtSide(aSide)
            .isGUIClickable(aSide, getCoverIDAtSide(aSide), getCoverDataAtSide(aSide), this))
          return false;

        if (tryApplyUpgrade(aPlayer)) return true;
      }

      try {
        if (hasValidMetaTileEntity() && mID > 15)
          return mMetaTileEntity.onRightclick(aPlayer, aSide, aX, aY, aZ);
      } catch (Throwable e) {
        GT_Log.log.error(
            "Encountered Exception while rightclicking TileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
        GT_Log.log.catching(e);
      }
    }

    return true;
  }

  private boolean tryResetColor(EntityPlayer aPlayer) {
    if (getColorization() >= 0
        && GT_ItemStackUtil.areStacksEqual(
            new ItemStack(Items.water_bucket, 1), aPlayer.inventory.getCurrentItem())) {
      aPlayer.inventory.getCurrentItem().func_150996_a(Items.bucket);
      setColorization((byte) (getColorization() >= 16 ? -2 : -1));
      return true;
    }
    return false;
  }

  private boolean tryWrench(EntityPlayer aPlayer, byte aSide, float aX, float aY, float aZ) {
    if (!GT_ItemStackUtil.isItemStackInList(
        aPlayer.inventory.getCurrentItem(), GregTech_API.sWrenchList, true)) return false;
    byte tSide = GT_Utility.determineWrenchingSide(aSide, aX, aY, aZ);
    if (!isValidFacing(tSide) || tSide == getFrontFacing()) {
      if (mMetaTileEntity.isWrenchable()) {
        if (GT_ModHandler.damageOrDechargeItem(
            aPlayer.inventory.getCurrentItem(),
            mMetaTileEntity.isSimpleMachine() ? 3 : 10,
            mMetaTileEntity.isSimpleMachine() ? 3000 : 10000,
            aPlayer)) {
          worldObj.spawnEntityInWorld(
              new EntityItem(worldObj, xCoord + 0.5, yCoord + 0.5, zCoord + 0.5, getDrop()));
          worldObj.setBlockToAir(xCoord, yCoord, zCoord);
          GT_SoundUtil.sendSoundToPlayers(
              worldObj, GregTech_API.sSoundList.get(100), 1.0F, -1, xCoord, yCoord, zCoord);
        }
      }
    } else {
      if (GT_ModHandler.damageOrDechargeItem(
          aPlayer.inventory.getCurrentItem(), 1, 1000, aPlayer)) {
        setFrontFacing(tSide);
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(100), 1.0F, -1, xCoord, yCoord, zCoord);
      }
    }
    return true;
  }

  private boolean tryScrewdriver(EntityPlayer aPlayer, byte aSide, float aX, float aY, float aZ) {
    if (!GT_ItemStackUtil.isItemStackInList(
        aPlayer.inventory.getCurrentItem(), GregTech_API.sScrewdriverList, true)) return false;
    if (GT_ModHandler.damageOrDechargeItem(aPlayer.inventory.getCurrentItem(), 1, 200, aPlayer)) {
      if (getCoverIDAtSide(aSide) == -2 && mMetaTileEntity.allowCoverOnSide(aSide, -1))
        setCoverIDAtSide(aSide, -1);
      else if (getCoverIDAtSide(aSide) == -1 && mMetaTileEntity.allowCoverOnSide(aSide, -2))
        setCoverIDAtSide(aSide, -2);
      else if (getCoverIDAtSide(aSide) == 0 && mMetaTileEntity.allowCoverOnSide(aSide, -1))
        setCoverIDAtSide(aSide, -1);
      else {
        setCoverDataAtSide(
            aSide,
            getCoverBehaviorAtSide(aSide)
                .onCoverScrewdriverclick(
                    aSide,
                    getCoverIDAtSide(aSide),
                    getCoverDataAtSide(aSide),
                    this,
                    aPlayer,
                    aX,
                    aY,
                    aZ));
      }

      mMetaTileEntity.onScrewdriverRightClick(aSide, aPlayer, aX, aY, aZ);
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(100), 1.0F, -1, xCoord, yCoord, zCoord);
    }
    return true;
  }

  private boolean tryHardHammer(EntityPlayer aPlayer) {
    if (!GT_ItemStackUtil.isItemStackInList(
        aPlayer.inventory.getCurrentItem(), GregTech_API.sHardHammerList, true)) return false;
    if (GT_ModHandler.damageOrDechargeItem(aPlayer.inventory.getCurrentItem(), 1, 1000, aPlayer)) {
      mInputDisabled = !mInputDisabled;
      if (mInputDisabled) mOutputDisabled = !mOutputDisabled;
      IChatComponent component =
          new ChatComponentTranslation(
              "metatileentity.status.auto_io",
              new ChatComponentTranslation(
                  mInputDisabled ? "metatileentity.disabled" : "metatileentity.enabled"),
              new ChatComponentTranslation(
                  mOutputDisabled ? "metatileentity.disabled" : "metatileentity.enabled"));
      GT_NetworkUtil.sendChatToPlayer(aPlayer, component);
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(1), 1.0F, -1, xCoord, yCoord, zCoord);
    }
    return true;
  }

  private boolean trySoftHammer(EntityPlayer aPlayer) {
    if (!GT_ItemStackUtil.isItemStackInList(
        aPlayer.inventory.getCurrentItem(), GregTech_API.sSoftHammerList, true)) return false;
    if (GT_ModHandler.damageOrDechargeItem(aPlayer.inventory.getCurrentItem(), 1, 1000, aPlayer)) {
      mWorks = !mWorks;
      mWorkUpdate = true;
      GT_NetworkUtil.sendChatToPlayer(
          aPlayer,
          new ChatComponentTranslation(
              "metatileentity.status.working",
              new ChatComponentTranslation(
                  isAllowedToWork() ? "metatileentity.enabled" : "metatileentity.disabled")));
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(101), 1.0F, -1, xCoord, yCoord, zCoord);
    }
    return true;
  }

  private boolean trySolderingIron(EntityPlayer aPlayer, byte aSide, float aX, float aY, float aZ) {
    if (!GT_ItemStackUtil.isItemStackInList(
        aPlayer.inventory.getCurrentItem(), GregTech_API.sSolderingToolList, true)) return false;
    byte tSide = GT_Utility.determineWrenchingSide(aSide, aX, aY, aZ);
    if (GT_ModHandler.useSolderingIron(aPlayer.inventory.getCurrentItem(), aPlayer)) {
      mStrongRedstone ^= (1 << tSide);
      IChatComponent component =
          new ChatComponentTranslation(
              "metatileentity.status.redstone",
              tSide,
              new ChatComponentTranslation(
                  "metatileentity.status.redstone_"
                      + ((mStrongRedstone & (1 << tSide)) != 0 ? "strong" : "weak")));
      GT_NetworkUtil.sendChatToPlayer(aPlayer, component);
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(103), 3.0F, -1, xCoord, yCoord, zCoord);
    }
    return true;
  }

  private boolean tryCoverInteraction(
      byte aSide, EntityPlayer aPlayer, float aX, float aY, float aZ) {
    byte tSide =
        getCoverIDAtSide(aSide) == 0
            ? GT_Utility.determineWrenchingSide(aSide, aX, aY, aZ)
            : aSide;
    if (tSide < 0) return false;
    if (getCoverIDAtSide(tSide) == 0) {
      if (GT_ItemStackUtil.isItemStackInIntList(
          aPlayer.inventory.getCurrentItem(), GregTech_API.sCovers.keySet())) {
        int cover = GT_ItemStackUtil.stackUniversalId(aPlayer.inventory.getCurrentItem());
        if (GregTech_API.getCoverBehavior(aPlayer.inventory.getCurrentItem())
                .isCoverPlaceable(tSide, cover, this)
            && mMetaTileEntity.allowCoverOnSide(tSide, cover)) {
          setCoverItemAtSide(tSide, aPlayer.inventory.getCurrentItem());
          if (!aPlayer.capabilities.isCreativeMode) {
            aPlayer.inventory.getCurrentItem().stackSize--;
          }

          GT_SoundUtil.sendSoundToPlayers(
              worldObj, GregTech_API.sSoundList.get(100), 1.0F, -1, xCoord, yCoord, zCoord);
        }
        return true;
      }
    } else {
      if (GT_ItemStackUtil.isItemStackInList(
          aPlayer.inventory.getCurrentItem(), GregTech_API.sCrowbarList, true)) {
        if (GT_ModHandler.damageOrDechargeItem(
            aPlayer.inventory.getCurrentItem(), 1, 1000, aPlayer)) {
          GT_SoundUtil.sendSoundToPlayers(
              worldObj, GregTech_API.sSoundList.get(0), 1.0F, -1, xCoord, yCoord, zCoord);
          dropCover(tSide, tSide, false);
        }
        return true;
      }
    }
    return false;
  }

  private void applyTransformerUpgrade(EntityPlayer aPlayer) {
    if (addTransformerUpgrade()) {
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
      if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
    }
  }

  private boolean tryApplyUpgrade(EntityPlayer aPlayer) {
    if (!isUpgradable() || aPlayer.inventory.getCurrentItem() == null) return false;

    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(25, 1))) {
      if (addRFConverterUpgrade()) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(80, 1))) {
      if (addSteamEngineUpgrade()) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(89, 1))) {
      if (addMufflerUpgrade()) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(88, 1))) {
      if (isUpgradable() && !mLockUpgrade) {
        mLockUpgrade = true;
        setOwnerName(aPlayer.getDisplayName());
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_Items.Upgrade_Overclocker.isStackEqual(aPlayer.inventory.getCurrentItem())) {
      if (addOverclockerUpgrade()) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    ItemStack tUpgrade = aPlayer.inventory.getCurrentItem();
    int tInputVoltage = getInputVoltage();
    int tMaxVoltage = Math.max(tInputVoltage, getOutputVoltage());
    int tOutputVoltage = getOutputVoltage() * getOutputAmperage();
    if (tInputVoltage < GregTech_API.VOLTAGE_HIGH
        && tOutputVoltage < GregTech_API.VOLTAGE_HIGH) {
      if (GT_Items.Upgrade_Transformer.isStackEqual(tUpgrade)) {
        applyTransformerUpgrade(aPlayer);
        return true;
      }
      if (GT_ItemStackUtil.areStacksEqual(
              tUpgrade,
              GregTech_API.getGregTechComponent(
                  GT_MetaItem_Component.TRANSFORMER_UPGRADE_HV, 1))
          || GT_ItemStackUtil.areStacksEqual(
              tUpgrade,
              GregTech_API.getGregTechComponent(
                  GT_MetaItem_Component.TRANSFORMER_UPGRADE_EV, 1))) {
        return true;
      }
    } else if (GT_ItemStackUtil.areStacksEqual(
        tUpgrade,
        GregTech_API.getGregTechComponent(GT_MetaItem_Component.TRANSFORMER_UPGRADE_HV, 1))) {
      if (tInputVoltage < GregTech_API.VOLTAGE_LUDICROUS
          && tOutputVoltage < GregTech_API.VOLTAGE_LUDICROUS) {
        applyTransformerUpgrade(aPlayer);
      }
      return true;
    } else if (GT_ItemStackUtil.areStacksEqual(
        tUpgrade,
        GregTech_API.getGregTechComponent(GT_MetaItem_Component.TRANSFORMER_UPGRADE_EV, 1))) {
      if (tMaxVoltage >= GregTech_API.VOLTAGE_LUDICROUS
          && tMaxVoltage < GregTech_API.VOLTAGE_ULTIMATE
          && tOutputVoltage < GregTech_API.VOLTAGE_ULTIMATE) {
        applyTransformerUpgrade(aPlayer);
      }
      return true;
    }
    if (GT_Items.Upgrade_Battery.isStackEqual(aPlayer.inventory.getCurrentItem())) {
      if (addBatteryUpgrade(10000, (byte) 1)) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(26, 1))) {
      if (addBatteryUpgrade(100000, (byte) 1)) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(12, 1))) {
      if (addBatteryUpgrade(1000000, (byte) 3)) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(13, 1))) {
      if (addBatteryUpgrade(10000000, (byte) 4)) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (GT_ItemStackUtil.areStacksEqual(
        aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(14, 1))) {
      if (addBatteryUpgrade(100000000, (byte) 5)) {
        GT_SoundUtil.sendSoundToPlayers(
            worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
        if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      }
      return true;
    }
    if (hasRFConverterUpgrade()
        && GT_ItemStackUtil.areStacksEqual(
            aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(28, 1))) {
      mRSEnergyCells++;
      mNeedsBatteryUpgrade = false;
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
      if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      return true;
    }
    if (hasSteamEngineUpgrade()
        && GT_ItemStackUtil.areStacksEqual(
            aPlayer.inventory.getCurrentItem(), GregTech_API.getGregTechComponent(81, 1))) {
      mSteamTanks++;
      mNeedsBatteryUpgrade = false;
      GT_SoundUtil.sendSoundToPlayers(
          worldObj, GregTech_API.sSoundList.get(3), 1.0F, -1, xCoord, yCoord, zCoord);
      if (!aPlayer.capabilities.isCreativeMode) aPlayer.inventory.getCurrentItem().stackSize--;
      return true;
    }
    return false;
  }

  @Override
  public void onLeftclick(EntityPlayer aPlayer) {
    try {
      if (aPlayer != null && hasValidMetaTileEntity() && mID > 15)
        mMetaTileEntity.onLeftclick(aPlayer);
    } catch (Throwable e) {
      GT_Log.log.error(
          "Encountered Exception while leftclicking TileEntity, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
      GT_Log.log.catching(e);
    }
  }

  @Override
  public boolean isDigitalChest() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.isDigitalChest();
    return false;
  }

  @Override
  public ItemStack[] getStoredItemData() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getStoredItemData();
    return null;
  }

  @Override
  public void setItemCount(int aCount) {
    if (hasValidMetaTileEntity()) mMetaTileEntity.setItemCount(aCount);
  }

  @Override
  public int getMaxItemCount() {
    if (hasValidMetaTileEntity()) return mMetaTileEntity.getMaxItemCount();
    return 0;
  }

  /** Can put aStack into Slot */
  @Override
  public boolean isItemValidForSlot(int aIndex, ItemStack aStack) {
    return hasValidMetaTileEntity() && mMetaTileEntity.isItemValidForSlot(aIndex, aStack);
  }

  /**
   * returns all valid Inventory Slots, no matter which Side (Unless it's covered). The Side Stuff
   * is done in the following two Functions.
   */
  @Override
  public int[] getAccessibleSlotsFromSide(int aSide) {
    if (hasValidMetaTileEntity()
        && (getCoverBehaviorAtSide((byte) aSide)
                .letsItemsOut(
                    (byte) aSide,
                    getCoverIDAtSide((byte) aSide),
                    getCoverDataAtSide((byte) aSide),
                    this)
            || getCoverBehaviorAtSide((byte) aSide)
                .letsItemsIn(
                    (byte) aSide,
                    getCoverIDAtSide((byte) aSide),
                    getCoverDataAtSide((byte) aSide),
                    this))) return mMetaTileEntity.getAccessibleSlotsFromSide(aSide);
    return new int[0];
  }

  /** Can put aStack into Slot at Side */
  @Override
  public boolean canInsertItem(int aIndex, ItemStack aStack, int aSide) {
    return hasValidMetaTileEntity()
        && (mRunningThroughTick || !mInputDisabled)
        && getCoverBehaviorAtSide((byte) aSide)
            .letsItemsIn(
                (byte) aSide,
                getCoverIDAtSide((byte) aSide),
                getCoverDataAtSide((byte) aSide),
                this)
        && mMetaTileEntity.canInsertItem(aIndex, aStack, aSide);
  }

  /** Can pull aStack out of Slot from Side */
  @Override
  public boolean canExtractItem(int aIndex, ItemStack aStack, int aSide) {
    return hasValidMetaTileEntity()
        && (mRunningThroughTick || !mOutputDisabled)
        && getCoverBehaviorAtSide((byte) aSide)
            .letsItemsOut(
                (byte) aSide,
                getCoverIDAtSide((byte) aSide),
                getCoverDataAtSide((byte) aSide),
                this)
        && mMetaTileEntity.canExtractItem(aIndex, aStack, aSide);
  }

  @Override
  public boolean isUpgradable() {
    return mUpgrades.isUpgradable();
  }

  @Override
  public boolean isRFConverterUpgradable() {
    return mUpgrades.isRFConverterUpgradable();
  }

  @Override
  public boolean isOverclockerUpgradable() {
    return mUpgrades.isOverclockerUpgradable();
  }

  @Override
  public boolean isTransformerUpgradable() {
    return mUpgrades.isTransformerUpgradable();
  }

  @Override
  public boolean isBatteryUpgradable(int aStorage, byte aTier) {
    return mUpgrades.isBatteryUpgradable(aStorage, aTier);
  }

  @Override
  public boolean hasRFConverterUpgrade() {
    return mUpgrades.hasRFConverterUpgrade();
  }

  @Override
  public byte getOverclockerUpgradeCount() {
    return mUpgrades.getOverclockerUpgradeCount();
  }

  @Override
  public byte getTransformerUpgradeCount() {
    return mUpgrades.getTransformerUpgradeCount();
  }

  @Override
  public int getUpgradeStorageVolume() {
    return mUpgrades.getUpgradeStorageVolume();
  }

  @Override
  public byte getInternalInputRedstoneSignal(byte aSide) {
    return (byte)
        (getCoverBehaviorAtSide(aSide)
                .getRedstoneInput(
                    aSide,
                    getInputRedstoneSignal(aSide),
                    getCoverIDAtSide(aSide),
                    getCoverDataAtSide(aSide),
                    this)
            & 15);
  }

  @Override
  public byte getInputRedstoneSignal(byte aSide) {
    return (byte)
        (worldObj.getIndirectPowerLevelTo(
                getOffsetX(aSide, 1), getOffsetY(aSide, 1), getOffsetZ(aSide, 1), aSide)
            & 15);
  }

  @Override
  public byte getOutputRedstoneSignal(byte aSide) {
    return (byte)
        (getCoverBehaviorAtSide(aSide)
                    .manipulatesSidedRedstoneOutput(
                        aSide, getCoverIDAtSide(aSide), getCoverDataAtSide(aSide), this)
                || (mRedstone
                    && getCoverBehaviorAtSide(aSide)
                        .letsRedstoneGoOut(
                            aSide, getCoverIDAtSide(aSide), getCoverDataAtSide(aSide), this))
            ? mSidedRedstone[aSide] & 15
            : 0);
  }

  @Override
  public void setInternalOutputRedstoneSignal(byte aSide, byte aStrength) {
    if (!getCoverBehaviorAtSide(aSide)
        .manipulatesSidedRedstoneOutput(
            aSide, getCoverIDAtSide(aSide), getCoverDataAtSide(aSide), this))
      setOutputRedstoneSignal(aSide, aStrength);
  }

  @Override
  public void setOutputRedstoneSignal(byte aSide, byte aStrength) {
    aStrength = (byte) Math.min(Math.max(0, aStrength), 15);
    if (aSide >= 0 && aSide < 6 && mSidedRedstone[aSide] != aStrength) {
      mSidedRedstone[aSide] = aStrength;
      issueBlockUpdate();
    }
  }

  @Override
  public boolean isSteamEngineUpgradable() {
    return mUpgrades.isSteamEngineUpgradable();
  }

  @Override
  public boolean addSteamEngineUpgrade() {
    return mUpgrades.addSteamEngineUpgrade();
  }

  @Override
  public boolean hasSteamEngineUpgrade() {
    return mUpgrades.hasSteamEngineUpgrade();
  }

  @Override
  public boolean hasMufflerUpgrade() {
    return mUpgrades.hasMufflerUpgrade();
  }

  @Override
  public boolean isMufflerUpgradable() {
    return mUpgrades.isMufflerUpgradable();
  }

  @Override
  public boolean addMufflerUpgrade() {
    return mUpgrades.addMufflerUpgrade();
  }

  @Override
  public boolean addRFConverterUpgrade() {
    return mUpgrades.addRFConverterUpgrade();
  }

  @Override
  public boolean addOverclockerUpgrade() {
    return mUpgrades.addOverclockerUpgrade();
  }

  @Override
  public boolean addTransformerUpgrade() {
    return mUpgrades.addTransformerUpgrade();
  }

  @Override
  public boolean addBatteryUpgrade(int aStorage, byte aTier) {
    return mUpgrades.addBatteryUpgrade(aStorage, aTier);
  }

  @Override
  public boolean hasInventoryBeenModified() {
    return mInventoryChanged;
  }

  @Override
  public void setGenericRedstoneOutput(boolean aOnOff) {
    mRedstone = aOnOff;
  }

  @Override
  public int getErrorDisplayID() {
    return mDisplayErrorCode;
  }

  @Override
  public void setErrorDisplayID(int aErrorID) {
    mDisplayErrorCode = aErrorID;
  }

  @Override
  public IMetaTileEntity getMetaTileEntity() {
    return hasValidMetaTileEntity() ? mMetaTileEntity : null;
  }

  @Override
  public void setCoverIDAtSide(byte aSide, int aID) {
    mCovers.setCoverIDAtSide(aSide, aID);
  }

  @Override
  public void setCoverItemAtSide(byte aSide, ItemStack aCover) {
    mCovers.setCoverItemAtSide(aSide, aCover);
  }

  @Override
  public int getCoverIDAtSide(byte aSide) {
    return mCovers.getCoverIDAtSide(aSide);
  }

  @Override
  public ItemStack getCoverItemAtSide(byte aSide) {
    return mCovers.getCoverItemAtSide(aSide);
  }

  @Override
  public GT_CoverBehavior getCoverBehaviorAtSide(byte aSide) {
    return mCovers.getCoverBehaviorAtSide(aSide);
  }

  @Override
  public boolean canPlaceCoverIDAtSide(byte aSide, int aID) {
    return mCovers.canPlaceCoverIDAtSide(aSide, aID);
  }

  @Override
  public boolean canPlaceCoverItemAtSide(byte aSide, ItemStack aCover) {
    return mCovers.canPlaceCoverItemAtSide(aSide, aCover);
  }

  @Override
  public void setCoverDataAtSide(byte aSide, int aData) {
    mCovers.setCoverDataAtSide(aSide, aData);
    if (isServerSide()) issueClientUpdate();
  }

  @Override
  public int getCoverDataAtSide(byte aSide) {
    return mCovers.getCoverDataAtSide(aSide);
  }

  @Override
  public void setLightValue(byte aLightValue) {
    mLightValue = (byte) (aLightValue & 15);
  }

  public byte getLightValue() {
    return mLightValue;
  }

  @Override
  public void setOnFire() {
    for (byte i = 0; i < 6; i++) {
      Block tBlock = getBlockAtSide(i);
      if (tBlock == null
          || null
              == tBlock.getCollisionBoundingBoxFromPool(
                  worldObj, getOffsetX(i, 1), getOffsetY(i, 1), getOffsetZ(i, 1))) {
        worldObj.setBlock(getOffsetX(i, 1), getOffsetY(i, 1), getOffsetZ(i, 1), Blocks.fire);
      }
    }
  }

  @Override
  public int getAverageElectricInput() {
    return mEnergy.getAverageElectricInput();
  }

  @Override
  public int getAverageElectricOutput() {
    return mEnergy.getAverageElectricOutput();
  }

  @Override
  public void markDirty() {
    super.markDirty();
    mInventoryChanged = true;
  }

  @Override
  public boolean dropCover(byte aSide, byte aDroppedSide, boolean aForced) {
    return mCovers.dropCover(aSide, aDroppedSide, aForced);
  }

  @Override
  public String getOwnerName() {
    if (GT_Utility.isStringInvalid(mOwnerName)) return "Player";
    return mOwnerName;
  }

  @Override
  public String setOwnerName(String aName) {
    if (GT_Utility.isStringInvalid(aName)) return mOwnerName = "Player";
    return mOwnerName = aName;
  }

  @Override
  public byte getComparatorValue(byte aSide) {
    return hasValidMetaTileEntity() ? mMetaTileEntity.getComparatorValue(aSide) : 0;
  }

  @Override
  public byte getStrongOutputRedstoneSignal(byte aSide) {
    return aSide >= 0 && aSide < 6 && (mStrongRedstone & (1 << aSide)) != 0
        ? (byte) (mSidedRedstone[aSide] & 15)
        : 0;
  }

  @Override
  public void setStrongOutputRedstoneSignal(byte aSide, byte aStrength) {
    mStrongRedstone |= (1 << aSide);
    setOutputRedstoneSignal(aSide, aStrength);
  }

  @Override
  public ItemStack decrStackSize(int aIndex, int aAmount) {
    if (hasValidMetaTileEntity()) {
      mInventoryChanged = true;
      return mMetaTileEntity.decrStackSize(aIndex, aAmount);
    }
    return null;
  }

  @Override
  public boolean injectEnergyUnits(byte aSide, int aVoltage, double aAmperage) {
    return mEnergy.injectEnergyUnits(aSide, aVoltage, aAmperage);
  }

  @Override
  public boolean drainEnergyUnits(byte aSide, int aVoltage, int aAmperage) {
    return mEnergy.drainEnergyUnits(aSide, aVoltage, aAmperage);
  }

  @Override
  public boolean acceptsRotationalEnergy(byte aSide) {
    if (!hasValidMetaTileEntity() || getCoverIDAtSide(aSide) != 0) return false;
    return mMetaTileEntity.acceptsRotationalEnergy(aSide);
  }

  @Override
  public boolean injectRotationalEnergy(byte aSide, int aSpeed, int aEnergy) {
    if (!hasValidMetaTileEntity() || getCoverIDAtSide(aSide) != 0) return false;
    return mMetaTileEntity.injectRotationalEnergy(aSide, aSpeed, aEnergy);
  }

  @Override
  public int fill(ForgeDirection aSide, FluidStack aFluid, boolean doFill) {
    if (hasValidMetaTileEntity()
        && (mRunningThroughTick || !mInputDisabled)
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidInput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidIn(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) {
      int amount = mMetaTileEntity.fill(aSide, aFluid, doFill);
      if (amount > 0 && doFill) mInventoryChanged = true;
      return amount;
    }
    return 0;
  }

  @Override
  public FluidStack drain(ForgeDirection aSide, int maxDrain, boolean doDrain) {
    if (hasValidMetaTileEntity()
        && (mRunningThroughTick || !mOutputDisabled)
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidOutput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidOut(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) {
      FluidStack stack = mMetaTileEntity.drain(aSide, maxDrain, doDrain);
      if (stack != null && stack.amount > 0 && doDrain) mInventoryChanged = true;
      return stack;
    }
    return null;
  }

  @Override
  public FluidStack drain(ForgeDirection aSide, FluidStack aFluid, boolean doDrain) {
    if (hasValidMetaTileEntity()
        && (mRunningThroughTick || !mOutputDisabled)
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidOutput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidOut(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) {
      FluidStack stack = mMetaTileEntity.drain(aSide, aFluid, doDrain);
      if (stack != null && stack.amount > 0 && doDrain) mInventoryChanged = true;
      return stack;
    }
    return null;
  }

  @Override
  public boolean canFill(ForgeDirection aSide, Fluid aFluid) {
    if (hasValidMetaTileEntity()
        && (mRunningThroughTick || !mInputDisabled)
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidInput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidIn(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) return mMetaTileEntity.canFill(aSide, aFluid);
    return false;
  }

  @Override
  public boolean canDrain(ForgeDirection aSide, Fluid aFluid) {
    if (hasValidMetaTileEntity()
        && (mRunningThroughTick || !mOutputDisabled)
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidOutput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidOut(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) return mMetaTileEntity.canDrain(aSide, aFluid);
    return false;
  }

  @Override
  public FluidTankInfo[] getTankInfo(ForgeDirection aSide) {
    if (hasValidMetaTileEntity()
        && (aSide == ForgeDirection.UNKNOWN
            || (mMetaTileEntity.isLiquidInput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidIn(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this))
            || (mMetaTileEntity.isLiquidOutput((byte) aSide.ordinal())
                && getCoverBehaviorAtSide((byte) aSide.ordinal())
                    .letsLiquidOut(
                        (byte) aSide.ordinal(),
                        getCoverIDAtSide((byte) aSide.ordinal()),
                        getCoverDataAtSide((byte) aSide.ordinal()),
                        this)))) return mMetaTileEntity.getTankInfo(aSide);
    return new FluidTankInfo[] {};
  }

  public double getOutputEnergyUnitsPerTick() {
    return mEnergy.getOutputEnergyUnitsPerTick();
  }

  public boolean isTeleporterCompatible(ForgeDirection aSide) {
    return hasValidMetaTileEntity() && mMetaTileEntity.isTeleporterCompatible();
  }

  public double demandedEnergyUnits() {
    return mEnergy.demandedEnergyUnits();
  }

  public double injectEnergyUnits(ForgeDirection aDirection, double aAmount) {
    return mEnergy.injectEnergyUnits(aDirection, aAmount);
  }

  public boolean acceptsEnergyFrom(TileEntity aEmitter, ForgeDirection aDirection) {
    return mEnergy.acceptsEnergyFrom(aEmitter, aDirection);
  }

  public boolean emitsEnergyTo(TileEntity aReceiver, ForgeDirection aDirection) {
    return mEnergy.emitsEnergyTo(aReceiver, aDirection);
  }

  public double getOfferedEnergy() {
    return mEnergy.getOfferedEnergy();
  }

  public void drawEnergy(double amount) {
    mEnergy.drawEnergy(amount);
  }

  public int addEnergy(int aEnergy) {
    return mEnergy.addEnergy(aEnergy);
  }

  public boolean isAddedToEnergyNet() {
    return mEnergy.isAddedToEnergyNet();
  }

  public void setStored(int aEU) {
    mEnergy.setStored(aEU);
  }

  public double getDemandedEnergy() {
    return mEnergy.getDemandedEnergy();
  }

  public int getCapacity() {
    return mEnergy.getCapacity();
  }

  public int getStored() {
    return mEnergy.getStored();
  }

  public int getMaxSafeInput() {
    return mEnergy.getMaxSafeInput();
  }

  public int getMaxEnergyOutput() {
    return mEnergy.getMaxEnergyOutput();
  }

  public int getOutput() {
    return mEnergy.getOutput();
  }

  @Override
  public boolean isInvalidTileEntity() {
    return isInvalid();
  }

  @Override
  public boolean addStackToSlot(int aIndex, ItemStack aStack) {
    if (GT_ItemStackUtil.isStackInvalid(aStack)) return true;
    if (aIndex < 0 || aIndex >= getSizeInventory()) return false;
    ItemStack tStack = getStackInSlot(aIndex);
    if (GT_ItemStackUtil.isStackInvalid(tStack)) {
      setInventorySlotContents(aIndex, aStack);
      return true;
    }
    aStack = GT_OreDictUnificator.get(aStack);
    if (GT_ItemStackUtil.areStacksEqual(tStack, aStack)
        && tStack.stackSize + aStack.stackSize
            <= Math.min(aStack.getMaxStackSize(), getInventoryStackLimit())) {
      tStack.stackSize += aStack.stackSize;
      mInventoryChanged = true;
      return true;
    }
    return false;
  }

  @Override
  public boolean addStackToSlot(int aIndex, ItemStack aStack, int aAmount) {
    return addStackToSlot(aIndex, GT_ItemStackUtil.copyAmount(aAmount, aStack));
  }

  @Override
  public void setMetaTileEntity(IMetaTileEntity aMetaTileEntity) {
    mMetaTileEntity = (MetaTileEntity) aMetaTileEntity;
  }

  @Override
  public byte getColorization() {
    return (byte) (mColor - 1);
  }

  @Override
  public byte setColorization(byte aColor) {
    return mColor = (byte) (aColor + 1);
  }

  @Override
  public float getBlastResistance(byte aSide) {
    return hasValidMetaTileEntity()
        ? Math.max(0, getMetaTileEntity().getExplosionResistance(aSide))
        : 10.0F;
  }

  @Override
  public boolean isUniversalEnergyStored(int aEnergyAmount) {
    return mEnergy.isUniversalEnergyStored(aEnergyAmount);
  }

  @Override
  public Map<String, List<Object>> getInfoData() {
    {
      if (hasValidMetaTileEntity()) return getMetaTileEntity().getInfoData();
      return Collections.emptyMap();
    }
  }

  public int getSinkTier() {
    return mEnergy.getSinkTier();
  }

  public int getSourceTier() {
    return mEnergy.getSourceTier();
  }
}

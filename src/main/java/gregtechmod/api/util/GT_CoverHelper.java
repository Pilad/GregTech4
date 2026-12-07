package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import java.util.Arrays;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;

/**
 * Cover state and logic for {@link BaseMetaTileEntity}. Owns the per-side cover ID and data arrays;
 * the tile entity delegates all {@link gregtechmod.api.interfaces.ICoverable} methods here.
 */
public class GT_CoverHelper {
  private final BaseMetaTileEntity mTile;

  private int[] mCoverSides = new int[] {0, 0, 0, 0, 0, 0};
  private int[] mCoverData = new int[] {0, 0, 0, 0, 0, 0};

  public GT_CoverHelper(BaseMetaTileEntity aTile) {
    mTile = aTile;
  }

  public int[] getCoverSides() {
    return mCoverSides;
  }

  public int[] getCoverData() {
    return mCoverData;
  }

  public void setCoverSides(int[] aCoverSides) {
    mCoverSides =
        (aCoverSides != null && aCoverSides.length == 6)
            ? Arrays.copyOf(aCoverSides, 6)
            : new int[] {0, 0, 0, 0, 0, 0};
  }

  public void setCoverData(int[] aCoverData) {
    mCoverData =
        (aCoverData != null && aCoverData.length == 6)
            ? Arrays.copyOf(aCoverData, 6)
            : new int[] {0, 0, 0, 0, 0, 0};
  }

  /** Ticks all covers once per server tick. Called from BaseMetaTileEntity.updateEntity(). */
  public void tickCovers() {
    for (byte i = 0; i < 6; i++) {
      short tCoverTickRate =
          mTile
              .getCoverBehaviorAtSide(i)
              .getTickRate(i, mTile.getCoverIDAtSide(i), mCoverData[i], mTile);
      if (tCoverTickRate > 0 && mTile.getTimer() % tCoverTickRate == 0) {
        try {
          mCoverData[i] =
              mTile
                  .getCoverBehaviorAtSide(i)
                  .doCoverThings(
                      i,
                      mTile.getInputRedstoneSignal(i),
                      mTile.getCoverIDAtSide(i),
                      mCoverData[i],
                      mTile);
        } catch (Throwable e) {
          GT_Log.log.error(
              "Encountered Exception while ticking Cover, the Game should've crashed now, but I prevented that. Please report immidietly to GregTech Intergalactical!!!");
          GT_Log.log.catching(e);
        }
      }
    }
  }

  public void setCoverIDAtSide(byte aSide, int aID) {
    if (aSide >= 0 && aSide < 6) {
      mCoverSides[aSide] = aID;
      mCoverData[aSide] = 0;
      mTile.issueCoverUpdate(aSide);
      mTile.issueBlockUpdate();
    }
  }

  public void setCoverItemAtSide(byte aSide, ItemStack aCover) {
    setCoverIDAtSide(aSide, GT_ItemStackUtil.stackUniversalId(aCover));
  }

  public int getCoverIDAtSide(byte aSide) {
    if (aSide >= 0 && aSide < 6) return mCoverSides[aSide];
    return 0;
  }

  public ItemStack getCoverItemAtSide(byte aSide) {
    return GT_ItemStackUtil.getCoverByID(getCoverIDAtSide(aSide));
  }

  public GT_CoverBehavior getCoverBehaviorAtSide(byte aSide) {
    return GregTech_API.getCoverBehavior(getCoverIDAtSide(aSide));
  }

  public boolean canPlaceCoverIDAtSide(byte aSide, int aID) {
    return getCoverIDAtSide(aSide) == 0;
  }

  public boolean canPlaceCoverItemAtSide(byte aSide, ItemStack aCover) {
    return getCoverIDAtSide(aSide) == 0;
  }

  public void setCoverDataAtSide(byte aSide, int aData) {
    if (aSide >= 0 && aSide < 6) mCoverData[aSide] = aData;
  }

  public int getCoverDataAtSide(byte aSide) {
    if (aSide >= 0 && aSide < 6) return mCoverData[aSide];
    return 0;
  }

  public boolean dropCover(byte aSide, byte aDroppedSide, boolean aForced) {
    if (getCoverBehaviorAtSide(aSide)
            .onCoverRemoval(aSide, getCoverIDAtSide(aSide), mCoverData[aSide], mTile, aForced)
        || aForced) {
      ItemStack tStack = GT_OreDictUnificator.get(true, getCoverItemAtSide(aSide));
      if (tStack != null) {
        EntityItem tEntity =
            new EntityItem(
                mTile.getWorld(),
                mTile.getOffsetX(aDroppedSide, 1) + 0.5,
                mTile.getOffsetY(aDroppedSide, 1) + 0.5,
                mTile.getOffsetZ(aDroppedSide, 1) + 0.5,
                tStack);
        tEntity.motionX = 0;
        tEntity.motionY = 0;
        tEntity.motionZ = 0;
        mTile.getWorld().spawnEntityInWorld(tEntity);
      }
      setCoverIDAtSide(aSide, 0);
      if (mTile.mMetaTileEntity.hasSidedRedstoneOutputBehavior()) {
        mTile.setOutputRedstoneSignal(aSide, (byte) 0);
      } else {
        mTile.setOutputRedstoneSignal(aSide, (byte) 15);
      }
      return true;
    }
    return false;
  }
}

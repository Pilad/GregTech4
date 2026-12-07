package gregtechmod.api.world;

import java.util.Collection;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;

public class GT_Worldgen_Ore_Normal extends GT_Worldgen_Ore {
  private final Block[] mWeightedBlocks;
  private final int[] mWeightedMetas;
  private final int[] mCumulativeWeights;
  private final int mTotalWeight;

  public GT_Worldgen_Ore_Normal(
      String aName,
      boolean aDefault,
      Block aBlock,
      int aBlockMeta,
      int aDimensionType,
      int aAmount,
      int aSize,
      int aProbability,
      int aMinY,
      int aMaxY,
      Collection<String> aBiomeList,
      boolean aAllowToGenerateinVoid) {
    this(
        aName,
        aDefault,
        aBlock,
        aBlockMeta,
        aDimensionType,
        aAmount,
        aSize,
        aProbability,
        aMinY,
        aMaxY,
        aBiomeList,
        aAllowToGenerateinVoid,
        null,
        null,
        null);
  }

  /**
   * Weighted-vein variant: instead of a single ore block/meta, every block of the vein picks one of
   * the {@code aWeightedBlocks}/{@code aWeightedMetas} pairs at random, weighted by {@code
   * aWeightedWeights} (parallel arrays, e.g. {@code {ore2, ore1}} + {@code {1, 13}} + {@code {80,
   * 20}} gives ~80% Copper / ~20% Tetrahedrite inside one vein). A weight of 0 disables that entry.
   * If the arrays are null or mismatched, falls back to plain {@code aBlock}/{@code aBlockMeta}
   * behaviour.
   */
  public GT_Worldgen_Ore_Normal(
      String aName,
      boolean aDefault,
      Block aBlock,
      int aBlockMeta,
      int aDimensionType,
      int aAmount,
      int aSize,
      int aProbability,
      int aMinY,
      int aMaxY,
      Collection<String> aBiomeList,
      boolean aAllowToGenerateinVoid,
      Block[] aWeightedBlocks,
      int[] aWeightedMetas,
      int[] aWeightedWeights) {
    super(
        aName,
        aDefault,
        aBlock,
        aWeightedMetas == null || aWeightedMetas.length == 0 ? aBlockMeta : aWeightedMetas[0],
        aDimensionType,
        aAmount,
        aSize,
        aProbability,
        aMinY,
        aMaxY,
        aBiomeList,
        aAllowToGenerateinVoid);
    if (aWeightedBlocks != null
        && aWeightedMetas != null
        && aWeightedWeights != null
        && aWeightedBlocks.length == aWeightedMetas.length
        && aWeightedMetas.length == aWeightedWeights.length
        && aWeightedMetas.length > 0) {
      mWeightedBlocks = aWeightedBlocks;
      mWeightedMetas = aWeightedMetas;
      mCumulativeWeights = new int[aWeightedWeights.length];
      int tSum = 0;
      for (int i = 0; i < aWeightedWeights.length; i++) {
        tSum += Math.max(0, aWeightedWeights[i]);
        mCumulativeWeights[i] = tSum;
      }
      mTotalWeight = tSum;
    } else {
      mWeightedBlocks = null;
      mWeightedMetas = null;
      mCumulativeWeights = null;
      mTotalWeight = 0;
    }
  }

  private int pickIndex(Random aRandom) {
    if (mWeightedBlocks == null || mTotalWeight <= 0) return -1;
    int tRoll = aRandom.nextInt(mTotalWeight);
    for (int i = 0; i < mCumulativeWeights.length; i++) {
      if (tRoll < mCumulativeWeights[i]) return i;
    }
    return mWeightedBlocks.length - 1;
  }

  @Override
  public boolean executeWorldgen(
      World aWorld,
      Random aRandom,
      String aBiome,
      int aDimensionType,
      int aChunkX,
      int aChunkZ,
      IChunkProvider aChunkGenerator,
      IChunkProvider aChunkProvider) {
    if (aDimensionType == mDimensionType
        && (mBiomeList.isEmpty() || mBiomeList.contains(aBiome))
        && (mProbability <= 1 || aRandom.nextInt(mProbability) == 0)) {
      for (int i = 0; i < mAmount; i++) {
        int tX = aChunkX + aRandom.nextInt(16),
            tY = mMinY + aRandom.nextInt(mMaxY - mMinY),
            tZ = aChunkZ + aRandom.nextInt(16);
        if (mAllowToGenerateinVoid || !aWorld.isAirBlock(tX, tY, tZ)) {
          float var6 = aRandom.nextFloat() * (float) Math.PI;
          double var7 = ((tX + 8) + MathHelper.sin(var6) * mSize / 8.0F);
          double var9 = ((tX + 8) - MathHelper.sin(var6) * mSize / 8.0F);
          double var11 = ((tZ + 8) + MathHelper.cos(var6) * mSize / 8.0F);
          double var13 = ((tZ + 8) - MathHelper.cos(var6) * mSize / 8.0F);
          double var15 = (tY + aRandom.nextInt(3) - 2);
          double var17 = (tY + aRandom.nextInt(3) - 2);

          for (int var19 = 0; var19 <= mSize; ++var19) {
            double var20 = var7 + (var9 - var7) * var19 / mSize;
            double var22 = var15 + (var17 - var15) * var19 / mSize;
            double var24 = var11 + (var13 - var11) * var19 / mSize;
            double var26 = aRandom.nextDouble() * mSize / 16.0D;
            double var28 = (MathHelper.sin(var19 * (float) Math.PI / mSize) + 1.0F) * var26 + 1.0D;
            double var30 = (MathHelper.sin(var19 * (float) Math.PI / mSize) + 1.0F) * var26 + 1.0D;
            int var32 = MathHelper.floor_double(var20 - var28 / 2.0D);
            int var33 = MathHelper.floor_double(var22 - var30 / 2.0D);
            int var34 = MathHelper.floor_double(var24 - var28 / 2.0D);
            int var35 = MathHelper.floor_double(var20 + var28 / 2.0D);
            int var36 = MathHelper.floor_double(var22 + var30 / 2.0D);
            int var37 = MathHelper.floor_double(var24 + var28 / 2.0D);

            for (int var38 = var32; var38 <= var35; ++var38) {
              double var39 = (var38 + 0.5D - var20) / (var28 / 2.0D);
              if (var39 * var39 < 1.0D) {
                for (int var41 = var33; var41 <= var36; ++var41) {
                  double var42 = (var41 + 0.5D - var22) / (var30 / 2.0D);
                  if (var39 * var39 + var42 * var42 < 1.0D) {
                    for (int var44 = var34; var44 <= var37; ++var44) {
                      double var45 = (var44 + 0.5D - var24) / (var28 / 2.0D);
                      Block block = aWorld.getBlock(var38, var41, var44);
                      if (var39 * var39 + var42 * var42 + var45 * var45 < 1.0D
                          && ((mAllowToGenerateinVoid && aWorld.isAirBlock(var38, var41, var44))
                              || (block != null
                                  && (block.isReplaceableOreGen(
                                          aWorld, var38, var41, var44, Blocks.stone)
                                      || block.isReplaceableOreGen(
                                          aWorld, var38, var41, var44, Blocks.end_stone)
                                      || block.isReplaceableOreGen(
                                          aWorld, var38, var41, var44, Blocks.netherrack))))) {
                        int tPick = pickIndex(aRandom);
                        aWorld.setBlock(
                            var38,
                            var41,
                            var44,
                            tPick >= 0 ? mWeightedBlocks[tPick] : mBlock,
                            tPick >= 0 ? mWeightedMetas[tPick] : mBlockMeta,
                            0);
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      return true;
    }
    return false;
  }
}

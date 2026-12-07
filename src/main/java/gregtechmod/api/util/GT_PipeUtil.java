package gregtechmod.api.util;

import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.api.metatileentity.BaseMetaPipeEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaPipeEntity_Item;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

/** Item transfer between inventories and pipes, extracted from {@link GT_Utility}. */
public class GT_PipeUtil {

  public static boolean TE_CHECK = false, BC_CHECK = false, CHECK_ALL = true;

  public static void checkAvailabilities() {
    if (CHECK_ALL) {
      try {
        Class<?> tClass = cofh.api.transport.IItemDuct.class;
        tClass.getCanonicalName();
        TE_CHECK = true;
      } catch (Throwable e) {
        /**/
      }
      try {
        Class<?> tClass = buildcraft.api.transport.IPipeTile.class;
        tClass.getCanonicalName();
        BC_CHECK = true;
      } catch (Throwable e) {
        /**/
      }
      CHECK_ALL = false;
    }
  }

  @SuppressWarnings("unchecked")
  public static ItemStack suckOneItemStackAt(
      World aWorld, double aX, double aY, double aZ, double aL, double aH, double aW) {
    for (EntityItem tItem :
        (java.util.ArrayList<EntityItem>)
            aWorld.getEntitiesWithinAABB(
                EntityItem.class,
                AxisAlignedBB.getBoundingBox(aX, aY, aZ, aX + aL, aY + aH, aZ + aW))) {
      if (!tItem.isDead) {
        aWorld.removeEntity(tItem);
        tItem.setDead();
        return tItem.getEntityItem();
      }
    }
    return null;
  }

  public static boolean isConnectableNonInventoryPipe(Object aTileEntity, int aSide) {
    if (aTileEntity == null) return false;
    checkAvailabilities();
    if (TE_CHECK) if (aTileEntity instanceof cofh.api.transport.IItemDuct) return true;
    if (BC_CHECK)
      if (aTileEntity instanceof buildcraft.api.transport.IPipeTile)
        return ((buildcraft.api.transport.IPipeTile) aTileEntity)
            .isPipeConnected(ForgeDirection.getOrientation(aSide));
    return false;
  }

  /**
   * Moves Stack from Inv-Slot to Inv-Slot, without checking if its even allowed.
   *
   * @return the Amount of moved Items
   */
  public static byte moveStackIntoPipe(
      IInventory aTileEntity1,
      Object aTileEntity2,
      int[] aGrabSlots,
      int aGrabFrom,
      int aPutTo,
      List<ItemStack> aFilter,
      boolean aInvertFilter,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce) {
    if (aTileEntity1 == null
        || aMaxTargetStackSize <= 0
        || aMinTargetStackSize <= 0
        || aMinTargetStackSize > aMaxTargetStackSize
        || aMaxMoveAtOnce <= 0
        || aMinMoveAtOnce > aMaxMoveAtOnce) return 0;
    if (aTileEntity2 != null) {
      checkAvailabilities();
      if (TE_CHECK && aTileEntity2 instanceof cofh.api.transport.IItemDuct) {
        for (int i = 0; i < aGrabSlots.length; i++) {
          if (listContainsItem(
              aFilter, aTileEntity1.getStackInSlot(aGrabSlots[i]), true, aInvertFilter)) {
            if (isAllowedToTakeFromSlot(
                aTileEntity1,
                aGrabSlots[i],
                (byte) aGrabFrom,
                aTileEntity1.getStackInSlot(aGrabSlots[i]))) {
              if (Math.max(aMinMoveAtOnce, aMinTargetStackSize)
                  <= aTileEntity1.getStackInSlot(aGrabSlots[i]).stackSize) {
                ItemStack tStack =
                    GT_ItemStackUtil.copyAmount(
                        Math.min(
                            aTileEntity1.getStackInSlot(aGrabSlots[i]).stackSize,
                            Math.min(aMaxMoveAtOnce, aMaxTargetStackSize)),
                        aTileEntity1.getStackInSlot(aGrabSlots[i]));
                ItemStack remains =
                    ((cofh.api.transport.IItemDuct) aTileEntity2)
                        .insertItem(
                            ForgeDirection.getOrientation(aPutTo), GT_ItemStackUtil.copy(tStack));
                byte tMovedItemCount =
                    (byte) (tStack.stackSize - (remains == null ? 0 : remains.stackSize));
                if (tMovedItemCount >= 0) {
                  aTileEntity1.decrStackSize(aGrabSlots[i], tMovedItemCount);
                  aTileEntity1.markDirty();
                  return tMovedItemCount;
                }
              }
            }
          }
        }

        return 0;
      }
      if (BC_CHECK && aTileEntity2 instanceof buildcraft.api.transport.IPipeTile) {
        for (int i = 0; i < aGrabSlots.length; i++) {
          if (listContainsItem(
              aFilter, aTileEntity1.getStackInSlot(aGrabSlots[i]), true, aInvertFilter)) {
            if (isAllowedToTakeFromSlot(
                aTileEntity1,
                aGrabSlots[i],
                (byte) aGrabFrom,
                aTileEntity1.getStackInSlot(aGrabSlots[i]))) {
              if (Math.max(aMinMoveAtOnce, aMinTargetStackSize)
                  <= aTileEntity1.getStackInSlot(aGrabSlots[i]).stackSize) {
                ItemStack tStack =
                    GT_ItemStackUtil.copyAmount(
                        Math.min(
                            aTileEntity1.getStackInSlot(aGrabSlots[i]).stackSize,
                            Math.min(aMaxMoveAtOnce, aMaxTargetStackSize)),
                        aTileEntity1.getStackInSlot(aGrabSlots[i]));
                byte tMovedItemCount =
                    (byte)
                        ((buildcraft.api.transport.IPipeTile) aTileEntity2)
                            .injectItem(
                                GT_ItemStackUtil.copy(tStack),
                                false,
                                ForgeDirection.getOrientation(aPutTo),
                                null);
                if (tMovedItemCount >= Math.max(aMinMoveAtOnce, aMinTargetStackSize)) {
                  tMovedItemCount =
                      (byte)
                          (((buildcraft.api.transport.IPipeTile) aTileEntity2)
                              .injectItem(
                                  GT_ItemStackUtil.copyAmount(tMovedItemCount, tStack),
                                  true,
                                  ForgeDirection.getOrientation(aPutTo),
                                  null));
                  aTileEntity1.decrStackSize(aGrabSlots[i], tMovedItemCount);
                  aTileEntity1.markDirty();
                  return tMovedItemCount;
                }
              }
            }
          }
        }
        return 0;
      }
    }
    return 0;
  }

  /**
   * Moves Stack from Inv-Slot to Inv-Slot, without checking if its even allowed. (useful for
   * internal Inventory Operations)
   *
   * @return the Amount of moved Items
   */
  public static byte moveStackFromSlotAToSlotB(
      IInventory aTileEntity1,
      IInventory aTileEntity2,
      int aGrabFrom,
      int aPutTo,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce) {
    if (aTileEntity1 == null
        || aTileEntity2 == null
        || aMaxTargetStackSize <= 0
        || aMinTargetStackSize <= 0
        || aMinTargetStackSize > aMaxTargetStackSize
        || aMaxMoveAtOnce <= 0
        || aMinMoveAtOnce > aMaxMoveAtOnce) return 0;

    ItemStack tStack1 = aTileEntity1.getStackInSlot(aGrabFrom),
        tStack2 = aTileEntity2.getStackInSlot(aPutTo),
        tStack3 = null;
    if (tStack1 != null) {
      if (tStack2 != null && !GT_ItemStackUtil.areStacksEqual(tStack1, tStack2)) return 0;
      tStack3 = GT_ItemStackUtil.copy(tStack1);
      aMaxTargetStackSize =
          (byte)
              Math.min(
                  aMaxTargetStackSize,
                  Math.min(
                      tStack3.getMaxStackSize(),
                      Math.min(
                          tStack2 == null ? Integer.MAX_VALUE : tStack2.getMaxStackSize(),
                          aTileEntity2.getInventoryStackLimit())));
      tStack3.stackSize =
          Math.min(
              tStack3.stackSize, aMaxTargetStackSize - (tStack2 == null ? 0 : tStack2.stackSize));
      if (tStack3.stackSize > aMaxMoveAtOnce) tStack3.stackSize = aMaxMoveAtOnce;
      if (tStack3.stackSize + (tStack2 == null ? 0 : tStack2.stackSize) >= aMinTargetStackSize
          && tStack3.stackSize >= aMinMoveAtOnce) {
        tStack3 = aTileEntity1.decrStackSize(aGrabFrom, tStack3.stackSize);
        aTileEntity1.markDirty();
        if (tStack3 != null) {
          if (tStack2 == null) {
            aTileEntity2.setInventorySlotContents(aPutTo, GT_ItemStackUtil.copy(tStack3));
            aTileEntity1.markDirty();
          } else {
            tStack2.stackSize += tStack3.stackSize;
          }
          return (byte) tStack3.stackSize;
        }
      }
    }
    return 0;
  }

  public static boolean isAllowedToTakeFromSlot(
      IInventory aTileEntity, int aSlot, byte aSide, ItemStack aStack) {
    if (ForgeDirection.getOrientation(aSide) == ForgeDirection.UNKNOWN) {
      return isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 0, aStack)
          || isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 1, aStack)
          || isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 2, aStack)
          || isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 3, aStack)
          || isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 4, aStack)
          || isAllowedToTakeFromSlot(aTileEntity, aSlot, (byte) 5, aStack);
    }
    if (aTileEntity instanceof ISidedInventory)
      return ((ISidedInventory) aTileEntity).canExtractItem(aSlot, aStack, aSide);
    return true;
  }

  public static boolean isAllowedToPutIntoSlot(
      IInventory aTileEntity, int aSlot, byte aSide, ItemStack aStack) {
    if (ForgeDirection.getOrientation(aSide) == ForgeDirection.UNKNOWN) {
      return isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 0, aStack)
          || isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 1, aStack)
          || isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 2, aStack)
          || isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 3, aStack)
          || isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 4, aStack)
          || isAllowedToPutIntoSlot(aTileEntity, aSlot, (byte) 5, aStack);
    }
    if (aTileEntity instanceof ISidedInventory
        && !((ISidedInventory) aTileEntity).canInsertItem(aSlot, aStack, aSide)) return false;
    return aTileEntity.isItemValidForSlot(aSlot, aStack);
  }

  /**
   * Moves Stack from Inv-Side to Inv-Side.
   *
   * @return the Amount of moved Items
   */
  public static byte moveOneItemStack(
      Object aTileEntity1,
      Object aTileEntity2,
      byte aGrabFrom,
      byte aPutTo,
      List<ItemStack> aFilter,
      boolean aInvertFilter,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce) {
    if (aTileEntity1 != null && aTileEntity1 instanceof IInventory)
      return moveOneItemStack(
          (IInventory) aTileEntity1,
          aTileEntity2,
          aGrabFrom,
          aPutTo,
          aFilter,
          aInvertFilter,
          aMaxTargetStackSize,
          aMinTargetStackSize,
          aMaxMoveAtOnce,
          aMinMoveAtOnce,
          true);
    return 0;
  }

  /** This is only because I needed an additional Parameter for the Double Chest Check. */
  private static byte moveOneItemStack(
      IInventory aTileEntity1,
      Object aTileEntity2,
      byte aGrabFrom,
      byte aPutTo,
      List<ItemStack> aFilter,
      boolean aInvertFilter,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce,
      boolean aDoCheckChests) {
    if (aTileEntity1 == null
        || aMaxTargetStackSize <= 0
        || aMinTargetStackSize <= 0
        || aMaxMoveAtOnce <= 0
        || aMinTargetStackSize > aMaxTargetStackSize
        || aMinMoveAtOnce > aMaxMoveAtOnce) return 0;

    int[] tGrabSlots = null;
    if (aTileEntity1 instanceof ISidedInventory)
      tGrabSlots = ((ISidedInventory) aTileEntity1).getAccessibleSlotsFromSide(aGrabFrom);
    if (tGrabSlots == null) {
      tGrabSlots = new int[aTileEntity1.getSizeInventory()];
      for (int i = 0; i < tGrabSlots.length; i++) tGrabSlots[i] = i;
    }

    if (aTileEntity2 != null && aTileEntity2 instanceof IInventory) {
      int[] tPutSlots = null;
      if (aTileEntity2 instanceof ISidedInventory)
        tPutSlots = ((ISidedInventory) aTileEntity2).getAccessibleSlotsFromSide(aPutTo);

      if (tPutSlots == null) {
        tPutSlots = new int[((IInventory) aTileEntity2).getSizeInventory()];
        for (int i = 0; i < tPutSlots.length; i++) tPutSlots[i] = i;
      }

      for (int i = 0; i < tGrabSlots.length; i++) {
        if (listContainsItem(
                aFilter, aTileEntity1.getStackInSlot(tGrabSlots[i]), true, aInvertFilter)
            && isAllowedToTakeFromSlot(
                aTileEntity1,
                tGrabSlots[i],
                aGrabFrom,
                aTileEntity1.getStackInSlot(tGrabSlots[i]))) {
          for (int j = 0; j < tPutSlots.length; j++) {
            if (isAllowedToPutIntoSlot(
                (IInventory) aTileEntity2,
                tPutSlots[j],
                aPutTo,
                aTileEntity1.getStackInSlot(tGrabSlots[i]))) {
              byte tMovedItemCount =
                  moveStackFromSlotAToSlotB(
                      aTileEntity1,
                      (IInventory) aTileEntity2,
                      tGrabSlots[i],
                      tPutSlots[j],
                      aMaxTargetStackSize,
                      aMinTargetStackSize,
                      aMaxMoveAtOnce,
                      aMinMoveAtOnce);
              if (tMovedItemCount > 0) return tMovedItemCount;
            }
          }
        }
      }

      if (aDoCheckChests && aTileEntity1 instanceof TileEntityChest) {
        TileEntityChest tTileEntity1 = (TileEntityChest) aTileEntity1;
        if (tTileEntity1.adjacentChestChecked) {
          byte tAmount = 0;
          if (tTileEntity1.adjacentChestXNeg != null) {
            tAmount =
                moveOneItemStack(
                    tTileEntity1.adjacentChestXNeg,
                    aTileEntity2,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity1.adjacentChestZNeg != null) {
            tAmount =
                moveOneItemStack(
                    tTileEntity1.adjacentChestZNeg,
                    aTileEntity2,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity1.adjacentChestXPos != null) {
            tAmount =
                moveOneItemStack(
                    tTileEntity1.adjacentChestXPos,
                    aTileEntity2,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity1.adjacentChestZPos != null) {
            tAmount =
                moveOneItemStack(
                    tTileEntity1.adjacentChestZPos,
                    aTileEntity2,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          }
          if (tAmount != 0) return tAmount;
        }
      }
      if (aDoCheckChests && aTileEntity2 instanceof TileEntityChest) {
        TileEntityChest tTileEntity2 = (TileEntityChest) aTileEntity2;
        if (tTileEntity2.adjacentChestChecked) {
          byte tAmount = 0;
          if (tTileEntity2.adjacentChestXNeg != null) {
            tAmount =
                moveOneItemStack(
                    aTileEntity1,
                    tTileEntity2.adjacentChestXNeg,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity2.adjacentChestZNeg != null) {
            tAmount =
                moveOneItemStack(
                    aTileEntity1,
                    tTileEntity2.adjacentChestZNeg,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity2.adjacentChestXPos != null) {
            tAmount =
                moveOneItemStack(
                    aTileEntity1,
                    tTileEntity2.adjacentChestXPos,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          } else if (tTileEntity2.adjacentChestZPos != null) {
            tAmount =
                moveOneItemStack(
                    aTileEntity1,
                    tTileEntity2.adjacentChestZPos,
                    aGrabFrom,
                    aPutTo,
                    aFilter,
                    aInvertFilter,
                    aMaxTargetStackSize,
                    aMinTargetStackSize,
                    aMaxMoveAtOnce,
                    aMinMoveAtOnce,
                    false);
          }
          if (tAmount != 0) return tAmount;
        }
      }
    }

    return moveStackIntoPipe(
        aTileEntity1,
        aTileEntity2,
        tGrabSlots,
        aGrabFrom,
        aPutTo,
        aFilter,
        aInvertFilter,
        aMaxTargetStackSize,
        aMinTargetStackSize,
        aMaxMoveAtOnce,
        aMinMoveAtOnce);
  }

  /**
   * Moves Stack from Inv-Side to Inv-Slot.
   *
   * @return the Amount of moved Items
   */
  public static byte moveOneItemStackIntoSlot(
      Object aTileEntity1,
      Object aTileEntity2,
      byte aGrabFrom,
      int aPutTo,
      List<ItemStack> aFilter,
      boolean aInvertFilter,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce) {
    if (aTileEntity1 == null
        || !(aTileEntity1 instanceof IInventory)
        || aPutTo < 0
        || aMaxTargetStackSize <= 0
        || aMinTargetStackSize <= 0
        || aMaxMoveAtOnce <= 0
        || aMinTargetStackSize > aMaxTargetStackSize
        || aMinMoveAtOnce > aMaxMoveAtOnce) return 0;

    int[] tGrabSlots = null;
    if (aTileEntity1 instanceof ISidedInventory)
      tGrabSlots = ((ISidedInventory) aTileEntity1).getAccessibleSlotsFromSide(aGrabFrom);
    if (tGrabSlots == null) {
      tGrabSlots = new int[((IInventory) aTileEntity1).getSizeInventory()];
      for (int i = 0; i < tGrabSlots.length; i++) tGrabSlots[i] = i;
    }

    if (aTileEntity2 != null && aTileEntity2 instanceof IInventory) {
      for (int i = 0; i < tGrabSlots.length; i++) {
        if (listContainsItem(
            aFilter,
            ((IInventory) aTileEntity1).getStackInSlot(tGrabSlots[i]),
            true,
            aInvertFilter)) {
          if (isAllowedToTakeFromSlot(
              (IInventory) aTileEntity1,
              tGrabSlots[i],
              aGrabFrom,
              ((IInventory) aTileEntity1).getStackInSlot(tGrabSlots[i]))) {
            if (isAllowedToPutIntoSlot(
                (IInventory) aTileEntity2,
                aPutTo,
                (byte) 6,
                ((IInventory) aTileEntity1).getStackInSlot(tGrabSlots[i]))) {
              byte tMovedItemCount =
                  moveStackFromSlotAToSlotB(
                      (IInventory) aTileEntity1,
                      (IInventory) aTileEntity2,
                      tGrabSlots[i],
                      aPutTo,
                      aMaxTargetStackSize,
                      aMinTargetStackSize,
                      aMaxMoveAtOnce,
                      aMinMoveAtOnce);
              if (tMovedItemCount > 0) return tMovedItemCount;
            }
          }
        }
      }
    }

    moveStackIntoPipe(
        ((IInventory) aTileEntity1),
        aTileEntity2,
        tGrabSlots,
        aGrabFrom,
        aPutTo,
        aFilter,
        aInvertFilter,
        aMaxTargetStackSize,
        aMinTargetStackSize,
        aMaxMoveAtOnce,
        aMinMoveAtOnce);
    return 0;
  }

  /**
   * Moves Stack from Inv-Slot to Inv-Slot.
   *
   * @return the Amount of moved Items
   */
  public static byte moveFromSlotToSlot(
      IInventory aTileEntity1,
      IInventory aTileEntity2,
      int aGrabFrom,
      int aPutTo,
      List<ItemStack> aFilter,
      boolean aInvertFilter,
      byte aMaxTargetStackSize,
      byte aMinTargetStackSize,
      byte aMaxMoveAtOnce,
      byte aMinMoveAtOnce) {
    if (aTileEntity1 == null
        || aTileEntity2 == null
        || aGrabFrom < 0
        || aPutTo < 0
        || aMaxTargetStackSize <= 0
        || aMinTargetStackSize <= 0
        || aMaxMoveAtOnce <= 0
        || aMinTargetStackSize > aMaxTargetStackSize
        || aMinMoveAtOnce > aMaxMoveAtOnce) return 0;
    if (listContainsItem(aFilter, aTileEntity1.getStackInSlot(aGrabFrom), true, aInvertFilter)) {
      if (isAllowedToTakeFromSlot(
          aTileEntity1, aGrabFrom, (byte) 6, aTileEntity1.getStackInSlot(aGrabFrom))) {
        if (isAllowedToPutIntoSlot(
            aTileEntity2, aPutTo, (byte) 6, aTileEntity1.getStackInSlot(aGrabFrom))) {
          byte tMovedItemCount =
              moveStackFromSlotAToSlotB(
                  aTileEntity1,
                  aTileEntity2,
                  aGrabFrom,
                  aPutTo,
                  aMaxTargetStackSize,
                  aMinTargetStackSize,
                  aMaxMoveAtOnce,
                  aMinMoveAtOnce);
          if (tMovedItemCount > 0) return tMovedItemCount;
        }
      }
    }
    return 0;
  }

  public static boolean listContainsItem(
      Collection<ItemStack> aList,
      ItemStack aStack,
      boolean aTrueIfListEmpty,
      boolean aInvertFilter) {
    if (aStack == null || aStack.stackSize < 1) return false;
    if (aList == null) return aTrueIfListEmpty;
    while (aList.contains(null)) aList.remove(null);
    if (aList.size() < 1) return aTrueIfListEmpty;
    Iterator<ItemStack> tIterator = aList.iterator();
    ItemStack tStack = null;
    while (tIterator.hasNext())
      if ((tStack = tIterator.next()) != null && GT_ItemStackUtil.areStacksEqual(aStack, tStack))
        return !aInvertFilter;
    return aInvertFilter;
  }

  public static Map<GT_MetaPipeEntity_Item, Long> scanPipes(
      GT_MetaPipeEntity_Item aMetaTileEntity,
      Map<GT_MetaPipeEntity_Item, Long> aMap,
      long aStep,
      boolean aSuckItems) {
    aStep += aMetaTileEntity.getStepSize();
    if (aMetaTileEntity.pipeCapacityCheck())
      if (aMap.get(aMetaTileEntity) == null || aMap.get(aMetaTileEntity) > aStep) {
        aMap.put(aMetaTileEntity, aStep);
        for (byte i = 0; i < 6; i++) {
          if (aSuckItems) {
            if (aMetaTileEntity
                .getBaseMetaTileEntity()
                .getCoverBehaviorAtSide(i)
                .letsItemsIn(
                    i,
                    aMetaTileEntity.getBaseMetaTileEntity().getCoverIDAtSide(i),
                    aMetaTileEntity.getBaseMetaTileEntity().getCoverDataAtSide(i),
                    aMetaTileEntity.getBaseMetaTileEntity())) {
              IGregTechTileEntity tItemPipe =
                  aMetaTileEntity.getBaseMetaTileEntity().getIGregTechTileEntityAtSide(i);
              if (aMetaTileEntity.getBaseMetaTileEntity().getColorization() >= 0) {
                byte tColor = tItemPipe.getColorization();
                if (tColor >= 0
                    && (tColor & 15)
                        != (aMetaTileEntity.getBaseMetaTileEntity().getColorization() & 15)) {
                  continue;
                }
              }
              if (tItemPipe != null && tItemPipe instanceof BaseMetaPipeEntity) {
                IMetaTileEntity tMetaTileEntity = tItemPipe.getMetaTileEntity();
                if (tMetaTileEntity != null
                    && tMetaTileEntity instanceof GT_MetaPipeEntity_Item
                    && tItemPipe
                        .getCoverBehaviorAtSide(GT_Utility.getOppositeSide(i))
                        .letsItemsOut(
                            GT_Utility.getOppositeSide(i),
                            tItemPipe.getCoverIDAtSide(GT_Utility.getOppositeSide(i)),
                            tItemPipe.getCoverDataAtSide(GT_Utility.getOppositeSide(i)),
                            tItemPipe)) {
                  scanPipes((GT_MetaPipeEntity_Item) tMetaTileEntity, aMap, aStep, aSuckItems);
                }
              }
            }
          } else {
            if (aMetaTileEntity
                .getBaseMetaTileEntity()
                .getCoverBehaviorAtSide(i)
                .letsItemsOut(
                    i,
                    aMetaTileEntity.getBaseMetaTileEntity().getCoverIDAtSide(i),
                    aMetaTileEntity.getBaseMetaTileEntity().getCoverDataAtSide(i),
                    aMetaTileEntity.getBaseMetaTileEntity())) {
              IGregTechTileEntity tItemPipe =
                  aMetaTileEntity.getBaseMetaTileEntity().getIGregTechTileEntityAtSide(i);
              if (tItemPipe != null) {
                if (aMetaTileEntity.getBaseMetaTileEntity().getColorization() >= 0) {
                  byte tColor = tItemPipe.getColorization();
                  if (tColor >= 0
                      && (tColor & 15)
                          != (aMetaTileEntity.getBaseMetaTileEntity().getColorization() & 15)) {
                    continue;
                  }
                }
                if (tItemPipe instanceof BaseMetaPipeEntity) {
                  IMetaTileEntity tMetaTileEntity = tItemPipe.getMetaTileEntity();
                  if (tMetaTileEntity != null
                      && tMetaTileEntity instanceof GT_MetaPipeEntity_Item
                      && tItemPipe
                          .getCoverBehaviorAtSide(GT_Utility.getOppositeSide(i))
                          .letsItemsIn(
                              GT_Utility.getOppositeSide(i),
                              tItemPipe.getCoverIDAtSide(GT_Utility.getOppositeSide(i)),
                              tItemPipe.getCoverDataAtSide(GT_Utility.getOppositeSide(i)),
                              tItemPipe)) {
                    scanPipes((GT_MetaPipeEntity_Item) tMetaTileEntity, aMap, aStep, aSuckItems);
                  }
                }
              }
            }
          }
        }
      }
    return aMap;
  }
}

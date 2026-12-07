package gregtechmod.api.util;

import cpw.mods.fml.common.ObfuscationReflectionHelper;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;

/** ItemStack-related utility functions extracted from {@link GT_Utility}. */
public class GT_ItemStackUtil {

  public static InventoryCrafting getInventoryFromArray(ItemStack... stacks) {
    InventoryCrafting crafting =
        new InventoryCrafting(
            new Container() {
              @Override
              public boolean canInteractWith(EntityPlayer p_75145_1_) {
                return false;
              }
            },
            3,
            3);

    try {
      ObfuscationReflectionHelper.setPrivateValue(
          InventoryCrafting.class, crafting, stacks, new String[] {"field_70466_a", "stackList"});
    } catch (Throwable e) {
      GT_Log.log.catching(e);
    }

    return crafting;
  }

  public static int stackToInt(ItemStack aStack) {
    if (isStackInvalid(aStack)) return -1;
    return stackToInt(aStack, Items.feather.getDamage(aStack) == GregTech_API.ITEM_WILDCARD_DAMAGE);
  }

  /**
   * Could be used to save items to NBT, but only to match existing stacks, not load it from this
   * number For saving with ability to load better to save stack direct to NBT
   */
  public static int stackToInt(ItemStack aStack, boolean aForceWildcard) {
    if (isStackInvalid(aStack)) return -1;
    int meta = aForceWildcard ? GregTech_API.ITEM_WILDCARD_DAMAGE : Items.feather.getDamage(aStack);
    return System.identityHashCode(aStack.getItem()) * 11 + meta;
  }

  public static int stackUniversalId(ItemStack stack) {
    if (isStackInvalid(stack)) {
      return -1;
    }

    String name = stack.getUnlocalizedName();
    if (GT_Utility.isStringInvalid(name)) {
      return -1;
    }

    return Objects.hash(name, Items.feather.getDamage(stack));
  }

  public static boolean areStacksOrToolsEqual(ItemStack aStack1, ItemStack aStack2) {
    if (aStack1 != null && aStack2 != null && aStack1.getItem() == aStack2.getItem()) {
      if (aStack1.getItem().isDamageable()) return true;
      return ((aStack1.getTagCompound() == null) == (aStack2.getTagCompound() == null))
          && (aStack1.getTagCompound() == null
              || aStack1.getTagCompound().equals(aStack2.getTagCompound()))
          && (Items.feather.getDamage(aStack1) == Items.feather.getDamage(aStack2)
              || Items.feather.getDamage(aStack1) == GregTech_API.ITEM_WILDCARD_DAMAGE
              || Items.feather.getDamage(aStack2) == GregTech_API.ITEM_WILDCARD_DAMAGE);
    }
    return false;
  }

  public static boolean areStacksEqual(ItemStack aStack1, ItemStack aStack2) {
    return areStacksEqual(aStack1, aStack2, false);
  }

  public static boolean areStacksEqual(ItemStack aStack1, ItemStack aStack2, boolean aIgnoreNBT) {
    return aStack1 != null
        && aStack2 != null
        && aStack1.getItem() == aStack2.getItem()
        && (aIgnoreNBT
            || ((aStack1.getTagCompound() == null) == (aStack2.getTagCompound() == null))
                && (aStack1.getTagCompound() == null
                    || aStack1.getTagCompound().equals(aStack2.getTagCompound())))
        && (Items.feather.getDamage(aStack1) == Items.feather.getDamage(aStack2)
            || Items.feather.getDamage(aStack1) == GregTech_API.ITEM_WILDCARD_DAMAGE
            || Items.feather.getDamage(aStack2) == GregTech_API.ITEM_WILDCARD_DAMAGE);
  }

  public static boolean areUnificationsEqual(ItemStack aStack1, ItemStack aStack2) {
    return areUnificationsEqual(aStack1, aStack2, false);
  }

  public static boolean areUnificationsEqual(
      ItemStack aStack1, ItemStack aStack2, boolean aIgnoreNBT) {
    return areStacksEqual(
        GT_OreDictUnificator.get(aStack1), GT_OreDictUnificator.get(aStack2), aIgnoreNBT);
  }

  public static ItemStack getCoverByID(int aStack) {
    return GregTech_API.sCoversItems.get(Integer.valueOf(aStack));
  }

  public static boolean isStackValid(Object aStack) {
    return aStack != null
        && (aStack instanceof ItemStack)
        && ((ItemStack) aStack).getItem() != null
        && ((ItemStack) aStack).stackSize >= 0;
  }

  public static boolean isStackInvalid(Object aStack) {
    return !(aStack instanceof ItemStack)
        || ((ItemStack) aStack).getItem() == null
        || ((ItemStack) aStack).stackSize < 0;
  }

  public static boolean isDebugItem(ItemStack aStack) {
    return GT_Items.Tool_Cheat.isStackEqual(aStack, true, true)
        || areStacksEqual(GT_ModHandler.getIC2Item("debug", 1), aStack, true);
  }

  public static boolean isItemStackInIntList(ItemStack aStack, Collection<Integer> aList) {
    if (isStackInvalid(aStack) || aList == null) {
      return false;
    }

    return aList.contains(stackUniversalId(aStack));
  }

  public static boolean isItemStackInList(ItemStack aStack, Collection<ItemStackKey> aList) {
    return isItemStackInList(aStack, aList, false);
  }

  public static boolean isItemStackInList(
      ItemStack aStack, Collection<ItemStackKey> aList, boolean wildcard) {
    if (isStackInvalid(aStack) || aList == null) return false;
    return aList.contains(ItemStackKey.from(aStack, true));
  }

  public static ItemStack setStack(ItemStack aSetStack, ItemStack aToStack) {
    if (isStackInvalid(aSetStack) || isStackInvalid(aToStack)) return null;
    aSetStack.func_150996_a(aToStack.getItem());
    ((ItemStack) aSetStack).stackSize = ((ItemStack) aToStack).stackSize;
    Items.feather.setDamage((ItemStack) aSetStack, Items.feather.getDamage((ItemStack) aToStack));
    ((ItemStack) aSetStack).setTagCompound(((ItemStack) aToStack).getTagCompound());
    return (ItemStack) aSetStack;
  }

  public static ItemStack[] copyStackArray(ItemStack... aStacks) {
    ItemStack[] rStacks = new ItemStack[aStacks.length];
    for (int i = 0; i < aStacks.length; i++) rStacks[i] = copy(aStacks[i]);
    return rStacks;
  }

  public static ItemStack copy(ItemStack... aStacks) {
    for (ItemStack tStack : aStacks) if (isStackValid(tStack)) return tStack.copy();
    return null;
  }

  public static List<ItemStack> copy(Collection<ItemStack> stacks) {
    return stacks.stream().map(ItemStack::copy).collect(Collectors.toList());
  }

  public static ItemStack copy(int amount, ItemStack stack) {
    if (amount >= 0 && stack != null) {
      ItemStack copy = stack.copy();
      copy.stackSize = amount;
      return copy;
    }

    return null;
  }

  public static ItemStack copyAmount(long aAmount, ItemStack... aStacks) {
    ItemStack rStack = copy(aStacks);
    if (isStackInvalid(rStack)) return null;
    if (aAmount > 64) aAmount = 64;
    else if (aAmount == -1) aAmount = 111;
    else if (aAmount < 0) aAmount = 0;
    rStack.stackSize = (byte) aAmount;
    return rStack;
  }

  public static ItemStack copyAmount(long aAmount, Object... aStacks) {
    ItemStack rStack = copy(cast(aStacks));

    if (isStackInvalid(rStack)) return null;
    if (aAmount > 64) aAmount = 64;
    else if (aAmount == -1) aAmount = 111;
    else if (aAmount < 0) aAmount = 0;
    rStack.stackSize = (byte) aAmount;
    return rStack;
  }

  public static ItemStack[] cast(Object... objects) {
    Objects.requireNonNull(objects);
    ItemStack[] result = new ItemStack[objects.length];
    try {
      for (int i = 0; i < objects.length; i++) result[i] = (ItemStack) objects[i];
    } catch (ClassCastException e) {
      GT_Log.log.throwing(e);
      throw new IllegalArgumentException("Array can not contain not ItemStacks!");
    }

    return result;
  }

  public static ItemStack copyMetaData(long aMetaData, ItemStack... aStacks) {
    ItemStack rStack = copy(aStacks);
    if (isStackInvalid(rStack)) return null;
    Items.feather.setDamage(rStack, (short) aMetaData);
    return rStack;
  }

  public static ItemStack copyAmountAndMetaData(
      long aAmount, long aMetaData, ItemStack... aStacks) {
    ItemStack rStack = copyAmount(aAmount, aStacks);
    if (isStackInvalid(rStack)) return null;
    Items.feather.setDamage(rStack, (short) aMetaData);
    return rStack;
  }

  /** returns a copy of an ItemStack with its Stacksize being multiplied by aMultiplier */
  public static ItemStack mul(long aMultiplier, ItemStack... aStacks) {
    ItemStack rStack = copy(aStacks);
    if (rStack == null) return null;
    rStack.stackSize *= aMultiplier;
    return rStack;
  }

  public static ItemStack mul(long aMultiplier, Object... aStacks) {
    return mul(aMultiplier, cast(aStacks));
  }

  /** Loads an ItemStack properly. */
  public static ItemStack loadItem(NBTTagCompound aNBT) {
    ItemStack rStack = ItemStack.loadItemStackFromNBT(aNBT);
    try {
      if (rStack != null
          && (rStack.getItem().getClass().getName().startsWith("ic2.core.migration"))) {
        rStack.getItem().onUpdate(rStack, GregTech_API.sDummyWorld, null, 0, false);
      }
    } catch (Throwable e) {
      GT_Log.log.catching(e);
    }
    return GT_OreDictUnificator.get(true, rStack);
  }

  private static int sBookCount = 0;

  public static ItemStack getWrittenBook(String aTitle, String aAuthor, String... aPages) {
    if (GT_Utility.isStringInvalid(aTitle)
        || GT_Utility.isStringInvalid(aAuthor)
        || aPages.length <= 0) return null;
    sBookCount++;
    ItemStack rStack = new ItemStack(Items.written_book, 1);
    NBTTagCompound tNBT = new NBTTagCompound();
    tNBT.setString("title", aTitle);
    tNBT.setString("author", aAuthor);
    NBTTagList tNBTList = new NBTTagList();
    for (byte i = 0; i < aPages.length; i++) {
      if (i < 48) {
        if (aPages[i].length() < 256) tNBTList.appendTag(new NBTTagString(aPages[i]));
        else GT_Log.log.error("WARNING: String for written Book too long! -> " + aPages[i]);
      } else {
        GT_Log.log.error("WARNING: Too much Pages for written Book! -> " + aTitle);
        break;
      }
    }
    tNBTList.appendTag(
        new NBTTagString(
            "Credits to "
                + aAuthor
                + " for writing this Book. This was Book Nr. "
                + sBookCount
                + " at its creation. Gotta get 'em all!"));
    tNBT.setTag("pages", tNBTList);
    rStack.setTagCompound(tNBT);
    GregTech_API.sBookList.put(aTitle, rStack);
    return copy(rStack);
  }
}

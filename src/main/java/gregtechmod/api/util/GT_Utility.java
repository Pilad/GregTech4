package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import java.util.Arrays;
import java.util.List;

/**
 * NEVER INCLUDE THIS FILE IN YOUR MOD!!!
 *
 * <p>Just a few Utility Functions I use.
 *
 * <p>All helpers live in domain-specific classes and are delegated here for backwards
 * compatibility: {@link GT_ItemStackUtil}, {@link GT_FluidUtil}, {@link GT_PipeUtil}, {@link
 * GT_IC2Compat}, {@link GT_SoundUtil}, {@link GT_NetworkUtil}, {@link GT_ReflectionUtil}, {@link
 * GT_NBTTagUtil}, {@link GT_StringUtil}, {@link GT_SideUtil}, {@link GT_CollectionUtil}, {@link
 * GT_WorldUtil}, {@link GT_ScannerUtil}.
 */
public class GT_Utility {
  public static volatile int VERSION = 417;

  public static final List<Character> sNumberedCharacters =
      Arrays.asList('0', '1', '2', '3', '4', '5', '6', '7', '8', '9');
  public static final List<Character> sUpperCasedCharacters =
      Arrays.asList(
          'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
          'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z');
  public static final List<Character> sLowerCasedCharacters =
      Arrays.asList(
          'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r',
          's', 't', 'u', 'v', 'w', 'x', 'y', 'z');

  public static int getTier(int aValue) {
    byte i = -1;
    while (++i < GregTech_API.VOLTAGES.length) if (aValue <= GregTech_API.VOLTAGES[i]) return i;
    return i;
  }

  // --- GT_StringUtil delegates ---

  public static String toIndexNumbers(String string) {
    return GT_StringUtil.toIndexNumbers(string);
  }

  public static String capitalizeString(String aString) {
    return GT_StringUtil.capitalizeString(aString);
  }

  public static boolean isStringValid(Object aString) {
    return GT_StringUtil.isStringValid(aString);
  }

  public static boolean isStringInvalid(Object aString) {
    return GT_StringUtil.isStringInvalid(aString);
  }

  public static <T extends Number> String parseNumberToString(T aNumber) {
    return GT_StringUtil.parseNumberToString(aNumber);
  }

  public static String parseChanceString(int chance) {
    return GT_StringUtil.parseChanceString(chance);
  }

  // --- GT_CollectionUtil delegates ---

  @SafeVarargs
  public static <E> E selectItemInList(int aIndex, E aReplacement, E... aList) {
    return GT_CollectionUtil.selectItemInList(aIndex, aReplacement, aList);
  }

  public static <E> E selectItemInList(int aIndex, E aReplacement, java.util.List<E> aList) {
    return GT_CollectionUtil.selectItemInList(aIndex, aReplacement, aList);
  }

  public static <K, V extends Comparable<V>> java.util.LinkedHashMap<K, V> sortMapByValuesAcending(
      java.util.Map<K, V> aMap) {
    return GT_CollectionUtil.sortMapByValuesAcending(aMap);
  }

  public static <K, V extends Comparable<V>>
      java.util.LinkedHashMap<K, V> sortMapByValuesDescending(java.util.Map<K, V> aMap) {
    return GT_CollectionUtil.sortMapByValuesDescending(aMap);
  }

  // --- GT_SideUtil delegates ---

  public static byte getOppositeSide(int aSide) {
    return GT_SideUtil.getOppositeSide(aSide);
  }

  public static float[] getClickedFacingCoords(byte aSide, float aX, float aY, float aZ) {
    return GT_SideUtil.getClickedFacingCoords(aSide, aX, aY, aZ);
  }

  public static byte determineWrenchingSide(byte aSide, float aX, float aY, float aZ) {
    return GT_SideUtil.determineWrenchingSide(aSide, aX, aY, aZ);
  }

  // --- GT_WorldUtil delegates ---

  public static boolean isBlockValid(Object aBlock) {
    return GT_WorldUtil.isBlockValid(aBlock);
  }

  public static boolean isBlockInvalid(Object aBlock) {
    return GT_WorldUtil.isBlockInvalid(aBlock);
  }

  public static boolean isOpaqueBlock(net.minecraft.world.World aWorld, int aX, int aY, int aZ) {
    return GT_WorldUtil.isOpaqueBlock(aWorld, aX, aY, aZ);
  }

  public static boolean hasBlockHitBox(net.minecraft.world.World aWorld, int aX, int aY, int aZ) {
    return GT_WorldUtil.hasBlockHitBox(aWorld, aX, aY, aZ);
  }

  public static boolean isRealDimension(int aDimensionID) {
    return GT_WorldUtil.isRealDimension(aDimensionID);
  }

  public static boolean moveEntityToDimensionAtCoords(
      net.minecraft.entity.Entity aEntity, int aDimension, double aX, double aY, double aZ) {
    return GT_WorldUtil.moveEntityToDimensionAtCoords(aEntity, aDimension, aX, aY, aZ);
  }

  public static boolean getPotion(net.minecraft.entity.EntityLivingBase aPlayer, int aPotionIndex) {
    return GT_WorldUtil.getPotion(aPlayer, aPotionIndex);
  }

  public static void removePotion(net.minecraft.entity.EntityLivingBase aPlayer, int aPotionIndex) {
    GT_WorldUtil.removePotion(aPlayer, aPotionIndex);
  }

  public static boolean getFullInvisibility(net.minecraft.entity.player.EntityPlayer aPlayer) {
    return GT_WorldUtil.getFullInvisibility(aPlayer);
  }

  // --- GT_ScannerUtil delegate ---

  public static int getCoordinateScan(
      java.util.ArrayList<net.minecraft.util.IChatComponent> aList,
      net.minecraft.entity.player.EntityPlayer aPlayer,
      net.minecraft.world.World aWorld,
      int aScanLevel,
      int aX,
      int aY,
      int aZ,
      int aSide,
      float aClickX,
      float aClickY,
      float aClickZ) {
    return GT_ScannerUtil.getCoordinateScan(
        aList, aPlayer, aWorld, aScanLevel, aX, aY, aZ, aSide, aClickX, aClickY, aClickZ);
  }
}

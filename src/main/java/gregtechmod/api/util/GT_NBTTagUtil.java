package gregtechmod.api.util;

import net.minecraft.nbt.NBTTagCompound;

/** NBTTagCompound helper functions, extracted from {@link GT_Utility}. */
public class GT_NBTTagUtil {

  public static NBTTagCompound getNBTContainingBoolean(
      NBTTagCompound aNBT, Object aTag, boolean aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setBoolean(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingByte(NBTTagCompound aNBT, Object aTag, byte aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setByte(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingShort(
      NBTTagCompound aNBT, Object aTag, short aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setShort(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingInteger(
      NBTTagCompound aNBT, Object aTag, int aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setInteger(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingFloat(
      NBTTagCompound aNBT, Object aTag, float aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setFloat(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingDouble(
      NBTTagCompound aNBT, Object aTag, double aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    aNBT.setDouble(aTag.toString(), aValue);
    return aNBT;
  }

  public static NBTTagCompound getNBTContainingString(
      NBTTagCompound aNBT, Object aTag, Object aValue) {
    if (aNBT == null) aNBT = new NBTTagCompound();
    if (aValue == null) return aNBT;
    aNBT.setString(aTag.toString(), aValue.toString());
    return aNBT;
  }
}

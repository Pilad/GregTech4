package gregtechmod.api.util;

import net.minecraftforge.common.util.ForgeDirection;

/** Block side / direction helpers. */
public class GT_SideUtil {

  public static byte getOppositeSide(int aSide) {
    return (byte) ForgeDirection.getOrientation(aSide).getOpposite().ordinal();
  }

  /**
   * @return an Array containing the X and the Y Coordinate of the clicked Point, with the top left
   *     Corner as Origin, like on the Texture Sheet. return values should always be between 0.0F
   *     and 1.0F as long as aX, aY and aZ are valid.
   */
  public static float[] getClickedFacingCoords(byte aSide, float aX, float aY, float aZ) {
    switch (aSide) {
      case 0:
        return new float[] {1 - aX, aZ};
      case 1:
        return new float[] {aX, aZ};
      case 2:
        return new float[] {1 - aX, 1 - aY};
      case 3:
        return new float[] {aX, 1 - aY};
      case 4:
        return new float[] {aZ, 1 - aY};
      case 5:
        return new float[] {1 - aZ, 1 - aY};
      default:
        return new float[] {0.5F, 0.5F};
    }
  }

  /**
   * This Function determines the direction a Block gets when being Wrenched. returns -1 if invalid.
   * Even though that could never happen.
   */
  public static byte determineWrenchingSide(byte aSide, float aX, float aY, float aZ) {
    byte tBack = getOppositeSide(aSide);
    switch (aSide) {
      case 0:
      case 1:
        if (aX < 0.25) {
          if (aZ < 0.25) return tBack;
          if (aZ > 0.75) return tBack;
          return 4;
        }
        if (aX > 0.75) {
          if (aZ < 0.25) return tBack;
          if (aZ > 0.75) return tBack;
          return 5;
        }
        if (aZ < 0.25) return 2;
        if (aZ > 0.75) return 3;
        return aSide;
      case 2:
      case 3:
        if (aX < 0.25) {
          if (aY < 0.25) return tBack;
          if (aY > 0.75) return tBack;
          return 4;
        }
        if (aX > 0.75) {
          if (aY < 0.25) return tBack;
          if (aY > 0.75) return tBack;
          return 5;
        }
        if (aY < 0.25) return 0;
        if (aY > 0.75) return 1;
        return aSide;
      case 4:
      case 5:
        if (aZ < 0.25) {
          if (aY < 0.25) return tBack;
          if (aY > 0.75) return tBack;
          return 2;
        }
        if (aZ > 0.75) {
          if (aY < 0.25) return tBack;
          if (aY > 0.75) return tBack;
          return 3;
        }
        if (aY < 0.25) return 0;
        if (aY > 0.75) return 1;
        return aSide;
    }
    return -1;
  }
}

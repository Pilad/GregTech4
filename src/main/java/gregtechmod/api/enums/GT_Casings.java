package gregtechmod.api.enums;

/** Casing metadata variants and their connected texture ranges. */
public enum GT_Casings {
  STANDARD(13, 1, 16),
  REINFORCED(14, 2, 28),
  ADVANCED(15, 3, 40);

  public static final int META_OFFSET = 12;

  public final int META;
  public final byte CODE;
  public final int TEXTURE_START;

  GT_Casings(int aMeta, int aCode, int aTextureStart) {
    META = aMeta;
    CODE = (byte) aCode;
    TEXTURE_START = aTextureStart;
  }

  public static GT_Casings byMeta(int aMeta) {
    for (GT_Casings casing : values()) {
      if (casing.META == aMeta) return casing;
    }
    return null;
  }
}

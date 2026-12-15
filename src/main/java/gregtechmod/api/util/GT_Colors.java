package gregtechmod.api.util;

/** Shared RGB/ARGB color constants used by GUI, rendering and recipe handlers. */
public final class GT_Colors {

  private GT_Colors() {}

  public static final int WHITE = 0xFFFFFF;
  public static final int BLACK = 0x000000;
  public static final int ARGB_BLACK = 0xFF000000;

  public static final int DARK_RED = 0xF00000;
  public static final int BRONZE_RED = 0x9D2913;

  public static final int DARK_TEXT = 0x222222;
  public static final int DARK_GRAY = 0x555555;
  public static final int GRAY = 0x808080;
  public static final int LIGHT_GRAY = 0xA0A0A0;

  /** GT5 energy overlay tints for LV, MV, HV, EV and IV. */
  public static final int ENERGY_LV = 0xDCDCDC;
  public static final int ENERGY_MV = 0xFF6400;
  public static final int ENERGY_HV = 0xFFFF1E;
  public static final int ENERGY_EV = 0x808080;
  public static final int ENERGY_IV = 0xF0F0F5;
  public static final int ENERGY_LUDICROUS = 0xFF80FF;
  public static final int ENERGY_ZPM = 0xAA00AA;
  public static final int ENERGY_ULTIMATE = 0xFF0000;
}

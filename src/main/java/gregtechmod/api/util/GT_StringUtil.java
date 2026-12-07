package gregtechmod.api.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** String and Number formatting helpers. */
public class GT_StringUtil {
  public static final DecimalFormat sFormat =
      new DecimalFormat("###,###.##", new DecimalFormatSymbols(Locale.ENGLISH));

  public static String toIndexNumbers(String string) {
    char[] charArray = string.toCharArray();
    for (int i = 0; i < charArray.length; i++) {
      int relativeIndex = charArray[i] - '0';
      if (relativeIndex >= 0 && relativeIndex <= 9) {
        int newChar = '₀' + relativeIndex;
        charArray[i] = (char) newChar;
      }
    }

    return new String(charArray);
  }

  public static String capitalizeString(String aString) {
    if (aString != null && aString.length() > 0)
      return aString.substring(0, 1).toUpperCase() + aString.substring(1);
    return "";
  }

  public static boolean isStringValid(Object aString) {
    return aString != null && !aString.toString().isEmpty();
  }

  public static boolean isStringInvalid(Object aString) {
    return aString == null || aString.toString().isEmpty();
  }

  /** Converts a Number to a String with format like 10,000.10 */
  public static <T extends Number> String parseNumberToString(T aNumber) {
    return sFormat.format(aNumber);
  }

  public static String parseChanceString(int chance) {
    return parseNumberToString(chance * 1.0D / 100.0D);
  }
}

package gregtechmod.api.util;

import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;

/** Central helpers for lang-file localization, usable from any class. */
public class GT_LanguageUtil {

  /** Translates a lang key using the current (server-side) locale. */
  public static String tr(String aKey) {
    return StatCollector.translateToLocal(aKey);
  }

  /** Translates a lang key with %s placeholders using the current locale. */
  public static String tr(String aKey, Object... aArgs) {
    return StatCollector.translateToLocalFormatted(aKey, aArgs);
  }

  /**
   * Returns a chat component that is translated on the CLIENT side. Use this for chat messages so
   * players see them in their own language even on a dedicated server.
   */
  public static IChatComponent trComp(String aKey, Object... aArgs) {
    return new ChatComponentTranslation(aKey, aArgs);
  }

  /** Wraps a value in a gold-colored chat component, like GT5's goldComp. */
  public static IChatComponent goldComp(Object aValue) {
    return new ChatComponentText(String.valueOf(aValue))
        .setChatStyle(new ChatStyle().setColor(EnumChatFormatting.GOLD));
  }

  /** Applies a single color style to a chat component. */
  public static IChatComponent styledComp(IChatComponent aComp, EnumChatFormatting aStyle) {
    return aComp.setChatStyle(new ChatStyle().setColor(aStyle));
  }

  /** Plain (unlocalized, unstyled) text component; embedded §-codes still render. */
  public static IChatComponent textComp(String aText) {
    return new ChatComponentText(aText);
  }
}

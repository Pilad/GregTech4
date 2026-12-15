package gregtechmod.api.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;

/**
 * Helper for building structured multiblock tooltips shown on the machine item, modeled after GT5's
 * MultiblockTooltipBuilder. GT4 has no StructureLib, so structure info is authored per machine as
 * lang keys instead of being generated from a structure definition.
 *
 * Usage: {@code
 * new GT_MultiblockTooltipBuilder()
 *     .beginStructure(3, 3, 4)
 *     .addController("gt.mbtt.pos.bottom_front")
 *     .addPart(34, name("tile.BlockMetaID_Block.Standard_Machine_Casing.name"))
 *     .addNote("gt.mbtt.core.lava_air", 2)
 *     .build();
 * }
 * All text must be localized; block names are passed already translated via {@link #name(String)}.
 */
public class GT_MultiblockTooltipBuilder {

  private static final String TAB = "   ";
  private static final String COLON = ": ";
  public static final int MAX_LINE_WIDTH = 60;

  private final List<String> lines = new ArrayList<>();

  /** Free-form gray info line (shown above the structure block). */
  public GT_MultiblockTooltipBuilder addInfo(String aKey, Object... aArgs) {
    addWrapped(EnumChatFormatting.GRAY.toString(), translate(aKey, aArgs));
    return this;
  }

  /**
   * Adds the "Dimensions: LxWxH (LengthxWidthxHeight)" line followed by the "Structure:" header.
   */
  public GT_MultiblockTooltipBuilder beginStructure(int aLength, int aWidth, int aHeight) {
    lines.add(
        EnumChatFormatting.WHITE
            + StatCollector.translateToLocal("gt.mbtt.dimensions")
            + COLON
            + EnumChatFormatting.GOLD
            + aLength
            + EnumChatFormatting.GRAY
            + "x"
            + EnumChatFormatting.GOLD
            + aWidth
            + EnumChatFormatting.GRAY
            + "x"
            + EnumChatFormatting.GOLD
            + aHeight
            + EnumChatFormatting.GRAY
            + " ("
            + EnumChatFormatting.GOLD
            + StatCollector.translateToLocal("gt.mbtt.length")
            + EnumChatFormatting.GRAY
            + "x"
            + EnumChatFormatting.GOLD
            + StatCollector.translateToLocal("gt.mbtt.width")
            + EnumChatFormatting.GRAY
            + "x"
            + EnumChatFormatting.GOLD
            + StatCollector.translateToLocal("gt.mbtt.height")
            + EnumChatFormatting.GRAY
            + ")");
    lines.add(
        EnumChatFormatting.WHITE
            + StatCollector.translateToLocal("gt.mbtt.structure")
            + COLON);
    return this;
  }

  /** Adds an indented "Controller: info" line, info is a translated lang key. */
  public GT_MultiblockTooltipBuilder addController(String aKey, Object... aArgs) {
    lines.add(
        TAB
            + EnumChatFormatting.WHITE
            + StatCollector.translateToLocal("gt.mbtt.controller")
            + COLON
            + EnumChatFormatting.GRAY
            + translate(aKey, aArgs));
    return this;
  }

  /** Adds an indented "count name" line: gold count, white name. */
  public GT_MultiblockTooltipBuilder addPart(int aCount, String aName) {
    lines.add(
        TAB + EnumChatFormatting.GOLD + aCount + " " + EnumChatFormatting.WHITE + aName);
    return this;
  }

  /** Adds an indented "count name" line with optional tiered markers. */
  public GT_MultiblockTooltipBuilder addPart(
      int aCount, String aName, boolean aTiered, boolean aMixedTiers) {
    lines.add(
        TAB
            + EnumChatFormatting.GOLD
            + aCount
            + " "
            + EnumChatFormatting.WHITE
            + aName
            + (aTiered
                ? " "
                    + StatCollector.translateToLocal(
                        aMixedTiers ? "gt.mbtt.tiered_mixed" : "gt.mbtt.tiered")
                : ""));
    return this;
  }

  /** Adds an indented gray note line with a translated lang key. */
  public GT_MultiblockTooltipBuilder addNote(String aKey, Object... aArgs) {
    addWrapped(TAB + EnumChatFormatting.GRAY, translate(aKey, aArgs));
    return this;
  }

  /** Adds an indented gray note line with literal (already localized) text. */
  public GT_MultiblockTooltipBuilder addNoteRaw(String aText) {
    addWrapped(TAB + EnumChatFormatting.GRAY, aText);
    return this;
  }

  private void addWrapped(String aPrefix, String aText) {
    for (String line : wrap(aText, MAX_LINE_WIDTH)) lines.add(aPrefix + line);
  }

  private static String translate(String aKey, Object... aArgs) {
    return aArgs != null && aArgs.length > 0
        ? StatCollector.translateToLocalFormatted(aKey, aArgs)
        : StatCollector.translateToLocal(aKey);
  }

  /** Wraps localized text into tooltip-sized lines without breaking words. */
  public static List<String> wrap(String aText, int aMaxWidth) {
    List<String> result = new ArrayList<>();
    if (aText == null) return result;
    for (String paragraph : aText.split("\\n", -1)) {
      if (paragraph.isEmpty()) {
        result.add("");
        continue;
      }
      StringBuilder line = new StringBuilder();
      for (String word : paragraph.split(" ")) {
        if (line.length() > 0 && line.length() + 1 + word.length() > aMaxWidth) {
          result.add(line.toString());
          line.setLength(0);
        }
        if (line.length() > 0) line.append(' ');
        line.append(word);
      }
      if (line.length() > 0) result.add(line.toString());
    }
    return result;
  }

  /** Translates a lang key, used to pass block/machine names into {@link #addPart}. */
  public static String name(String aKey) {
    return StatCollector.translateToLocal(aKey);
  }

  public List<String> build() {
    return lines;
  }
}

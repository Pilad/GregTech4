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

  private final List<String> lines = new ArrayList<>();

  /** Free-form gray info line (shown above the structure block). */
  public GT_MultiblockTooltipBuilder addInfo(String aKey, Object... aArgs) {
    lines.add(
        EnumChatFormatting.GRAY + StatCollector.translateToLocalFormatted(aKey, aArgs));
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
            + StatCollector.translateToLocalFormatted(aKey, aArgs));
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
    lines.add(
        TAB
            + EnumChatFormatting.GRAY
            + StatCollector.translateToLocalFormatted(aKey, aArgs));
    return this;
  }

  /** Adds an indented gray note line with literal (already localized) text. */
  public GT_MultiblockTooltipBuilder addNoteRaw(String aText) {
    lines.add(TAB + EnumChatFormatting.GRAY + aText);
    return this;
  }

  /** Translates a lang key, used to pass block/machine names into {@link #addPart}. */
  public static String name(String aKey) {
    return StatCollector.translateToLocal(aKey);
  }

  public List<String> build() {
    return lines;
  }
}

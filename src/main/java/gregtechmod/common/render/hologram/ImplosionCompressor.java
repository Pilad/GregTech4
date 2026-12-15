package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Implosion Compressor: 3x3x3 casing box directly below the controller, hollow center. Edges use
 * reinforced casing (GT_Casings.REINFORCED), corners use standard casing (GT_Casings.STANDARD).
 */
public class ImplosionCompressor implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"ABA", "BBB", "ABA"},
    {"BBB", "B B", "BBB"},
    {"ABA", "BBB", "ABA"},
    {"   ", " ~ ", "   "}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'A' || c == 'B') return GregTech_API.sBlockList[0];
    return null;
  }

  @Override
  public int getMeta(char c) {
    if (c == 'B') return GT_Casings.REINFORCED.META;
    if (c == 'A') return GT_Casings.STANDARD.META;
    return 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

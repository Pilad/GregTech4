package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

/**
 * Grinder: 3x3x3 shell around the controller, water at the center. Middle layer (controller
 * level) uses reinforced casing (GT_Casings.REINFORCED), top/bottom use standard casing (GT_Casings.STANDARD).
 */
public class Grinder implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"   ", "AAA", "AAA", "AAA"},
    {" ~ ", "BBB", "BWB", "BBB"},
    {"   ", "AAA", "AAA", "AAA"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'W') return Blocks.water;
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

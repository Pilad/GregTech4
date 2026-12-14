package gregtechmod.common.render.hologram;

import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Distillation Tower: 3x3x5 shell. Layers j=0,2,4 use standard casing (meta 13), j=1,3 use
 * reinforced casing (meta 15); the center column j=1..3 is hollow.
 */
public class DistillationTower implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {" ~ ", "AAA", "AAA", "AAA"},
    {"   ", "BBB", "B B", "BBB"},
    {"   ", "AAA", "A A", "AAA"},
    {"   ", "BBB", "B B", "BBB"},
    {"   ", "AAA", "AAA", "AAA"}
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
    if (c == 'A') return 13;
    if (c == 'B') return 15;
    return 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

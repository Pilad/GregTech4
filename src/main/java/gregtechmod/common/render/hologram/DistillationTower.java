package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Distillation Tower: 3x3x5 shell. Layers j=0,2,4 use standard casing (GT_Casings.STANDARD), j=1,3 use
 * advanced casing (GT_Casings.ADVANCED); the center column j=1..3 is hollow.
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
    if (c == 'A') return GT_Casings.STANDARD.META;
    if (c == 'B') return GT_Casings.ADVANCED.META;
    return 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

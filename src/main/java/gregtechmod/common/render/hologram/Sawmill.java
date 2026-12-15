package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Sawmill: single 3x3 casing plate directly below the controller. Center uses reinforced casing
 * reinforced casing (GT_Casings.REINFORCED), the rest standard casing (GT_Casings.STANDARD).
 */
public class Sawmill implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"AAA", "ABA", "AAA"},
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

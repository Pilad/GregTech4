package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Bronze Blast Furnace: 3x4x3 bronze casing shell around the controller, air/lava column at the
 * center. Uses the back facing.
 */
public class BronzeBlastFurnace implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"CCC", "CCC", "CCC"},
    {"C~C", "C C", "CCC"},
    {"CCC", "C C", "CCC"},
    {"CCC", "C C", "CCC"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'C') return GregTech_API.sBlockList[4];
    return null;
  }

  @Override
  public int getMeta(char c) {
    return c == 'C' ? GT_Casings.STANDARD.META : 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

package gregtechmod.common.render.hologram;

import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Vacuum Freezer: 3x3x3 casing box below the controller, hollow center. The 6 face-center cells
 * use advanced casing (meta 15), the rest reinforced (meta 14).
 */
public class VacuumFreezer implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"AAA", "ABA", "AAA"},
    {"ABA", "B B", "ABA"},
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
    if (c == 'B') return 15;
    if (c == 'A') return 14;
    return 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

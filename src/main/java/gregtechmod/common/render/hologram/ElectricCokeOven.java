package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * ASCII schematic of the Electric Coke Oven. Layers are indexed bottom to top (y), rows are z,
 * characters are x. '~' marks the controller, ' ' is air, 'M' the required muffler hatch.
 *
 * <p>'1' = bottom layer cell: standard machine casing or any of Input Bus / Output Bus /
 * Maintenance / Energy Hatch. '2' = middle layer cell: standard, reinforced or advanced machine
 * casing (reinforced/advanced give a recipe time discount). '3' = top layer cell: standard machine
 * casing.
 */
public class ElectricCokeOven implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"1~1", "111", "111"},
    {"222", "2 2", "222"},
    {"333", "3M3", "333"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    switch (c) {
      case '1':
      case '2':
      case '3':
        return GregTech_API.sBlockList[0];
      default:
        return null;
    }
  }

  @Override
  public int getMeta(char c) {
    // '2' is the middle layer, which may mix casings; show the reinforced one as the default.
    return c == '2' ? GT_Casings.REINFORCED.META : GT_Casings.STANDARD.META;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

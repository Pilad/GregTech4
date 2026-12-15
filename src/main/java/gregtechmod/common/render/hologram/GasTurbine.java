package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Gas Turbine: 3x3x4 reinforced casing (GT_Casings.REINFORCED) hull behind the controller. Middle rings allow
 * Input/Output/Maintenance/Muffler hatches ('H'), the last ring is closed by a Dynamo Hatch ('D').
 * The center bore is hollow. Uses the back facing.
 */
public class GasTurbine implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"BBB", "BHB", "BHB", "BBB"},
    {"B~B", "H H", "H H", "BDB"},
    {"BBB", "BHB", "BHB", "BBB"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'B' || c == 'H') return GregTech_API.sBlockList[0];
    return null;
  }

  @Override
  public int getMeta(char c) {
    return (c == 'B' || c == 'H') ? GT_Casings.REINFORCED.META : 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

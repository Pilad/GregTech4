package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Plasma Turbine: 3x3x4 advanced casing (GT_Casings.ADVANCED) hull behind the controller. Middle rings allow
 * Input/Output/Maintenance hatches ('H'), the last ring is closed by a Dynamo Hatch ('D'). The
 * center bore is hollow. Uses the back facing.
 */
public class PlasmaTurbine implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"CCC", "CHC", "CHC", "CCC"},
    {"C~C", "H H", "H H", "CDC"},
    {"CCC", "CHC", "CHC", "CCC"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'C' || c == 'H') return GregTech_API.sBlockList[0];
    return null;
  }

  @Override
  public int getMeta(char c) {
    return (c == 'C' || c == 'H') ? GT_Casings.ADVANCED.META : 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

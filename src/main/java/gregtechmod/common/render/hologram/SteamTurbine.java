package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Steam Turbine: 3x3x4 standard casing (GT_Casings.STANDARD) hull behind the controller. Middle rings allow
 * Input/Output/Maintenance hatches ('H'), the last ring is closed by a Dynamo Hatch ('D'). The
 * center bore is hollow. Uses the back facing.
 */
public class SteamTurbine implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"AAA", "AHA", "AHA", "AAA"},
    {"A~A", "H H", "H H", "ADA"},
    {"AAA", "AHA", "AHA", "AAA"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'A' || c == 'H') return GregTech_API.sBlockList[0];
    return null;
  }

  @Override
  public int getMeta(char c) {
    return (c == 'A' || c == 'H') ? GT_Casings.STANDARD.META : 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

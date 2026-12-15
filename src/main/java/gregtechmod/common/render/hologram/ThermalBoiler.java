package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Thermal Boiler: 3x3x3 reinforced casing (GT_Casings.REINFORCED) hull behind the controller. The middle ring
 * allows Input/Output/Maintenance/OutputBus hatches ('H'); the back center may be casing or a
 * hatch. The center bore is hollow. Uses the back facing.
 */
public class ThermalBoiler implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {"BBB", "BHB", "BBB"},
    {"B~B", "H H", "BHB"},
    {"BBB", "BHB", "BBB"}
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

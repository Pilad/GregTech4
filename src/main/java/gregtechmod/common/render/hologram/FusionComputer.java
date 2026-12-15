package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;

/**
 * Fusion Reactor: coil ring ('L', meta 1) inside an advanced casing (GT_Casings.ADVANCED) hull. E/I/O mark
 * positions that accept an Energy Injector / Plasma Injector / Plasma Extractor instead of plain
 * casing. The controller forms the fourth cardinal pillar.
 */
public class FusionComputer implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {
      "               ",
      "      IAI      ",
      "    AA   AA    ",
      "   A       A   ",
      "  A         A  ",
      "  A         A  ",
      " I           I ",
      " A           A ",
      " I           I ",
      "  A         A  ",
      "  A         A  ",
      "   A       A   ",
      "    AA   AA    ",
      "      IAI      ",
      "               ",
    },
    {
      "      OAO      ",
      "    AALLLAA    ",
      "   ELLOAOLLE   ",
      "  ELEA   AELE  ",
      " ALE       ELA ",
      " ALA       ALA ",
      "OLO         OLO",
      "ALA         ALA",
      "OLO         OLO",
      " ALA       ALA ",
      " ALE       ELA ",
      "  ELEA   AELE  ",
      "   ELLO~OLLE   ",
      "    AALLLAA    ",
      "      OAO      ",
    },
    {
      "               ",
      "      IAI      ",
      "    AA   AA    ",
      "   A       A   ",
      "  A         A  ",
      "  A         A  ",
      " I           I ",
      " A           A ",
      " I           I ",
      "  A         A  ",
      "  A         A  ",
      "   A       A   ",
      "    AA   AA    ",
      "      IAI      ",
      "               ",
    },
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'A' || c == 'L' || c == 'E' || c == 'I' || c == 'O')
      return GregTech_API.sBlockList[0];
    return null;
  }

  @Override
  public int getMeta(char c) {
    if (c == 'L') return 1;
    if (c == 'A' || c == 'E' || c == 'I' || c == 'O') return GT_Casings.ADVANCED.META;
    return 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

package gregtechmod.common.render.hologram;

import gregtechmod.api.enums.GT_Casings;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

/** Blast Furnace: 3x3x4 casing shell, air/lava shaft in the middle. */
public class BlastFurnace implements IStructureDefinition {

  private static final String[][] STRUCTURE = {
    {" ~ ", "AAA", "AAA", "AAA"},
    {"   ", "AAA", "AVA", "AAA"},
    {"   ", "AAA", "AVA", "AAA"},
    {"   ", "AAA", "AAA", "AAA"}
  };

  @Override
  public String[][] getStructure() {
    return STRUCTURE;
  }

  @Override
  public Block getBlock(char c) {
    if (c == 'A') return GregTech_API.sBlockList[0];
    if (c == 'V') return Blocks.lava;
    return null;
  }

  @Override
  public int getMeta(char c) {
    return c == 'A' ? GT_Casings.STANDARD.META : 0;
  }

  @Override
  public int getMetaTileID(char c) {
    return -1;
  }
}

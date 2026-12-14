package gregtechmod.common.render;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Builds a structure hologram from an ASCII layer definition. Ported from IIA-v3
 * GT_StructureHologramBuilder.
 */
public class GT_StructureHologramBuilder {

  public interface IStructureDefinition {
    String[][] getStructure();

    Block getBlock(char c);

    int getMeta(char c);

    int getMetaTileID(char c);
  }

  public interface ICellVisitor {
    void visit(int worldX, int worldY, int worldZ, char c);
  }

  /**
   * Walks every non-empty cell of the structure definition and reports its world position. Shared
   * by the hologram renderer and the creative structure placer so both use identical coordinates.
   */
  public static void visitCells(
      int controllerX,
      int baseY,
      int controllerZ,
      ForgeDirection facing,
      IStructureDefinition definition,
      ICellVisitor visitor) {
    visitCellsInternal(controllerX, baseY, controllerZ, facing, definition, visitor, true);
  }

  /**
   * Walks every cell of the structure definition, including spaces (' ') and the controller marker
   * ('~'). Used by structure checks that must validate air cells and locate the controller.
   */
  public static void visitAllCells(
      int controllerX,
      int baseY,
      int controllerZ,
      ForgeDirection facing,
      IStructureDefinition definition,
      ICellVisitor visitor) {
    visitCellsInternal(controllerX, baseY, controllerZ, facing, definition, visitor, false);
  }

  private static void visitCellsInternal(
      int controllerX,
      int baseY,
      int controllerZ,
      ForgeDirection facing,
      IStructureDefinition definition,
      ICellVisitor visitor,
      boolean skipEmpty) {

    String[][] structure = definition.getStructure();
    if (structure == null) return;

    // Controllers of some multiblocks (sawmill, implosion compressor, vacuum freezer) face
    // straight up or down, which has no horizontal component and would collapse every offset
    // onto the controller column. Their structures are axis-aligned, so any horizontal facing works.
    if (facing.offsetX == 0 && facing.offsetZ == 0) {
      facing = ForgeDirection.NORTH;
    }

    int xDir = facing.offsetX;
    int zDir = facing.offsetZ;

    // ---- Find controller (~) position ----
    int controllerOffsetX = 0;
    int controllerOffsetY = 0;
    int controllerOffsetZ = 0;

    outer:
    for (int y = 0; y < structure.length; y++) {
      String[] layer = structure[y];
      if (layer == null) continue;
      for (int z = 0; z < layer.length; z++) {
        String row = layer[z];
        if (row == null) continue;
        for (int x = 0; x < row.length(); x++) {
          if (row.charAt(x) == '~') {
            controllerOffsetX = x;
            controllerOffsetY = y;
            controllerOffsetZ = z;
            break outer;
          }
        }
      }
    }

    // ---- Visit cells ----
    for (int y = 0; y < structure.length; y++) {
      String[] layer = structure[y];
      if (layer == null) continue;

      for (int z = 0; z < layer.length; z++) {
        String row = layer[z];
        if (row == null) continue;

        for (int x = 0; x < row.length(); x++) {

          char c = row.charAt(x);

          if (skipEmpty && (c == ' ' || c == '~')) continue;

          int offX = controllerOffsetX - x;
          int offY = y - controllerOffsetY;
          int offZ = z - controllerOffsetZ;

          int worldX = controllerX + offX * -zDir + offZ * xDir;
          int worldZ = controllerZ + offX * xDir + offZ * zDir;
          int worldY = baseY + offY;

          visitor.visit(worldX, worldY, worldZ, c);
        }
      }
    }
  }

  public static void build(
      World world,
      int controllerX,
      int baseY,
      int controllerZ,
      ForgeDirection facing,
      IStructureDefinition definition) {

    GT_HologramRenderer.clear();

    byte facingByte = (byte) facing.ordinal();

    visitCells(
        controllerX,
        baseY,
        controllerZ,
        facing,
        definition,
        new ICellVisitor() {
          @Override
          public void visit(int worldX, int worldY, int worldZ, char c) {

            // ---- special hatch symbols ----
            if ("MEITODSH".indexOf(c) >= 0) {
              GT_HologramRenderer.addSymbol(worldX, worldY, worldZ, c);
              return;
            }

            int metaTileID = definition.getMetaTileID(c);

            if (metaTileID >= 0) {
              GT_HologramRenderer.addMetaTile(worldX, worldY, worldZ, metaTileID, facingByte);
              return;
            }

            Block block = definition.getBlock(c);
            if (block == null) return;

            GT_HologramRenderer.addBlock(worldX, worldY, worldZ, block, definition.getMeta(c));
          }
        });

    GT_HologramRenderer.startTimer();
  }

  /**
   * Places the structure blocks into the world (creative build helper). Cells that already contain
   * a different non-air block are left untouched. Returns the number of blocks placed.
   */
  public static int placeStructure(
      World world,
      int controllerX,
      int baseY,
      int controllerZ,
      ForgeDirection facing,
      IStructureDefinition definition) {

    final int[] placed = {0};

    visitCells(
        controllerX,
        baseY,
        controllerZ,
        facing,
        definition,
        new ICellVisitor() {
          @Override
          public void visit(int worldX, int worldY, int worldZ, char c) {

            Block block = definition.getBlock(c);
            if (block == null) return;

            Block existing = world.getBlock(worldX, worldY, worldZ);
            if (existing != null && existing != Blocks.air && existing != block) return;

            world.setBlock(worldX, worldY, worldZ, block, definition.getMeta(c), 3);
            placed[0]++;
          }
        });

    return placed[0];
  }
}

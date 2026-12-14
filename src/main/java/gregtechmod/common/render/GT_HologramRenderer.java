package gregtechmod.common.render;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IMetaTileEntity;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.IIcon;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import org.lwjgl.opengl.GL11;

/**
 * Client-side hologram renderer. Draws translucent 0.7-scale block cubes for 30 seconds after
 * {@link #startTimer()} is called. Ported from IIA-v3 GT_HologramRenderer, adapted to GT4 API
 * (mMetaTileList + IMetaTileEntity#getTextureIcon).
 */
public class GT_HologramRenderer {

  private static final List<MetaTileRenderEntry> META_TILES = new ArrayList<>();
  private static final List<SpecialSymbol> SYMBOLS = new ArrayList<>();
  private static final List<HoloBlock> BLOCKS = new ArrayList<>();
  private static long renderEndTime = 0L;

  private static class SpecialSymbol {
    int x, y, z;
    char symbol;

    SpecialSymbol(int x, int y, int z, char symbol) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.symbol = symbol;
    }
  }

  private static class MetaTileRenderEntry {
    int x, y, z;
    int metaTileID;
    byte facing;

    MetaTileRenderEntry(int a, int b, int c, int id, byte facing) {
      x = a;
      y = b;
      z = c;
      metaTileID = id;
      this.facing = facing;
    }
  }

  private static class HoloBlock {
    int x, y, z;
    Block block;
    int meta;

    HoloBlock(int x, int y, int z, Block block, int meta) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.block = block;
      this.meta = meta;
    }
  }

  public static void addSymbol(int x, int y, int z, char symbol) {
    SYMBOLS.add(new SpecialSymbol(x, y, z, symbol));
  }

  public static void addMetaTile(int x, int y, int z, int metaTileID, byte facing) {
    META_TILES.add(new MetaTileRenderEntry(x, y, z, metaTileID, facing));
  }

  public static void clear() {
    BLOCKS.clear();
    META_TILES.clear();
    SYMBOLS.clear();
  }

  public static void addBlock(int x, int y, int z, Block block, int meta) {
    BLOCKS.add(new HoloBlock(x, y, z, block, meta));
  }

  public static void startTimer() {
    renderEndTime = System.currentTimeMillis() + gregtechmod.GT_Mod.sHologramRenderTime;
  }

  public static boolean isActive() {
    return System.currentTimeMillis() <= renderEndTime
        && (!BLOCKS.isEmpty() || !META_TILES.isEmpty() || !SYMBOLS.isEmpty());
  }

  @SubscribeEvent
  public void onRenderWorldLast(RenderWorldLastEvent event) {

    if (BLOCKS.isEmpty() && META_TILES.isEmpty() && SYMBOLS.isEmpty()) return;
    if (System.currentTimeMillis() > renderEndTime) return;

    Minecraft mc = Minecraft.getMinecraft();
    if (mc.theWorld == null || mc.thePlayer == null) return;

    double camX =
        mc.thePlayer.lastTickPosX
            + (mc.thePlayer.posX - mc.thePlayer.lastTickPosX) * event.partialTicks;
    double camY =
        mc.thePlayer.lastTickPosY
            + (mc.thePlayer.posY - mc.thePlayer.lastTickPosY) * event.partialTicks;
    double camZ =
        mc.thePlayer.lastTickPosZ
            + (mc.thePlayer.posZ - mc.thePlayer.lastTickPosZ) * event.partialTicks;

    GL11.glPushMatrix();
    GL11.glTranslated(-camX, -camY, -camZ);

    GL11.glEnable(GL11.GL_BLEND);
    GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);

    GL11.glEnable(GL11.GL_DEPTH_TEST);
    GL11.glDisable(GL11.GL_CULL_FACE);
    GL11.glDisable(GL11.GL_LIGHTING);

    OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240f, 240f);

    GL11.glColor4f(1F, 1F, 1F, 0.8F);

    mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);

    Tessellator tess = Tessellator.instance;

    for (HoloBlock hb : BLOCKS) {
      renderCube(tess, hb.block, hb.meta, hb.x, hb.y, hb.z);
    }

    for (MetaTileRenderEntry entry : META_TILES) {
      renderMetaTile(tess, entry);
    }

    GL11.glDisable(GL11.GL_TEXTURE_2D);
    GL11.glDisable(GL11.GL_LIGHTING);

    OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240F, 240F);

    for (SpecialSymbol s : SYMBOLS) {
      renderSymbolCube(tess, s.x, s.y, s.z, s.symbol);
    }

    GL11.glEnable(GL11.GL_TEXTURE_2D);

    GL11.glDepthMask(true);
    GL11.glEnable(GL11.GL_LIGHTING);
    GL11.glDisable(GL11.GL_BLEND);
    GL11.glColor4f(1F, 1F, 1F, 1F);
    GL11.glPopMatrix();
  }

  private void renderMetaTile(Tessellator tess, MetaTileRenderEntry entry) {
    if (entry.metaTileID < 0 || entry.metaTileID >= GregTech_API.mMetaTileList.length)
      return;

    IMetaTileEntity mte = GregTech_API.mMetaTileList[entry.metaTileID];
    if (mte == null) return;

    float scale = 0.7F;
    float offset = (1.0F - scale) / 2.0F;

    float minX = entry.x + offset;
    float minY = entry.y + offset;
    float minZ = entry.z + offset;
    float maxX = minX + scale;
    float maxY = minY + scale;
    float maxZ = minZ + scale;

    tess.startDrawingQuads();
    for (int side = 0; side < 6; side++) {
      IIcon icon;
      try {
        icon = mte.getTextureIcon((byte) side, entry.facing, false, false);
      } catch (Throwable t) {
        icon = null;
      }
      if (icon != null) {
        addFace(tess, icon, minX, minY, minZ, maxX, maxY, maxZ, side);
      }
    }
    tess.draw();
  }

  private void renderSymbolCube(Tessellator tess, int x, int y, int z, char symbol) {

    float r = 1F;
    float g = 1F;
    float b = 1F;

    switch (symbol) {
      case 'M':
        r = 0F;
        g = 0F;
        b = 0F;
        break;
      case 'E':
        r = 0F;
        g = 0F;
        b = 1F;
        break;
      case 'I':
        r = 0F;
        g = 1F;
        b = 0F;
        break;
      case 'O':
        r = 1F;
        g = 1F;
        b = 0F;
        break;
      case 'T':
        r = 1F;
        g = 0F;
        b = 0F;
        break;
      case 'D':
        r = 125F / 255F;
        g = 0F;
        b = 1F;
        break;
      case 'S':
        r = 0F;
        g = 1F;
        b = 1F;
        break;
      case 'H':
        r = 1F;
        g = 0.5F;
        b = 0F;
        break;
    }

    GL11.glColor4f(r, g, b, 0.8F);

    float scale = 0.7F;
    float offset = (1.0F - scale) / 2.0F;

    float minX = x + offset;
    float minY = y + offset;
    float minZ = z + offset;

    float maxX = minX + scale;
    float maxY = minY + scale;
    float maxZ = minZ + scale;

    tess.startDrawingQuads();

    for (int side = 0; side < 6; side++) {
      addColoredFace(tess, minX, minY, minZ, maxX, maxY, maxZ, side);
    }

    tess.draw();

    GL11.glColor4f(1F, 1F, 1F, 1F);
  }

  private void renderCube(Tessellator tess, Block block, int meta, int x, int y, int z) {
    if (block == null) return;

    float scale = 0.7F;
    float offset = (1.0F - scale) / 2.0F;

    float minX = x + offset;
    float minY = y + offset;
    float minZ = z + offset;
    float maxX = minX + scale;
    float maxY = minY + scale;
    float maxZ = minZ + scale;

    tess.startDrawingQuads();

    for (int side = 0; side < 6; side++) {
      IIcon icon;
      try {
        icon = block.getIcon(side, meta);
      } catch (Throwable t) {
        icon = null;
      }
      addFace(tess, icon, minX, minY, minZ, maxX, maxY, maxZ, side);
    }

    tess.draw();
  }

  private void addColoredFace(
      Tessellator tess,
      float x1,
      float y1,
      float z1,
      float x2,
      float y2,
      float z2,
      int side) {

    switch (side) {
      case 0:
        tess.addVertex(x1, y1, z2);
        tess.addVertex(x2, y1, z2);
        tess.addVertex(x2, y1, z1);
        tess.addVertex(x1, y1, z1);
        break;

      case 1:
        tess.addVertex(x1, y2, z1);
        tess.addVertex(x2, y2, z1);
        tess.addVertex(x2, y2, z2);
        tess.addVertex(x1, y2, z2);
        break;

      case 2:
        tess.addVertex(x2, y2, z1);
        tess.addVertex(x1, y2, z1);
        tess.addVertex(x1, y1, z1);
        tess.addVertex(x2, y1, z1);
        break;

      case 3:
        tess.addVertex(x1, y2, z2);
        tess.addVertex(x2, y2, z2);
        tess.addVertex(x2, y1, z2);
        tess.addVertex(x1, y1, z2);
        break;

      case 4:
        tess.addVertex(x1, y2, z1);
        tess.addVertex(x1, y2, z2);
        tess.addVertex(x1, y1, z2);
        tess.addVertex(x1, y1, z1);
        break;

      case 5:
        tess.addVertex(x2, y2, z2);
        tess.addVertex(x2, y2, z1);
        tess.addVertex(x2, y1, z1);
        tess.addVertex(x2, y1, z2);
        break;
    }
  }

  private void addFace(
      Tessellator tess,
      IIcon icon,
      float x1,
      float y1,
      float z1,
      float x2,
      float y2,
      float z2,
      int side) {

    if (icon == null) return;

    float u1 = icon.getMinU();
    float u2 = icon.getMaxU();
    float v1 = icon.getMinV();
    float v2 = icon.getMaxV();

    switch (side) {
      case 0: // DOWN (Y-)
        tess.addVertexWithUV(x1, y1, z2, u1, v2);
        tess.addVertexWithUV(x2, y1, z2, u2, v2);
        tess.addVertexWithUV(x2, y1, z1, u2, v1);
        tess.addVertexWithUV(x1, y1, z1, u1, v1);
        break;

      case 1: // UP (Y+)
        tess.addVertexWithUV(x1, y2, z1, u1, v1);
        tess.addVertexWithUV(x2, y2, z1, u2, v1);
        tess.addVertexWithUV(x2, y2, z2, u2, v2);
        tess.addVertexWithUV(x1, y2, z2, u1, v2);
        break;

      case 2: // NORTH (Z-)
        tess.addVertexWithUV(x2, y2, z1, u2, v1);
        tess.addVertexWithUV(x1, y2, z1, u1, v1);
        tess.addVertexWithUV(x1, y1, z1, u1, v2);
        tess.addVertexWithUV(x2, y1, z1, u2, v2);
        break;

      case 3: // SOUTH (Z+)
        tess.addVertexWithUV(x1, y2, z2, u1, v1);
        tess.addVertexWithUV(x2, y2, z2, u2, v1);
        tess.addVertexWithUV(x2, y1, z2, u2, v2);
        tess.addVertexWithUV(x1, y1, z2, u1, v2);
        break;

      case 4: // WEST (X-)
        tess.addVertexWithUV(x1, y2, z1, u1, v1);
        tess.addVertexWithUV(x1, y2, z2, u2, v1);
        tess.addVertexWithUV(x1, y1, z2, u2, v2);
        tess.addVertexWithUV(x1, y1, z1, u1, v2);
        break;

      case 5: // EAST (X+)
        tess.addVertexWithUV(x2, y2, z2, u2, v1);
        tess.addVertexWithUV(x2, y2, z1, u1, v1);
        tess.addVertexWithUV(x2, y1, z1, u1, v2);
        tess.addVertexWithUV(x2, y1, z2, u2, v2);
        break;
    }
  }
}

package gregtechmod.common.render;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_Utility;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import org.lwjgl.opengl.GL11;

/**
 * GT5-style cover placement/target grid. It is drawn on the clicked face and marks every side that
 * currently has a cover with an X. Clicking inside such an X targets that side (via
 * determineWrenchingSide), which is also how cover placement and the cover GUI choose a side.
 */
@SideOnly(Side.CLIENT)
public class GT_CoverHighlightHandler {

  @SubscribeEvent
  public void onDrawBlockHighlight(DrawBlockHighlightEvent event) {
    if (event.target == null
        || event.target.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) return;
    EntityPlayer player = event.player;
    World world = player.worldObj;
    int x = event.target.blockX;
    int y = event.target.blockY;
    int z = event.target.blockZ;
    TileEntity tile = world.getTileEntity(x, y, z);
    if (!(tile instanceof ICoverable)) return;
    ICoverable coverable = (ICoverable) tile;
    byte clickedSide = (byte) event.target.sideHit;
    ItemStack item = event.currentItem;

    // Holding a cover: show where covers are already installed, so the empty side can be targeted.
    if (GT_ItemStackUtil.isItemStackInIntList(item, GregTech_API.sCovers.keySet())) {
      drawGrid(event);
      return;
    }

    // Configuring a cover: empty hand + sneak, screwdriver or crowbar.
    if ((item == null && player.isSneaking())
        || GT_ItemStackUtil.isItemStackInList(item, GregTech_API.sScrewdriverList, true)
        || GT_ItemStackUtil.isItemStackInList(item, GregTech_API.sCrowbarList, true)) {
      for (byte i = 0; i < 6; i++) {
        if (coverable.getCoverIDAtSide(i) != 0) {
          drawGrid(event);
          return;
        }
      }
    }
  }

  private void drawGrid(DrawBlockHighlightEvent event) {
    EntityPlayer player = event.player;
    double px =
        player.lastTickPosX + (player.posX - player.lastTickPosX) * (double) event.partialTicks;
    double py =
        player.lastTickPosY + (player.posY - player.lastTickPosY) * (double) event.partialTicks;
    double pz =
        player.lastTickPosZ + (player.posZ - player.lastTickPosZ) * (double) event.partialTicks;
    int x = event.target.blockX;
    int y = event.target.blockY;
    int z = event.target.blockZ;
    byte targetSide = (byte) event.target.sideHit;
    TileEntity tile = player.worldObj.getTileEntity(x, y, z);
    if (!(tile instanceof ICoverable)) return;
    ICoverable coverable = (ICoverable) tile;

    GL11.glPushMatrix();
    GL11.glTranslated(-px, -py, -pz);
    GL11.glDisable(GL11.GL_TEXTURE_2D);
    GL11.glEnable(GL11.GL_BLEND);
    OpenGlHelper.glBlendFunc(770, 771, 1, 0);
    GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.5F);
    GL11.glLineWidth(2.0F);
    GL11.glBegin(GL11.GL_LINES);

    // Base 4x4 grid on the clicked face.
    faceLine(targetSide, x, y, z, 0.25F, 0.0F, 0.25F, 1.0F);
    faceLine(targetSide, x, y, z, 0.75F, 0.0F, 0.75F, 1.0F);
    faceLine(targetSide, x, y, z, 0.0F, 0.25F, 1.0F, 0.25F);
    faceLine(targetSide, x, y, z, 0.0F, 0.75F, 1.0F, 0.75F);

    for (byte coveredSide = 0; coveredSide < 6; coveredSide++) {
      if (coverable.getCoverIDAtSide(coveredSide) != 0) {
        drawCoverX(targetSide, coveredSide, x, y, z);
      }
    }
    GL11.glEnd();
    GL11.glLineWidth(1.0F);
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glDisable(GL11.GL_BLEND);
    GL11.glEnable(GL11.GL_TEXTURE_2D);
    GL11.glPopMatrix();
  }

  private void drawCoverX(byte targetSide, byte coveredSide, int x, int y, int z) {
    if (coveredSide == targetSide) {
      faceLine(targetSide, x, y, z, 0.25F, 0.25F, 0.75F, 0.75F);
      faceLine(targetSide, x, y, z, 0.25F, 0.75F, 0.75F, 0.25F);
      return;
    }
    if (coveredSide == GT_Utility.getOppositeSide(targetSide)) {
      faceLine(targetSide, x, y, z, 0.0F, 0.0F, 0.25F, 0.25F);
      faceLine(targetSide, x, y, z, 0.0F, 0.25F, 0.25F, 0.0F);
      faceLine(targetSide, x, y, z, 0.75F, 0.0F, 1.0F, 0.25F);
      faceLine(targetSide, x, y, z, 0.75F, 0.25F, 1.0F, 0.0F);
      faceLine(targetSide, x, y, z, 0.0F, 0.75F, 0.25F, 1.0F);
      faceLine(targetSide, x, y, z, 0.0F, 1.0F, 0.25F, 0.75F);
      faceLine(targetSide, x, y, z, 0.75F, 0.75F, 1.0F, 1.0F);
      faceLine(targetSide, x, y, z, 0.75F, 1.0F, 1.0F, 0.75F);
      return;
    }
    int edge = edgeForSide(targetSide, coveredSide);
    switch (edge) {
      case 0: // u = 0
        faceLine(targetSide, x, y, z, 0.0F, 0.25F, 0.25F, 0.75F);
        faceLine(targetSide, x, y, z, 0.0F, 0.75F, 0.25F, 0.25F);
        break;
      case 1: // u = 1
        faceLine(targetSide, x, y, z, 0.75F, 0.25F, 1.0F, 0.75F);
        faceLine(targetSide, x, y, z, 0.75F, 0.75F, 1.0F, 0.25F);
        break;
      case 2: // v = 0
        faceLine(targetSide, x, y, z, 0.25F, 0.0F, 0.75F, 0.25F);
        faceLine(targetSide, x, y, z, 0.25F, 0.25F, 0.75F, 0.0F);
        break;
      case 3: // v = 1
        faceLine(targetSide, x, y, z, 0.25F, 0.75F, 0.75F, 1.0F);
        faceLine(targetSide, x, y, z, 0.25F, 1.0F, 0.75F, 0.75F);
        break;
      default:
        break;
    }
  }

  private int edgeForSide(byte targetSide, byte coveredSide) {
    if (sideAtFacePoint(targetSide, 0.125F, 0.5F) == coveredSide) return 0;
    if (sideAtFacePoint(targetSide, 0.875F, 0.5F) == coveredSide) return 1;
    if (sideAtFacePoint(targetSide, 0.5F, 0.125F) == coveredSide) return 2;
    if (sideAtFacePoint(targetSide, 0.5F, 0.875F) == coveredSide) return 3;
    return -1;
  }

  private byte sideAtFacePoint(byte targetSide, float u, float v) {
    float px = 0.5F, py = 0.5F, pz = 0.5F;
    switch (targetSide) {
      case 0:
      case 1:
        px = u;
        pz = v;
        break;
      case 2:
      case 3:
        px = u;
        py = v;
        break;
      default:
        pz = u;
        py = v;
        break;
    }
    return GT_Utility.determineWrenchingSide(targetSide, px, py, pz);
  }

  private void faceLine(
      byte side,
      int x,
      int y,
      int z,
      float u1,
      float v1,
      float u2,
      float v2) {
    addFaceVertex(side, x, y, z, u1, v1);
    addFaceVertex(side, x, y, z, u2, v2);
  }

  private void addFaceVertex(byte side, int x, int y, int z, float u, float v) {
    switch (side) {
      case 0:
        GL11.glVertex3d(x + u, y - 0.001D, z + v);
        break;
      case 1:
        GL11.glVertex3d(x + u, y + 1.001D, z + v);
        break;
      case 2:
        GL11.glVertex3d(x + u, y + v, z - 0.001D);
        break;
      case 3:
        GL11.glVertex3d(x + u, y + v, z + 1.001D);
        break;
      case 4:
        GL11.glVertex3d(x - 0.001D, y + v, z + u);
        break;
      case 5:
        GL11.glVertex3d(x + 1.001D, y + v, z + u);
        break;
      default:
        break;
    }
  }
}

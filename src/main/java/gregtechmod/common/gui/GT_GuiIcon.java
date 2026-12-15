package gregtechmod.common.gui;

import gregtechmod.api.GregTech_API;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;

/** Button/icon atlas coordinates copied from GT5's GuiButtons.png. */
public enum GT_GuiIcon {
  BUTTON_NORMAL(0, 0, 0),
  BUTTON_DOWN(0, 32, 0),
  BUTTON_HIGHLIGHT(0, 32 * 2, 0),
  BUTTON_HIGHLIGHT_DOWN(0, 32 * 3, 0),
  BUTTON_DISABLED(0, 32 * 4, 0),

  DISABLE(0, 0, 32),
  REDSTONE_OFF(0, 32, 32),
  REDSTONE_ON(0, 32 * 2, 32),
  CHECKMARK(0, 32 * 3, 32),
  CROSS(0, 32 * 4, 32),
  WHITELIST(0, 32 * 5, 32),
  BLACKLIST(0, 32 * 6, 32),
  PROGRESS(0, 32 * 7, 32),

  EXPORT(0, 0, 32 * 2),
  IMPORT(0, 32, 32 * 2),
  ALLOW_INPUT(0, 32 * 2, 32 * 2),
  BLOCK_INPUT(0, 32 * 3, 32 * 2);

  private static final int T_SIZE = 256;
  private static final ResourceLocation TEXTURE =
      new ResourceLocation(GregTech_API.GUI_PATH + "GuiButtons.png");

  public final int x, y, width, height;

  GT_GuiIcon(int texID, int x, int y) {
    this(x, y, 32, 32);
  }

  GT_GuiIcon(int x, int y, int width, int height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }

  public static void render(
      GT_GuiIcon icon, double x, double y, double width, double height, double zLevel) {
    Tessellator tess = Tessellator.instance;
    Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE);
    tess.startDrawingQuads();
    double minU = (double) icon.x / T_SIZE;
    double maxU = (double) (icon.x + icon.width) / T_SIZE;
    double minV = (double) icon.y / T_SIZE;
    double maxV = (double) (icon.y + icon.height) / T_SIZE;
    tess.addVertexWithUV(x, y + height, zLevel, minU, maxV);
    tess.addVertexWithUV(x + width, y + height, zLevel, maxU, maxV);
    tess.addVertexWithUV(x + width, y, zLevel, maxU, minV);
    tess.addVertexWithUV(x, y, zLevel, minU, minV);
    tess.draw();
  }
}

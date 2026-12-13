package gregtechmod.api.gui;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.common.render.GTRenderHelper;
import java.util.Collections;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemDye;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

/**
 * NEVER INCLUDE THIS FILE IN YOUR MOD!!!
 *
 * <p>The GUI-Container I use for all my MetaTileEntities
 */
public class GT_GUIContainerMetaTile_Machine extends GT_GUIContainer {

  private static final ResourceLocation mPowerButtonTexture =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power.png");
  private static final ResourceLocation mPowerButtonOverlayRed =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Overlay_Red.png");
  private static final ResourceLocation mPowerButtonOverlayYellow =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Overlay_Yellow.png");
  private static final ResourceLocation mPowerButtonOverlayGreen =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Overlay_Green.png");
  private static final ResourceLocation mPowerButtonBigTexture =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Big.png");
  private static final ResourceLocation mPowerButtonBigOverlayRed =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Big_Overlay_Red.png");
  private static final ResourceLocation mPowerButtonBigOverlayYellow =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Big_Overlay_Yellow.png");
  private static final ResourceLocation mPowerButtonBigOverlayGreen =
      new ResourceLocation(GregTech_API.GUI_PATH + "overlays/Button_Power_Big_Overlay_Green.png");

  public final GT_ContainerMetaTile_Machine mContainer;

  private int mPowerButtonX = -1;
  private int mPowerButtonY = -1;
  private int mPowerButtonSize = 16;

  public GT_GUIContainerMetaTile_Machine(
      GT_ContainerMetaTile_Machine aContainer, String aGUIbackground) {
    super(aContainer, aGUIbackground);
    mContainer = aContainer;
  }

  public GT_GUIContainerMetaTile_Machine(
      InventoryPlayer aInventoryPlayer, IGregTechTileEntity aTileEntity, String aGUIbackground) {
    this(new GT_ContainerMetaTile_Machine(aInventoryPlayer, aTileEntity), aGUIbackground);
  }

  @Override
  protected void drawGuiContainerBackgroundLayer(float par1, int par2, int par3) {
    super.drawGuiContainerBackgroundLayer(par1, par2, par3);
    if (GregTech_API.sColoredGUI && mContainer != null && mContainer.mTileEntity != null) {
      int tColor = mContainer.mTileEntity.getColorization() & 15;
      if (tColor >= 0 && tColor < ItemDye.field_150922_c.length) {
        tColor = ItemDye.field_150922_c[tColor];
        GL11.glColor4f(
            ((tColor >> 16) & 255) / 255.0F,
            ((tColor >> 8) & 255) / 255.0F,
            (tColor & 255) / 255.0F,
            1.0F);
      } else GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    } else GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
  }

  /**
   * Draws the multiblock power button (16x16) at the given GUI-relative position, with a status
   * overlay: red = structure incomplete or machine stopped, yellow = enabled and waiting, green =
   * running. Call at the end of drawGuiContainerBackgroundLayer with the GUI's top-left screen
   * position.
   */
  protected void drawPowerButton(int x, int y, int aButtonX, int aButtonY) {
    drawPowerButton(x, y, aButtonX, aButtonY, false);
  }

  /** Same as {@link #drawPowerButton} but uses the 18x18 button variant. */
  protected void drawPowerButtonBig(int x, int y, int aButtonX, int aButtonY) {
    drawPowerButton(x, y, aButtonX, aButtonY, true);
  }

  private void drawPowerButton(int x, int y, int aButtonX, int aButtonY, boolean aBig) {
    if (mContainer == null) return;
    boolean tRunning =
        mContainer.mStructComplete.get()
            && mContainer.mAllowedToWork.get()
            && mContainer.mProgressTime.get() > 0;
    boolean tEnabled = mContainer.mStructComplete.get() && mContainer.mAllowedToWork.get();
    ResourceLocation tButton;
    ResourceLocation tOverlay;
    int tSize;
    if (aBig) {
      tButton = mPowerButtonBigTexture;
      tOverlay = tRunning ? mPowerButtonBigOverlayGreen : tEnabled ? mPowerButtonBigOverlayYellow : mPowerButtonBigOverlayRed;
      tSize = 18;
    } else {
      tButton = mPowerButtonTexture;
      tOverlay = tRunning ? mPowerButtonOverlayGreen : tEnabled ? mPowerButtonOverlayYellow : mPowerButtonOverlayRed;
      tSize = 16;
    }

    /*
     * The button textures are standalone images, so they must be drawn with 0..1 UVs.
     * Gui#drawTexturedModalRect assumes a 256x256 sheet and would only stretch a single pixel.
     */
    GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT);
    GL11.glPushMatrix();
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(GL11.GL_BLEND);
    GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
    GL11.glDisable(GL11.GL_LIGHTING);

    mPowerButtonX = x + aButtonX;
    mPowerButtonY = y + aButtonY;
    mPowerButtonSize = tSize;

    GTRenderHelper.bindTexture(tButton);
    GTRenderHelper.drawQuad(x + aButtonX, y + aButtonY, zLevel, tSize, tSize, 0.0F, 1.0F, 0.0F, 1.0F);
    GTRenderHelper.bindTexture(tOverlay);
    GTRenderHelper.drawQuad(x + aButtonX, y + aButtonY, zLevel, tSize, tSize, 0.0F, 1.0F, 0.0F, 1.0F);

    GL11.glPopMatrix();
    GL11.glPopAttrib();
  }

  @Override
  protected void drawTooltips(int posX, int posY) {
    super.drawTooltips(posX, posY);
    if (mContainer == null
        || mPowerButtonX < 0
        || posX < mPowerButtonX
        || posX >= mPowerButtonX + mPowerButtonSize
        || posY < mPowerButtonY
        || posY >= mPowerButtonY + mPowerButtonSize) return;

    String tKey;
    EnumChatFormatting tColor;
    if (!mContainer.mStructComplete.get() || !mContainer.mAllowedToWork.get()) {
      tKey = "metatileentity.disabled";
      tColor = EnumChatFormatting.RED;
    } else if (mContainer.mProgressTime.get() > 0) {
      tKey = "metatileentity.enabled";
      tColor = EnumChatFormatting.GREEN;
    } else {
      tKey = "metatileentity.status.waiting";
      tColor = EnumChatFormatting.GOLD;
    }
    func_146283_a(
        Collections.singletonList(tColor + StatCollector.translateToLocal(tKey)), posX, posY);
  }
}

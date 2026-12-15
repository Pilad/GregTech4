package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.util.GT_CoverBehavior;
import gregtechmod.common.network.GT_NetworkHandler;
import gregtechmod.common.network.packet.GT_CoverDataPacket;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

/** Base for GT5-style cover configuration screens. */
@SideOnly(Side.CLIENT)
public abstract class GT_GUICover extends GuiScreen {
  protected static final int START_X = 10;
  protected static final int START_Y = 25;
  protected static final int SPACE_X = 18;
  protected static final int SPACE_Y = 18;
  protected static final ResourceLocation BACKGROUND =
      new ResourceLocation(GregTech_API.GUI_PATH + "GuiCover.png");

  protected final ICoverable tile;
  protected final byte side;
  protected final int coverID;
  protected final GT_CoverBehavior cover;
  protected int coverData;
  protected int pendingData = Integer.MIN_VALUE;
  protected final int guiWidth = 176;
  protected final int guiHeight = 107;
  protected int guiLeft;
  protected int guiTop;
  protected final String header;

  protected GT_GUICover(ICoverable aTile, byte aSide) {
    tile = aTile;
    side = aSide;
    coverID = aTile.getCoverIDAtSide(aSide);
    cover = aTile.getCoverBehaviorAtSide(aSide);
    coverData = aTile.getCoverDataAtSide(aSide);
    ItemStack stack = aTile.getCoverItemAtSide(aSide);
    header = stack == null ? translate("cover.gui.label.cover") : stack.getDisplayName();
  }

  @Override
  public void initGui() {
    guiLeft = (width - guiWidth) / 2;
    guiTop = (height - guiHeight) / 2;
    buttonList.clear();
    onInitGui();
  }

  @Override
  public boolean doesGuiPauseGame() {
    return false;
  }

  protected abstract void onInitGui();

  protected abstract void buttonClicked(GuiButton button);

  @Override
  protected void actionPerformed(GuiButton button) {
    buttonClicked(button);
  }

  @Override
  public void drawScreen(int mouseX, int mouseY, float partialTicks) {
    drawDefaultBackground();
    mc.renderEngine.bindTexture(BACKGROUND);
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    drawTexturedModalRect(guiLeft, guiTop, 0, 0, guiWidth, guiHeight);
    super.drawScreen(mouseX, mouseY, partialTicks);
    GL11.glPushMatrix();
    GL11.glTranslatef(guiLeft, guiTop, 0.0F);
    drawExtras(mouseX, mouseY, partialTicks);
    GL11.glPopMatrix();
    drawButtonTooltips(mouseX, mouseY);
  }

  private void drawButtonTooltips(int mouseX, int mouseY) {
    for (Object object : buttonList) {
      if (!(object instanceof GT_GuiIconButton)) continue;
      GT_GuiIconButton button = (GT_GuiIconButton) object;
      if (mouseX < button.xPosition
          || mouseY < button.yPosition
          || mouseX >= button.xPosition + button.width
          || mouseY >= button.yPosition + button.height) continue;
      String[] tooltip = button.getTooltipText();
      if (tooltip == null || tooltip.length == 0) return;
      List<String> lines = new ArrayList<>();
      for (String line : tooltip) lines.add(StatCollector.translateToLocal(line));
      func_146283_a(lines, mouseX, mouseY);
      return;
    }
  }

  @Override
  public void updateScreen() {
    super.updateScreen();
    int actual = tile.getCoverDataAtSide(side);
    if (pendingData != Integer.MIN_VALUE) {
      if (actual == pendingData) pendingData = Integer.MIN_VALUE;
      return;
    }
    if (actual != coverData) {
      coverData = actual;
      buttonList.clear();
      onInitGui();
    }
  }

  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    fontRendererObj.drawString(header, 25, 9, GT_Colors.DARK_TEXT);
  }

  protected void sendData(int newData) {
    coverData = newData;
    pendingData = newData;
    GT_NetworkHandler.GENERIC_CHANNEL.sendToServer(
        new GT_CoverDataPacket(
            ((net.minecraft.tileentity.TileEntity) tile).xCoord,
            (short) ((net.minecraft.tileentity.TileEntity) tile).yCoord,
            ((net.minecraft.tileentity.TileEntity) tile).zCoord,
            side,
            coverID,
            coverData));
  }

  protected String translate(String key) {
    return StatCollector.translateToLocal(key);
  }

  protected String translate(String key, Object... args) {
    return StatCollector.translateToLocalFormatted(key, args);
  }
}

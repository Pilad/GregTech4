package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.util.GT_CoverBehavior;
import gregtechmod.common.network.GT_NetworkHandler;
import gregtechmod.common.network.packet.GT_CoverDataPacket;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

/**
 * Generic cover configuration screen. It is intentionally simple: covers with a fixed number of
 * modes get Previous/Next buttons, while covers with free numeric data (wireless channel) get a
 * text field and an Apply button.
 */
@SideOnly(Side.CLIENT)
public class GT_GUICoverConfig extends GuiScreen {
  private final ICoverable tile;
  private final byte side;
  private final GT_CoverBehavior cover;
  private final int coverID;
  private final int modeCount;
  private int coverData;
  private GuiTextField field;

  public GT_GUICoverConfig(ICoverable aTile, byte aSide) {
    this.tile = aTile;
    this.side = aSide;
    this.coverID = aTile.getCoverIDAtSide(aSide);
    this.cover = aTile.getCoverBehaviorAtSide(aSide);
    this.coverData = aTile.getCoverDataAtSide(aSide);
    this.modeCount =
        cover == null ? 1 : cover.getCoverGUIModeCount(aSide, coverID, coverData, aTile);
  }

  @Override
  public boolean doesGuiPauseGame() {
    return false;
  }

  @Override
  public void initGui() {
    buttonList.clear();
    int cx = width / 2;
    int y = height / 2 + 34;
    if (modeCount > 1) {
      buttonList.add(
          new GuiButton(0, cx - 110, y, 60, 20, StatCollector.translateToLocal("cover.gui.label.previous")));
      buttonList.add(
          new GuiButton(1, cx + 50, y, 60, 20, StatCollector.translateToLocal("cover.gui.label.next")));
    } else if (modeCount < 0) {
      field = new GuiTextField(fontRendererObj, cx - 50, height / 2, 100, 18);
      field.setMaxStringLength(11);
      field.setText(String.valueOf(coverData));
      field.setFocused(true);
      buttonList.add(
          new GuiButton(2, cx - 40, y, 80, 20, StatCollector.translateToLocal("cover.gui.label.apply")));
    }
    buttonList.add(
        new GuiButton(
            3,
            cx - 30,
            height / 2 + 62,
            60,
            20,
            StatCollector.translateToLocal("cover.gui.label.close")));
  }

  private String displayName() {
    ItemStack stack = tile.getCoverItemAtSide(side);
    return stack == null
        ? StatCollector.translateToLocal("cover.gui.label.cover")
        : stack.getDisplayName();
  }

  @Override
  public void drawScreen(int mouseX, int mouseY, float partialTicks) {
    drawDefaultBackground();
    super.drawScreen(mouseX, mouseY, partialTicks);
    drawCenteredString(fontRendererObj, displayName(), width / 2, height / 2 - 72, GT_Colors.WHITE);
    String mode =
        modeCount > 1
            ? StatCollector.translateToLocalFormatted("cover.gui.label.mode", coverData)
            : modeCount < 0
                ? StatCollector.translateToLocal("cover.gui.label.channel_value")
                : StatCollector.translateToLocalFormatted("cover.gui.label.value", coverData);
    drawCenteredString(fontRendererObj, mode, width / 2, height / 2 - 52, GT_Colors.LIGHT_GRAY);
    if (cover != null) {
      String description = cover.getDescription(side, coverID, coverData, tile);
      if (description != null && !description.isEmpty()) {
        drawCenteredString(
            fontRendererObj, description, width / 2, height / 2 - 34, GT_Colors.GRAY);
      }
    }
    if (field != null) field.drawTextBox();
  }

  @Override
  protected void actionPerformed(GuiButton button) {
    if (button.id == 0 || button.id == 1) {
      if (modeCount > 1) {
        coverData =
            (coverData + (button.id == 1 ? 1 : modeCount - 1)) % modeCount;
        sendData();
      }
    } else if (button.id == 2) {
      try {
        coverData = Integer.parseInt(field.getText().trim());
        sendData();
      } catch (NumberFormatException ignored) {
      }
    } else if (button.id == 3) {
      mc.displayGuiScreen(null);
    }
  }

  @Override
  protected void keyTyped(char typedChar, int keyCode) {
    if (field != null && field.textboxKeyTyped(typedChar, keyCode)) return;
    super.keyTyped(typedChar, keyCode);
  }

  @Override
  protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
    super.mouseClicked(mouseX, mouseY, mouseButton);
    if (field != null) field.mouseClicked(mouseX, mouseY, mouseButton);
  }

  @Override
  public void updateScreen() {
    super.updateScreen();
    if (field != null) field.updateCursorCounter();
  }

  private void sendData() {
    GT_NetworkHandler.GENERIC_CHANNEL.sendToServer(
        new GT_CoverDataPacket(
            tile.getXCoord(), (short) tile.getYCoord(), tile.getZCoord(), side, coverID, coverData));
  }
}

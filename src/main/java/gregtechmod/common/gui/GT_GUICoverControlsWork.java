package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style GUI for the 3-mode GT4 Redstone Machine Controller. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverControlsWork extends GT_GUICover {

  public GT_GUICoverControlsWork(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    int x = guiLeft + START_X;
    int y = guiTop + START_Y;
    buttonList.add(
        new GT_GuiIconButton(0, x, y, GT_GuiIcon.REDSTONE_ON)
            .setTooltipText("cover.gui.tooltip.enable_with_redstone"));
    buttonList.add(
        new GT_GuiIconButton(1, x, y + SPACE_Y, GT_GuiIcon.REDSTONE_OFF)
            .setTooltipText("cover.gui.tooltip.disable_with_redstone"));
    buttonList.add(
        new GT_GuiIconButton(2, x, y + 2 * SPACE_Y, GT_GuiIcon.CROSS)
            .setTooltipText("cover.gui.tooltip.disable_machine"));
    updateButtons();
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate("cover.gui.label.enable_with_redstone"),
        START_X + 2 * SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.disable_with_redstone"),
        START_X + 2 * SPACE_X,
        4 + START_Y + SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.disable_machine"),
        START_X + 2 * SPACE_X,
        4 + START_Y + 2 * SPACE_Y,
        GT_Colors.DARK_GRAY);
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    if (!button.enabled) return;
    sendData(button.id);
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      GuiButton button = (GuiButton) o;
      button.enabled = button.id != coverData;
    }
  }
}

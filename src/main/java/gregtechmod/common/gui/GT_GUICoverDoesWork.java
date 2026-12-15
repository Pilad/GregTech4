package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style GUI for Active Machine Detector (DoesWork). */
@SideOnly(Side.CLIENT)
public class GT_GUICoverDoesWork extends GT_GUICover {

  public GT_GUICoverDoesWork(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    int x = guiLeft + START_X;
    int y = guiTop + START_Y;
    buttonList.add(
        new GT_GuiIconButton(0, x, y, GT_GuiIcon.PROGRESS)
            .setTooltipText("cover.gui.tooltip.progress"));
    buttonList.add(
        new GT_GuiIconButton(1, x + SPACE_X, y, GT_GuiIcon.CHECKMARK)
            .setTooltipText("cover.gui.tooltip.ready"));
    buttonList.add(
        new GT_GuiIconCheckButton(
            2, x, y + SPACE_Y, GT_GuiIcon.REDSTONE_ON, GT_GuiIcon.REDSTONE_OFF)
            .setTooltipText("cover.gui.tooltip.invert"));
    updateButtons();
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate(
            (coverData & 0x2) > 0
                ? "cover.gui.label.machine_idle"
                : "cover.gui.label.recipe_progress"),
        START_X + 3 * SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate(
            (coverData & 0x1) > 0
                ? "cover.gui.label.inverted"
                : "cover.gui.label.normal"),
        START_X + 3 * SPACE_X,
        4 + START_Y + SPACE_Y,
        GT_Colors.DARK_GRAY);
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    if (!getClickable(button.id)) return;
    int newData = coverData;
    if (button.id == 0) newData = coverData & ~0x2;
    else if (button.id == 1) newData = coverData | 0x2;
    else if (button.id == 2) newData = coverData ^ 0x1;
    sendData(newData);
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      GuiButton button = (GuiButton) o;
      if (button.id == 2) {
        ((GT_GuiIconCheckButton) button).setChecked((coverData & 0x1) > 0);
      } else {
        button.enabled = getClickable(button.id);
      }
    }
  }

  private boolean getClickable(int id) {
    switch (id) {
      case 0:
        return (coverData & 0x2) > 0;
      case 1:
        return (coverData & 0x2) == 0;
      case 2:
        return true;
      default:
        return false;
    }
  }
}

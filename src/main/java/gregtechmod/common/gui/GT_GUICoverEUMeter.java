package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style Energy Meter GUI, mapping the GT4 meter functions plus inversion. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverEUMeter extends GT_GUICover {
  private static final int[] MODE_VALUES = {0, 2, 6, 8, 10, 4, 12};
  private static final int INVERT_BUTTON_ID = MODE_VALUES.length;

  public GT_GUICoverEUMeter(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    int x = guiLeft + START_X;
    int y = guiTop + START_Y;
    addModeButton(0, x, y + SPACE_Y, "cover.gui.tooltip.universal");
    addModeButton(1, x, y, "cover.gui.tooltip.eu");
    addModeButton(2, x, y + 2 * SPACE_Y, "cover.gui.tooltip.steam");
    addModeButton(3, x + 4 * SPACE_X, y + SPACE_Y, "cover.gui.tooltip.avg_input");
    addModeButton(4, x + 4 * SPACE_X, y + 2 * SPACE_Y, "cover.gui.tooltip.avg_output");
    addModeButton(5, x + 4 * SPACE_X, y, "cover.gui.tooltip.rf");
    addModeButton(6, x + 4 * SPACE_X, y + 3 * SPACE_Y, "cover.gui.tooltip.eu_including_batteries");
    buttonList.add(
        new GT_GuiIconCheckButton(
            INVERT_BUTTON_ID,
            x,
            y + 3 * SPACE_Y + 4,
            GT_GuiIcon.REDSTONE_ON,
            GT_GuiIcon.REDSTONE_OFF)
            .setTooltipText("cover.gui.tooltip.invert"));
    updateButtons();
  }

  private void addModeButton(int id, int x, int y, String tooltipKey) {
    buttonList.add(
        new GT_GuiIconCheckButton(id, x, y, GT_GuiIcon.CHECKMARK, null)
            .setTooltipText(tooltipKey));
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate("cover.gui.label.int_eu"),
        START_X + SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.universal"),
        START_X + SPACE_X,
        4 + START_Y + SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.steam"),
        START_X + SPACE_X,
        4 + START_Y + 2 * SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.avg_input"),
        START_X + 5 * SPACE_X,
        4 + START_Y + SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.avg_output"),
        START_X + 5 * SPACE_X,
        4 + START_Y + 2 * SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.rf_storage"),
        START_X + 5 * SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.eu_including_batteries"),
        START_X + 5 * SPACE_X,
        4 + START_Y + 3 * SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate(
            (coverData & 0x1) > 0
                ? "cover.gui.label.inverted"
                : "cover.gui.label.normal"),
        START_X + SPACE_X,
        8 + START_Y + 3 * SPACE_Y,
        GT_Colors.DARK_GRAY);
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    if (button.id == INVERT_BUTTON_ID) {
      sendData(coverData ^ 0x1);
    } else if (button.id >= 0 && button.id < MODE_VALUES.length) {
      int value = MODE_VALUES[button.id] + (coverData & 0x1);
      sendData(value);
    }
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      GuiButton button = (GuiButton) o;
      if (!(button instanceof GT_GuiIconCheckButton)) continue;
      GT_GuiIconCheckButton check = (GT_GuiIconCheckButton) button;
      if (button.id == INVERT_BUTTON_ID) check.setChecked((coverData & 0x1) > 0);
      else if (button.id >= 0 && button.id < MODE_VALUES.length)
        check.setChecked((coverData & ~0x1) == MODE_VALUES[button.id]);
    }
  }
}

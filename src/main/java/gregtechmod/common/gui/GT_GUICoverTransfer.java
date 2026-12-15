package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style GUI for Conveyor, Pump and Item Transport Valve covers. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverTransfer extends GT_GUICover {

  public GT_GUICoverTransfer(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    int x = guiLeft + START_X;
    int y = guiTop + START_Y;
    buttonList.add(
        new GT_GuiIconButton(0, x, y, GT_GuiIcon.EXPORT)
            .setTooltipText("cover.gui.tooltip.export"));
    buttonList.add(
        new GT_GuiIconButton(1, x + SPACE_X, y, GT_GuiIcon.IMPORT)
            .setTooltipText("cover.gui.tooltip.import"));
    buttonList.add(
        new GT_GuiIconButton(2, x, y + SPACE_Y, GT_GuiIcon.CHECKMARK)
            .setTooltipText("cover.gui.tooltip.ignore_condition"));
    buttonList.add(
        new GT_GuiIconButton(3, x + SPACE_X, y + SPACE_Y, GT_GuiIcon.REDSTONE_ON)
            .setTooltipText("cover.gui.tooltip.conditional"));
    buttonList.add(
        new GT_GuiIconButton(4, x + 2 * SPACE_X, y + SPACE_Y, GT_GuiIcon.REDSTONE_OFF)
            .setTooltipText("cover.gui.tooltip.invert_condition"));
    buttonList.add(
        new GT_GuiIconButton(5, x, y + 2 * SPACE_Y, GT_GuiIcon.ALLOW_INPUT)
            .setTooltipText("cover.gui.tooltip.allow_input"));
    buttonList.add(
        new GT_GuiIconButton(6, x + SPACE_X, y + 2 * SPACE_Y, GT_GuiIcon.BLOCK_INPUT)
            .setTooltipText("cover.gui.tooltip.block_input"));
    updateButtons();
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate("cover.gui.label.import_export"),
        START_X + 3 * SPACE_X,
        3 + START_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.conditional"),
        START_X + 3 * SPACE_X,
        3 + START_Y + SPACE_Y,
        GT_Colors.DARK_GRAY);
    fontRendererObj.drawString(
        translate("cover.gui.label.enable_input"),
        START_X + 3 * SPACE_X,
        3 + START_Y + 2 * SPACE_Y,
        GT_Colors.DARK_GRAY);
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    if (!getClickable(button.id)) return;
    int newData = getNewCoverVariable(button.id);
    sendData(newData);
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      GuiButton button = (GuiButton) o;
      button.enabled = getClickable(button.id);
    }
  }

  private int getNewCoverVariable(int id) {
    switch (id) {
      case 0:
        return coverData & ~0x1;
      case 1:
        return coverData | 0x1;
      case 2:
        if (coverData > 5) return 0x6 | (coverData & ~0xE);
        return coverData & ~0xE;
      case 3:
        if (coverData > 5) return 0x8 | (coverData & ~0xE);
        return 0x2 | (coverData & ~0xE);
      case 4:
        if (coverData > 5) return 0xA | (coverData & ~0xE);
        return 0x4 | (coverData & ~0xE);
      case 5:
        if (coverData <= 5) return coverData + 6;
        break;
      case 6:
        if (coverData > 5) return coverData - 6;
        break;
      default:
        break;
    }
    return coverData;
  }

  private boolean getClickable(int id) {
    if (coverData < 0 || coverData > 11) return false;
    switch (id) {
      case 0:
      case 1:
        return (coverData & 0x1) != id;
      case 2:
        return (coverData % 6) >= 2;
      case 3:
        return (coverData % 6) < 2 || (coverData % 6) >= 4;
      case 4:
        return (coverData % 6) < 4;
      case 5:
        return coverData < 6;
      case 6:
        return coverData >= 6;
      default:
        return false;
    }
  }
}

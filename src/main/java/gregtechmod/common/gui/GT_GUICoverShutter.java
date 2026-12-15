package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style four-mode Shutter GUI. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverShutter extends GT_GUICover {
  private static final String[] LABELS = {
    "Open if work enabled",
    "Open if work disabled",
    "Only Output allowed",
    "Only Input allowed"
  };

  public GT_GUICoverShutter(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    for (int i = 0; i < 4; i++) {
      buttonList.add(
          new GT_GuiIconCheckButton(
              i,
              guiLeft + START_X,
              guiTop + START_Y + i * SPACE_Y,
              GT_GuiIcon.CHECKMARK,
              null)
              .setTooltipText("cover.gui.tooltip.shutter_" + shutterKey(i)));
    }
    updateButtons();
  }

  private String shutterKey(int index) {
    switch (index) {
      case 0:
        return "work";
      case 1:
        return "no_work";
      case 2:
        return "output";
      default:
        return "input";
    }
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    for (int i = 0; i < 4; i++) {
      fontRendererObj.drawString(
          LABELS[i], START_X + SPACE_X + 3, 4 + START_Y + i * SPACE_Y, GT_Colors.DARK_GRAY);
    }
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    if (button.id == coverData) return;
    sendData(button.id);
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      if (o instanceof GT_GuiIconCheckButton) {
        GT_GuiIconCheckButton button = (GT_GuiIconCheckButton) o;
        button.setChecked(button.id == coverData);
      }
    }
  }
}

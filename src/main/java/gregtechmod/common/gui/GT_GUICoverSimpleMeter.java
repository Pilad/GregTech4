package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiButton;

/** GT5-style GUI for the two-mode GT4 Item and Liquid detectors. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverSimpleMeter extends GT_GUICover {

  public GT_GUICoverSimpleMeter(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    buttonList.add(
        new GT_GuiIconCheckButton(
            0,
            guiLeft + START_X,
            guiTop + START_Y,
            GT_GuiIcon.REDSTONE_ON,
            GT_GuiIcon.REDSTONE_OFF)
            .setTooltipText("cover.gui.tooltip.invert"));
    updateButtons();
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate(
            coverData == 0
                ? "cover.gui.label.normal"
                : "cover.gui.label.inverted"),
        START_X + SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
  }

  @Override
  protected void buttonClicked(GuiButton button) {
    sendData(coverData == 0 ? 1 : 0);
    updateButtons();
  }

  private void updateButtons() {
    for (Object o : buttonList) {
      if (o instanceof GT_GuiIconCheckButton) {
        ((GT_GuiIconCheckButton) o).setChecked(coverData != 0);
      }
    }
  }
}

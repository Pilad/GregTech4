package gregtechmod.common.gui;

import gregtechmod.api.util.GT_Colors;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.ICoverable;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

/** GT5-style wireless cover frequency GUI. */
@SideOnly(Side.CLIENT)
public class GT_GUICoverWireless extends GT_GUICover {
  private GuiTextField field;

  public GT_GUICoverWireless(ICoverable aTile, byte aSide) {
    super(aTile, aSide);
  }

  @Override
  protected void onInitGui() {
    field = new GuiTextField(fontRendererObj, START_X, START_Y + 2, 4 * SPACE_X - 3, 12);
    field.setMaxStringLength(11);
    field.setText(String.valueOf(coverData));
    field.setFocused(true);
  }

  @Override
  protected void drawExtras(int mouseX, int mouseY, float partialTicks) {
    super.drawExtras(mouseX, mouseY, partialTicks);
    fontRendererObj.drawString(
        translate("cover.gui.label.frequency"),
        START_X + 4 * SPACE_X,
        4 + START_Y,
        GT_Colors.DARK_GRAY);
    if (field != null) field.drawTextBox();
  }

  @Override
  protected void buttonClicked(net.minecraft.client.gui.GuiButton button) {
    // No buttons in the wireless cover GUI.
  }

  @Override
  protected void keyTyped(char typedChar, int keyCode) {
    if (keyCode == Keyboard.KEY_ESCAPE) {
      if (field != null && field.isFocused()) {
        field.setFocused(false);
        return;
      }
      mc.displayGuiScreen(null);
      return;
    }
    if (keyCode == Keyboard.KEY_RETURN || keyCode == Keyboard.KEY_TAB) {
      applyField();
      if (keyCode == Keyboard.KEY_TAB) field.setFocused(true);
      return;
    }
    if (field != null && field.textboxKeyTyped(typedChar, keyCode)) return;
    super.keyTyped(typedChar, keyCode);
  }

  @Override
  protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
    super.mouseClicked(mouseX, mouseY, mouseButton);
    if (field != null) field.mouseClicked(mouseX - guiLeft, mouseY - guiTop, mouseButton);
  }

  @Override
  public void updateScreen() {
    super.updateScreen();
    if (field != null) field.updateCursorCounter();
  }

  private void applyField() {
    if (field == null) return;
    try {
      long value = Long.parseLong(field.getText().trim());
      if (value > Integer.MAX_VALUE) value = Integer.MAX_VALUE;
      if (value < 0) value = 0;
      sendData((int) value);
      field.setText(String.valueOf(coverData));
    } catch (NumberFormatException ignored) {
      field.setText(String.valueOf(coverData));
    }
  }
}

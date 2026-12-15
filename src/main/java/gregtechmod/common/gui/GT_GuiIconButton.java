package gregtechmod.common.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.opengl.GL11;

/** Small 16x16 button using GT5's GuiButtons.png sprites. */
public class GT_GuiIconButton extends GuiButton {
  protected GT_GuiIcon icon;
  private String[] tooltipText;

  public GT_GuiIconButton(int id, int x, int y, GT_GuiIcon icon) {
    super(id, x, y, 16, 16, "");
    this.icon = icon;
  }

  @Override
  public void drawButton(Minecraft mc, int mouseX, int mouseY) {
    if (!visible) return;
    boolean hovered =
        mouseX >= xPosition && mouseY >= yPosition
            && mouseX < xPosition + width
            && mouseY < yPosition + height;
    GL11.glPushAttrib(GL11.GL_ENABLE_BIT);
    GL11.glEnable(GL11.GL_BLEND);
    GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GT_GuiIcon background =
        !enabled
            ? GT_GuiIcon.BUTTON_DISABLED
            : hovered ? GT_GuiIcon.BUTTON_HIGHLIGHT : GT_GuiIcon.BUTTON_NORMAL;
    GT_GuiIcon.render(background, xPosition, yPosition, width, height, 0);
    if (icon != null) GT_GuiIcon.render(icon, xPosition, yPosition, width, height, 0);
    GL11.glPopAttrib();
  }

  public GT_GuiIcon getIcon() {
    return icon;
  }

  public void setIcon(GT_GuiIcon icon) {
    this.icon = icon;
  }

  public GT_GuiIconButton setTooltipText(String... text) {
    this.tooltipText = text;
    return this;
  }

  public String[] getTooltipText() {
    return tooltipText;
  }
}

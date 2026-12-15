package gregtechmod.common.gui;

/** Icon button showing either a checked or unchecked icon. */
public class GT_GuiIconCheckButton extends GT_GuiIconButton {
  private final GT_GuiIcon checkedIcon;
  private final GT_GuiIcon normalIcon;
  private boolean checked;

  public GT_GuiIconCheckButton(
      int id, int x, int y, GT_GuiIcon checkedIcon, GT_GuiIcon normalIcon) {
    super(id, x, y, normalIcon);
    this.checkedIcon = checkedIcon;
    this.normalIcon = normalIcon;
  }

  public boolean isChecked() {
    return checked;
  }

  public void setChecked(boolean checked) {
    this.checked = checked;
    super.setIcon(checked ? checkedIcon : normalIcon);
  }
}

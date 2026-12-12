package gregtechmod.common.gui;

import gregtechmod.api.gui.GT_GUIContainerMetaTile_Machine;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.common.containers.GT_Container_TradeOMat_Settings;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.StatCollector;

public class GT_GUIContainer_TradeOMat_Settings extends GT_GUIContainerMetaTile_Machine {
  public GT_GUIContainer_TradeOMat_Settings(
      final InventoryPlayer aInventoryPlayer, final IGregTechTileEntity aTileEntity) {
    super(
        new GT_Container_TradeOMat_Settings(aInventoryPlayer, aTileEntity),
        "gregtech_addon:textures/gui/Tradeomat_Settings.png");
  }

  @Override
  protected void drawGuiContainerForegroundLayer(final int par1, final int par2) {
    this.fontRenderer.drawString(StatCollector.translateToLocalFormatted("util.GT_TradeOMat.settings"), 8, 5, 4210752);
    this.fontRenderer.drawString(StatCollector.translateToLocalFormatted("util.GT_TradeOMat.price"), 30, 27, 4210752);
    this.fontRenderer.drawString(StatCollector.translateToLocalFormatted("util.GT_TradeOMat.offer"), 30, 45, 4210752);
    if (this.mContainer != null) {
      this.fontRenderer.drawString(
          StatCollector.translateToLocalFormatted(
              "gt.gui.performed_trades",
              GT_Utility.parseNumberToString(
                  ((GT_Container_TradeOMat_Settings) this.mContainer).mPerformedTrades.get())),
          8,
          64,
          4210752);
    }
  }

  @Override
  protected void drawGuiContainerBackgroundLayer(final float par1, final int par2, final int par3) {
    super.drawGuiContainerBackgroundLayer(par1, par2, par3);
    final int x = (this.width - this.xSize) / 2;
    final int y = (this.height - this.ySize) / 2;
    this.drawTexturedModalRect(x, y, 0, 0, this.xSize, this.ySize);
  }
}

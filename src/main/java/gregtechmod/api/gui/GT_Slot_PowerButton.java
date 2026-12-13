package gregtechmod.api.gui;

import gregtechmod.api.interfaces.IGregTechTileEntity;
import net.minecraft.inventory.IInventory;

/**
 * Invisible GUI slot marking the multiblock power button. Clicking it toggles the machine's
 * allowed-to-work state instead of moving items.
 */
public class GT_Slot_PowerButton extends GT_Slot_Holo {

  public GT_Slot_PowerButton(IInventory aInventory, int aSlot, int aX, int aY) {
    super(aInventory, aSlot, aX, aY, false, false, 1);
  }

  public GT_Slot_PowerButton(IGregTechTileEntity aTileEntity, int aX, int aY) {
    this(aTileEntity, -1, aX, aY);
  }
}

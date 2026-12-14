package gregtechmod.api.interfaces;

import gregtechmod.common.render.GT_StructureHologramBuilder;

/**
 * Implemented by multiblock controllers that can show a structure hologram via the hologram
 * projector item.
 */
public interface IHologramProvider {

  /**
   * Returns the ASCII structure definition for the hologram, or null if this machine has none.
   */
  GT_StructureHologramBuilder.IStructureDefinition getHologramDefinition();

  /**
   * Returns the facing used to orient the hologram. Most machines use their front facing; some
   * (e.g. generators) build their structure behind the controller and use the back facing.
   */
  byte getHologramFacing();
}

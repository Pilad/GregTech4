package gregtechmod.common.redstonecircuits;

import gregtechmod.api.interfaces.IRedstoneCircuitBlock;
import gregtechmod.api.util.GT_CircuitryBehavior;
import net.minecraft.util.StatCollector;

public class GT_Circuit_RedstoneMeter extends GT_CircuitryBehavior {
  public GT_Circuit_RedstoneMeter(int aIndex) {
    super(aIndex);
  }

  @Override
  public void initParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    aCircuitData[0] = 1;
    aCircuitData[1] = 15;
    aCircuitData[2] = 0;
    aCircuitData[3] = 15;
  }

  @Override
  public void validateParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    if (aCircuitData[0] < 0) aCircuitData[0] = 0;
    if (aCircuitData[0] > 15) aCircuitData[0] = 15;
    if (aCircuitData[1] < 0) aCircuitData[1] = 0;
    if (aCircuitData[1] > 15) aCircuitData[1] = 15;
    if (aCircuitData[1] < aCircuitData[0]) aCircuitData[1] = aCircuitData[0];
    if (aCircuitData[2] < 0) aCircuitData[2] = 0;
    if (aCircuitData[2] > 1) aCircuitData[2] = 1;
    if (aCircuitData[3] < 0) aCircuitData[3] = 0;
    if (aCircuitData[3] > 15) aCircuitData[3] = 15;
  }

  @Override
  public void onTick(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    byte tRedstone = getStrongestRedstone(aRedstoneCircuitBlock);
    aRedstoneCircuitBlock.setRedstone(
        (tRedstone >= aCircuitData[0] && tRedstone <= aCircuitData[1]) != (aCircuitData[2] != 0)
            ? (byte) aCircuitData[3]
            : 0,
        aRedstoneCircuitBlock.getOutputFacing());
  }

  @Override
  public String getName() {
    return StatCollector.translateToLocalFormatted("gt.circuit.redstonemeter.name");
  }

  @Override
  public String getDescription() {
    return StatCollector.translateToLocalFormatted("gt.circuit.redstonemeter.description");
  }

  @Override
  public String getDataDescription(int[] aCircuitData, int aCircuitDataIndex) {
    switch (aCircuitDataIndex) {
      case 0:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.lower");
      case 1:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.upper");
      case 2:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.invert_colon");
      case 3:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.rs_out_colon");
    }
    return "";
  }

  @Override
  public boolean displayItemStack(
      int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock, int aIndex) {
    return false;
  }

  @Override
  public String getDataDisplay(int[] aCircuitData, int aCircuitDataIndex) {
    if (aCircuitDataIndex == 2) return aCircuitData[2] == 0 ? "OFF" : "ON";
    return null;
  }
}

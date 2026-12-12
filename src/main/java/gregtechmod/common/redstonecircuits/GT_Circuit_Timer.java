package gregtechmod.common.redstonecircuits;

import gregtechmod.api.interfaces.IRedstoneCircuitBlock;
import gregtechmod.api.util.GT_CircuitryBehavior;
import net.minecraft.util.StatCollector;

public class GT_Circuit_Timer extends GT_CircuitryBehavior {

  public GT_Circuit_Timer(int aIndex) {
    super(aIndex);
  }

  @Override
  public void initParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    aCircuitData[0] = 2;
    aCircuitData[1] = 1;
    aCircuitData[2] = 2;
    aCircuitData[4] = 0;
  }

  @Override
  public void validateParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    if (aCircuitData[0] < 2) aCircuitData[0] = 2;
    if (aCircuitData[1] < 1) aCircuitData[1] = 1;
    if (aCircuitData[2] < 2) aCircuitData[2] = 2;
    if (aCircuitData[3] < 0) aCircuitData[3] = 0;
    if (aCircuitData[3] > 1) aCircuitData[3] = 1;
    if (aCircuitData[4] < 0) aCircuitData[4] = 0;
  }

  @Override
  public void onTick(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    if (aCircuitData[3] == 1) {
      if (getAnyRedstone(aRedstoneCircuitBlock)) {
        aCircuitData[4]++;
      } else {
        aCircuitData[4] = 0;
      }
    } else {
      if (getAnyRedstone(aRedstoneCircuitBlock)) {
        aCircuitData[4] = 0;
      } else {
        aCircuitData[4]++;
      }
    }

    if (aCircuitData[4] >= aCircuitData[0]) {
      if (aCircuitData[1] > 1) {
        if (aCircuitData[4] >= aCircuitData[0] + (aCircuitData[1] - 1) * aCircuitData[2]) {
          aRedstoneCircuitBlock.setRedstone((byte) 15, aRedstoneCircuitBlock.getOutputFacing());
          aCircuitData[4] = 0;
        } else {
          aRedstoneCircuitBlock.setRedstone(
              (aCircuitData[4] - aCircuitData[0]) % aCircuitData[2] == 0 ? (byte) 15 : 0,
              aRedstoneCircuitBlock.getOutputFacing());
        }
      } else {
        aRedstoneCircuitBlock.setRedstone((byte) 15, aRedstoneCircuitBlock.getOutputFacing());
        aCircuitData[4] = 0;
      }
    } else {
      aRedstoneCircuitBlock.setRedstone((byte) 0, aRedstoneCircuitBlock.getOutputFacing());
    }
  }

  @Override
  public String getName() {
    return StatCollector.translateToLocalFormatted("gt.circuit.timer.name");
  }

  @Override
  public String getDescription() {
    return StatCollector.translateToLocalFormatted("gt.circuit.timer.description");
  }

  @Override
  public String getDataDescription(int[] aCircuitData, int aCircuitDataIndex) {
    switch (aCircuitDataIndex) {
      case 0:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.delay");
      case 1:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.pulses");
      case 2:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.length");
      case 3:
        return aCircuitData[aCircuitDataIndex] == 1 ? StatCollector.translateToLocalFormatted("gt.circuit.data.rs_on") : StatCollector.translateToLocalFormatted("gt.circuit.data.rs_off");
      case 4:
        return StatCollector.translateToLocalFormatted("gt.circuit.data.time");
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
    if (aCircuitDataIndex == 3) return "";
    return null;
  }
}

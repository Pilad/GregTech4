package gregtechmod.common.redstonecircuits;

import gregtechmod.api.interfaces.IRedstoneCircuitBlock;
import gregtechmod.api.util.GT_CircuitryBehavior;
import net.minecraft.util.StatCollector;

public class GT_Circuit_BasicLogic extends GT_CircuitryBehavior {

  public GT_Circuit_BasicLogic(int aIndex) {
    super(aIndex);
  }

  @Override
  public void initParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    aCircuitData[0] = 0;
  }

  @Override
  public void validateParameters(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    if (aCircuitData[0] < 0) aCircuitData[0] = 0;
    if (aCircuitData[0] > 13) aCircuitData[0] = 13;
  }

  @Override
  public void onTick(int[] aCircuitData, IRedstoneCircuitBlock aRedstoneCircuitBlock) {
    if (aCircuitData[0] < 2) {
      aRedstoneCircuitBlock.setRedstone(
          aCircuitData[0] % 2 == (getAnyRedstone(aRedstoneCircuitBlock) ? 0 : 1) ? (byte) 15 : 0,
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 4) {
      aRedstoneCircuitBlock.setRedstone(
          aCircuitData[0] % 2 == (getOneRedstone(aRedstoneCircuitBlock) ? 0 : 1) ? (byte) 15 : 0,
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 6) {
      aRedstoneCircuitBlock.setRedstone(
          aCircuitData[0] % 2 == (getAllRedstone(aRedstoneCircuitBlock) ? 0 : 1) ? (byte) 15 : 0,
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 7) {
      aRedstoneCircuitBlock.setRedstone(
          (byte) (15 - getStrongestRedstone(aRedstoneCircuitBlock)),
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 9) {
      aRedstoneCircuitBlock.setRedstone(
          (byte)
              ((aCircuitData[0] % 2 == 0 ? 15 : 0)
                  ^ (getStrongestRedstone(aRedstoneCircuitBlock)
                      | getWeakestRedstone(aRedstoneCircuitBlock))),
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 11) {
      aRedstoneCircuitBlock.setRedstone(
          (byte)
              ((aCircuitData[0] % 2 == 0 ? 15 : 0)
                  ^ (getStrongestRedstone(aRedstoneCircuitBlock)
                      ^ getWeakestRedstone(aRedstoneCircuitBlock))),
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 13) {
      aRedstoneCircuitBlock.setRedstone(
          (byte)
              ((aCircuitData[0] % 2 == 0 ? 15 : 0)
                  ^ (getStrongestRedstone(aRedstoneCircuitBlock)
                      & getWeakestRedstone(aRedstoneCircuitBlock))),
          aRedstoneCircuitBlock.getOutputFacing());
    } else if (aCircuitData[0] < 14) {
      aRedstoneCircuitBlock.setRedstone(
          (byte) (getStrongestRedstone(aRedstoneCircuitBlock) ^ 15),
          aRedstoneCircuitBlock.getOutputFacing());
    }
  }

  @Override
  public String getName() {
    return StatCollector.translateToLocalFormatted("gt.circuit.basiclogic.name");
  }

  @Override
  public String getDescription() {
    return StatCollector.translateToLocalFormatted("gt.circuit.basiclogic.description");
  }

  @Override
  public String getDataDescription(int[] aCircuitData, int aCircuitDataIndex) {
    if (aCircuitDataIndex == 0) {
      switch (aCircuitData[0]) {
        case 0:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.or");
        case 1:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.nor");
        case 2:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.xor");
        case 3:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.xnor");
        case 4:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.and");
        case 5:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.nand");
        case 6:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.invert");
        case 7:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_or");
        case 8:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_nor");
        case 9:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_xor");
        case 10:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_xnor");
        case 11:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_and");
        case 12:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_nand");
        case 13:
          return StatCollector.translateToLocalFormatted("gt.circuit.gate.bit_invert");
      }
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
    return "";
  }
}

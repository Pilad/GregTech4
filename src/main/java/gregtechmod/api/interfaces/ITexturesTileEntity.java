package gregtechmod.api.interfaces;

import gregtechmod.api.util.GT_Colors;
import net.minecraft.util.IIcon;

public interface ITexturesTileEntity {

  int getTextureIndex(byte aSide, byte aMeta);

  IIcon getTextureIcon(byte aSide, byte aMeta);

  default IIcon[] getTextureLayers(byte aSide, byte aMeta) {
    return null;
  }

  default int getTextureLayerColor(byte aSide, byte aMeta, int aLayer) {
    return GT_Colors.WHITE;
  }
}

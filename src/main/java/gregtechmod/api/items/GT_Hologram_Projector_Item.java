package gregtechmod.api.items;

import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IHologramProvider;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.common.render.GT_HologramClient;
import gregtechmod.common.render.GT_StructureHologramBuilder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Hologram projector item. Right-clicking a multiblock controller shows a translucent hologram of
 * the required structure (client-side visual only, works on dedicated servers). In creative mode,
 * sneak + right-click actually builds the structure blocks into the world.
 */
public class GT_Hologram_Projector_Item extends GT_Generic_Item {

  public GT_Hologram_Projector_Item(String aUnlocalized) {
    super(aUnlocalized, "item.GT_Hologram_Projector.tooltip_main");
  }

  private static IHologramProvider getProvider(World aWorld, int aX, int aY, int aZ) {
    TileEntity tTileEntity = aWorld.getTileEntity(aX, aY, aZ);
    if (!(tTileEntity instanceof IGregTechTileEntity)) return null;
    IMetaTileEntity tMetaTileEntity =
        ((IGregTechTileEntity) tTileEntity).getMetaTileEntity();
    if (!(tMetaTileEntity instanceof IHologramProvider)) return null;
    return (IHologramProvider) tMetaTileEntity;
  }

  @Override
  public boolean onItemUseFirst(
      ItemStack aStack,
      EntityPlayer aPlayer,
      World aWorld,
      int aX,
      int aY,
      int aZ,
      int aSide,
      float hitX,
      float hitY,
      float hitZ) {

    if (getProvider(aWorld, aX, aY, aZ) == null) return false;

    // Creative + sneak means "build the structure": returning false lets the normal
    // interaction flow continue so the C08 packet reaches the server and onItemUse()
    // can place the blocks. Returning true here would swallow the click client-side.
    if (aPlayer.isSneaking() && aPlayer.capabilities.isCreativeMode) return false;

    if (aWorld.isRemote) {
      GT_HologramClient.showHologram(
          getProvider(aWorld, aX, aY, aZ), (IGregTechTileEntity) aWorld.getTileEntity(aX, aY, aZ));
    }
    return true;
  }

  @Override
  public boolean onItemUse(
      ItemStack aStack,
      EntityPlayer aPlayer,
      World aWorld,
      int aX,
      int aY,
      int aZ,
      int aSide,
      float hitX,
      float hitY,
      float hitZ) {

    if (!aPlayer.isSneaking() || !aPlayer.capabilities.isCreativeMode) return false;

    IHologramProvider provider = getProvider(aWorld, aX, aY, aZ);
    if (provider == null) return false;

    IGregTechTileEntity base = (IGregTechTileEntity) aWorld.getTileEntity(aX, aY, aZ);

    if (aWorld.isRemote) {
      GT_HologramClient.showHologram(provider, base);
      return true;
    }

    int placed =
        GT_StructureHologramBuilder.placeStructure(
            aWorld,
            base.getXCoord(),
            base.getYCoord(),
            base.getZCoord(),
            ForgeDirection.getOrientation(provider.getHologramFacing()),
            provider.getHologramDefinition());
    aPlayer.addChatMessage(
        new ChatComponentText("Hologram structure placed: " + placed + " blocks"));
    return true;
  }
}

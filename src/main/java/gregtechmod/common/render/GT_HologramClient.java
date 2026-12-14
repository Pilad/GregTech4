package gregtechmod.common.render;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IHologramProvider;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Client-side entry point for structure holograms. Only called when world.isRemote is true, so
 * dedicated servers never load the render classes.
 */
@SideOnly(Side.CLIENT)
public final class GT_HologramClient {

  private GT_HologramClient() {}

  public static void showHologram(IHologramProvider provider, IGregTechTileEntity base) {
    GT_StructureHologramBuilder.IStructureDefinition definition =
        provider.getHologramDefinition();
    if (definition == null || base == null) return;

    ForgeDirection facing = ForgeDirection.getOrientation(provider.getHologramFacing());

    GT_StructureHologramBuilder.build(
        base.getWorld(),
        base.getXCoord(),
        base.getYCoord(),
        base.getZCoord(),
        facing,
        definition);
  }
}

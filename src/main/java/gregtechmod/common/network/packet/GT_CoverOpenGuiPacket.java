package gregtechmod.common.network.packet;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import gregtechmod.GT_Mod;
import gregtechmod.api.interfaces.ICoverable;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

/** Server -> client: open the configuration GUI of the cover on a specific side. */
public class GT_CoverOpenGuiPacket extends GT_Packet {
  public int x;
  public int y;
  public int z;
  public byte side;

  public GT_CoverOpenGuiPacket() {}

  public GT_CoverOpenGuiPacket(int aX, int aY, int aZ, byte aSide) {
    x = aX;
    y = aY;
    z = aZ;
    side = aSide;
  }

  @Override
  public void fromBytes(ByteBuf buf) {
    x = buf.readInt();
    y = buf.readInt();
    z = buf.readInt();
    side = buf.readByte();
    super.fromBytes(buf);
  }

  @Override
  public void toBytes(ByteBuf buf) {
    buf.writeInt(x);
    buf.writeInt(y);
    buf.writeInt(z);
    buf.writeByte(side);
    super.toBytes(buf);
  }

  @Override
  public IMessage handle(MessageContext context) {
    if (context.side == Side.CLIENT && Minecraft.getMinecraft().thePlayer != null) {
      TileEntity tile = Minecraft.getMinecraft().thePlayer.worldObj.getTileEntity(x, y, z);
      if (tile instanceof ICoverable) {
        GT_Mod.gregtechproxy.openCoverGui(
            Minecraft.getMinecraft().thePlayer, (ICoverable) tile, side);
      }
    }
    return null;
  }
}

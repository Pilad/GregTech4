package gregtechmod.common.network.packet;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import gregtechmod.api.interfaces.ICoverable;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;

/** Client -> server: update the data value attached to a cover on a specific side. */
public class GT_CoverDataPacket extends GT_Packet {
  public int x;
  public short y;
  public int z;
  public byte side;
  public int coverID;
  public int coverData;

  public GT_CoverDataPacket() {}

  public GT_CoverDataPacket(
      int aX, short aY, int aZ, byte aSide, int aCoverID, int aCoverData) {
    x = aX;
    y = aY;
    z = aZ;
    side = aSide;
    coverID = aCoverID;
    coverData = aCoverData;
  }

  @Override
  public void fromBytes(ByteBuf buf) {
    x = buf.readInt();
    y = buf.readShort();
    z = buf.readInt();
    side = buf.readByte();
    coverID = buf.readInt();
    coverData = buf.readInt();
    super.fromBytes(buf);
  }

  @Override
  public void toBytes(ByteBuf buf) {
    buf.writeInt(x);
    buf.writeShort(y);
    buf.writeInt(z);
    buf.writeByte(side);
    buf.writeInt(coverID);
    buf.writeInt(coverData);
    super.toBytes(buf);
  }

  @Override
  public IMessage handle(MessageContext context) {
    if (context.side != Side.SERVER) return null;
    EntityPlayerMP player = context.getServerHandler().playerEntity;
    if (player == null || player.worldObj == null) return null;
    TileEntity tileEntity = player.worldObj.getTileEntity(x, y, z);
    if (!(tileEntity instanceof ICoverable)) return null;
    ICoverable coverable = (ICoverable) tileEntity;
    if (coverable.getCoverIDAtSide(side) != coverID) return null;
    if (!coverable.getCoverBehaviorAtSide(side).hasCoverGUI()) return null;
    if (player.getDistanceSq(x + 0.5D, y + 0.5D, z + 0.5D) > 64.0D * 64.0D) return null;
    int oldData = coverable.getCoverDataAtSide(side);
    coverable
        .getCoverBehaviorAtSide(side)
        .onCoverDataChanged(side, coverID, oldData, coverData, coverable);
    coverable.setCoverDataAtSide(side, coverData);
    coverable.issueCoverUpdate(side);
    return null;
  }
}

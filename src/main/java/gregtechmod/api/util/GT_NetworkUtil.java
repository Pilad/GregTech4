package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import gregtechmod.common.network.GT_NetworkHandler;
import gregtechmod.common.network.packet.GT_Packet;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

/** Network and chat helpers, extracted from {@link GT_Utility}. */
public class GT_NetworkUtil {

  public static void sendChatToPlayer(EntityPlayer aPlayer, String aChatMessage) {
    sendChatToPlayer(aPlayer, new ChatComponentText(aChatMessage));
  }

  public static void sendChatToPlayer(EntityPlayer aPlayer, IChatComponent aChatMessage) {
    if (aPlayer != null && aChatMessage != null) {
      aPlayer.addChatMessage(aChatMessage);
    }
  }

  /**
   * Sends a chat message by lang key; the client translates it in its own locale, so dedicated
   * server players see their own language.
   */
  public static void sendChatTrans(EntityPlayer aPlayer, String aKey, Object... aArgs) {
    sendChatToPlayer(aPlayer, GT_LanguageUtil.trComp(aKey, aArgs));
  }

  public static void sendPacketToAllPlayersInRange(
      World aWorld, GT_Packet aPacket, int aX, int aZ) {
    for (Object tObject : aWorld.playerEntities) {
      if (tObject instanceof EntityPlayerMP) {
        EntityPlayerMP tPlayer = (EntityPlayerMP) tObject;
        Chunk tChunk = aWorld.getChunkFromBlockCoords(aX, aZ);
        if (tPlayer
            .getServerForPlayer()
            .getPlayerManager()
            .isPlayerWatchingChunk(tPlayer, tChunk.xPosition, tChunk.zPosition)) {
          if (GregTech_API.DEBUG_MODE)
            GT_Log.log.info("sent Packet to " + tPlayer.getDisplayName());
          GT_NetworkHandler.sendPacket(aPacket, tPlayer);
        }
      } else {
        break;
      }
    }
  }
}

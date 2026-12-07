package gregtechmod.api.util;

import cpw.mods.fml.common.FMLCommonHandler;
import gregtechmod.api.GregTech_API;
import gregtechmod.common.network.packet.GT_SoundPacket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

/** Client-side sound helpers, extracted from {@link GT_Utility}. */
public class GT_SoundUtil {

  private static final Map<GT_PlayedSound, Integer> sPlayedSoundMap =
      new HashMap<GT_PlayedSound, Integer>();

  public static void tickPlayedSounds() {
    List<GT_PlayedSound> vals = new ArrayList<>();
    for (Entry<GT_PlayedSound, Integer> entry : sPlayedSoundMap.entrySet()) {
      if (entry.getValue() < 0) {
        vals.add(entry.getKey());
      } else {
        entry.setValue(entry.getValue() - 1);
      }
    }
    vals.forEach(sPlayedSoundMap::remove);
  }

  public static boolean doSoundAtClient(
      String aSoundName, int aTimeUntilNextSound, float aSoundStrength) {
    return doSoundAtClient(
        aSoundName, aTimeUntilNextSound, aSoundStrength, GregTech_API.gregtechmod.getThePlayer());
  }

  public static boolean doSoundAtClient(
      String aSoundName, int aTimeUntilNextSound, float aSoundStrength, Entity aEntity) {
    if (aEntity == null) return false;
    return doSoundAtClient(
        aSoundName, aTimeUntilNextSound, aSoundStrength, aEntity.posX, aEntity.posY, aEntity.posZ);
  }

  public static boolean doSoundAtClient(
      String aSoundName,
      int aTimeUntilNextSound,
      float aSoundStrength,
      double aX,
      double aY,
      double aZ) {
    return doSoundAtClient(
        aSoundName,
        aTimeUntilNextSound,
        aSoundStrength,
        0.9F + new Random().nextFloat() * 0.2F,
        aX,
        aY,
        aZ);
  }

  public static boolean doSoundAtClient(
      String aSoundName,
      int aTimeUntilNextSound,
      float aSoundStrength,
      float aSoundModulation,
      double aX,
      double aY,
      double aZ) {
    GT_PlayedSound tSound;
    if (GT_Utility.isStringInvalid(aSoundName)
        || !FMLCommonHandler.instance().getEffectiveSide().isClient()
        || sPlayedSoundMap.keySet().contains(tSound = new GT_PlayedSound(aSoundName, aX, aY, aZ))
        || GregTech_API.gregtechmod.getThePlayer() == null
        || !GregTech_API.gregtechmod.getThePlayer().worldObj.isRemote) return false;
    GregTech_API.gregtechmod
        .getThePlayer()
        .worldObj
        .playSound(aX, aY, aZ, aSoundName, aSoundStrength, aSoundModulation, false);
    sPlayedSoundMap.put(tSound, aTimeUntilNextSound);
    return true;
  }

  public static boolean sendSoundToPlayers(
      World aWorld,
      String aSoundName,
      float aSoundStrength,
      float aSoundModulation,
      int aX,
      int aY,
      int aZ) {
    if (GT_Utility.isStringInvalid(aSoundName) || aWorld == null || aWorld.isRemote) return false;
    if (aSoundName == null || aSoundName.equals("") || aWorld == null || aWorld.isRemote)
      return false;
    aSoundModulation =
        aSoundModulation < 0
            ? (1.0F + (aWorld.rand.nextFloat() - aWorld.rand.nextFloat()) * 0.2F) * 0.7F
            : aSoundModulation;
    GT_SoundPacket tPacket =
        new GT_SoundPacket(aSoundName, aX, aY, aZ, aSoundStrength, aSoundModulation);
    GT_NetworkUtil.sendPacketToAllPlayersInRange(aWorld, tPacket, aX, aZ);

    return true;
  }
}

package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.items.GT_EnergyArmor_Item;
import java.lang.reflect.Field;
import java.util.HashMap;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;

/** World, block and dimension helpers, plus entity/potion helpers. */
public class GT_WorldUtil {

  public static boolean isBlockValid(Object aBlock) {
    return aBlock != null && (aBlock instanceof Block) && Block.getIdFromBlock((Block) aBlock) != 0;
  }

  public static boolean isBlockInvalid(Object aBlock) {
    return aBlock == null
        || !(aBlock instanceof Block)
        || Block.getIdFromBlock(((Block) aBlock)) == 0;
  }

  public static boolean isOpaqueBlock(World aWorld, int aX, int aY, int aZ) {
    Block tBlock = aWorld.getBlock(aX, aY, aZ);
    if (tBlock != null) {
      return tBlock.isOpaqueCube();
    }

    return false;
  }

  public static boolean hasBlockHitBox(World aWorld, int aX, int aY, int aZ) {
    if (!aWorld.isAirBlock(aX, aY, aZ)) {
      return aWorld.getBlock(aX, aY, aZ).getCollisionBoundingBoxFromPool(aWorld, aX, aY, aZ)
          != null;
    }

    return false;
  }

  /**
   * This checks if the Dimension is really a Dimension and not another Planet or something. Used
   * for my Teleporter.
   */
  public static boolean isRealDimension(int aDimensionID) {
    Class<?> provider = null;
    try {
      provider = Class.forName("com.xcompwiz.mystcraft.world.WorldProviderMyst");
      if (provider.isAssignableFrom(DimensionManager.getProvider(aDimensionID).getClass()))
        return true;
    } catch (Throwable e) {
    }
    try {
      provider = Class.forName("twilightforest.world.WorldProviderTwilightForest");
      if (provider.isAssignableFrom(DimensionManager.getProvider(aDimensionID).getClass()))
        return true;
    } catch (Throwable e) {
    }
    return GregTech_API.sDimensionalList.contains(aDimensionID);
  }

  public static boolean moveEntityToDimensionAtCoords(
      Entity aEntity, int aDimension, double aX, double aY, double aZ) {
    WorldServer tTargetWorld = DimensionManager.getWorld(aDimension),
        tOriginalWorld = DimensionManager.getWorld(aEntity.worldObj.provider.dimensionId);
    if (tTargetWorld != null && tOriginalWorld != null) {
      if (aEntity.ridingEntity != null) aEntity.mountEntity(null);
      if (aEntity.riddenByEntity != null) aEntity.riddenByEntity.mountEntity(null);

      if (aEntity instanceof EntityPlayerMP) {
        EntityPlayerMP aPlayer = (EntityPlayerMP) aEntity;
        aPlayer.mcServer.getConfigurationManager().transferPlayerToDimension(aPlayer, aDimension);
        aPlayer.playerNetServerHandler.setPlayerLocation(
            aX + 0.5, aY + 0.5, aZ + 0.5, aPlayer.rotationYaw, aPlayer.rotationPitch);
      } else {
        aEntity.setPosition(aX + 0.5, aY + 0.5, aZ + 0.5);
        aEntity.worldObj.removeEntity(aEntity);
        aEntity.dimension = aDimension;
        aEntity.isDead = false;
        Entity tNewEntity =
            EntityList.createEntityByName(EntityList.getEntityString(aEntity), tTargetWorld);
        if (tNewEntity != null) {
          tNewEntity.copyDataFrom(aEntity, true);
          aEntity.setDead();
          tNewEntity.isDead = false;
          boolean temp = tNewEntity.forceSpawn;
          tNewEntity.forceSpawn = true;
          tTargetWorld.spawnEntityInWorld(tNewEntity);
          tNewEntity.forceSpawn = temp;
          tNewEntity.isDead = false;
          aEntity = tNewEntity;
        }
      }

      if (aEntity instanceof EntityLivingBase) {
        ((EntityLivingBase) aEntity).setPositionAndUpdate(aX, aY, aZ);
      } else {
        aEntity.setPosition(aX, aY, aZ);
      }

      tOriginalWorld.resetUpdateEntityTick();
      tTargetWorld.resetUpdateEntityTick();
      return true;
    }
    return false;
  }

  @SuppressWarnings("unchecked")
  public static boolean getPotion(EntityLivingBase aPlayer, int aPotionIndex) {
    try {
      Field tPotionHashmap = null;

      Field[] var3 = EntityLivingBase.class.getDeclaredFields();
      int var4 = var3.length;

      for (int var5 = 0; var5 < var4; ++var5) {
        Field var6 = var3[var5];
        if (var6.getType() == HashMap.class) {
          tPotionHashmap = var6;
          tPotionHashmap.setAccessible(true);
          break;
        }
      }

      if (tPotionHashmap != null)
        return ((HashMap<Integer, PotionEffect>) tPotionHashmap.get(aPlayer)).get(aPotionIndex)
            != null;
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }
    return false;
  }

  @SuppressWarnings("unchecked")
  public static void removePotion(EntityLivingBase aPlayer, int aPotionIndex) {
    try {
      Field tPotionHashmap = null;

      Field[] var3 = EntityLiving.class.getDeclaredFields();
      int var4 = var3.length;

      for (int var5 = 0; var5 < var4; ++var5) {
        Field var6 = var3[var5];
        if (var6.getType() == HashMap.class) {
          tPotionHashmap = var6;
          tPotionHashmap.setAccessible(true);
          break;
        }
      }

      if (tPotionHashmap != null)
        ((HashMap<Integer, PotionEffect>) tPotionHashmap.get(aPlayer)).remove(aPotionIndex);
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }
  }

  public static boolean getFullInvisibility(EntityPlayer aPlayer) {
    try {
      if (aPlayer.isInvisible()) {
        for (int i = 0; i < 4; i++) {
          if (aPlayer.inventory.armorInventory[i] != null) {
            if (aPlayer.inventory.armorInventory[i].getItem() instanceof GT_EnergyArmor_Item) {
              if ((((GT_EnergyArmor_Item) aPlayer.inventory.armorInventory[i].getItem()).mSpecials
                      & 512)
                  != 0) {
                if (GT_ModHandler.canUseElectricItem(aPlayer.inventory.armorInventory[i], 10000)) {
                  return true;
                }
              }
            }
          }
        }
      }
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }
    return false;
  }
}

package gregtechmod.api.util;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.events.GT_ScannerEvent;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.api.interfaces.IDebugableBlock;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IMachineProgress;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.api.interfaces.IUpgradableMachine;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import ic2.api.crops.CropCard;
import ic2.api.crops.ICropTile;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.IFluidHandler;

/** Debug Scanner logic. */
public class GT_ScannerUtil {

  private static IChatComponent title(String aKey) {
    String tDashes = "---------------";
    IChatComponent tTitle =
        GT_LanguageUtil.trComp(aKey)
            .setChatStyle(new ChatStyle().setColor(EnumChatFormatting.AQUA));
    return new ChatComponentText(
            EnumChatFormatting.AQUA.toString() + EnumChatFormatting.STRIKETHROUGH + tDashes + " ")
        .appendSibling(tTitle)
        .appendSibling(
            new ChatComponentText(
                " "
                    + EnumChatFormatting.AQUA
                    + EnumChatFormatting.STRIKETHROUGH
                    + tDashes));
  }

  /**
   * Fluid name translated on the CLIENT side, so it follows the player's language. Uses the block
   * name for fluids that have a block (water, lava) and the fluid lang key otherwise. Falls back to
   * the readable raw name when there is no lang entry at all.
   */
  private static IChatComponent fluidName(Fluid aFluid) {
    if (aFluid == null) return new ChatComponentText("");
    Block tBlock = aFluid.getBlock();
    String tKey =
        tBlock != null ? tBlock.getUnlocalizedName() + ".name" : aFluid.getUnlocalizedName();
    if (StatCollector.translateToLocal(tKey).equals(tKey)
        && StatCollector.translateToFallback(tKey).equals(tKey))
      return new ChatComponentText(GT_FluidUtil.getFluidName(aFluid, false));
    return GT_LanguageUtil.trComp(tKey);
  }

  public static int getCoordinateScan(
      ArrayList<IChatComponent> aList,
      EntityPlayer aPlayer,
      World aWorld,
      int aScanLevel,
      int aX,
      int aY,
      int aZ,
      int aSide,
      float aClickX,
      float aClickY,
      float aClickZ) {
    if (aList == null) return 0;

    ArrayList<IChatComponent> tList = new ArrayList<IChatComponent>();
    int rEUAmount = 0;

    TileEntity tTileEntity = aWorld.getTileEntity(aX, aY, aZ);

    Block tBlock = aWorld.getBlock(aX, aY, aZ);

    tList.add(title("gt.scanner.title.block"));
    try {
      tList.add(
          GT_LanguageUtil.trComp(
              "gt.scanner.position",
              GT_LanguageUtil.goldComp(aX),
              GT_LanguageUtil.goldComp(aY),
              GT_LanguageUtil.goldComp(aZ)));
      String tInvName =
          tTileEntity instanceof IInventory
              ? ((IInventory) tTileEntity).getInventoryName()
              : null;
      String tNameKey = null;
      if (tTileEntity instanceof IGregTechTileEntity
          && tInvName != null
          && !tInvName.isEmpty())
        tNameKey = "metatileentity." + tInvName + ".name";
      if (tNameKey == null && tInvName != null && !tInvName.isEmpty())
        tNameKey = tInvName;
      if (tNameKey == null) tNameKey = tBlock.getUnlocalizedName() + ".name";
      IChatComponent tNameComp =
          GT_LanguageUtil.styledComp(
              new ChatComponentTranslation(tNameKey), EnumChatFormatting.GOLD);
      tList.add(
          GT_LanguageUtil.trComp(
              "gt.scanner.name",
              tNameComp,
              GT_LanguageUtil.goldComp(Block.getIdFromBlock(tBlock)),
              GT_LanguageUtil.goldComp(aWorld.getBlockMetadata(aX, aY, aZ))));
      if (tTileEntity instanceof IGregTechTileEntity) {
        String tMetaId = tInvName;
        if (tMetaId == null || tMetaId.isEmpty()) {
          IMetaTileEntity tMTE = ((IGregTechTileEntity) tTileEntity).getMetaTileEntity();
          if (tMTE != null) tMetaId = tMTE.getMetaName();
        }
        if (tMetaId != null && !tMetaId.isEmpty())
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.metaid", GT_LanguageUtil.goldComp(tMetaId)));
      }
      tList.add(
          GT_LanguageUtil.trComp(
              "gt.scanner.hardness",
              GT_LanguageUtil.goldComp(tBlock.getBlockHardness(aWorld, aX, aY, aZ)),
              GT_LanguageUtil.goldComp(
                  tBlock.getExplosionResistance(
                      aPlayer, aWorld, aX, aY, aZ, aPlayer.posX, aPlayer.posY, aPlayer.posZ))));
      tList.add(
          GT_LanguageUtil.trComp(
              "gt.scanner.blockclass",
              GT_LanguageUtil.goldComp(tBlock.getClass().getSimpleName())));
      if (tTileEntity != null)
        tList.add(
            GT_LanguageUtil.trComp(
                "gt.scanner.teclass",
                GT_LanguageUtil.goldComp(tTileEntity.getClass().getSimpleName())));
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }
    if (tTileEntity != null) {
      try {
        if (tTileEntity instanceof IFluidHandler) {
          rEUAmount += 500;
          FluidTankInfo[] tTanks =
              ((IFluidHandler) tTileEntity).getTankInfo(ForgeDirection.getOrientation(aSide));
          if (tTanks != null && tTanks.length > 0) {
            tList.add(title("gt.scanner.title.tank"));
            for (byte i = 0; i < tTanks.length; i++) {
              IChatComponent tFluidName =
                  tTanks[i].fluid == null
                      ? GT_LanguageUtil.textComp("")
                      : fluidName(tTanks[i].fluid.getFluid());
              tList.add(
                  GT_LanguageUtil.trComp(
                      "gt.scanner.tank",
                      i,
                      GT_LanguageUtil.goldComp(
                          tTanks[i].fluid == null ? 0 : tTanks[i].fluid.amount),
                      GT_LanguageUtil.goldComp(tTanks[i].capacity),
                      tFluidName));
            }
          }
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.reactor.IReactorChamber) {
          rEUAmount += 500;
          tTileEntity = (TileEntity) (((ic2.api.reactor.IReactorChamber) tTileEntity).getReactor());
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.reactor.IReactor) {
          rEUAmount += 500;
          tList.add(title("gt.scanner.title.reactor"));
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.heat",
                  GT_LanguageUtil.goldComp(((ic2.api.reactor.IReactor) tTileEntity).getHeat()),
                  GT_LanguageUtil.goldComp(((ic2.api.reactor.IReactor) tTileEntity).getMaxHeat()),
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.reactor.IReactor) tTileEntity).getHeatEffectModifier())));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.tile.IWrenchable) {
          rEUAmount += 100;
          tList.add(title("gt.scanner.title.wrench"));
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.facing",
                  GT_LanguageUtil.goldComp(((ic2.api.tile.IWrenchable) tTileEntity).getFacing()),
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.tile.IWrenchable) tTileEntity).getWrenchDropRate() * 100)));
          tList.add(
              GT_LanguageUtil.styledComp(
                  GT_LanguageUtil.trComp(
                      ((ic2.api.tile.IWrenchable) tTileEntity).wrenchCanRemove(aPlayer)
                          ? "gt.scanner.wrenchremove"
                          : "gt.scanner.wrenchkeep"),
                  ((ic2.api.tile.IWrenchable) tTileEntity).wrenchCanRemove(aPlayer)
                      ? EnumChatFormatting.GOLD
                      : EnumChatFormatting.RED));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      int tIC2Start = tList.size();
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergySink) {
          rEUAmount += 400;
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.sinktier",
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.energy.tile.IEnergySink) tTileEntity).getSinkTier())));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergyTile) {
          rEUAmount += 200;
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergySource) {
          rEUAmount += 400;
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergyConductor) {
          rEUAmount += 200;
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.conductionloss",
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.energy.tile.IEnergyConductor) tTileEntity).getConductionLoss())));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.tile.IEnergyStorage) {
          rEUAmount += 200;
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.containedenergy",
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.tile.IEnergyStorage) tTileEntity).getStored()),
                  GT_LanguageUtil.goldComp(
                      ((ic2.api.tile.IEnergyStorage) tTileEntity).getCapacity())));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      if (tList.size() > tIC2Start) tList.add(tIC2Start, title("gt.scanner.title.ic2"));
      try {
        if (tTileEntity instanceof ICoverable) {
          rEUAmount += 300;
          String tString =
              ((ICoverable) tTileEntity)
                  .getCoverBehaviorAtSide((byte) aSide)
                  .getDescription(
                      (byte) aSide,
                      ((ICoverable) tTileEntity).getCoverIDAtSide((byte) aSide),
                      ((ICoverable) tTileEntity).getCoverDataAtSide((byte) aSide),
                      (ICoverable) tTileEntity);
          if (tString != null && !tString.equals("")) {
            tList.add(title("gt.scanner.title.cover"));
            tList.add(GT_LanguageUtil.textComp(tString));
          }
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      int tEnergyStart = tList.size();
      try {
        if (tTileEntity instanceof BaseMetaTileEntity) {
          IMetaTileEntity tMTE = ((IGregTechTileEntity) tTileEntity).getMetaTileEntity();
          if (tMTE instanceof MetaTileEntity && ((MetaTileEntity) tMTE).isElectric()) {
            if (((MetaTileEntity) tMTE).isEnetInput())
              tList.add(
                  GT_LanguageUtil.trComp(
                      "gt.scanner.acceptedinput",
                      GT_LanguageUtil.goldComp(
                          ((BaseMetaTileEntity) tTileEntity).getInputVoltage())));
            if (((MetaTileEntity) tMTE).isEnetOutput())
              tList.add(
                  GT_LanguageUtil.trComp(
                      "gt.scanner.acceptedoutput",
                      GT_LanguageUtil.goldComp(
                          ((BaseMetaTileEntity) tTileEntity).getOutputVoltage())));
          }
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      if (tList.size() > tEnergyStart)
        tList.add(tEnergyStart, title("gt.scanner.title.energy"));
      int tMachineStart = tList.size();
      try {
        if (tTileEntity instanceof IUpgradableMachine) {
          rEUAmount += 500;
          int tValue = 0;
          tList.add(
              GT_LanguageUtil.styledComp(
                  GT_LanguageUtil.trComp("gt.scanner.machineupgrades"),
                  EnumChatFormatting.AQUA));
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getOverclockerUpgradeCount()))
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.overclocker", GT_LanguageUtil.goldComp(tValue)));
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getTransformerUpgradeCount()))
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.transformer", GT_LanguageUtil.goldComp(tValue)));
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getUpgradeStorageVolume()))
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.upgradedeucapacity", GT_LanguageUtil.goldComp(tValue)));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof IMachineProgress) {
          rEUAmount += 400;
          int tProgress = ((IMachineProgress) tTileEntity).getProgress(),
              tMaxProgress = ((IMachineProgress) tTileEntity).getMaxProgress();
          if (tTileEntity instanceof IGregTechTileEntity) {
            IMetaTileEntity tMTE = ((IGregTechTileEntity) tTileEntity).getMetaTileEntity();
            if (tMTE instanceof MetaTileEntity
                && ((MetaTileEntity) tMTE).getRecipeLogic() != null) {
              tProgress = ((MetaTileEntity) tMTE).getRecipeLogic().getDisplayProgress();
              tMaxProgress = ((MetaTileEntity) tMTE).getRecipeLogic().getDisplayMaxProgress();
              if (((MetaTileEntity) tMTE).getRecipeLogic().isActive()) {
                int tEUt = ((MetaTileEntity) tMTE).getRecipeLogic().getEUt();
                if (tTileEntity instanceof IUpgradableMachine)
                  tEUt *=
                      1 << (2 * ((IUpgradableMachine) tTileEntity).getOverclockerUpgradeCount());
                tList.add(
                    GT_LanguageUtil.trComp(
                        "gt.scanner.energyconsumption",
                        GT_LanguageUtil.goldComp(tEUt)));
              }
            }
          }
          if (tMaxProgress >= 20)
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.progress",
                    GT_LanguageUtil.goldComp(tProgress / 20),
                    GT_LanguageUtil.goldComp(tMaxProgress / 20)));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof IGregTechTileEntity) {
          tList.add(
              GT_LanguageUtil.trComp(
                  "gt.scanner.ownedby",
                  GT_LanguageUtil.goldComp(
                      ((IGregTechTileEntity) tTileEntity).getOwnerName())));
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      if (tList.size() > tMachineStart)
        tList.add(tMachineStart, title("gt.scanner.title.machine"));
      try {
        if (tTileEntity instanceof ic2.api.crops.ICropTile) {
          ICropTile crop = (ICropTile) tTileEntity;
          CropCard card = crop.getCrop();

          if (crop.getScanLevel() < 4) {
            rEUAmount += 10000;
            crop.setScanLevel((byte) 4);
          }
          if (card != null) {
            rEUAmount += 1000;
            tList.add(title("gt.scanner.title.crop"));
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.cropname",
                    GT_LanguageUtil.goldComp(card.name()),
                    GT_LanguageUtil.goldComp(crop.getGrowth()),
                    GT_LanguageUtil.goldComp(crop.getGain()),
                    GT_LanguageUtil.goldComp(crop.getResistance())));
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.fertilizer",
                    GT_LanguageUtil.goldComp(crop.getNutrientStorage()),
                    GT_LanguageUtil.goldComp(crop.getHydrationStorage()),
                    GT_LanguageUtil.goldComp(crop.getWeedExStorage()),
                    GT_LanguageUtil.goldComp(crop.getScanLevel())));
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.nutrients",
                    GT_LanguageUtil.goldComp(crop.getNutrients()),
                    GT_LanguageUtil.goldComp(crop.getHumidity()),
                    GT_LanguageUtil.goldComp(crop.getAirQuality())));
            String tString = "";
            for (String tAttribute : card.attributes()) tString += ", " + tAttribute;
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.attributes",
                    GT_LanguageUtil.goldComp(tString.replaceFirst(", ", ""))));
            tList.add(
                GT_LanguageUtil.trComp(
                    "gt.scanner.discoveredby",
                    GT_LanguageUtil.goldComp(card.discoveredBy())));
            if (!aWorld.isRemote && aPlayer.capabilities.isCreativeMode)
              crop.setSize((byte) Math.min(crop.getSize() + 1, crop.getCrop().maxSize()));
          }
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
    }
    try {
      if (tBlock instanceof IDebugableBlock) {
        rEUAmount += 500;
        ArrayList<String> temp =
            ((IDebugableBlock) tBlock).getDebugInfo(aPlayer, aX, aY, aZ, aScanLevel);
        if (temp != null && !temp.isEmpty()) {
          tList.add(title("gt.scanner.title.debug"));
          for (String tLine : temp) tList.add(GT_LanguageUtil.textComp(tLine));
        }
      }
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }

    GT_ScannerEvent tEvent =
        new GT_ScannerEvent(
            aWorld,
            aPlayer,
            aX,
            aY,
            aZ,
            (byte) aSide,
            aScanLevel,
            tBlock,
            tTileEntity,
            tList,
            aClickX,
            aClickY,
            aClickZ);
    tEvent.mEUCost = rEUAmount;
    MinecraftForge.EVENT_BUS.post(tEvent);
    if (!tEvent.isCanceled()) {
      aList.addAll(tList);
    }
    return tEvent.mEUCost;
  }
}

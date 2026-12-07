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
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.IFluidHandler;

/** Debug Scanner logic. */
public class GT_ScannerUtil {

  public static int getCoordinateScan(
      ArrayList<String> aList,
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

    ArrayList<String> tList = new ArrayList<String>();
    int rEUAmount = 0;

    TileEntity tTileEntity = aWorld.getTileEntity(aX, aY, aZ);

    Block tBlock = aWorld.getBlock(aX, aY, aZ);

    tList.add("-----");
    try {
      if (tTileEntity != null && tTileEntity instanceof IInventory)
        tList.add(
            "Name: "
                + ((IInventory) tTileEntity).getInventoryName()
                + "  ID: "
                + Block.getIdFromBlock(tBlock)
                + "  MetaData: "
                + aWorld.getBlockMetadata(aX, aY, aZ));
      else
        tList.add(
            "Name: "
                + tBlock.getUnlocalizedName()
                + "  ID: "
                + Block.getIdFromBlock(tBlock)
                + "  MetaData: "
                + aWorld.getBlockMetadata(aX, aY, aZ));
      tList.add("Block class: §e" + tBlock.getClass().getSimpleName());
      if (tTileEntity != null)
        tList.add("TileEntity class: §e" + tTileEntity.getClass().getSimpleName());
      tList.add(
          "Hardness: "
              + tBlock.getBlockHardness(aWorld, aX, aY, aZ)
              + "  Blast Resistance: "
              + tBlock.getExplosionResistance(
                  aPlayer, aWorld, aX, aY, aZ, aPlayer.posX, aPlayer.posY, aPlayer.posZ));
      tList.add("-----");
    } catch (Throwable e) {
      if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
    }
    if (tTileEntity != null) {
      try {
        if (tTileEntity instanceof IFluidHandler) {
          rEUAmount += 500;
          FluidTankInfo[] tTanks =
              ((IFluidHandler) tTileEntity).getTankInfo(ForgeDirection.getOrientation(aSide));
          if (tTanks != null)
            for (byte i = 0; i < tTanks.length; i++) {
              tList.add(
                  "Tank "
                      + i
                      + ": "
                      + (tTanks[i].fluid == null ? 0 : tTanks[i].fluid.amount)
                      + " / "
                      + tTanks[i].capacity
                      + " "
                      + (tTanks[i].fluid == null
                          ? ""
                          : GT_StringUtil.capitalizeString(
                              tTanks[i]
                                  .fluid
                                  .getFluid()
                                  .getUnlocalizedName()
                                  .replaceFirst("fluid.", ""))));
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
          tList.add(
              "Heat: "
                  + ((ic2.api.reactor.IReactor) tTileEntity).getHeat()
                  + "/"
                  + ((ic2.api.reactor.IReactor) tTileEntity).getMaxHeat()
                  + "  HEM: "
                  + ((ic2.api.reactor.IReactor) tTileEntity).getHeatEffectModifier()
                  + "  Base EU Output: " /* + ((ic2.api.reactor.IReactor)tTileEntity).getOutput()*/);
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.tile.IWrenchable) {
          rEUAmount += 100;
          tList.add(
              "Facing: "
                  + ((ic2.api.tile.IWrenchable) tTileEntity).getFacing()
                  + " / Chance: "
                  + (((ic2.api.tile.IWrenchable) tTileEntity).getWrenchDropRate() * 100)
                  + "%");
          tList.add(
              ((ic2.api.tile.IWrenchable) tTileEntity).wrenchCanRemove(aPlayer)
                  ? "You can remove this with a Wrench"
                  : "You can NOT remove this with a Wrench");
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergyTile) {
          rEUAmount += 200;
          // aList.add(((ic2.api.energy.tile.IEnergyTile)tTileEntity).isAddedToEnergyNet()?"Added to
          // E-net":"Not added to E-net! Bug?");
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergySink) {
          rEUAmount += 400;
          // aList.add("Demanded Energy: " +
          // ((ic2.api.energy.tile.IEnergySink)tTileEntity).demandsEnergy());
          tList.add("Sink Tier: " + ((ic2.api.energy.tile.IEnergySink) tTileEntity).getSinkTier());
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergySource) {
          rEUAmount += 400;
          // aList.add("Max Energy Output: " +
          // ((ic2.api.energy.tile.IEnergySource)tTileEntity).getMaxEnergyOutput());
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.energy.tile.IEnergyConductor) {
          rEUAmount += 200;
          tList.add(
              "Conduction Loss: "
                  + ((ic2.api.energy.tile.IEnergyConductor) tTileEntity).getConductionLoss());
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof BaseMetaTileEntity) {
          IMetaTileEntity tMTE = ((IGregTechTileEntity) tTileEntity).getMetaTileEntity();
          if (tMTE instanceof MetaTileEntity && ((MetaTileEntity) tMTE).isElectric()) {
            if (((MetaTileEntity) tMTE).isEnetInput())
              tList.add(
                  "Accepted input: "
                      + ((BaseMetaTileEntity) tTileEntity).getInputVoltage()
                      + " EU");
            if (((MetaTileEntity) tMTE).isEnetOutput())
              tList.add(
                  "Accepted output: "
                      + ((BaseMetaTileEntity) tTileEntity).getOutputVoltage()
                      + " EU");
          }
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof ic2.api.tile.IEnergyStorage) {
          rEUAmount += 200;
          tList.add(
              "Contained Energy: "
                  + ((ic2.api.tile.IEnergyStorage) tTileEntity).getStored()
                  + " of "
                  + ((ic2.api.tile.IEnergyStorage) tTileEntity).getCapacity());
          // aList.add(((ic2.api.tile.IEnergyStorage)tTileEntity).isTeleporterCompatible(ic2.api.Direction.YP)?"Teleporter Compatible":"Not Teleporter Compatible");
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof IUpgradableMachine) {
          rEUAmount += 500;
          int tValue = 0;
          tList.add("** Machine upgrades **");
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getOverclockerUpgradeCount()))
            tList.add(" - " + tValue + " Overclocker Upgrades");
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getTransformerUpgradeCount()))
            tList.add(" - " + tValue + " Transformer Upgrades");
          if (0 < (tValue = ((IUpgradableMachine) tTileEntity).getUpgradeStorageVolume()))
            tList.add(" - " + tValue + " Upgraded EU Capacity");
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
                tList.add("Energy consumption: " + tEUt + " EU/t");
              }
            }
          }
          if (tMaxProgress >= 20)
            tList.add("Progress: " + tProgress / 20 + "s / " + tMaxProgress / 20 + "s");
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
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
          if (tString != null && !tString.equals("")) tList.add(tString);
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
      try {
        if (tTileEntity instanceof IGregTechTileEntity) {
          tList.add("Owned by: " + ((IGregTechTileEntity) tTileEntity).getOwnerName());
        }
      } catch (Throwable e) {
        if (GregTech_API.DEBUG_MODE) GT_Log.log.catching(e);
      }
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
            tList.add(
                "Type -- Crop-Name: "
                    + card.name()
                    + "  Growth: "
                    + crop.getGrowth()
                    + "  Gain: "
                    + crop.getGain()
                    + "  Resistance: "
                    + crop.getResistance());
            tList.add(
                "Plant -- Fertilizer: "
                    + crop.getNutrientStorage()
                    + "  Water: "
                    + crop.getHydrationStorage()
                    + "  Weed-Ex: "
                    + crop.getWeedExStorage()
                    + "  Scan-Level: "
                    + crop.getScanLevel());
            tList.add(
                "Environment -- Nutrients: "
                    + crop.getNutrients()
                    + "  Humidity: "
                    + crop.getHumidity()
                    + "  Air-Quality: "
                    + crop.getAirQuality());
            String tString = "";
            for (String tAttribute : card.attributes()) tString += ", " + tAttribute;
            tList.add("Attributes:" + tString.replaceFirst(",", ""));
            tList.add("Discovered by: " + card.discoveredBy());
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
        if (temp != null) tList.addAll(temp);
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

package gregtechmod.loaders.misc;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_CoverIDs;
import gregtechmod.api.enums.GT_CoverIcons;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_OreDictUnificator;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import gregtechmod.common.items.GT_MetaItem_Component;
import gregtechmod.common.items.GT_MetaItem_Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

public class GT_CoverLoader implements Runnable {
  @Override
  public void run() {
    GregTech_API.sCovers.put(-1, GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_COVER.INDEX]);
    GregTech_API.sCovers.put(-2, GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.NO_REDSTONE_COVER.INDEX]);

    GregTech_API.registerCover(
        GT_MetaItem_Material.instance.getStack(GT_CoverIDs.REDSTONE_ENERGY_METER.ID, 1), GT_BlockMetaID_Machine.mIcons[10]);

    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.ACTIVE_MACHINE_DETECTOR.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.ACTIVE_MACHINE_DETECTOR.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_MACHINE_CONTROLLER.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_MACHINE_CONTROLLER.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_ENERGY_METER.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_ENERGY_METER.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.ENERGY_FLOW_CIRCUIT.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.ENERGY_FLOW_CIRCUIT.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.DATA_CONTROL_CIRCUIT.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.DATA_CONTROL_CIRCUIT.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.COMPUTER_MONITOR.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.COMPUTER_MONITOR.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.CONVEYOR_MODULE.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.CONVEYOR_MODULE.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.PUMP_MODULE.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.PUMP_MODULE.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.SOLAR_PANEL.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.SOLAR_PANEL.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.ITEM_TRANSPORT_VALVE.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.ITEM_TRANSPORT_VALVE.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.DRAIN.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.DRAIN.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_LIQUID_DETECTOR.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_LIQUID_DETECTOR.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_ITEM_DETECTOR.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_ITEM_DETECTOR.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.CRAFTING_MODULE.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.CRAFTING_MODULE.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.LV_SOLAR_PANEL.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.SOLAR_PANEL.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.MV_SOLAR_PANEL.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.SOLAR_PANEL.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.HV_SOLAR_PANEL.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.SOLAR_PANEL.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.SHUTTER.ID, 1), GT_BlockMetaID_Machine.mShutterCoverIcon);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_RECEIVER_IN.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_RECEIVER_IN.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_RECEIVER_OUT.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_RECEIVER_OUT.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_TRANSMITTER_IN.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_TRANSMITTER_IN.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_TRANSMITTER_OUT.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_TRANSMITTER_OUT.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_CONDUCTOR.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_CONDUCTOR.INDEX]);
    GregTech_API.registerCover(
        GT_MetaItem_Component.instance.getStack(GT_CoverIDs.REDSTONE_SIGNALIZER.ID, 1), GT_BlockMetaID_Machine.mIcons[GT_CoverIcons.REDSTONE_SIGNALIZER.INDEX]);

    try {
      GregTech_API.registerCover(
          GT_MetaItem_Material.instance.getStack(60, 1), Blocks.planks.getIcon(0, 0));
      GregTech_API.registerCover(
          GT_MetaItem_Material.instance.getStack(61, 1), Blocks.planks.getIcon(0, 1));
      GregTech_API.registerCover(
          GT_MetaItem_Material.instance.getStack(62, 1), Blocks.planks.getIcon(0, 2));
      GregTech_API.registerCover(
          GT_MetaItem_Material.instance.getStack(63, 1), Blocks.planks.getIcon(0, 3));
    } catch (Throwable e) {
      GregTech_API.registerCover(GT_MetaItem_Material.instance.getStack(60, 1), "");
      GregTech_API.registerCover(GT_MetaItem_Material.instance.getStack(61, 1), "");
      GregTech_API.registerCover(GT_MetaItem_Material.instance.getStack(62, 1), "");
      GregTech_API.registerCover(GT_MetaItem_Material.instance.getStack(63, 1), "");
    }

    for (byte i = 0; i < 16; i++) {
      if (GregTech_API.gregtechmod.isClientSide()) {
        GregTech_API.registerCover(new ItemStack(Blocks.carpet, 1, i), Blocks.wool.getIcon(0, i));
      } else {
        GregTech_API.registerCover(new ItemStack(Blocks.carpet, 1, i), (IIcon) null);
      }
    }

    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateCoal"), "coal_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateIron"), "iron_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateGold"), "gold_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateLapis"), "lapis_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateDiamond"), "diamond_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateEmerald"), "emerald_block");
    GregTech_API.registerCover(GT_OreDictUnificator.getOres("plateRedstone"), "redstone_block");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateRefinedIron"),
        GregTech_API.IC2_TEXTURE_PATH + "machine/blockMachine");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateTin"), GregTech_API.IC2_TEXTURE_PATH + "blockMetalTin");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateCopper"),
        GregTech_API.IC2_TEXTURE_PATH + "blockMetalCopper");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateBronze"),
        GregTech_API.IC2_TEXTURE_PATH + "blockMetalBronze");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateUranium"),
        GregTech_API.IC2_TEXTURE_PATH + "blockMetalUranium:1");
    GregTech_API.registerCover(
        GT_OreDictUnificator.getOres("plateAlloyAdvanced"),
        GregTech_API.IC2_TEXTURE_PATH + "blockAlloy");

    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorPlating", 1),
        GregTech_API.IC2_TEXTURE_PATH + "generator/blockNuclearReactor:1");
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorPlatingHeat", 1),
        GregTech_API.IC2_TEXTURE_PATH + "generator/blockNuclearReactor:1");
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorPlatingExplosive", 1),
        GregTech_API.IC2_TEXTURE_PATH + "generator/blockNuclearReactor:1");
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorVent", 1, 1), GT_BlockMetaID_Machine.mIcons[259]);
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorVentCore", 1, 1), GT_BlockMetaID_Machine.mIcons[259]);
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorVentGold", 1, 1), GT_BlockMetaID_Machine.mIcons[111]);
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorVentSpread", 1), GT_BlockMetaID_Machine.mIcons[258]);
    GregTech_API.registerCover(
        GT_ModHandler.getIC2Item("reactorVentDiamond", 1, 1), GT_BlockMetaID_Machine.mIcons[111]);
  }
}

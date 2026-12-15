package gregtechmod.common;

import gregtechmod.api.enums.GT_GUIIDs;
import cpw.mods.fml.common.network.IGuiHandler;
import gregtechmod.api.gui.GT_Container_BasicMachine;
import gregtechmod.api.gui.GT_Container_BasicTank;
import gregtechmod.api.gui.GT_Container_MultiMachine;
import gregtechmod.api.gui.GT_GUIContainer_BasicMachine;
import gregtechmod.api.gui.GT_GUIContainer_MultiMachine;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.common.containers.GT_ContainerMetaID_Machine;
import gregtechmod.common.containers.GT_Container_1by1;
import gregtechmod.common.containers.GT_Container_2by2;
import gregtechmod.common.containers.GT_Container_3by3;
import gregtechmod.common.containers.GT_Container_4by4;
import gregtechmod.common.containers.GT_Container_AESU_Meta;
import gregtechmod.common.containers.GT_Container_AdvancedPump;
import gregtechmod.common.containers.GT_Container_AdvancedTranslocator;
import gregtechmod.common.containers.GT_Container_AdvancedWorkbench;
import gregtechmod.common.containers.GT_Container_BlastFurnace;
import gregtechmod.common.containers.GT_Container_BronzeBlastFurnace;
import gregtechmod.common.containers.GT_Container_BronzeBoiler;
import gregtechmod.common.containers.GT_Container_BronzeWorkbench;
import gregtechmod.common.containers.GT_Container_Centrifuge;
import gregtechmod.common.containers.GT_Container_ChemicalReactor;
import gregtechmod.common.containers.GT_Container_CropHarvestor;
import gregtechmod.common.containers.GT_Container_DistillationTower;
import gregtechmod.common.containers.GT_Container_ElectricAutoWorkbench;
import gregtechmod.common.containers.GT_Container_ElectricBufferAdvanced;
import gregtechmod.common.containers.GT_Container_ElectricBufferLarge;
import gregtechmod.common.containers.GT_Container_ElectricBufferSmall;
import gregtechmod.common.containers.GT_Container_ElectricFilter;
import gregtechmod.common.containers.GT_Container_ElectricInventoryManager;
import gregtechmod.common.containers.GT_Container_ElectricItemClearer;
import gregtechmod.common.containers.GT_Container_ElectricRegulatorAdvanced;
import gregtechmod.common.containers.GT_Container_ElectricRetrieverAdvanced;
import gregtechmod.common.containers.GT_Container_ElectricSorter;
import gregtechmod.common.containers.GT_Container_ElectricTypeFilter;
import gregtechmod.common.containers.GT_Container_ElectricTypeSorter;
import gregtechmod.common.containers.GT_Container_Electrolyzer;
import gregtechmod.common.containers.GT_Container_FusionComputer;
import gregtechmod.common.containers.GT_Container_Grinder;
import gregtechmod.common.containers.GT_Container_IDSU_Meta;
import gregtechmod.common.containers.GT_Container_ImplosionCompressor;
import gregtechmod.common.containers.GT_Container_Item_Destructopack;
import gregtechmod.common.containers.GT_Container_MagicEnergyAbsorber;
import gregtechmod.common.containers.GT_Container_MaintenanceHatch;
import gregtechmod.common.containers.GT_Container_Printer;
import gregtechmod.common.containers.GT_Container_RedstoneCircuitBlock;
import gregtechmod.common.containers.GT_Container_RockBreaker;
import gregtechmod.common.containers.GT_Container_Safe;
import gregtechmod.common.containers.GT_Container_Sawmill;
import gregtechmod.common.containers.GT_Container_Scrapboxinator;
import gregtechmod.common.containers.GT_Container_Sonictron;
import gregtechmod.common.containers.GT_Container_SteelBoiler;
import gregtechmod.common.containers.GT_Container_Teleporter;
import gregtechmod.common.containers.GT_Container_TradeOMat_Inventory_Money;
import gregtechmod.common.containers.GT_Container_TradeOMat_Inventory_Objects;
import gregtechmod.common.containers.GT_Container_TradeOMat_Main;
import gregtechmod.common.containers.GT_Container_TradeOMat_Settings;
import gregtechmod.common.containers.GT_Container_Translocator;
import gregtechmod.common.containers.GT_Container_VacuumFreezer;
import gregtechmod.common.containers.UniversalMacerator;
import gregtechmod.common.gui.GT_GUIContainerMetaID_Machine;
import gregtechmod.common.gui.GT_GUIContainer_1by1;
import gregtechmod.common.gui.GT_GUIContainer_2by2;
import gregtechmod.common.gui.GT_GUIContainer_3by3;
import gregtechmod.common.gui.GT_GUIContainer_4by4;
import gregtechmod.common.gui.GT_GUIContainer_AESU_Meta;
import gregtechmod.common.gui.GT_GUIContainer_AdvancedPump;
import gregtechmod.common.gui.GT_GUIContainer_AdvancedTranslocator;
import gregtechmod.common.gui.GT_GUIContainer_AdvancedWorkbench;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_AlloySmelter;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Assembler;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Bender;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Canner;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Compressor;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Cutter;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_E_Furnace;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Extractor;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Extruder;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Lathe;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Macerator;
import gregtechmod.common.gui.GT_GUIContainer_BasicMachine_Wiremill;
import gregtechmod.common.gui.GT_GUIContainer_BlastFurnace;
import gregtechmod.common.gui.GT_GUIContainer_BronzeBlastFurnace;
import gregtechmod.common.gui.GT_GUIContainer_BronzeBoiler;
import gregtechmod.common.gui.GT_GUIContainer_BronzeWorkbench;
import gregtechmod.common.gui.GT_GUIContainer_Centrifuge;
import gregtechmod.common.gui.GT_GUIContainer_ChemicalReactor;
import gregtechmod.common.gui.GT_GUIContainer_CropHarvestor;
import gregtechmod.common.gui.GT_GUIContainer_Destructopack;
import gregtechmod.common.gui.GT_GUIContainer_DieselGenerator;
import gregtechmod.common.gui.GT_GUIContainer_DigitalTank;
import gregtechmod.common.gui.GT_GUIContainer_DistillationTower;
import gregtechmod.common.gui.GT_GUIContainer_ElectricAutoWorkbench;
import gregtechmod.common.gui.GT_GUIContainer_ElectricBufferAdvanced;
import gregtechmod.common.gui.GT_GUIContainer_ElectricBufferLarge;
import gregtechmod.common.gui.GT_GUIContainer_ElectricBufferSmall;
import gregtechmod.common.gui.GT_GUIContainer_ElectricFilter;
import gregtechmod.common.gui.GT_GUIContainer_ElectricInventoryManager;
import gregtechmod.common.gui.GT_GUIContainer_ElectricItemClearer;
import gregtechmod.common.gui.GT_GUIContainer_ElectricRegulatorAdvanced;
import gregtechmod.common.gui.GT_GUIContainer_ElectricRetrieverAdvanced;
import gregtechmod.common.gui.GT_GUIContainer_ElectricSorter;
import gregtechmod.common.gui.GT_GUIContainer_ElectricTypeFilter;
import gregtechmod.common.gui.GT_GUIContainer_ElectricTypeSorter;
import gregtechmod.common.gui.GT_GUIContainer_Electrolyzer;
import gregtechmod.common.gui.GT_GUIContainer_FusionComputer;
import gregtechmod.common.gui.GT_GUIContainer_FusionExtractor;
import gregtechmod.common.gui.GT_GUIContainer_FusionInjector;
import gregtechmod.common.gui.GT_GUIContainer_GasTurbine;
import gregtechmod.common.gui.GT_GUIContainer_Grinder;
import gregtechmod.common.gui.GT_GUIContainer_Hatch_Input;
import gregtechmod.common.gui.GT_GUIContainer_Hatch_Output;
import gregtechmod.common.gui.GT_GUIContainer_IDSU_Meta;
import gregtechmod.common.gui.GT_GUIContainer_ImplosionCompressor;
import gregtechmod.common.gui.GT_GUIContainer_MagicEnergyAbsorber;
import gregtechmod.common.gui.GT_GUIContainer_MagicEnergyConverter;
import gregtechmod.common.gui.GT_GUIContainer_MaintenanceHatch;
import gregtechmod.common.gui.GT_GUIContainer_PlasmaGenerator;
import gregtechmod.common.gui.GT_GUIContainer_Quantumtank;
import gregtechmod.common.gui.GT_GUIContainer_RedstoneCircuitBlock;
import gregtechmod.common.gui.GT_GUIContainer_RockBreaker;
import gregtechmod.common.gui.GT_GUIContainer_Safe;
import gregtechmod.common.gui.GT_GUIContainer_Sawmill;
import gregtechmod.common.gui.GT_GUIContainer_Scrapboxinator;
import gregtechmod.common.gui.GT_GUIContainer_SemifluidGenerator;
import gregtechmod.common.gui.GT_GUIContainer_Sonictron;
import gregtechmod.common.gui.GT_GUIContainer_SteelBoiler;
import gregtechmod.common.gui.GT_GUIContainer_Teleporter;
import gregtechmod.common.gui.GT_GUIContainer_ThermalGenerator;
import gregtechmod.common.gui.GT_GUIContainer_TradeOMat_Inventory_Money;
import gregtechmod.common.gui.GT_GUIContainer_TradeOMat_Inventory_Objects;
import gregtechmod.common.gui.GT_GUIContainer_TradeOMat_Main;
import gregtechmod.common.gui.GT_GUIContainer_TradeOMat_Settings;
import gregtechmod.common.gui.GT_GUIContainer_Translocator;
import gregtechmod.common.gui.GT_GUIContainer_VacuumFreezer;
import gregtechmod.common.gui.GUI_Printer;
import gregtechmod.common.gui.GUI_UniversalMacerator;
import gregtechmod.common.tileentities.deprecated.GT_TileEntityMetaID_Machine;
import gregtechmod.common.tileentities.deprecated.GT_TileEntity_Sonictron;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class GT_GUIHandler implements IGuiHandler {

  public GT_GUIHandler() {
    //		NetworkRegistry.instance().registerGuiHandler(GregTech_API.gregtechmod, this);
  }

  @Override
  public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
    TileEntity tTileEntity = world.getTileEntity(x, y, z);
    if (ID == GT_GUIIDs.LEGACY_MACHINE.ID)
      return new GT_ContainerMetaID_Machine(
          player.inventory, (GT_TileEntityMetaID_Machine) tTileEntity);

    if (ID == GT_GUIIDs.SONICTRON.ID)
      return new GT_Container_Sonictron(player.inventory, (GT_TileEntity_Sonictron) tTileEntity);

    if (ID == GT_GUIIDs.ITEM_DESTRUCTOPACK.ID)
      return new GT_Container_Item_Destructopack(player.inventory, player.getCurrentEquippedItem());

    if (ID == GT_GUIIDs.CHARGER_BOX.ID) return new GT_Container_1by1(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BATTERY_BOX.ID) return new GT_Container_2by2(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BATTERY_CHARGER.ID) return new GT_Container_3by3(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.LARGE_CHARGER.ID) return new GT_Container_4by4(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_AUTO_WORKBENCH.ID)
      return new GT_Container_ElectricAutoWorkbench(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRANSLOCATOR.ID)
      return new GT_Container_Translocator(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_SMALL.ID)
      return new GT_Container_ElectricBufferSmall(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_LARGE.ID)
      return new GT_Container_ElectricBufferLarge(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ADVANCED_TRANSLOCATOR.ID)
      return new GT_Container_AdvancedTranslocator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_ADVANCED.ID)
      return new GT_Container_ElectricBufferAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ROCK_BREAKER.ID)
      return new GT_Container_RockBreaker(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_SORTER.ID)
      return new GT_Container_ElectricSorter(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_ITEM_CLEARER.ID)
      return new GT_Container_ElectricItemClearer(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTROLYZER.ID)
      return new GT_Container_Electrolyzer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CROP_HARVESTOR.ID)
      return new GT_Container_CropHarvestor(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SCRAPBOXINATOR.ID)
      return new GT_Container_Scrapboxinator(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.GRINDER.ID)
      return new GT_Container_Grinder(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BLAST_FURNACE.ID)
      return new GT_Container_BlastFurnace(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.QUANTUM_TANK.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.IMPLOSION_COMPRESSOR.ID)
      return new GT_Container_ImplosionCompressor(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SAWMILL.ID)
      return new GT_Container_Sawmill(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DIESEL_GENERATOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.GAS_TURBINE.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.THERMAL_GENERATOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SEMIFLUID_GENERATOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PLASMA_GENERATOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.VACUUM_FREEZER.ID)
      return new GT_Container_VacuumFreezer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_REGULATOR_ADVANCED.ID)
      return new GT_Container_ElectricRegulatorAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CHEMICAL_REACTOR.ID)
      return new GT_Container_ChemicalReactor(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAGIC_ENERGY_CONVERTER.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAGIC_ENERGY_ABSORBER.ID)
      return new GT_Container_MagicEnergyAbsorber(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DISTILLATION_TOWER.ID)
      return new GT_Container_DistillationTower(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SAFE.ID)
      return new GT_Container_Safe(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_INVENTORY_MANAGER.ID)
      return new GT_Container_ElectricInventoryManager(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ADVANCED_PUMP.ID)
      return new GT_Container_AdvancedPump(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MACERATOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.EXTRACTOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.COMPRESSOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.RECYCLER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_FURNACE.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.WIREMILL.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ALLOY_SMELTER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CANNER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_TYPE_SORTER.ID)
      return new GT_Container_ElectricTypeSorter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BENDER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ASSEMBLER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PRINTER.ID)
      return new GT_Container_Printer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.FUSION_COMPUTER.ID)
      return new GT_Container_FusionComputer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.FUSION_INJECTOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.FUSION_EXTRACTOR.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CENTRIFUGE.ID)
      return new GT_Container_Centrifuge(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.REDSTONE_CIRCUIT_BLOCK.ID)
      return new GT_Container_RedstoneCircuitBlock(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MICROWAVE.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PULVERIZER.ID)
      return new UniversalMacerator(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.AESU.ID)
      return new GT_Container_AESU_Meta(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.IDSU.ID)
      return new GT_Container_IDSU_Meta(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TELEPORTER.ID)
      return new GT_Container_Teleporter(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.HATCH_INPUT.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.HATCH_OUTPUT.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAINTENANCE_HATCH.ID)
      return new GT_Container_MaintenanceHatch(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MULTI_MACHINE_1.ID)
      return new GT_Container_MultiMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MULTI_MACHINE_2.ID)
      return new GT_Container_MultiMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    // free 158
    if (ID == GT_GUIIDs.LATHE.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ADVANCED_CRAFTING_TABLE.ID)
      return new GT_Container_AdvancedWorkbench(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_CRAFTING_TABLE.ID)
      return new GT_Container_BronzeWorkbench(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PLATE_CUTTER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_BOILER.ID)
      return new GT_Container_BronzeBoiler(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_MACERATOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_FURNACE.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_ALLOY_SMELTER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_STEAM_HAMMER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_COMPRESSOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_EXTRACTOR.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_BLAST_FURNACE.ID)
      return new GT_Container_BronzeBlastFurnace(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.STEEL_BOILER.ID)
      return new GT_Container_SteelBoiler(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.STEEL_FURNACE.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_FILTER.ID)
      return new GT_Container_ElectricFilter(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_TYPE_FILTER.ID)
      return new GT_Container_ElectricTypeFilter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DIGITAL_TANK.ID)
      return new GT_Container_BasicTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_OBJECTS.ID)
      return new GT_Container_TradeOMat_Inventory_Objects(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_MAIN.ID)
      return new GT_Container_TradeOMat_Main(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_MONEY.ID)
      return new GT_Container_TradeOMat_Inventory_Money(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_SETTINGS.ID)
      return new GT_Container_TradeOMat_Settings(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SCANNER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.EXTRUDER.ID)
      return new GT_Container_BasicMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_RETRIEVER_ADVANCED.ID)
      return new GT_Container_ElectricRetrieverAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    return null;
  }

  @Override
  public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
    TileEntity tTileEntity = world.getTileEntity(x, y, z);
    if (ID == GT_GUIIDs.LEGACY_MACHINE.ID)
      return new GT_GUIContainerMetaID_Machine(
          player.inventory, (GT_TileEntityMetaID_Machine) tTileEntity, "");

    if (ID == GT_GUIIDs.SONICTRON.ID)
      return new GT_GUIContainer_Sonictron(player.inventory, (GT_TileEntity_Sonictron) tTileEntity);

    if (ID == GT_GUIIDs.ITEM_DESTRUCTOPACK.ID)
      return new GT_GUIContainer_Destructopack(player.inventory, player.getCurrentEquippedItem());

    if (ID == GT_GUIIDs.CHARGER_BOX.ID)
      return new GT_GUIContainer_1by1(player.inventory, (IGregTechTileEntity) tTileEntity, "");
    if (ID == GT_GUIIDs.BATTERY_BOX.ID)
      return new GT_GUIContainer_2by2(player.inventory, (IGregTechTileEntity) tTileEntity, "");
    if (ID == GT_GUIIDs.BATTERY_CHARGER.ID)
      return new GT_GUIContainer_3by3(player.inventory, (IGregTechTileEntity) tTileEntity, "");
    if (ID == GT_GUIIDs.LARGE_CHARGER.ID)
      return new GT_GUIContainer_4by4(player.inventory, (IGregTechTileEntity) tTileEntity, "");
    if (ID == GT_GUIIDs.ELECTRIC_AUTO_WORKBENCH.ID)
      return new GT_GUIContainer_ElectricAutoWorkbench(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRANSLOCATOR.ID)
      return new GT_GUIContainer_Translocator(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_SMALL.ID)
      return new GT_GUIContainer_ElectricBufferSmall(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_LARGE.ID)
      return new GT_GUIContainer_ElectricBufferLarge(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ADVANCED_TRANSLOCATOR.ID)
      return new GT_GUIContainer_AdvancedTranslocator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_BUFFER_ADVANCED.ID)
      return new GT_GUIContainer_ElectricBufferAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ROCK_BREAKER.ID)
      return new GT_GUIContainer_RockBreaker(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_SORTER.ID)
      return new GT_GUIContainer_ElectricSorter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_ITEM_CLEARER.ID)
      return new GT_GUIContainer_ElectricItemClearer(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTROLYZER.ID)
      return new GT_GUIContainer_Electrolyzer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CROP_HARVESTOR.ID)
      return new GT_GUIContainer_CropHarvestor(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SCRAPBOXINATOR.ID)
      return new GT_GUIContainer_Scrapboxinator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.GRINDER.ID)
      return new GT_GUIContainer_Grinder(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BLAST_FURNACE.ID)
      return new GT_GUIContainer_BlastFurnace(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.QUANTUM_TANK.ID)
      return new GT_GUIContainer_Quantumtank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.IMPLOSION_COMPRESSOR.ID)
      return new GT_GUIContainer_ImplosionCompressor(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SAWMILL.ID)
      return new GT_GUIContainer_Sawmill(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DIESEL_GENERATOR.ID)
      return new GT_GUIContainer_DieselGenerator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.GAS_TURBINE.ID)
      return new GT_GUIContainer_GasTurbine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.THERMAL_GENERATOR.ID)
      return new GT_GUIContainer_ThermalGenerator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SEMIFLUID_GENERATOR.ID)
      return new GT_GUIContainer_SemifluidGenerator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PLASMA_GENERATOR.ID)
      return new GT_GUIContainer_PlasmaGenerator(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.VACUUM_FREEZER.ID)
      return new GT_GUIContainer_VacuumFreezer(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_REGULATOR_ADVANCED.ID)
      return new GT_GUIContainer_ElectricRegulatorAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CHEMICAL_REACTOR.ID)
      return new GT_GUIContainer_ChemicalReactor(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAGIC_ENERGY_CONVERTER.ID)
      return new GT_GUIContainer_MagicEnergyConverter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAGIC_ENERGY_ABSORBER.ID)
      return new GT_GUIContainer_MagicEnergyAbsorber(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DISTILLATION_TOWER.ID)
      return new GT_GUIContainer_DistillationTower(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SAFE.ID)
      return new GT_GUIContainer_Safe(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_INVENTORY_MANAGER.ID)
      return new GT_GUIContainer_ElectricInventoryManager(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ADVANCED_PUMP.ID)
      return new GT_GUIContainer_AdvancedPump(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MACERATOR.ID)
      return new GT_GUIContainer_BasicMachine_Macerator(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Macerator.name",
          "Macerator.png");
    if (ID == GT_GUIIDs.EXTRACTOR.ID)
      return new GT_GUIContainer_BasicMachine_Extractor(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Extractor.name",
          "Extractor.png");
    if (ID == GT_GUIIDs.COMPRESSOR.ID)
      return new GT_GUIContainer_BasicMachine_Compressor(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Compressor.name",
          "Compressor.png");
    if (ID == GT_GUIIDs.RECYCLER.ID)
      return new GT_GUIContainer_BasicMachine(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Recycler.name", "Recycler.png");
    if (ID == GT_GUIIDs.ELECTRIC_FURNACE.ID)
      return new GT_GUIContainer_BasicMachine_E_Furnace(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_E_Furnace.name",
          "E_Furnace.png");
    if (ID == GT_GUIIDs.WIREMILL.ID)
      return new GT_GUIContainer_BasicMachine_Wiremill(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Wiremill.name", "Wiremill.png");
    if (ID == GT_GUIIDs.ALLOY_SMELTER.ID)
      return new GT_GUIContainer_BasicMachine_AlloySmelter(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_AlloySmelter.name",
          "E_Furnace.png");
    if (ID == GT_GUIIDs.CANNER.ID)
      return new GT_GUIContainer_BasicMachine_Canner(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Canner.name", "Canner.png");
    if (ID == GT_GUIIDs.ELECTRIC_TYPE_SORTER.ID)
      return new GT_GUIContainer_ElectricTypeSorter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BENDER.ID)
      return new GT_GUIContainer_BasicMachine_Bender(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Bender.name", "Bender.png");
    if (ID == GT_GUIIDs.ASSEMBLER.ID)
      return new GT_GUIContainer_BasicMachine_Assembler(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Assembler.name",
          "Assembler.png");
    if (ID == GT_GUIIDs.PRINTER.ID)
      return new GUI_Printer(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Printer.name", "Printer.png");
    if (ID == GT_GUIIDs.FUSION_COMPUTER.ID)
      return new GT_GUIContainer_FusionComputer(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.FUSION_INJECTOR.ID)
      return new GT_GUIContainer_FusionInjector(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.FUSION_EXTRACTOR.ID)
      return new GT_GUIContainer_FusionExtractor(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.CENTRIFUGE.ID)
      return new GT_GUIContainer_Centrifuge(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.REDSTONE_CIRCUIT_BLOCK.ID)
      return new GT_GUIContainer_RedstoneCircuitBlock(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MICROWAVE.ID)
      return new GT_GUIContainer_BasicMachine_E_Furnace(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Microwave.name",
          "E_Furnace.png");
    if (ID == GT_GUIIDs.PULVERIZER.ID)
      return new GUI_UniversalMacerator(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_Pulverizer.name",
          "UniversalMacerator.png");
    if (ID == GT_GUIIDs.AESU.ID)
      return new GT_GUIContainer_AESU_Meta(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.IDSU.ID)
      return new GT_GUIContainer_IDSU_Meta(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TELEPORTER.ID)
      return new GT_GUIContainer_Teleporter(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.HATCH_INPUT.ID)
      return new GT_GUIContainer_Hatch_Input(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.HATCH_OUTPUT.ID)
      return new GT_GUIContainer_Hatch_Output(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MAINTENANCE_HATCH.ID)
      return new GT_GUIContainer_MaintenanceHatch(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MULTI_MACHINE_1.ID)
      return new GT_GUIContainer_MultiMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.MULTI_MACHINE_2.ID)
      return new GT_GUIContainer_MultiMachine(player.inventory, (IGregTechTileEntity) tTileEntity);
    // free 158
    if (ID == GT_GUIIDs.LATHE.ID)
      return new GT_GUIContainer_BasicMachine_Lathe(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Lathe.name", "Lathe.png");
    if (ID == GT_GUIIDs.ADVANCED_CRAFTING_TABLE.ID)
      return new GT_GUIContainer_AdvancedWorkbench(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_CRAFTING_TABLE.ID)
      return new GT_GUIContainer_BronzeWorkbench(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.PLATE_CUTTER.ID)
      return new GT_GUIContainer_BasicMachine_Cutter(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Cutter.name", "Cutter.png");
    if (ID == GT_GUIIDs.BRONZE_BOILER.ID)
      return new GT_GUIContainer_BronzeBoiler(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.BRONZE_MACERATOR.ID)
      return new GT_GUIContainer_BasicMachine(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_BronzeMacerator.name",
          "BronzeMacerator.png");
    if (ID == GT_GUIIDs.BRONZE_FURNACE.ID)
      return new GT_GUIContainer_BasicMachine_E_Furnace(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_BronzeFurnace.name",
          "BronzeFurnace.png");
    if (ID == GT_GUIIDs.BRONZE_ALLOY_SMELTER.ID)
      return new GT_GUIContainer_BasicMachine_AlloySmelter(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "steam_alloy_smelter.gui",
          "BronzeFurnace.png");
    if (ID == GT_GUIIDs.BRONZE_STEAM_HAMMER.ID)
      return new GT_GUIContainer_BasicMachine(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "steam_hammerer.gui",
          "BronzeHammer.png",
          (byte) 6,
          (byte) 3);
    if (ID == GT_GUIIDs.BRONZE_COMPRESSOR.ID)
      return new GT_GUIContainer_BasicMachine_Compressor(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "steam_compressor.gui",
          "BronzeCompressor.png");
    if (ID == GT_GUIIDs.BRONZE_EXTRACTOR.ID)
      return new GT_GUIContainer_BasicMachine_Extractor(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "steam_extractor.gui",
          "BronzeExtractor.png");
    if (ID == GT_GUIIDs.BRONZE_BLAST_FURNACE.ID)
      return new GT_GUIContainer_BronzeBlastFurnace(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.STEEL_BOILER.ID)
      return new GT_GUIContainer_SteelBoiler(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.STEEL_FURNACE.ID)
      return new GT_GUIContainer_BasicMachine_E_Furnace(
          player.inventory,
          (IGregTechTileEntity) tTileEntity,
          "GT_SteelFurnace.name",
          "SteelFurnace.png");
    if (ID == GT_GUIIDs.ELECTRIC_FILTER.ID)
      return new GT_GUIContainer_ElectricFilter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.ELECTRIC_TYPE_FILTER.ID)
      return new GT_GUIContainer_ElectricTypeFilter(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.DIGITAL_TANK.ID)
      return new GT_GUIContainer_DigitalTank(player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_OBJECTS.ID)
      return new GT_GUIContainer_TradeOMat_Inventory_Objects(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_MAIN.ID)
      return new GT_GUIContainer_TradeOMat_Main(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_MONEY.ID)
      return new GT_GUIContainer_TradeOMat_Inventory_Money(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.TRADE_O_MAT_SETTINGS.ID)
      return new GT_GUIContainer_TradeOMat_Settings(
          player.inventory, (IGregTechTileEntity) tTileEntity);
    if (ID == GT_GUIIDs.SCANNER.ID)
      return new GT_GUIContainer_BasicMachine(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Scanner.name", "Scanner.png");
    if (ID == GT_GUIIDs.EXTRUDER.ID)
      return new GT_GUIContainer_BasicMachine_Extruder(
          player.inventory, (IGregTechTileEntity) tTileEntity, "GT_Extruder.name", "Extruder.png");
    if (ID == GT_GUIIDs.ELECTRIC_RETRIEVER_ADVANCED.ID)
      return new GT_GUIContainer_ElectricRetrieverAdvanced(
          player.inventory, (IGregTechTileEntity) tTileEntity);

    return null;
  }
}

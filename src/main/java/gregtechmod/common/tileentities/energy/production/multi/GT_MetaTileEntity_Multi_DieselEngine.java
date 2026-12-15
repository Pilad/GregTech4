package gregtechmod.common.tileentities.energy.production.multi;
import gregtechmod.api.enums.GT_Casings;
import gregtechmod.common.render.hologram.DieselEngine;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IHologramProvider;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.api.interfaces.IRecipeWorkable;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Dynamo;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Input;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Maintenance;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Muffler;
import gregtechmod.api.metatileentity.implementations.MTEWorkableMultiblock;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_MultiblockTooltipBuilder;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.api.util.InfoBuilder;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import gregtechmod.common.blocks.GT_BlockMetaID_Block;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.common.recipe.logic.GeneratorRecipeLogic;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraftforge.fluids.FluidStack;

/**
 * Large Diesel Engine - a multiblock generator, which burns Diesel Fuels (diesel, fuel, biofuel, nitro fuel and so on)
 * and converts them into EU, which is delivered through the Dynamo Hatch.
 *
 * The structure is the same 3x3x4 Machine Casing block (Reinforced Machine Casing, meta 14) that the
 * Large Gas/Steam/Plasma Turbines use, with a Dynamo Hatch in the middle of the back plate.
 * Fuel is piped into an Input Hatch, and the exhaust has to be vented through a Muffler Hatch,
 * otherwise the structure will not form.
 */
public class GT_MetaTileEntity_Multi_DieselEngine extends MTEWorkableMultiblock  implements IHologramProvider {

	/** EU/t this engine pushes into the Dynamo Hatches */
	public static final int ENGINE_OUTPUT_EU = 2048;
	/** Meta of the Machine Casing block, which the hull of this engine is built from */
	public static final int HULL_META = GT_Casings.REINFORCED.META;
	/** Amount of pollution this engine blows out every tick, while running */
	public static final int POLLUTION_PER_TICK = 10;
	/** Length of the engine body, counted from the controller block */
	private static final int BODY_LENGTH = 4;

	public GT_MetaTileEntity_Multi_DieselEngine(int aID, String aName) {
		super(aID, aName, RecipeMaps.DIESEL_FUELS);
		mEfficiency = 0;
	}

	public GT_MetaTileEntity_Multi_DieselEngine() {
		super(RecipeMaps.DIESEL_FUELS);
		mEfficiency = 0;
	}

	@Override public boolean isFacingValid(byte aFacing)			{return aFacing > 1;}
	@Override public int maxEUOutput() 								{return ENGINE_OUTPUT_EU;}
	@Override public int getPollutionPerTick(ItemStack aStack)		{return POLLUTION_PER_TICK;}
	@Override public int getMaxEfficiency(ItemStack aStack)			{return 100;}
	@Override public int getDamageToComponent(ItemStack aStack)		{return 0;}
	@Override public boolean explodesOnComponentBreak(ItemStack aStack){return false;}
	@Override public boolean isCorrectMachinePart(ItemStack aStack)	{return true;}
	@Override public void onRightclick(EntityPlayer aPlayer)		{getBaseMetaTileEntity().openGUI(aPlayer, 156, GregTech_API.gregtechmod);}

	@Override
	public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
		return new GT_MetaTileEntity_Multi_DieselEngine();
	}

	@Override
	public byte getCasingCode() {
		return GT_Casings.REINFORCED.CODE; // reinforced casing, matching the engine hull
	}

	@Override
	public IIcon[] getTextureLayers(
			byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
		IIcon casing = null;
		if (getBaseMetaTileEntity() instanceof BaseMetaTileEntity) {
			BaseMetaTileEntity baseTile = (BaseMetaTileEntity) getBaseMetaTileEntity();
			if (baseTile.getWorld() != null) {
				casing =
						GT_BlockMetaID_Block.getConnectedCasingIcon(
								baseTile.getWorld(),
								baseTile.getXCoord(),
								baseTile.getYCoord(),
								baseTile.getZCoord(),
								aSide,
								HULL_META);
			}
		}
		if (casing == null) casing = GT_BlockMetaID_Block.mIcons[HULL_META];
		if (aSide != aFacing) return new IIcon[] {casing};
		IIcon overlay =
				aActive
						? GT_BlockMetaID_Machine.mHatchOverlays[
								GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_SCREEN_ACTIVE]
						: GT_BlockMetaID_Machine.mHatchOverlays[
								GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_SCREEN_INACTIVE];
		return overlay == null ? new IIcon[] {casing} : new IIcon[] {casing, overlay};
	}

	@Override
	public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
		if (aSide == aFacing) return aActive ? 69 : 68;
		return super.getTextureIndex(aSide, aFacing, aActive, aRedstone);
	}

	@Override
	public void onPostTick() {
		super.onPostTick();
		if (getBaseMetaTileEntity().isServerSide()) {
			// Keep the controller screen green whenever the structure is assembled, like the
			// Coke Oven controller. The synced active flag drives the screen overlay.
			getBaseMetaTileEntity().setActive(structComplete);
		}
	}

	@Override
	protected void initRecipeLogic(RecipeMap<?> map) {
		recipeLogic = new DieselEngineLogic(this::efficiencyPercent, map, this);
	}

	/** Efficiency in percent, ramps up while the engine runs instead of jumping to full power instantly */
	public int efficiencyPercent() {
		return Math.max(0, Math.min(100, mEfficiency));
	}

	@Override
	public void updateEfficiency() {
		// efficiency is grown tick by tick in tickEfficiency(), not set instantly
	}

	/** Spins the engine up by one efficiency percent per tick, capped by the maintenance-dependent target */
	public void tickEfficiency() {
		int target = (int) (getMaxEfficiency(mInventory[1]) * (getRepairStatus() * 1.0D / getIdealStatus()));
		if (mEfficiency < target) mEfficiency = Math.min(mEfficiency + 1, target);
	}

	@Override
	protected boolean checkMachine(ItemStack aStack) {
		byte back = getBaseMetaTileEntity().getBackFacing();

		// the bore of the engine, behind the controller, must be free
		if (!getBaseMetaTileEntity().getAirAtSideAndDistance(back, 1)) return false;
		if (!getBaseMetaTileEntity().getAirAtSideAndDistance(back, 2)) return false;

		// the Dynamo Hatch closes the back plate of the engine and takes its power
		TileEntity dynamo = getBaseMetaTileEntity().getTileEntityAtSideAndDistance(back, 3);
		if (!isDynamoHatch(dynamo)) return false;
		GT_MetaTileEntity_Hatch_Dynamo dynamoHatch =
				(GT_MetaTileEntity_Hatch_Dynamo)((IGregTechTileEntity) dynamo).getMetaTileEntity();
		mDynamoHatches.add(dynamoHatch);
		dynamoHatch.updateTexture(HULL_META);

		// a second engine of the same kind, facing the same direction, would share hull blocks with this one
		for (byte side = 2; side < 6; side++) {
			TileEntity tTileEntity = getBaseMetaTileEntity().getTileEntityAtSideAndDistance(side, 2);
			if (tTileEntity != null && tTileEntity instanceof IGregTechTileEntity) {
				if (((IGregTechTileEntity)tTileEntity).getFrontFacing() == getBaseMetaTileEntity().getFrontFacing() && ((IGregTechTileEntity)tTileEntity).getMetaTileEntity() != null) {
					if (((IGregTechTileEntity)tTileEntity).getMetaTileEntity().getClass() == this.getClass()) return false;
				}
			}
		}

		for (byte i = -1; i < 2; i++) for (byte j = -1; j < 2; j++) if (i != 0 || j != 0) for (byte k = 0; k < BODY_LENGTH; k++) {
			int oX = back < 4 ? i : (back == 5 ? +k : -k);
			int oZ = back < 4 ? (back == 3 ? +k : -k) : i;

			if (isHullOffset(oX, j, oZ)) continue;

			// only the middle rings of the shell, without corners, may be replaced by hatches
			if ((i != 0 && j != 0) || k == 0 || k == 3) return false;
			if (!addHatch(getTileEntityOffsetIgt(oX, j, oZ))) return false;
		}

		// the exhaust of this engine has to be vented, otherwise it will choke on its own pollution
		return mufflerHatch.get() != null;
	}

	/** Only Input, Maintenance and Muffler Hatches are legal parts of the engine hull */
	private boolean addHatch(IGregTechTileEntity aTileEntity) {
		if (aTileEntity == null) return false;
		IMetaTileEntity mte = aTileEntity.getMetaTileEntity();
		if (mte == null) return false;
		if (mte instanceof MetaTileEntity) ((MetaTileEntity) mte).updateTexture(HULL_META);

		if (mte instanceof GT_MetaTileEntity_Hatch_Input) {
			return mInputHatches.add((GT_MetaTileEntity_Hatch_Input) mte);
		} else if (mte instanceof GT_MetaTileEntity_Hatch_Maintenance) {
			maintenanceHatch = new WeakReference<>((GT_MetaTileEntity_Hatch_Maintenance) mte);
			return true;
		} else if (mte instanceof GT_MetaTileEntity_Hatch_Muffler) {
			mufflerHatch = new WeakReference<>((GT_MetaTileEntity_Hatch_Muffler) mte);
			return true;
		}

		return false;
	}

	private boolean isHullOffset(int aX, int aY, int aZ) {
		return getBaseMetaTileEntity().getBlockOffset(aX, aY, aZ) == GregTech_API.sBlockList[0]
				&& getBaseMetaTileEntity().getMetaIDOffset(aX, aY, aZ) == HULL_META;
	}

	private IGregTechTileEntity getTileEntityOffsetIgt(int aX, int aY, int aZ) {
		TileEntity tile = getBaseMetaTileEntity().getTileEntityOffset(aX, aY, aZ);
		return tile instanceof IGregTechTileEntity ? (IGregTechTileEntity) tile : null;
	}

	private static boolean isDynamoHatch(TileEntity aTileEntity) {
		if (!(aTileEntity instanceof IGregTechTileEntity)) return false;
		IMetaTileEntity mte = ((IGregTechTileEntity) aTileEntity).getMetaTileEntity();
		return mte instanceof GT_MetaTileEntity_Hatch_Dynamo;
	}

	@Override
	public String getDescription() {
		return "metatileentity.GT_Multi_DieselEngine.tooltip";
	}

	@Override
	public List<String> getMultiblockTooltipInfo() {
		return new GT_MultiblockTooltipBuilder()
				.beginStructure(4, 3, 3)
				.addController("gt.mbtt.pos.front")
				.addPart(
						24,
						GT_MultiblockTooltipBuilder.name(
								"tile.BlockMetaID_Block.Reinforced_Machine_Casing.name"))
				.addPart(
						1,
						GT_MultiblockTooltipBuilder.name("metatileentity.GT_Dynamo_Hatch.name"))
				.addPart(
						1,
						GT_MultiblockTooltipBuilder.name("metatileentity.GT_Muffler_Hatch.name"))
				.addPart(
						1,
						GT_MultiblockTooltipBuilder.name("metatileentity.GT_Maintenance_Hatch.name"))
				.addNote("gt.mbtt.de.hatches")
				.addNote("gt.mbtt.tools.all")
				.build();
	}

	@Override
	public Map<String, List<Object>> getInfoData() {
		return InfoBuilder.create()
				.newKey("metatileentity.dieselengine.output", GT_Utility.parseNumberToString((long) ENGINE_OUTPUT_EU * efficiencyPercent() / 100))
				.newKey("metatileentity.dieselengine.fuel_left", GT_Utility.parseNumberToString(((DieselEngineLogic) recipeLogic).getLeftEU()))
				.newKey("metatileentity.multiblock.malfunction_amount", getIdealStatus() - getRepairStatus())
				.build();
	}

	/**
	 * Burns Diesel Fuels in batches. A batch is as big as it needs to be to feed the engine for exactly one tick
	 * at its nominal output, so the engine consumes exactly as much fuel as its output asks for.
	 */
	public static class DieselEngineLogic extends GeneratorRecipeLogic {

		protected int consumptionModifier = 1;

		public DieselEngineLogic(IntSupplier efficiency, RecipeMap<?> recipeMap, IRecipeWorkable machine) {
			super(efficiency, recipeMap, machine);
			// Fluid fuels only, this engine has no item input bus
			metadataVerifier = recipe -> recipe.getInputs().isEmpty()
					&& recipe.getAllOutputs().isEmpty()
					&& !recipe.getFluidInputs().isEmpty();
		}

		@Override
		public boolean update() {
			boolean success = false;
			IGregTechTileEntity base = getMachine().getBaseMetaTileEntity();

			if (base.isAllowedToWork()) {
				if (leftEU > 0) {
					success = updateRecipeProgress();
				}

				if (leftEU <= 0) {
					if (getMachine1().hasInventoryBeenModified() || base.hasWorkJustBeenEnabled() || success || base.getTimer() % 20 == 0) {
						trySerachRecipe();
					}
				}
			} else if (leftEU > 0) {
				// the engine is paused, but the fuel batch it already burned is kept for later
				triggerMachine(false);
			}

			return success;
		}

		@Override
		protected void trySerachRecipe() {
			if (getMachine().allowToCheckRecipe()) {
				if (previousRecipe != null) {
					if (match(previousRecipe)) {
						startRecipe(previousRecipe);
					} else {
						previousRecipe = null;
						triggerMachine(false);
					}
				} else {
					Recipe found = findRecipe();
					if (found != null) startRecipe(found);
				}
			}
		}

		@Override
		protected void startRecipe(Recipe recipe) {
			GT_MetaTileEntity_Multi_DieselEngine engine = getMachine1();
			int fuelValuePerMb = recipe.getDuration() * recipe.getEUt();

			if (fuelValuePerMb <= 0) {
				triggerMachine(false);
				return;
			}

			consumptionModifier = Math.max(1, engine.maxEUOutput() / fuelValuePerMb);

			if (!depleteInputs(recipe)) {
				previousRecipe = null;
				triggerMachine(false);
				return;
			}

			previousRecipe = recipe;
			leftEU = (long) fuelValuePerMb * consumptionModifier;
			progressTime = 1;
			int euPerTick = Math.max(1, engine.maxEUOutput() * engine.efficiencyPercent() / 100);
			maxProgressTime = (int) Math.ceil(leftEU * 1.0D / euPerTick);
			triggerMachine(true);
			engine.startProcess();
		}

		@Override
		protected boolean updateRecipeProgress() {
			GT_MetaTileEntity_Multi_DieselEngine engine = getMachine1();
			engine.tickEfficiency();
			long eu = Math.min((long) (engine.maxEUOutput() * (engine.efficiencyPercent() / 100.0D)), leftEU);

			if (eu <= 0) {
				// no efficiency, no output - keep the fuel batch and wait for maintenance
				triggerMachine(false);
				return false;
			}

			// Like the large turbines, keep burning the current fuel batch even when the Dynamo
			// Hatch buffer is full; the excess energy is simply wasted instead of pausing the engine.
			engine.addEnergyOutput((int) eu);

			leftEU -= eu;
			progressTime++;
			triggerMachine(true);

			if (leftEU <= 0) {
				resetBurn();
				return true;
			}

			return false;
		}

		/** Consumes the whole batch of fuel for this recipe, multiplied by the batch modifier */
		protected boolean depleteInputs(Recipe recipe) {
			for (FluidStack fluid : recipe.getFluidInputs()) {
				FluidStack toDrain = fluid.copy();
				toDrain.amount *= consumptionModifier;
				if (!getMachine1().depleteInput(toDrain)) return false;
			}

			return true;
		}

		protected void resetBurn() {
			leftEU = 0;
			progressTime = 0;
			maxProgressTime = 0;
			EUt = 0;
			triggerMachine(false);
		}

		protected GT_MetaTileEntity_Multi_DieselEngine getMachine1() {
			return (GT_MetaTileEntity_Multi_DieselEngine) metaTileEntity.get();
		}
	}
  @Override
  public gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition
      getHologramDefinition() {
    return new DieselEngine();
  }

  @Override
  public byte getHologramFacing() {
    return getBaseMetaTileEntity().getBackFacing();
  }

}

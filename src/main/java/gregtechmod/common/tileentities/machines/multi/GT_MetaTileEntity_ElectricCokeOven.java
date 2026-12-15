package gregtechmod.common.tileentities.machines.multi;
import gregtechmod.api.enums.GT_Casings;
import gregtechmod.common.render.hologram.ElectricCokeOven;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.interfaces.IGregTechTileEntity;
import gregtechmod.api.interfaces.IHologramProvider;
import gregtechmod.api.interfaces.IMetaTileEntity;
import gregtechmod.api.metatileentity.MetaTileEntity;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_EnergyInput;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Input;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_InputBus;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Maintenance;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Muffler;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_Output;
import gregtechmod.api.metatileentity.implementations.GT_MetaTileEntity_Hatch_OutputBus;
import gregtechmod.api.metatileentity.implementations.MTEWorkableMultiblock;
import gregtechmod.api.recipe.Recipe;
import gregtechmod.api.recipe.RecipeMap;
import gregtechmod.api.util.GT_MultiblockTooltipBuilder;
import gregtechmod.api.util.GT_Utility;
import gregtechmod.api.metatileentity.BaseMetaTileEntity;
import gregtechmod.common.blocks.GT_BlockMetaID_Block;
import gregtechmod.common.blocks.GT_BlockMetaID_Machine;
import gregtechmod.common.recipe.RecipeMaps;
import gregtechmod.common.render.GT_StructureHologramBuilder;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Electric Coke Oven: 3x3x3 multiblock with the controller sunken into the bottom front-center of
 * the structure. The bottom layer accepts hatches (input/output bus, maintenance, energy) in place
 * of standard casings. The middle layer may mix standard, reinforced and advanced casings; each
 * reinforced casing shaves 3% and each advanced casing 4% off the recipe time. The top layer is
 * standard casings with a muffler hatch in the center.
 *
 * <p>The structure is validated against the same ASCII schematic that drives the hologram, so both
 * always agree.
 */
public class GT_MetaTileEntity_ElectricCokeOven extends MTEWorkableMultiblock
    implements IHologramProvider {

  private static final ElectricCokeOven STRUCTURE = new ElectricCokeOven();

  /** Recipe time discount in percent, computed by checkMachine from the middle layer casings. */
  private int casingSpeedBonus = 0;

  public GT_MetaTileEntity_ElectricCokeOven(int aID, String mName) {
    super(aID, mName, RecipeMaps.ELECTRIC_COKE_OVEN);
  }

  public GT_MetaTileEntity_ElectricCokeOven() {
    super(RecipeMaps.ELECTRIC_COKE_OVEN);
  }

  @Override
  public byte getCasingCode() {
    return GT_Casings.STANDARD.CODE;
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
                GT_Casings.STANDARD.META);
      }
    }
    if (casing == null) casing = GT_BlockMetaID_Block.mIcons[13];
    IIcon overlay;
    if (aSide == aFacing) {
      overlay =
          aActive
              ? GT_BlockMetaID_Machine.mHatchOverlays[
                  GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_SCREEN_ACTIVE]
              : GT_BlockMetaID_Machine.mHatchOverlays[
                  GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_SCREEN_INACTIVE];
    } else if (GT_Utility.getOppositeSide(aSide) == aFacing) {
      overlay =
          GT_BlockMetaID_Machine.mHatchOverlays[
              GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_CONNECTOR];
    } else {
      overlay =
          GT_BlockMetaID_Machine.mHatchOverlays[
              GT_BlockMetaID_Machine.HATCH_OVERLAY_CONTROLLER_FIRE];
    }
    return overlay == null ? new IIcon[] {casing} : new IIcon[] {casing, overlay};
  }

  @Override
  protected void initRecipeLogic(RecipeMap<?> map) {
    recipeLogic =
        new MultiblockRecipeLogic(map, this) {
          @Override
          protected void startRecipe(Recipe recipe) {
            super.startRecipe(recipe);
            if (previousRecipe == recipe && maxProgressTime > 0 && casingSpeedBonus > 0) {
              maxProgressTime = Math.max(1, maxProgressTime * (100 - casingSpeedBonus) / 100);
            }
          }
        };
  }

  /** True when the block is any GregTech machine casing block (meta is checked separately). */
  private static boolean isMachineCasing(IGregTechTileEntity base, int x, int y, int z) {
    if (base.getBlock(x, y, z) != GregTech_API.sBlockList[0]) return false;
    return true;
  }

  private static boolean isStandardCasing(IGregTechTileEntity base, int x, int y, int z) {
    return isMachineCasing(base, x, y, z) && base.getMetaID(x, y, z) == 13;
  }

  private static boolean isBottomLayerHatch(IMetaTileEntity mte) {
    return mte instanceof GT_MetaTileEntity_Hatch_InputBus
        || mte instanceof GT_MetaTileEntity_Hatch_OutputBus
        || mte instanceof GT_MetaTileEntity_Hatch_Input
        || mte instanceof GT_MetaTileEntity_Hatch_Output
        || mte instanceof GT_MetaTileEntity_Hatch_Maintenance
        || mte instanceof GT_MetaTileEntity_Hatch_EnergyInput;
  }

  @Override
  protected boolean checkMachine(ItemStack aStack) {
    casingSpeedBonus = 0;
    final boolean[] valid = {true};
    final int[] reinforced = {0};
    final int[] advanced = {0};

    IGregTechTileEntity base = getBaseMetaTileEntity();
    ForgeDirection facing = ForgeDirection.getOrientation(base.getBackFacing());

    GT_StructureHologramBuilder.visitAllCells(
        base.getXCoord(),
        base.getYCoord(),
        base.getZCoord(),
        facing,
        STRUCTURE,
        (worldX, worldY, worldZ, c) -> {
          if (!valid[0]) return;

          switch (c) {
            case '~':
              return;

            case ' ':
              if (base.getBlock(worldX, worldY, worldZ) != Blocks.air) valid[0] = false;
              return;

            case '1': {
              IGregTechTileEntity tTile = base.getIGregTechTileEntity(worldX, worldY, worldZ);
              if (tTile != null) {
                IMetaTileEntity mte = tTile.getMetaTileEntity();
                if (isBottomLayerHatch(mte) && addToMachineList(tTile, 13)) return;
                valid[0] = false;
                return;
              }
              // Bottom layer: standard casing only, hatches replace it as listed above.
              if (isStandardCasing(base, worldX, worldY, worldZ)) {
                return;
              }
              valid[0] = false;
              return;
            }

            case '2': {
              if (!isMachineCasing(base, worldX, worldY, worldZ)) {
                valid[0] = false;
                return;
              }
              int meta = base.getMetaID(worldX, worldY, worldZ);
              if (meta == 13) return;
              if (meta == 14) {
                reinforced[0]++;
                return;
              }
              if (meta == 15) {
                advanced[0]++;
                return;
              }
              valid[0] = false;
              return;
            }

            case '3':
              // Top layer: standard casing only.
              if (!isStandardCasing(base, worldX, worldY, worldZ)) {
                valid[0] = false;
                return;
              }
              return;

            case 'M': {
              IGregTechTileEntity tTile = base.getIGregTechTileEntity(worldX, worldY, worldZ);
              if (tTile != null) {
                IMetaTileEntity mte = tTile.getMetaTileEntity();
                if (mte instanceof GT_MetaTileEntity_Hatch_Muffler
                    && addToMachineList(tTile, 13)) {
                  return;
                }
              }
              valid[0] = false;
              return;
            }

            default:
              valid[0] = false;
          }
        });

    if (!valid[0]) return false;

    casingSpeedBonus = reinforced[0] * 3 + advanced[0] * 4;

    return !mEnergyHatches.isEmpty() && isValidMetaTileEntity(mufflerHatch.get());
  }

  @Override
  public MetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
    return new GT_MetaTileEntity_ElectricCokeOven();
  }

  @Override
  public void onPostTick() {
    super.onPostTick();
    if (getBaseMetaTileEntity().isServerSide()) {
      // Like BaseMultiWorkable, use the controller screen as a "structure ready" indicator.
      // The synced active flag is what the client-side block renderer uses for the green screen.
      getBaseMetaTileEntity().setActive(structComplete);
    }
  }

  @Override
  public boolean isFacingValid(byte aFacing) {
    return aFacing > 1;
  }

  @Override
  public boolean isCorrectMachinePart(ItemStack aStack) {
    return true;
  }

  @Override
  public int getMaxEfficiency(ItemStack aStack) {
    return 100;
  }

  @Override
  public int getPollutionPerTick(ItemStack aStack) {
    return 0;
  }

  @Override
  public int getDamageToComponent(ItemStack aStack) {
    return 0;
  }

  @Override
  public boolean explodesOnComponentBreak(ItemStack aStack) {
    return false;
  }

  @Override
  public void onRightclick(EntityPlayer aPlayer) {
    getBaseMetaTileEntity().openGUI(aPlayer, 157, GregTech_API.gregtechmod);
  }

  @Override
  public int getTextureIndex(byte aSide, byte aFacing, boolean aActive, boolean aRedstone) {
    if (aSide == aFacing) return aActive ? 69 : 68;
    if (GT_Utility.getOppositeSide(aSide) == aFacing) return 71;
    return 72;
  }

  @Override
  public String getDescription() {
    return "metatileentity.GT_ElectricCokeOven.tooltip";
  }

  @Override
  public List<String> getMultiblockTooltipInfo() {
    return new GT_MultiblockTooltipBuilder()
        .beginStructure(3, 3, 3)
        .addController("gt.mbtt.pos.bottom_front")
        .addPart(
            24,
            GT_MultiblockTooltipBuilder.name(
                "tile.BlockMetaID_Block.Standard_Machine_Casing.name"))
        .addPart(
            8,
            GT_MultiblockTooltipBuilder.name(
                "tile.BlockMetaID_Block.Reinforced_Machine_Casing.name"))
        .addPart(
            8,
            GT_MultiblockTooltipBuilder.name(
                "tile.BlockMetaID_Block.Advanced_Machine_Casing.name"))
        .addPart(1, GT_MultiblockTooltipBuilder.name("metatileentity.GT_Muffler_Hatch.name"))
        .addNote("gt.mbtt.cokeoven.hatches")
        .addNote("gt.mbtt.cokeoven.speed")
        .build();
  }

  @Override
  public gregtechmod.common.render.GT_StructureHologramBuilder.IStructureDefinition
      getHologramDefinition() {
    return STRUCTURE;
  }

  @Override
  public byte getHologramFacing() {
    return getBaseMetaTileEntity().getBackFacing();
  }
}

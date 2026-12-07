package gregtechmod.common.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.util.GT_Config;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/**
 * Second ore block with metas 1-12 for the additional ore types (Copper, Stibnite, BandedIron,
 * limonites, Grossular, Pyrolusite, Tantalite, Garnierite, Cobaltite, CertusQuartz, Quartzite).
 * Shares the {@link GT_BlockMetaID_Ore} style/detection logic but uses its own "tile.Ore2_*"
 * texture sets and drops the ore block itself for every meta so the standard ore-processing chain
 * applies.
 */
public class GT_BlockMetaID_Ore2 extends GT_BlockMetaID_Ore {

  public GT_BlockMetaID_Ore2() {
    super();
    setBlockName("BlockMetaID_Ore2");

    setHarvestLevel("pickaxe", 1, 1);
    setHarvestLevel("pickaxe", 2, 2);
    setHarvestLevel("pickaxe", 2, 3);
    setHarvestLevel("pickaxe", 1, 4);
    setHarvestLevel("pickaxe", 1, 5);
    setHarvestLevel("pickaxe", 2, 6);
    setHarvestLevel("pickaxe", 2, 7);
    setHarvestLevel("pickaxe", 3, 8);
    setHarvestLevel("pickaxe", 2, 9);
    setHarvestLevel("pickaxe", 2, 10);
    setHarvestLevel("pickaxe", 3, 11);
    setHarvestLevel("pickaxe", 1, 12);
    setHarvestLevel("pickaxe", 1, 13);
    setHarvestLevel("pickaxe", 3, 14);
    setHarvestLevel("pickaxe", 3, 15);
  }

  @Override
  @SideOnly(Side.CLIENT)
  public void registerBlockIcons(IIconRegister par1IconRegister) {
    for (int i = 0; i < 96; i++)
      mIcons[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_Default" + "/" + i));
    for (int i = 0; i < 96; i++)
      mIconsStone[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_Stone" + "/" + i));
    for (int i = 0; i < 96; i++)
      mIconsNether[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_Nether" + "/" + i));
    for (int i = 0; i < 96; i++)
      mIconsEnd[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_End" + "/" + i));
    for (int i = 0; i < 96; i++)
      mIconsBlack[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_Black" + "/" + i));
    for (int i = 0; i < 96; i++)
      mIconsRed[i] =
          par1IconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_BLOCK
                  + (GT_Config.system ? "troll" : "tile.Ore2_Red" + "/" + i));
  }

  @Override
  public void dropBlockAsItemWithChance(
      World par1World, int par2, int par3, int par4, int par5, float par6, int par7) {
    dropBlockAsItem(par1World, par2, par3, par4, new ItemStack(this, 1, par5));
  }

  @Override
  public ArrayList<ItemStack> getDrops(
      World aWorld, int aX, int aY, int aZ, int aMeta, int aFortune) {
    ArrayList<ItemStack> rList = new ArrayList<ItemStack>();
    rList.add(new ItemStack(this, 1, aMeta));
    return rList;
  }

  @Override
  public float getBlockHardness(World world, int x, int y, int z) {
    return world == null ? 0 : 3.0F;
  }

  @SideOnly(Side.CLIENT)
  @Override
  @SuppressWarnings({"rawtypes", "unchecked"})
  public void getSubBlocks(Item par1, CreativeTabs par2CreativeTabs, List par3List) {
    for (int i = 1; i <= 15; i++) {
      par3List.add(new ItemStack(par1, 1, i));
    }
  }
}

package gregtechmod.common.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.items.GT_Generic_Item;
import gregtechmod.api.util.GT_Config;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_NetworkUtil;
import ic2.core.IHasGui;
import ic2.core.item.ItemToolbox;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class GT_IntegratedCircuit_Item extends GT_Generic_Item {
  protected IIcon[] mIconDamage = new IIcon[25];

  public GT_IntegratedCircuit_Item(String aUnlocalized) {
    super(aUnlocalized, "");
    this.setHasSubtypes(true);
    this.setMaxDamage(0);
  }

  @Override
  public ItemStack onItemRightClick(ItemStack aStack, World aWorld, EntityPlayer aPlayer) {
    if (aWorld.isRemote || !useScrewdriver(aPlayer)) {
      return super.onItemRightClick(aStack, aWorld, aPlayer);
    }
    int tConfig = getDamage(aStack);
    if (aPlayer.isSneaking()) {
      tConfig--;
    } else {
      tConfig++;
    }
    if (tConfig < 0) {
      tConfig += 25;
    }
    if (tConfig > 24) {
      tConfig -= 25;
    }
    aStack.setItemDamage(tConfig);
    GT_NetworkUtil.sendChatTrans(aPlayer, "util.GT_IntegratedCircuit.changed", tConfig);
    return super.onItemRightClick(aStack, aWorld, aPlayer);
  }

  private static boolean useScrewdriver(EntityPlayer aPlayer) {
    if (aPlayer.capabilities.isCreativeMode) return true;
    for (int i = 0; i < aPlayer.inventory.mainInventory.length; i++) {
      ItemStack stack = aPlayer.inventory.mainInventory[i];
      if (GT_ItemStackUtil.isItemStackInList(stack, GregTech_API.sScrewdriverList, true)
          && GT_ModHandler.damageOrDechargeItem(stack, 1, 1000, aPlayer)) {
        if (stack.stackSize == 0) aPlayer.inventory.mainInventory[i] = null;
        return true;
      }
      if (stack != null && stack.getItem() instanceof ItemToolbox) {
        IHasGui toolbox = ((ItemToolbox) stack.getItem()).getInventory(aPlayer, stack);
        if (toolbox != null) {
          for (int j = 0; j < toolbox.getSizeInventory(); j++) {
            ItemStack tool = toolbox.getStackInSlot(j);
            if (GT_ItemStackUtil.isItemStackInList(tool, GregTech_API.sScrewdriverList, true)
                && GT_ModHandler.damageOrDechargeItem(tool, 1, 1000, aPlayer)) {
              if (tool.stackSize <= 0) toolbox.setInventorySlotContents(j, null);
              toolbox.markDirty();
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public void addAdditionalToolTips(List<String> aList, ItemStack aStack) {
    super.addAdditionalToolTips(aList, aStack);
    aList.add(
        StatCollector.translateToLocalFormatted(
            "util.GT_IntegratedCircuit.configuration",
            getConfigurationString(this.getDamage(aStack))));
    aList.add(StatCollector.translateToLocal("gt.behaviour.Integrated1"));
    aList.add(StatCollector.translateToLocal("gt.behaviour.Integrated2"));
  }

  @SideOnly(Side.CLIENT)
  @SuppressWarnings({"rawtypes", "unchecked"})
  @Override
  public final void getSubItems(Item var1, CreativeTabs aCreativeTab, List aList) {
    aList.add(new ItemStack(this, 1, 0));
  }

  private static String getModeString(int aMetaData) {
    switch ((byte) (aMetaData >>> 8)) {
      case 0:
        return "==";
      case 1:
        return "<=";
      case 2:
        return ">=";
      case 3:
        return "<";
      case 4:
        return ">";
      default:
        return "";
    }
  }

  private static String getConfigurationString(int aMetaData) {
    return getModeString(aMetaData) + " " + (byte) (aMetaData & 255);
  }

  @Override
  @SideOnly(Side.CLIENT)
  public void registerIcons(IIconRegister aIconRegister) {
    super.registerIcons(aIconRegister);
    for (int i = 0; i < mIconDamage.length; i++) {
      mIconDamage[i] =
          aIconRegister.registerIcon(
              GregTech_API.TEXTURE_PATH_ITEM
                  + (GT_Config.system ? "troll" : getUnlocalizedName() + "/" + i));
    }
  }

  @Override
  public IIcon getIconFromDamage(int aDamage) {
    int mode = aDamage & 255;
    return mIconDamage[mode < mIconDamage.length ? mode : 0];
  }
}

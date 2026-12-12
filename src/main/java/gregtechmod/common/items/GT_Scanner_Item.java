package gregtechmod.common.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtechmod.api.GregTech_API;
import gregtechmod.api.items.GT_Generic_Item;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.api.util.GT_SoundUtil;
import gregtechmod.api.util.GT_Utility;
import ic2.api.item.IElectricItem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;
import net.minecraft.util.StatCollector;

public class GT_Scanner_Item extends GT_Generic_Item implements IElectricItem {

  private static final int MAX_SCAN_LINES = 48;

  /** Serializes an {@link IChatComponent} to a JSON string for NBT storage. */
  private static String componentToNBT(IChatComponent aComp) {
    return IChatComponent.Serializer.func_150696_a(aComp);
  }

  /** Deserializes a component stored by {@link #componentToNBT}; null on failure. */
  private static IChatComponent componentFromNBT(String aJson) {
    try {
      return IChatComponent.Serializer.func_150699_a(aJson);
    } catch (Throwable t) {
      return null;
    }
  }

  public GT_Scanner_Item(String aName) {
    super(aName, "item.GT_Scanner.tooltip");
    setMaxStackSize(1);
    setMaxDamage(100);
    setNoRepair();
  }

  public boolean getShareTag() {
    return true;
  }

  @Override
  @SuppressWarnings({"unchecked", "rawtypes"})
  @SideOnly(Side.CLIENT)
  public void getSubItems(Item item, CreativeTabs var2, List items) {
    ItemStack tCharged = new ItemStack(this, 1),
        tUncharged = new ItemStack(this, 1, getMaxDamage());
    GT_ModHandler.chargeElectricItem(tCharged, Integer.MAX_VALUE, 1, true, false);
    items.add(tCharged);
    items.add(tUncharged);
  }

  @Override
  public boolean canProvideEnergy(ItemStack aStack) {
    return false;
  }

  @Override
  public double getMaxCharge(ItemStack aStack) {
    return 100000;
  }

  @Override
  public int getTier(ItemStack aStack) {
    return 1;
  }

  @Override
  public double getTransferLimit(ItemStack aStack) {
    return 100;
  }

  @Override
  public boolean onItemUseFirst(
      ItemStack aStack,
      EntityPlayer aPlayer,
      World aWorld,
      int aX,
      int aY,
      int aZ,
      int aSide,
      float aClickX,
      float aClickY,
      float aClickZ) {
    if (aWorld.isRemote) {
      GT_SoundUtil.doSoundAtClient(GregTech_API.sSoundList.get(108), 0, 1.0F, aX, aY, aZ);
      return false;
    }
    if (aPlayer instanceof EntityPlayerMP && GT_ModHandler.canUseElectricItem(aStack, 25000)) {
      ArrayList<IChatComponent> tList = new ArrayList<IChatComponent>();
      GT_ModHandler.useElectricItem(
          aStack,
          GT_Utility.getCoordinateScan(
              tList, aPlayer, aWorld, 1, aX, aY, aZ, aSide, aClickX, aClickY, aClickZ),
          aPlayer);
      for (int i = 0; i < tList.size(); i++) aPlayer.addChatMessage(tList.get(i));
      if (!tList.isEmpty()) {
        NBTTagCompound tNBT = aStack.getTagCompound();
        if (tNBT == null) {
          tNBT = new NBTTagCompound();
          aStack.setTagCompound(tNBT);
        }
        int tCount = Math.min(tList.size(), MAX_SCAN_LINES);
        tNBT.setInteger("scanLineCount", tCount);
        for (int i = 0; i < tCount; i++)
          tNBT.setString("scanLine" + i, componentToNBT(tList.get(i)));
      }
      return true;
    }
    return false;
  }

  @Override
  @SideOnly(Side.CLIENT)
  @SuppressWarnings({"unchecked", "rawtypes"})
  protected void addAdditionalToolTips(List<String> aList, ItemStack aStack) {
    NBTTagCompound tNBT = aStack.getTagCompound();
    int tCount = tNBT == null ? 0 : tNBT.getInteger("scanLineCount");
    if (tCount > 0) {
      aList.add("§9" + StatCollector.translateToLocalFormatted("item.GT_Scanner.scanresult"));
      for (int i = 0; i < tCount && i < MAX_SCAN_LINES; i++) {
        if (tNBT.hasKey("scanLine" + i)) {
          IChatComponent tComp = componentFromNBT(tNBT.getString("scanLine" + i));
          if (tComp != null) aList.add(tComp.getFormattedText());
        }
      }
    }
  }

  @Override
  public Item getChargedItem(ItemStack itemStack) {
    return new ItemStack(this, 1).getItem();
  }

  @Override
  public Item getEmptyItem(ItemStack itemStack) {
    return new ItemStack(this, 1, getMaxDamage()).getItem();
  }
}

package gregtechmod.common;

import cpw.mods.fml.client.registry.RenderingRegistry;
import gregtechmod.GT_Mod;
import gregtechmod.api.util.GT_ItemStackUtil;
import gregtechmod.common.render.GT_HologramRenderer;
import gregtechmod.common.render.GT_MetaGenerated_Item_Renderer;
import gregtechmod.common.render.GT_Renderer;
import gregtechmod.api.interfaces.ICoverable;
import gregtechmod.common.gui.GT_GUICoverConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class GT_Client extends GT_Proxy {
  public static GT_Renderer mRenderer = new GT_Renderer();

  @Override
  public boolean isServerSide() {
    return true;
  }

  @Override
  public boolean isClientSide() {
    return true;
  }

  @Override
  public boolean registerRenderers() {
    new GT_MetaGenerated_Item_Renderer();
    net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new GT_HologramRenderer());
    net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(
        new gregtechmod.common.render.GT_CoverHighlightHandler());
    return true;
  }

  @Override
  public EntityPlayer getThePlayer() {
    try {
      return Minecraft.getMinecraft().thePlayer;
    } catch (Throwable e) {
      return null;
    }
  }

  @Override
  public void openCoverGui(EntityPlayer aPlayer, ICoverable aTileEntity, byte aSide) {
    if (!aTileEntity.getCoverBehaviorAtSide(aSide).hasCoverGUI()) return;
    Object custom =
        aTileEntity
            .getCoverBehaviorAtSide(aSide)
            .getClientGUI(
                aSide,
                aTileEntity.getCoverIDAtSide(aSide),
                aTileEntity.getCoverDataAtSide(aSide),
                aTileEntity);
    GuiScreen gui =
        custom instanceof GuiScreen ? (GuiScreen) custom : new GT_GUICoverConfig(aTileEntity, aSide);
    Minecraft.getMinecraft().displayGuiScreen(gui);
  }

  @Override
  public int addArmor(String aPrefix) {
    try {
      return RenderingRegistry.addNewArmourRendererPrefix(aPrefix);
    } catch (Throwable e) {
    }
    return 0;
  }

  @Override
  public void doSonictronSound(ItemStack aStack, World aWorld, double aX, double aY, double aZ) {
    float tFloat = 1.0F;
    String tString = "note.harp";

    if (aStack == null) return;

    for (int i = 0; i < GT_Mod.mSoundItems.size(); i++) {
      if (GT_ItemStackUtil.areStacksEqual(GT_Mod.mSoundItems.get(i), aStack)) {
        tString = GT_Mod.mSoundNames.get(i);
        break;
      }
    }

    if (tString.startsWith("random.explode")) {
      if (aStack.stackSize == 3) {
        tString = "random.fuse";
      } else if (aStack.stackSize == 2) {
        tString = "random.old_explode";
      }
    }

    if (tString.startsWith("streaming.")) {
      switch (aStack.stackSize) {
        case 1:
          tString += "13";
          break;
        case 2:
          tString += "cat";
          break;
        case 3:
          tString += "blocks";
          break;
        case 4:
          tString += "chirp";
          break;
        case 5:
          tString += "far";
          break;
        case 6:
          tString += "mall";
          break;
        case 7:
          tString += "mellohi";
          break;
        case 8:
          tString += "stal";
          break;
        case 9:
          tString += "strad";
          break;
        case 10:
          tString += "ward";
          break;
        case 11:
          tString += "11";
          break;
        case 12:
          tString += "wait";
          break;
        default:
          tString += "wherearewenow";
          break;
      }
    }

    if (tString.startsWith("note.")) {
      tFloat = (float) Math.pow(2.0D, (double) (aStack.stackSize - 13) / 12.0D);
    }

    if (tString.startsWith("streaming.")) {
      aWorld.playRecord(tString.substring(10, tString.length()), (int) aX, (int) aY, (int) aZ);
    } else {
      aWorld.playSound(aX, aY, aZ, tString, 3.0F, tFloat, false);
    }
  }
}

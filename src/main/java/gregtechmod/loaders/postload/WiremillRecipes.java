package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.enums.GT_Items;
import gregtechmod.api.enums.Materials;
import gregtechmod.api.enums.OrePrefixes;
import gregtechmod.api.util.GT_ModHandler;
import gregtechmod.common.recipe.RecipeMaps;

public final class WiremillRecipes {

  private WiremillRecipes() {}

  public static void load() {
    RecipeMaps.WIREMILL
        .factory()
        .EUt(2)
        .duration(100)
        .input(OrePrefixes.ingot, Materials.Copper)
        .output(GT_ModHandler.getIC2Item("copperCableItem", 3L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(1)
        .duration(150)
        .input(OrePrefixes.ingot, Materials.Tin)
        .output(GT_ModHandler.getIC2Item("tinCableItem", 4L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(4)
        .duration(100)
        .input(OrePrefixes.ingot, Materials.SolderingAlloy)
        .output(GT_Items.Tool_SolderingMaterial_Tin.get(1L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(2)
        .duration(200)
        .input(OrePrefixes.ingot, Materials.Iron)
        .output(GT_ModHandler.getIC2Item("ironCableItem", 6L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(1)
        .duration(200)
        .input(OrePrefixes.ingot, Materials.Gold)
        .output(GT_ModHandler.getIC2Item("goldCableItem", 6L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(4)
        .duration(100)
        .input(OrePrefixes.ingot, Materials.Lead)
        .output(GT_Items.Tool_SolderingMaterial_Lead.get(1L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(12)
        .duration(450)
        .input(OrePrefixes.ingot, Materials.Kanthal)
        .output(GregTech_API.getGregTechComponent(19, 1))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(16)
        .duration(600)
        .input(OrePrefixes.ingot, Materials.Nichrome)
        .output(GregTech_API.getGregTechComponent(20, 1))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(8)
        .duration(300)
        .input(OrePrefixes.ingot, Materials.Cupronickel, 3)
        .output(GregTech_API.getGregTechComponent(21, 1))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Carbon)
        .output(GT_ModHandler.getIC2Item("carbonFiber", 1L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Charcoal)
        .output(GT_ModHandler.getIC2Item("carbonFiber", 1L))
        .buildAndRegister();
    RecipeMaps.WIREMILL
        .factory()
        .EUt(2)
        .duration(400)
        .input(OrePrefixes.dust, Materials.Coal)
        .output(GT_ModHandler.getIC2Item("carbonFiber", 1L))
        .buildAndRegister();
  }
}

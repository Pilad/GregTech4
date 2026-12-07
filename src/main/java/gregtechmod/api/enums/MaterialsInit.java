package gregtechmod.api.enums;

import static gregtechmod.api.enums.Materials.*;

/**
 * Post-construction wiring for {@link Materials}: sub-tags, special tool effects, direct-smelting
 * routes, ore by-products and misc per-material tweaks. Kept out of the enum so that {@code
 * Materials.java} stays a pure data table.
 */
public class MaterialsInit {

  public static void initWiring() {
    Thorium.add(SubTag.ENCHANTMENT_GLOW);
    Uranium.add(SubTag.ENCHANTMENT_GLOW);
    Uranium235.add(SubTag.ENCHANTMENT_GLOW);
    Plutonium.add(SubTag.ENCHANTMENT_GLOW);
    Plutonium241.add(SubTag.ENCHANTMENT_GLOW);
    NetherStar.add(SubTag.ENCHANTMENT_GLOW);
    Pyrotheum.add(SubTag.ENCHANTMENT_GLOW);
    Thaumium.add(SubTag.ENCHANTMENT_GLOW);
    Vinteum.add(SubTag.ENCHANTMENT_GLOW);
    Magic.add(SubTag.ENCHANTMENT_GLOW);
    Americium.add(SubTag.ENCHANTMENT_GLOW);

    Rubber.add(SubTag.NO_SMASHING);
    Plastic.add(SubTag.NO_SMASHING);
    Stone.add(SubTag.NO_SMASHING);
    Paper.add(SubTag.NO_SMASHING);
    Wood.add(SubTag.NO_SMASHING);

    Gunpowder.add(SubTag.NO_SMELTING);
    Stone.add(SubTag.NO_SMELTING);
    Paper.add(SubTag.NO_SMELTING);
    Wood.add(SubTag.NO_SMELTING);

    Redstone.add(SubTag.PULVERIZING_CINNABAR);

    Pyrite.add(SubTag.BLASTFURNACE_CALCITE_DOUBLE);
    YellowLimonite.add(SubTag.BLASTFURNACE_CALCITE_DOUBLE);

    Iron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    PigIron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    DeepIron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    ShadowIron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    WroughtIron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    MeteoricIron.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);
    BrownLimonite.add(SubTag.BLASTFURNACE_CALCITE_TRIPLE);

    Gold.add(SubTag.WASHING_MERCURY);
    Silver.add(SubTag.WASHING_MERCURY);
    Osmium.add(SubTag.WASHING_MERCURY);
    Mithril.add(SubTag.WASHING_MERCURY);
    Platinum.add(SubTag.WASHING_MERCURY);
    Midasium.add(SubTag.WASHING_MERCURY);
    Cooperite.add(SubTag.WASHING_MERCURY);
    AstralSilver.add(SubTag.WASHING_MERCURY);

    Zinc.add(SubTag.WASHING_SODIUMPERSULFATE);
    Nickel.add(SubTag.WASHING_SODIUMPERSULFATE);
    Copper.add(SubTag.WASHING_SODIUMPERSULFATE);
    Cobalt.add(SubTag.WASHING_SODIUMPERSULFATE);
    Cobaltite.add(SubTag.WASHING_SODIUMPERSULFATE);
    Tetrahedrite.add(SubTag.WASHING_SODIUMPERSULFATE);

    Salt.setOreMultiplier(2).setSmeltingMultiplier(2);
    RockSalt.setOreMultiplier(2).setSmeltingMultiplier(2);
    Scheelite.setOreMultiplier(2).setSmeltingMultiplier(2);
    Tungstate.setOreMultiplier(2).setSmeltingMultiplier(2);
    Cassiterite.setOreMultiplier(2).setSmeltingMultiplier(2);
    CassiteriteSand.setOreMultiplier(2).setSmeltingMultiplier(2);
    NetherQuartz.setOreMultiplier(2).setSmeltingMultiplier(2);
    CertusQuartz.setOreMultiplier(2).setSmeltingMultiplier(2);
    Phosphorus.setOreMultiplier(3).setSmeltingMultiplier(3);
    Sulfur.setOreMultiplier(4).setSmeltingMultiplier(4);
    Saltpeter.setOreMultiplier(4).setSmeltingMultiplier(4);
    Apatite.setOreMultiplier(4).setSmeltingMultiplier(4).setByProductMultiplier(2);
    Nikolite.setOreMultiplier(5).setSmeltingMultiplier(5);
    Electrotine.setOreMultiplier(5).setSmeltingMultiplier(5);
    Redstone.setOreMultiplier(5).setSmeltingMultiplier(5);
    Glowstone.setOreMultiplier(5).setSmeltingMultiplier(5);
    Lapis.setOreMultiplier(6).setSmeltingMultiplier(6).setByProductMultiplier(4);
    Sodalite.setOreMultiplier(6).setSmeltingMultiplier(6).setByProductMultiplier(4);
    Lazurite.setOreMultiplier(6).setSmeltingMultiplier(6).setByProductMultiplier(4);
    Monazite.setOreMultiplier(8).setSmeltingMultiplier(8).setByProductMultiplier(2);

    Plastic.setSpecialEffect(GT_SpecialToolEffect.Bouncy, 1);
    Rubber.setSpecialEffect(GT_SpecialToolEffect.Bouncy, 2);

    Thorium.setSpecialEffect(GT_SpecialToolEffect.Radioactive, 1);
    Uranium.setSpecialEffect(GT_SpecialToolEffect.Radioactive, 2);
    Plutonium.setSpecialEffect(GT_SpecialToolEffect.Radioactive, 3);

    Stone.setSpecialEffect(GT_SpecialToolEffect.Crushing, 1);
    GraniteRed.setSpecialEffect(GT_SpecialToolEffect.Crushing, 2);
    GraniteBlack.setSpecialEffect(GT_SpecialToolEffect.Crushing, 2);
    Adamantium.setSpecialEffect(GT_SpecialToolEffect.Crushing, 3);

    Electrum.setSpecialEffect(GT_SpecialToolEffect.BaneOfEnder, 1);
    Silver.setSpecialEffect(GT_SpecialToolEffect.BaneOfEnder, 2);
    AstralSilver.setSpecialEffect(GT_SpecialToolEffect.BaneOfEnder, 3);

    IronWood.setSpecialEffect(GT_SpecialToolEffect.Fortune, 1);
    SteelLeaf.setSpecialEffect(GT_SpecialToolEffect.Fortune, 2);
    Midasium.setSpecialEffect(GT_SpecialToolEffect.Fortune, 1);
    Mithril.setSpecialEffect(GT_SpecialToolEffect.Fortune, 2);
    Vinteum.setSpecialEffect(GT_SpecialToolEffect.Fortune, 1);
    Thaumium.setSpecialEffect(GT_SpecialToolEffect.Fortune, 2);
    Magic.setSpecialEffect(GT_SpecialToolEffect.Fortune, 3);

    Flint.setSpecialEffect(GT_SpecialToolEffect.Fire, 1);
    DarkIron.setSpecialEffect(GT_SpecialToolEffect.Fire, 2);
    FieryBlood.setSpecialEffect(GT_SpecialToolEffect.Fire, 3);
    Blaze.setSpecialEffect(GT_SpecialToolEffect.Fire, 3);

    DeepIron.setSpecialEffect(GT_SpecialToolEffect.Magnetic, 1);
    MeteoricIron.setSpecialEffect(GT_SpecialToolEffect.Magnetic, 2);
    MeteoricSteel.setSpecialEffect(GT_SpecialToolEffect.Magnetic, 3);

    Cinnabar.setDirectSmelting(Mercury)
        .add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT)
        .add(SubTag.SMELTING_TO_GEM);
    Tetrahedrite.setDirectSmelting(Copper).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    Chalcopyrite.setDirectSmelting(Copper).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    Malachite.setDirectSmelting(Copper).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    Pentlandite.setDirectSmelting(Nickel).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    Sphalerite.setDirectSmelting(Zinc).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    Pyrite.setDirectSmelting(Iron).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    YellowLimonite.setDirectSmelting(Iron).add(SubTag.INDUCTIONSMELTING_LOW_OUTPUT);
    BrownLimonite.setDirectSmelting(Iron);
    BandedIron.setDirectSmelting(Iron);
    Cassiterite.setDirectSmelting(Tin);
    CassiteriteSand.setDirectSmelting(Tin);
    Chromite.setDirectSmelting(Chrome);
    Garnierite.setDirectSmelting(Nickel);
    Cobaltite.setDirectSmelting(Cobalt);
    Stibnite.setDirectSmelting(Antimony);
    Cooperite.setDirectSmelting(Platinum);
    Pyrolusite.setDirectSmelting(Manganese);
    Magnesite.setDirectSmelting(Magnesium);
    Molybdenite.setDirectSmelting(Molybdenum);

    Glauconite.addOreByProduct(Sodium).addOreByProduct(Aluminium).addOreByProduct(Iron);
    Vermiculite.addOreByProduct(Iron).addOreByProduct(Aluminium).addOreByProduct(Magnesium);
    FullersEarth.addOreByProduct(Aluminium).addOreByProduct(Silicon).addOreByProduct(Magnesium);
    Bentonite.addOreByProduct(Aluminium).addOreByProduct(Calcium).addOreByProduct(Magnesium);
    Bastnasite.addOreByProduct(Yttrium).addOreByProduct(Lanthanum).addOreByProduct(Cerium);
    Uraninite.addOreByProduct(Uranium).addOreByProduct(Thorium).addOreByProduct(Plutonium);
    Galena.addOreByProduct(Sulfur).addOreByProduct(Silver).addOreByProduct(Lead);
    Lapis.addOreByProduct(Lazurite).addOreByProduct(Sodalite).addOreByProduct(Pyrite);
    Pyrite.addOreByProduct(Sulfur).addOreByProduct(Phosphorus).addOreByProduct(Iron);
    Copper.addOreByProduct(Cobalt).addOreByProduct(Gold).addOreByProduct(Nickel);
    Nickel.addOreByProduct(Cobalt).addOreByProduct(Platinum).addOreByProduct(Iron);
    GarnetRed.addOreByProduct(Spessartine).addOreByProduct(Pyrope).addOreByProduct(Almandine);
    GarnetYellow.addOreByProduct(Andradite).addOreByProduct(Grossular).addOreByProduct(Uvarovite);
    Cooperite.addOreByProduct(Palladium).addOreByProduct(Nickel).addOreByProduct(Iridium);
    Cinnabar.addOreByProduct(Redstone).addOreByProduct(Sulfur).addOreByProduct(Glowstone);
    Pitchblende.addOreByProduct(Thorium).addOreByProduct(Uranium).addOreByProduct(Plutonium);
    Tantalite.addOreByProduct(Manganese).addOreByProduct(Niobium).addOreByProduct(Tantalum);
    Pollucite.addOreByProduct(Caesium).addOreByProduct(Aluminium).addOreByProduct(Rubidium);
    Chrysotile.addOreByProduct(Asbestos).addOreByProduct(Silicon).addOreByProduct(Magnesium);
    Asbestos.addOreByProduct(Asbestos).addOreByProduct(Silicon).addOreByProduct(Magnesium);
    Sphalerite.addOreByProduct(Zinc).addOreByProduct(GarnetYellow).addOreByProduct(Cadmium);
    Chalcopyrite.addOreByProduct(Pyrite).addOreByProduct(Cobalt).addOreByProduct(Cadmium); // Gold?
    Pentlandite.addOreByProduct(Iron).addOreByProduct(Sulfur).addOreByProduct(Cobalt);
    Uranium.addOreByProduct(Lead).addOreByProduct(Plutonium).addOreByProduct(Thorium);
    Scheelite.addOreByProduct(Manganese).addOreByProduct(Molybdenum).addOreByProduct(Calcium);
    Tungstate.addOreByProduct(Manganese).addOreByProduct(Silver).addOreByProduct(Lithium);
    Tungsten.addOreByProduct(Manganese).addOreByProduct(Molybdenum);
    Diatomite.addOreByProduct(BandedIron).addOreByProduct(Sapphire);
    Iron.addOreByProduct(Nickel).addOreByProduct(Tin);
    Lepidolite.addOreByProduct(Lithium).addOreByProduct(Caesium);
    Gold.addOreByProduct(Copper).addOreByProduct(Nickel);
    Tin.addOreByProduct(Iron).addOreByProduct(Zinc);
    Antimony.addOreByProduct(Zinc).addOreByProduct(Iron);
    Silver.addOreByProduct(Lead).addOreByProduct(Sulfur);
    Lead.addOreByProduct(Silver).addOreByProduct(Sulfur);
    Thorium.addOreByProduct(Uranium).addOreByProduct(Lead);
    Plutonium.addOreByProduct(Uranium).addOreByProduct(Lead);
    Electrum.addOreByProduct(Gold).addOreByProduct(Silver);
    Bronze.addOreByProduct(Copper).addOreByProduct(Tin);
    Brass.addOreByProduct(Copper).addOreByProduct(Zinc);
    Coal.addOreByProduct(Lignite).addOreByProduct(Thorium);
    Redstone.addOreByProduct(Cinnabar).addOreByProduct(Glowstone);
    Glowstone.addOreByProduct(Redstone).addOreByProduct(Gold);
    Ilmenite.addOreByProduct(Iron).addOreByProduct(Titanium);
    Bauxite.addOreByProduct(Grossular).addOreByProduct(Titanium);
    Manganese.addOreByProduct(Chrome).addOreByProduct(Iron);
    Sapphire.addOreByProduct(Aluminium).addOreByProduct(GreenSapphire);
    GreenSapphire.addOreByProduct(Aluminium).addOreByProduct(Sapphire);
    Platinum.addOreByProduct(Nickel).addOreByProduct(Iridium);
    Emerald.addOreByProduct(Beryllium).addOreByProduct(Aluminium);
    Olivine.addOreByProduct(Pyrope).addOreByProduct(Magnesium);
    Chrome.addOreByProduct(Iron).addOreByProduct(Magnesium);
    Chromite.addOreByProduct(Iron).addOreByProduct(Magnesium);
    Tetrahedrite.addOreByProduct(Antimony).addOreByProduct(Zinc);
    QuartzSand.addOreByProduct(CertusQuartz).addOreByProduct(Quartzite);
    GarnetSand.addOreByProduct(GarnetRed).addOreByProduct(GarnetYellow);
    Magnetite.addOreByProduct(Iron).addOreByProduct(Gold);
    GraniticMineralSand.addOreByProduct(GraniteBlack).addOreByProduct(Magnetite);
    BasalticMineralSand.addOreByProduct(Basalt).addOreByProduct(Magnetite);
    Basalt.addOreByProduct(Olivine).addOreByProduct(DarkAsh);
    VanadiumMagnetite.addOreByProduct(Magnetite).addOreByProduct(Vanadium);
    Lazurite.addOreByProduct(Sodalite).addOreByProduct(Lapis);
    Sodalite.addOreByProduct(Lazurite).addOreByProduct(Lapis);
    Spodumene.addOreByProduct(Aluminium).addOreByProduct(Lithium);
    Ruby.addOreByProduct(Chrome).addOreByProduct(GarnetRed);
    Phosphorus.addOreByProduct(Apatite).addOreByProduct(Phosphate);
    Iridium.addOreByProduct(Platinum).addOreByProduct(Osmium);
    Pyrope.addOreByProduct(GarnetRed).addOreByProduct(Magnesium);
    Almandine.addOreByProduct(GarnetRed).addOreByProduct(Aluminium);
    Spessartine.addOreByProduct(GarnetRed).addOreByProduct(Manganese);
    Andradite.addOreByProduct(GarnetYellow).addOreByProduct(Iron);
    Grossular.addOreByProduct(GarnetYellow).addOreByProduct(Calcium);
    Uvarovite.addOreByProduct(GarnetYellow).addOreByProduct(Chrome);
    YellowLimonite.addOreByProduct(Nickel).addOreByProduct(Cobalt);
    BrownLimonite.addOreByProduct(YellowLimonite);
    Pyrolusite.addOreByProduct(Manganese);
    Molybdenite.addOreByProduct(Molybdenum);
    Stibnite.addOreByProduct(Antimony);
    Garnierite.addOreByProduct(Nickel);
    Lignite.addOreByProduct(Coal);
    Diamond.addOreByProduct(Graphite);
    Beryllium.addOreByProduct(Emerald);
    Forcicium.addOreByProduct(Thorium);
    Forcillium.addOreByProduct(Thorium);
    Monazite.addOreByProduct(Thorium);
    Quartzite.addOreByProduct(CertusQuartz);
    CertusQuartz.addOreByProduct(Quartzite);
    Calcite.addOreByProduct(Andradite);
    Apatite.addOreByProduct(Phosphorus);
    Zinc.addOreByProduct(Tin);
    Nikolite.addOreByProduct(Diamond);
    Electrotine.addOreByProduct(Diamond);
    Magnesite.addOreByProduct(Magnesium);
    NetherQuartz.addOreByProduct(Netherrack);
    PigIron.addOreByProduct(Iron);
    DeepIron.addOreByProduct(Iron);
    ShadowIron.addOreByProduct(Iron);
    DarkIron.addOreByProduct(Iron);
    MeteoricIron.addOreByProduct(Iron);
    Steel.addOreByProduct(Iron);
    Mithril.addOreByProduct(Platinum);
    Midasium.addOreByProduct(Gold);
    AstralSilver.addOreByProduct(Silver);
    Graphite.addOreByProduct(Carbon);
    Netherrack.addOreByProduct(Sulfur);
    Flint.addOreByProduct(Obsidian);
    Cobaltite.addOreByProduct(Cobalt);
    Cobalt.addOreByProduct(Cobaltite);
    Sulfur.addOreByProduct(Sulfur);
    Saltpeter.addOreByProduct(Saltpeter);
    Endstone.addOreByProduct(Helium_3);
    Osmium.addOreByProduct(Iridium);
    Magnesium.addOreByProduct(Olivine);
    Aluminium.addOreByProduct(Bauxite);
    Titanium.addOreByProduct(Almandine);
    Obsidian.addOreByProduct(Olivine);
    Ash.addOreByProduct(Carbon);
    DarkAsh.addOreByProduct(Carbon);
    Redrock.addOreByProduct(Clay);
    Marble.addOreByProduct(Calcite);
    Clay.addOreByProduct(Clay);
    Cassiterite.addOreByProduct(Tin);
    CassiteriteSand.addOreByProduct(Tin);
    GraniteBlack.addOreByProduct(Biotite);
    GraniteRed.addOreByProduct(PotassiumFeldspar);
    Phosphate.addOreByProduct(Phosphor);
    Phosphor.addOreByProduct(Phosphate);
    Jade.addOreByProduct(Jade);
    Tanzanite.addOreByProduct(Opal);
    Opal.addOreByProduct(Tanzanite);
    Amethyst.addOreByProduct(Amethyst);
    Amber.addOreByProduct(Amber);
    Topaz.addOreByProduct(BlueTopaz);
    BlueTopaz.addOreByProduct(Topaz);
    Niter.addOreByProduct(Saltpeter);
    Vinteum.addOreByProduct(Vinteum);
    Force.addOreByProduct(Force);
    Dilithium.addOreByProduct(Dilithium);
    Naquadah.addOreByProduct(Naquadah);
    Neutronium.addOreByProduct(Neutronium);
    Lithium.addOreByProduct(Lithium);
    Silicon.addOreByProduct(SiliconDioxide);
    Salt.addOreByProduct(RockSalt);
    RockSalt.addOreByProduct(Salt);

    Naquadah.mChemicalFormula = "Nq";
    NetherQuartz.mSmallBlock = true;
    CertusQuartz.mSmallBlock = true;
    Amber.mSmallBlock = true;
  }
}

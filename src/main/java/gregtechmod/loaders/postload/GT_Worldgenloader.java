package gregtechmod.loaders.postload;

import gregtechmod.api.GregTech_API;
import gregtechmod.api.world.GT_Worldgen_Ore_Normal;
import gregtechmod.api.world.GT_Worldgen_Ore_SingleBlock;
import gregtechmod.api.world.GT_Worldgen_Ore_SingleBlock_UnderLava;
import gregtechmod.api.world.GT_Worldgen_Stone_Ore_SingleBlock;
import gregtechmod.common.GT_Worldgenerator;
import net.minecraft.block.Block;

public class GT_Worldgenloader implements Runnable {
  @Override
  public void run() {
    Block tblock = GregTech_API.sBlockList[2];
    Block tblock2 = GregTech_API.sBlockList[6];

    // new GT_Worldgen_Boulder						("Overworld.Boulder.BlackGranite_Small"		, true ,
    // GregTech_API.sBlockList[5].blockID,  0,  0,  1, 30, 1,   0, 120, null, true);
    // new GT_Worldgen_Boulder						("Overworld.Boulder.BlackGranite_Medium"	, true ,
    // GregTech_API.sBlockList[5].blockID,  0,  0,  1, 40, 2,   0, 120, null, true);
    // new GT_Worldgen_Boulder						("Overworld.Boulder.BlackGranite_Large"		, true ,
    // GregTech_API.sBlockList[5].blockID,  0,  0,  1, 50, 4,   0, 120, null, true);

    // new GT_Worldgen_Boulder						("Overworld.Boulder.RedGranite_Small"		, true ,
    // GregTech_API.sBlockList[5].blockID,  8,  0,  1, 30, 1,   0, 120, null, true);
    // new GT_Worldgen_Boulder						("Overworld.Boulder.RedGranite_Medium"		, true ,
    // GregTech_API.sBlockList[5].blockID,  8,  0,  1, 50, 2,   0, 120, null, true);
    // new GT_Worldgen_Boulder						("Overworld.Boulder.RedGranite_Large"		, true ,
    // GregTech_API.sBlockList[5].blockID,  8,  0,  1, 60, 4,   0, 120, null, true);

    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.BlackGranite_Tiny",
        true,
        GregTech_API.sBlockList[5],
        0,
        0,
        1,
        50,
        48,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {2, 9, 10},
        new int[] {20000, 2500, 15000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.BlackGranite_Small",
        true,
        GregTech_API.sBlockList[5],
        0,
        0,
        1,
        100,
        96,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {2, 9, 10},
        new int[] {20000, 2500, 15000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.BlackGranite_Medium",
        true,
        GregTech_API.sBlockList[5],
        0,
        0,
        1,
        200,
        144,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {2, 9, 10},
        new int[] {20000, 2500, 15000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.BlackGranite_Large",
        true,
        GregTech_API.sBlockList[5],
        0,
        0,
        1,
        300,
        192,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {2, 9, 10},
        new int[] {20000, 2500, 15000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.BlackGranite_Huge",
        true,
        GregTech_API.sBlockList[5],
        0,
        0,
        1,
        400,
        240,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {2, 9, 10},
        new int[] {20000, 2500, 15000});

    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.RedGranite_Tiny",
        true,
        GregTech_API.sBlockList[5],
        8,
        0,
        1,
        50,
        48,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {7, 8, 13},
        new int[] {20000, 2000, 5000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.RedGranite_Small",
        true,
        GregTech_API.sBlockList[5],
        8,
        0,
        1,
        100,
        96,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {7, 8, 13},
        new int[] {20000, 2000, 5000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.RedGranite_Medium",
        true,
        GregTech_API.sBlockList[5],
        8,
        0,
        1,
        200,
        144,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {7, 8, 13},
        new int[] {20000, 2000, 5000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.RedGranite_Large",
        true,
        GregTech_API.sBlockList[5],
        8,
        0,
        1,
        300,
        192,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {7, 8, 13},
        new int[] {20000, 2000, 5000});
    new GT_Worldgen_Stone_Ore_SingleBlock(
        "Overworld.Layer.RedGranite_Huge",
        true,
        GregTech_API.sBlockList[5],
        8,
        0,
        1,
        400,
        240,
        0,
        120,
        null,
        false,
        new Block[] {tblock, tblock, tblock},
        new int[] {7, 8, 13},
        new int[] {20000, 2000, 5000});

    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Galena", true, tblock, 1, 0, 2, 16, 3, 0, 32, null, false);

    new GT_Worldgen_Ore_SingleBlock(
        "Overworld.Ore.Iridium", true, tblock, 2, 0, 2, 0, 5, 0, 100, null, false);

    new GT_Worldgen_Ore_SingleBlock(
        "Overworld.Ore.Ruby", true, tblock, 3, 0, 16, 0, 1, 0, 32, GregTech_API.sRubyList, false);

    new GT_Worldgen_Ore_SingleBlock(
        "Overworld.Ore.Sapphire",
        true,
        tblock,
        4,
        0,
        16,
        0,
        1,
        0,
        32,
        GregTech_API.sSapphireList,
        false);

    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Bauxite",
        true,
        tblock,
        5,
        0,
        4,
        16,
        1,
        32,
        80,
        GregTech_API.sBauxiteList,
        false);
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Bauxite_High",
        true,
        tblock,
        5,
        0,
        6,
        16,
        1,
        70,
        120,
        GregTech_API.sBauxiteList,
        false);

    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Cassiterite",
        true,
        tblock,
        14,
        0,
        2,
        32,
        12,
        32,
        70,
        GregTech_API.sCassiteriteList,
        false);
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Cassiterite_High",
        true,
        tblock,
        14,
        0,
        2,
        32,
        3,
        70,
        120,
        GregTech_API.sCassiteriteList,
        false);

    new GT_Worldgen_Ore_SingleBlock_UnderLava(
        "Overworld.Ore.Sphalerite", true, tblock, 8, 0, 16, 0, 1, 2, 10, null, false);

    // Mixed weighted veins: every block inside one vein is rolled against the weight table,
    // so a single vein can contain several different ores at once.
    // Copper (ore2:1) / Tetrahedrite (ore:13) / Stibnite (ore2:2) = 50 / 30 / 20
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Copper",
        true,
        tblock,
        1,
        0,
        4,
        32,
        8,
        20,
        70,
        null,
        false,
        new Block[] {tblock2, tblock, tblock2},
        new int[] {1, 13, 2},
        new int[] {50, 30, 20});
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Copper_High",
        true,
        tblock,
        1,
        0,
        4,
        32,
        24,
        70,
        120,
        null,
        false,
        new Block[] {tblock2, tblock, tblock2},
        new int[] {1, 13, 2},
        new int[] {50, 30, 20});
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Copper",
        true,
        tblock,
        1,
        -1,
        4,
        24,
        4,
        0,
        96,
        null,
        false,
        new Block[] {tblock2, tblock, tblock2},
        new int[] {1, 13, 2},
        new int[] {50, 30, 20});

    // BandedIron (ore2:3) / BrownLimonite (ore2:4) / YellowLimonite (ore2:5) = 50 / 25 / 25
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Limonite",
        true,
        tblock,
        3,
        0,
        4,
        24,
        16,
        10,
        80,
        null,
        false,
        new Block[] {tblock2, tblock2, tblock2},
        new int[] {3, 4, 5},
        new int[] {50, 25, 25});
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Limonite_High",
        true,
        tblock,
        3,
        0,
        4,
        24,
        48,
        70,
        120,
        null,
        false,
        new Block[] {tblock2, tblock2, tblock2},
        new int[] {3, 4, 5},
        new int[] {50, 25, 25});

    // Grossular (ore2:6) / Pyrolusite (ore2:7) / Tantalite (ore2:8) = 50 / 30 / 20
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Pyrolusite",
        true,
        tblock,
        6,
        0,
        2,
        32,
        24,
        20,
        70,
        null,
        false,
        new Block[] {tblock2, tblock2, tblock2},
        new int[] {6, 7, 8},
        new int[] {50, 30, 20});

    // Garnierite (ore2:9) / Nickel (ore:15) / Cobaltite (ore2:10) = 50 / 30 / 20
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Nickel",
        true,
        tblock,
        9,
        0,
        4,
        32,
        12,
        10,
        60,
        null,
        false,
        new Block[] {tblock2, tblock, tblock2},
        new int[] {9, 15, 10},
        new int[] {50, 30, 20});
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Nickel",
        true,
        tblock,
        9,
        -1,
        4,
        24,
        8,
        0,
        96,
        null,
        false,
        new Block[] {tblock2, tblock, tblock2},
        new int[] {9, 15, 10},
        new int[] {50, 30, 20});

    // CertusQuartz (ore2:11) / Quartzite (ore2:12) = 60 / 40
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.CertusQuartz",
        true,
        tblock,
        11,
        0,
        8,
        16,
        32,
        0,
        80,
        null,
        false,
        new Block[] {tblock2, tblock2},
        new int[] {11, 12},
        new int[] {60, 40});

    // Tin (ore2:13), Uranium (ore2:14), Thorium (ore2:15) - single-ore veins
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Tin", true, tblock2, 13, 0, 4, 24, 16, 10, 80, null, false);
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Uranium", true, tblock2, 14, 0, 2, 16, 48, 20, 80, null, false);
    new GT_Worldgen_Ore_Normal(
        "Overworld.Ore.Thorium", true, tblock2, 15, 0, 2, 16, 32, 20, 80, null, false);

    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Pyrite_Tiny", true, tblock, 6, -1, 32, 4, 1, 0, 64, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Pyrite_Small", true, tblock, 6, -1, 16, 8, 2, 0, 64, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Pyrite_Medium", true, tblock, 6, -1, 8, 12, 4, 0, 64, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Pyrite_Large", true, tblock, 6, -1, 4, 24, 8, 0, 64, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Pyrite_Huge", true, tblock, 6, -1, 2, 32, 16, 0, 64, null, false);

    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Cinnabar_Tiny", true, tblock, 7, -1, 32, 4, 1, 64, 128, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Cinnabar_Small", true, tblock, 7, -1, 16, 8, 2, 64, 128, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Cinnabar_Medium", true, tblock, 7, -1, 8, 12, 4, 64, 128, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Cinnabar_Large", false, tblock, 7, -1, 4, 24, 8, 64, 128, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Cinnabar_Huge", false, tblock, 7, -1, 2, 32, 16, 64, 128, null, false);

    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Sphalerite_Tiny", true, tblock, 8, -1, 32, 4, 1, 32, 96, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Sphalerite_Small", true, tblock, 8, -1, 16, 8, 2, 32, 96, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Sphalerite_Medium", true, tblock, 8, -1, 8, 12, 4, 32, 96, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Sphalerite_Large", true, tblock, 8, -1, 4, 24, 8, 32, 96, null, false);
    new GT_Worldgen_Ore_Normal(
        "Nether.Ore.Sphalerite_Huge", true, tblock, 8, -1, 2, 32, 16, 32, 96, null, false);

    new GT_Worldgenerator();
  }
}

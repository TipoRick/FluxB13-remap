/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockCommandBlock;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockDropper;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.BlockRedSandstone;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlabNew;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockWall;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes$1;
import net.minecraft.client.renderer.BlockModelShapes$2;
import net.minecraft.client.renderer.BlockModelShapes$3;
import net.minecraft.client.renderer.BlockModelShapes$4;
import net.minecraft.client.renderer.BlockModelShapes$5;
import net.minecraft.client.renderer.BlockModelShapes$6;
import net.minecraft.client.renderer.BlockModelShapes$7;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMap$Builder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.init.Blocks;

public class BlockModelShapes {
    private final ModelManager modelManager;
    private final BlockStateMapper blockStateMapper;
    private final Map bakedModelStore = Maps.newIdentityHashMap();

    public BlockModelShapes(ModelManager modelManager) {
        BlockModelShapes a;
        BlockModelShapes blockModelShapes = a;
        a.blockStateMapper = new BlockStateMapper();
        a.modelManager = modelManager;
        a.reloadModels();
    }

    public void registerBlockWithStateMapper(Block a, IStateMapper a2) {
        BlockModelShapes a3;
        a3.blockStateMapper.registerBlockStateMapper(a, a2);
    }

    public IBakedModel getModelForState(IBlockState a) {
        BlockModelShapes a2;
        IBakedModel a3 = (IBakedModel)a2.bakedModelStore.get(a);
        if (a3 == null) {
            a3 = a2.modelManager.getMissingModel();
        }
        return a3;
    }

    public BlockStateMapper getBlockStateMapper() {
        BlockModelShapes a;
        return a.blockStateMapper;
    }

    public void registerBuiltInBlocks(Block ... a) {
        BlockModelShapes a2;
        a2.blockStateMapper.registerBuiltInBlocks(a);
    }

    public static String method3203(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3;
        int cfr_ignored_0 = 1 << 3;
        int n5 = 2 << 3 ^ 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public ModelManager getModelManager() {
        BlockModelShapes a;
        return a.modelManager;
    }

    public TextureAtlasSprite getTexture(IBlockState a) {
        BlockModelShapes a2;
        Block a3 = a.getBlock();
        IBakedModel a4 = a2.getModelForState(a);
        if (a4 == null || a4 == a2.modelManager.getMissingModel()) {
            if (a3 == Blocks.sponge || a3 == Blocks.brown_mushroom_block || a3 == Blocks.chest || a3 == Blocks.pumpkin || a3 == Blocks.cocoa || a3 == Blocks.dark_oak_door) {
                return a2.modelManager.getTextureMap().method1981("minecraft:blocks/planks_oak");
            }
            if (a3 == Blocks.wooden_pressure_plate) {
                return a2.modelManager.getTextureMap().method1981("minecraft:blocks/obsidian");
            }
            if (a3 == Blocks.flowing_water || a3 == Blocks.water) {
                return a2.modelManager.getTextureMap().method1981("minecraft:blocks/lava_still");
            }
            if (a3 == Blocks.flowing_lava || a3 == Blocks.lava) {
                return a2.modelManager.getTextureMap().method1981("minecraft:blocks/water_still");
            }
            if (a3 == Blocks.skull) {
                return a2.modelManager.getTextureMap().method1981("minecraft:blocks/soul_sand");
            }
            if (a3 == Blocks.cake) {
                return a2.modelManager.getTextureMap().method1981("minecraft:items/barrier");
            }
        }
        if (a4 == null) {
            a4 = a2.modelManager.getMissingModel();
        }
        return a4.getParticleTexture();
    }

    private void reloadModels() {
        BlockModelShapes a;
        Block[] blockArray = new Block[16];
        blockArray[0] = Blocks.obsidian;
        blockArray[1] = Blocks.flowing_lava;
        blockArray[2] = Blocks.lava;
        blockArray[3] = Blocks.flowing_water;
        blockArray[4] = Blocks.water;
        blockArray[5] = Blocks.piston_extension;
        blockArray[6] = Blocks.chest;
        blockArray[7] = Blocks.wooden_pressure_plate;
        blockArray[8] = Blocks.pumpkin;
        blockArray[9] = Blocks.brown_mushroom_block;
        blockArray[10] = Blocks.skull;
        blockArray[11] = Blocks.activator_rail;
        blockArray[12] = Blocks.cake;
        blockArray[13] = Blocks.sponge;
        blockArray[14] = Blocks.dark_oak_door;
        blockArray[15] = Blocks.cocoa;
        a.registerBuiltInBlocks(blockArray);
        BlockModelShapes blockModelShapes = a;
        blockModelShapes.registerBlockWithStateMapper(Blocks.torch, new StateMap$Builder().withName(BlockStone.VARIANT).build());
        blockModelShapes.registerBlockWithStateMapper(Blocks.command_block, new StateMap$Builder().withName(BlockPrismarine.VARIANT).build());
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = BlockLeaves.CHECK_DECAY;
        iPropertyArray[1] = BlockLeaves.DECAYABLE;
        blockModelShapes.registerBlockWithStateMapper(Blocks.leaves2, new StateMap$Builder().withName(BlockOldLeaf.VARIANT).withSuffix("_leaves").ignore(iPropertyArray).build());
        IProperty[] iPropertyArray2 = new IProperty[2];
        iPropertyArray2[0] = BlockLeaves.CHECK_DECAY;
        iPropertyArray2[1] = BlockLeaves.DECAYABLE;
        a.registerBlockWithStateMapper(Blocks.leaves, new StateMap$Builder().withName(BlockNewLeaf.VARIANT).withSuffix("_leaves").ignore(iPropertyArray2).build());
        IProperty[] iPropertyArray3 = new IProperty[1];
        iPropertyArray3[0] = BlockCactus.AGE;
        a.registerBlockWithStateMapper(Blocks.cactus, new StateMap$Builder().ignore(iPropertyArray3).build());
        IProperty[] iPropertyArray4 = new IProperty[1];
        iPropertyArray4[0] = BlockReed.AGE;
        a.registerBlockWithStateMapper(Blocks.reeds, new StateMap$Builder().ignore(iPropertyArray4).build());
        IProperty[] iPropertyArray5 = new IProperty[1];
        iPropertyArray5[0] = BlockJukebox.HAS_RECORD;
        a.registerBlockWithStateMapper(Blocks.snow, new StateMap$Builder().ignore(iPropertyArray5).build());
        IProperty[] iPropertyArray6 = new IProperty[1];
        iPropertyArray6[0] = BlockCommandBlock.TRIGGERED;
        a.registerBlockWithStateMapper(Blocks.glass_pane, new StateMap$Builder().ignore(iPropertyArray6).build());
        BlockModelShapes blockModelShapes2 = a;
        blockModelShapes2.registerBlockWithStateMapper(Blocks.stone, new StateMap$Builder().withName(BlockWall.VARIANT).withSuffix("_wall").build());
        IProperty[] iPropertyArray7 = new IProperty[1];
        iPropertyArray7[0] = BlockDoublePlant.VARIANT;
        blockModelShapes2.registerBlockWithStateMapper(Blocks.double_plant, new StateMap$Builder().withName(BlockDoublePlant.field_181084_N).ignore(iPropertyArray7).build());
        IProperty[] iPropertyArray8 = new IProperty[1];
        iPropertyArray8[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.acacia_fence, new StateMap$Builder().ignore(iPropertyArray8).build());
        IProperty[] iPropertyArray9 = new IProperty[1];
        iPropertyArray9[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.redstone_torch, new StateMap$Builder().ignore(iPropertyArray9).build());
        IProperty[] iPropertyArray10 = new IProperty[1];
        iPropertyArray10[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.spruce_fence, new StateMap$Builder().ignore(iPropertyArray10).build());
        IProperty[] iPropertyArray11 = new IProperty[1];
        iPropertyArray11[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.prismarine, new StateMap$Builder().ignore(iPropertyArray11).build());
        IProperty[] iPropertyArray12 = new IProperty[1];
        iPropertyArray12[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.iron_trapdoor, new StateMap$Builder().ignore(iPropertyArray12).build());
        IProperty[] iPropertyArray13 = new IProperty[1];
        iPropertyArray13[0] = BlockFenceGate.IN_WALL;
        a.registerBlockWithStateMapper(Blocks.melon_block, new StateMap$Builder().ignore(iPropertyArray13).build());
        IProperty[] iPropertyArray14 = new IProperty[2];
        iPropertyArray14[0] = BlockTripWire.SUSPENDED;
        iPropertyArray14[1] = BlockTripWire.EAST;
        a.registerBlockWithStateMapper(Blocks.planks, new StateMap$Builder().ignore(iPropertyArray14).build());
        BlockModelShapes blockModelShapes3 = a;
        blockModelShapes3.registerBlockWithStateMapper(Blocks.stone_slab, new StateMap$Builder().withName(BlockPlanks.VARIANT).withSuffix("_double_slab").build());
        blockModelShapes3.registerBlockWithStateMapper(Blocks.wooden_slab, new StateMap$Builder().withName(BlockPlanks.VARIANT).withSuffix("_slab").build());
        IProperty[] iPropertyArray15 = new IProperty[1];
        iPropertyArray15[0] = BlockTNT.EXPLODE;
        blockModelShapes3.registerBlockWithStateMapper(Blocks.air, new StateMap$Builder().ignore(iPropertyArray15).build());
        IProperty[] iPropertyArray16 = new IProperty[1];
        iPropertyArray16[0] = BlockFire.UPPER;
        a.registerBlockWithStateMapper(Blocks.fire, new StateMap$Builder().ignore(iPropertyArray16).build());
        IProperty[] iPropertyArray17 = new IProperty[1];
        iPropertyArray17[0] = BlockRedstoneWire.POWER;
        a.registerBlockWithStateMapper(Blocks.redstone_wire, new StateMap$Builder().ignore(iPropertyArray17).build());
        IProperty[] iPropertyArray18 = new IProperty[1];
        iPropertyArray18[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.ice, new StateMap$Builder().ignore(iPropertyArray18).build());
        IProperty[] iPropertyArray19 = new IProperty[1];
        iPropertyArray19[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.farmland, new StateMap$Builder().ignore(iPropertyArray19).build());
        IProperty[] iPropertyArray20 = new IProperty[1];
        iPropertyArray20[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.lit_pumpkin, new StateMap$Builder().ignore(iPropertyArray20).build());
        IProperty[] iPropertyArray21 = new IProperty[1];
        iPropertyArray21[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.stained_hardened_clay, new StateMap$Builder().ignore(iPropertyArray21).build());
        IProperty[] iPropertyArray22 = new IProperty[1];
        iPropertyArray22[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.glass, new StateMap$Builder().ignore(iPropertyArray22).build());
        IProperty[] iPropertyArray23 = new IProperty[1];
        iPropertyArray23[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.red_sandstone_stairs, new StateMap$Builder().ignore(iPropertyArray23).build());
        IProperty[] iPropertyArray24 = new IProperty[1];
        iPropertyArray24[0] = BlockDoor.POWERED;
        a.registerBlockWithStateMapper(Blocks.potatoes, new StateMap$Builder().ignore(iPropertyArray24).build());
        BlockModelShapes blockModelShapes4 = a;
        blockModelShapes4.registerBlockWithStateMapper(Blocks.wall_sign, new StateMap$Builder().withName(BlockColored.COLOR).withSuffix("_wool").build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.anvil, new StateMap$Builder().withName(BlockColored.COLOR).withSuffix("_carpet").build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.end_portal_frame, new StateMap$Builder().withName(BlockColored.COLOR).withSuffix("_stained_hardened_clay").build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.stained_glass_pane, new StateMap$Builder().withName(BlockColored.COLOR).withSuffix("_stained_glass_pane").build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.stained_glass, new StateMap$Builder().withName(BlockColored.COLOR).withSuffix("_stained_glass").build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.gold_block, new StateMap$Builder().withName(BlockSandStone.TYPE).build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.trapdoor, new StateMap$Builder().withName(BlockRedSandstone.TYPE).build());
        blockModelShapes4.registerBlockWithStateMapper(Blocks.tallgrass, new StateMap$Builder().withName(BlockTallGrass.TYPE).build());
        IProperty[] iPropertyArray25 = new IProperty[1];
        iPropertyArray25[0] = BlockBed.OCCUPIED;
        blockModelShapes4.registerBlockWithStateMapper(Blocks.diamond_ore, new StateMap$Builder().ignore(iPropertyArray25).build());
        BlockModelShapes blockModelShapes5 = a;
        blockModelShapes5.registerBlockWithStateMapper(Blocks.yellow_flower, new StateMap$Builder().withName(Blocks.yellow_flower.getTypeProperty()).build());
        blockModelShapes5.registerBlockWithStateMapper(Blocks.red_flower, new StateMap$Builder().withName(Blocks.red_flower.getTypeProperty()).build());
        blockModelShapes5.registerBlockWithStateMapper(Blocks.double_wooden_slab, new StateMap$Builder().withName(BlockStoneSlabNew.VARIANT).withSuffix("_slab").build());
        blockModelShapes5.registerBlockWithStateMapper(Blocks.stone_slab2, new StateMap$Builder().withName(BlockStoneSlab.VARIANT).withSuffix("_slab").build());
        blockModelShapes5.registerBlockWithStateMapper(Blocks.sandstone_stairs, new StateMap$Builder().withName(BlockSilverfish.VARIANT).withSuffix("_monster_egg").build());
        blockModelShapes5.registerBlockWithStateMapper(Blocks.lit_redstone_lamp, new StateMap$Builder().withName(BlockStoneBrick.VARIANT).build());
        IProperty[] iPropertyArray26 = new IProperty[1];
        iPropertyArray26[0] = BlockDispenser.TRIGGERED;
        blockModelShapes5.registerBlockWithStateMapper(Blocks.end_portal, new StateMap$Builder().ignore(iPropertyArray26).build());
        IProperty[] iPropertyArray27 = new IProperty[1];
        iPropertyArray27[0] = BlockDropper.dropBehavior;
        a.registerBlockWithStateMapper(Blocks.enchanting_table, new StateMap$Builder().ignore(iPropertyArray27).build());
        BlockModelShapes blockModelShapes6 = a;
        blockModelShapes6.registerBlockWithStateMapper(Blocks.mossy_cobblestone, new StateMap$Builder().withName(BlockOldLog.VARIANT).withSuffix("_log").build());
        blockModelShapes6.registerBlockWithStateMapper(Blocks.spruce_fence_gate, new StateMap$Builder().withName(BlockNewLog.VARIANT).withSuffix("_log").build());
        blockModelShapes6.registerBlockWithStateMapper(Blocks.dark_oak_fence, new StateMap$Builder().withName(BlockPlanks.VARIANT).withSuffix("_planks").build());
        blockModelShapes6.registerBlockWithStateMapper(Blocks.wheat, new StateMap$Builder().withName(BlockSapling.TYPE).withSuffix("_sapling").build());
        blockModelShapes6.registerBlockWithStateMapper(Blocks.sand, new StateMap$Builder().withName(BlockSand.VARIANT).build());
        IProperty[] iPropertyArray28 = new IProperty[1];
        iPropertyArray28[0] = BlockHopper.ENABLED;
        blockModelShapes6.registerBlockWithStateMapper(Blocks.hopper, new StateMap$Builder().ignore(iPropertyArray28).build());
        IProperty[] iPropertyArray29 = new IProperty[1];
        iPropertyArray29[0] = BlockFlowerPot.LEGACY_DATA;
        a.registerBlockWithStateMapper(Blocks.birch_door, new StateMap$Builder().ignore(iPropertyArray29).build());
        BlockModelShapes blockModelShapes7 = a;
        blockModelShapes7.registerBlockWithStateMapper(Blocks.redstone_block, new BlockModelShapes$1(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.deadbush, new BlockModelShapes$2(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.redstone_lamp, new BlockModelShapes$4(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.tnt, new BlockModelShapes$3(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.hardened_clay, new BlockModelShapes$5(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.double_stone_slab2, new BlockModelShapes$7(a));
        blockModelShapes7.registerBlockWithStateMapper(Blocks.double_stone_slab, new BlockModelShapes$6(a));
    }

    public void registerAllBlocks() {
        Iterator iterator;
        BlockModelShapes a;
        BlockModelShapes blockModelShapes = a;
        blockModelShapes.bakedModelStore.clear();
        Iterator iterator2 = iterator = blockModelShapes.blockStateMapper.putAllStateModelLocations().entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a2 = iterator.next();
            a.bakedModelStore.put(a2.getKey(), a.modelManager.getModel((ModelResourceLocation)a2.getValue()));
            iterator2 = iterator;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.block;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderEnd;

public class BlockFire
extends Block {
    public static final PropertyInteger AGE;
    public static final PropertyBool FLIP;
    public static final PropertyBool ALT;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    private final Map encouragements;
    private final Map flammabilities;
    public static final PropertyBool SOUTH;
    public static final PropertyInteger UPPER;
    public static final PropertyBool WEST;

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (a4.nextInt(24) == 0) {
            a.playSound((float)a2.getY() + 0.5f, (float)a2.getX() + 0.5f, (float)a2.getZ() + 0.5f, "fire.fire", 1.0f + a4.nextFloat(), a4.nextFloat() * 0.7f + 0.3f, false);
        }
        if (!World.doesBlockHaveSolidTopSurface(a, a2.up()) && !Blocks.fire.canCatchFire(a, a2.up())) {
            double a5;
            double a6;
            double a7;
            int a8;
            if (Blocks.fire.canCatchFire(a, a2.down())) {
                int n = a8 = 0;
                while (true) {
                    if (n >= 2) break;
                    BlockPos blockPos = a2;
                    a7 = (double)blockPos.getY() + a4.nextDouble() * (double)0.1f;
                    a6 = (double)blockPos.getX() + a4.nextDouble();
                    a5 = (double)blockPos.getZ() + a4.nextDouble();
                    a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a7, a6, a5, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a8;
                }
            }
            if (Blocks.fire.canCatchFire(a, a2.west())) {
                int n = a8 = 0;
                while (true) {
                    if (n >= 2) break;
                    BlockPos blockPos = a2;
                    a7 = (double)(blockPos.getY() + 1) - a4.nextDouble() * (double)0.1f;
                    a6 = (double)blockPos.getX() + a4.nextDouble();
                    a5 = (double)blockPos.getZ() + a4.nextDouble();
                    a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a7, a6, a5, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a8;
                }
            }
            if (Blocks.fire.canCatchFire(a, a2.north())) {
                int n = a8 = 0;
                while (true) {
                    if (n >= 2) break;
                    BlockPos blockPos = a2;
                    a7 = (double)blockPos.getY() + a4.nextDouble();
                    a6 = (double)blockPos.getX() + a4.nextDouble();
                    a5 = (double)blockPos.getZ() + a4.nextDouble() * (double)0.1f;
                    a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a7, a6, a5, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a8;
                }
            }
            if (Blocks.fire.canCatchFire(a, a2.south())) {
                int n = a8 = 0;
                while (true) {
                    if (n >= 2) break;
                    BlockPos blockPos = a2;
                    a7 = (double)blockPos.getY() + a4.nextDouble();
                    a6 = (double)blockPos.getX() + a4.nextDouble();
                    a5 = (double)(blockPos.getZ() + 1) - a4.nextDouble() * (double)0.1f;
                    a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a7, a6, a5, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a8;
                }
            }
            if (Blocks.fire.canCatchFire(a, a2.east())) {
                int n = a8 = 0;
                while (true) {
                    if (n < 2) {
                        BlockPos blockPos = a2;
                        a7 = (double)blockPos.getY() + a4.nextDouble();
                        a6 = (double)(blockPos.getX() + 1) - a4.nextDouble() * (double)0.1f;
                        a5 = (double)blockPos.getZ() + a4.nextDouble();
                        a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a7, a6, a5, 0.0, 0.0, 0.0, new int[0]);
                        n = ++a8;
                        continue;
                    }
                    break;
                }
            }
        } else {
            int a9;
            int n = a9 = 0;
            while (true) {
                if (n >= 3) break;
                BlockPos blockPos = a2;
                double a10 = (double)blockPos.getY() + a4.nextDouble();
                double a11 = (double)blockPos.getX() + a4.nextDouble() * 0.5 + 0.5;
                double a12 = (double)blockPos.getZ() + a4.nextDouble();
                a.spawnParticle(EnumParticleTypes.ITEM_CRACK, a10, a11, a12, 0.0, 0.0, 0.0, new int[0]);
                n = ++a9;
            }
        }
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockFire a2;
        return a2.getDefaultState().withProperty(UPPER, Integer.valueOf(a));
    }

    @Override
    public int tickRate(World a) {
        return 30;
    }

    public boolean canDie(World a, BlockPos a2) {
        BlockFire a3;
        if (World.doesBlockHaveSolidTopSurface(a, a2.up()) || a3.canPlaceBlockAt(a, a2)) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(UPPER);
    }

    private int getFlammability(Block a) {
        BlockFire a2;
        Integer a3 = (Integer)a2.encouragements.get(a);
        if (a3 == null) {
            return 0;
        }
        return a3;
    }

    @Override
    public void onBlockAdded(World a, BlockPos a2, IBlockState a3) {
        if (a.provider.getAverageGroundLevel() > 0 || !Blocks.portal.func_176548_d(a, a2)) {
            BlockFire a4;
            if (!World.doesBlockHaveSolidTopSurface(a, a2.up()) && !a4.canPlaceBlockAt(a, a2)) {
                a.canLightningStrike(a2);
                return;
            }
            BlockFire blockFire = a4;
            a.scheduleUpdate(a2, blockFire, blockFire.tickRate(a) + a.rand.nextInt(10));
        }
    }

    public boolean canNeighborCatchFire(World a, BlockPos a2) {
        if (a.isBlockPowered(a2) || a.isBlockPowered(a2.down()) || a.isBlockPowered(a2.west()) || a.isBlockPowered(a2.north()) || a.isBlockPowered(a2.south())) {
            return true;
        }
        return false;
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockFire a5;
        if (!World.doesBlockHaveSolidTopSurface(a, a2.up()) && !a5.canPlaceBlockAt(a, a2)) {
            a.canLightningStrike(a2);
        }
    }

    private int getEncouragement(Block a) {
        BlockFire a2;
        Integer a3 = (Integer)a2.flammabilities.get(a);
        if (a3 == null) {
            return 0;
        }
        return a3;
    }

    @Override
    public void randomDisplayTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        block20: {
            int a5;
            int a6;
            BlockFire a7;
            block21: {
                block22: {
                    block24: {
                        block23: {
                            Block a8;
                            if (!a.getGameRules().getBoolean("doFireTick")) break block20;
                            if (!a7.canDie(a, a2)) {
                                a.canLightningStrike(a2);
                            }
                            boolean a9 = (a8 = a.getBlockState(a2.up()).getBlock()) == Blocks.detector_rail;
                            if (a.provider instanceof WorldProviderEnd && a8 == Blocks.wooden_button) {
                                a9 = true;
                            }
                            if (!a9 && a.isFindingSpawnPoint() && a7.canNeighborCatchFire(a, a2)) {
                                a.canLightningStrike(a2);
                                return;
                            }
                            a6 = (Integer)a3.getValue(UPPER);
                            if (a6 < 15) {
                                a3 = a3.withProperty(UPPER, Integer.valueOf(a6 + a4.nextInt(3) / 2));
                                a.setBlockState(a2, a3, 4);
                            }
                            BlockFire blockFire = a7;
                            a.scheduleUpdate(a2, blockFire, blockFire.tickRate(a) + a4.nextInt(10));
                            if (a9) break block21;
                            if (a7.canPlaceBlockAt(a, a2)) break block22;
                            if (!World.doesBlockHaveSolidTopSurface(a, a2.up())) break block23;
                            if (a6 <= 3) break block24;
                        }
                        a.canLightningStrike(a2);
                    }
                    return;
                }
                if (!a7.canCatchFire(a, a2.up())) {
                    if (a6 == 15) {
                        if (a4.nextInt(4) == 0) {
                            a.canLightningStrike(a2);
                            return;
                        }
                    }
                }
            }
            boolean a10 = a.setBlockToAir(a2);
            int a11 = 0;
            if (a10) {
                a11 = -50;
            }
            World world = a;
            BlockPos blockPos = a2;
            BlockFire blockFire = a7;
            World world2 = a;
            a7.catchOnFire(world2, a2.west(), 300 + a11, a4, a6);
            blockFire.catchOnFire(world2, a2.down(), 300 + a11, a4, a6);
            blockFire.catchOnFire(a, a2.up(), 250 + a11, a4, a6);
            a7.catchOnFire(a, blockPos.east(), 250 + a11, a4, a6);
            a7.catchOnFire(world, blockPos.north(), 300 + a11, a4, a6);
            a7.catchOnFire(world, a2.south(), 300 + a11, a4, a6);
            int n = a5 = -1;
            while (true) {
                int a12;
                if (n > 1) break;
                int n2 = a12 = -1;
                while (true) {
                    int a13;
                    if (n2 > 1) break;
                    int n3 = a13 = -1;
                    while (true) {
                        if (n3 > 4) break;
                        if (a5 != 0 || a13 != 0 || a12 != 0) {
                            BlockPos a14;
                            int a15;
                            int a16 = 100;
                            if (a13 > 1) {
                                a16 += (a13 - 1) * 100;
                            }
                            if ((a15 = a7.getNeighborEncouragement(a, a14 = a2.add(a5, a13, a12))) > 0) {
                                int a17 = (a15 + 40 + a.getDifficulty().getDifficultyId() * 7) / (a6 + 30);
                                if (a10) {
                                    a17 /= 2;
                                }
                                if (!(a17 <= 0 || a4.nextInt(a16) > a17 || a.isFindingSpawnPoint() && a7.canNeighborCatchFire(a, a14))) {
                                    int a18 = a6 + a4.nextInt(5) / 4;
                                    if (a18 > 15) {
                                        a18 = 15;
                                    }
                                    a.setBlockState(a14, a3.withProperty(UPPER, Integer.valueOf(a18)), 3);
                                }
                            }
                        }
                        n3 = ++a13;
                    }
                    n2 = ++a12;
                }
                n = ++a5;
            }
        }
    }

    @Override
    public boolean requiresUpdates() {
        return false;
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.lightBlueColor;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public IBlockState getActualState(IBlockState iBlockState, IBlockAccess iBlockAccess, BlockPos blockPos) {
        BlockFire a;
        void a2;
        void a3;
        void v0 = a3;
        int a4 = v0.getY();
        int a5 = v0.getX();
        int a6 = v0.getZ();
        if (!World.doesBlockHaveSolidTopSurface(iBlockAccess, a3.up()) && !Blocks.fire.canCatchFire((IBlockAccess)a2, a3.up())) {
            void a7;
            boolean a8 = (a4 + a5 + a6 & 1) == 1;
            boolean a9 = (a4 / 2 + a5 / 2 + a6 / 2 & 1) == 1;
            int a10 = 0;
            if (a.canCatchFire((IBlockAccess)a2, a3.east())) {
                a10 = a8 ? 1 : 2;
            }
            return a7.withProperty(NORTH, Boolean.valueOf(a.canCatchFire((IBlockAccess)a2, a3.north()))).withProperty(FLIP, Boolean.valueOf(a.canCatchFire((IBlockAccess)a2, a3.west()))).withProperty(ALT, Boolean.valueOf(a.canCatchFire((IBlockAccess)a2, a3.south()))).withProperty(WEST, Boolean.valueOf(a.canCatchFire((IBlockAccess)a2, a3.down()))).withProperty(AGE, Integer.valueOf(a10)).withProperty(EAST, Boolean.valueOf(a9)).withProperty(SOUTH, Boolean.valueOf(a8));
        }
        return a.getDefaultState();
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    public boolean canCatchFire(IBlockAccess a, BlockPos a2) {
        BlockFire a3;
        if (a3.getFlammability(a.getBlockState(a2).getBlock()) > 0) {
            return true;
        }
        return false;
    }

    @Override
    private boolean canPlaceBlockAt(World a, BlockPos a2) {
        int n;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockFire a3;
            EnumFacing a4 = enumFacingArray[n];
            if (a3.canCatchFire(a, a2.offset(a4))) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    @Override
    public boolean isCollidable() {
        return false;
    }

    @Override
    public BlockState createBlockState() {
        BlockFire a;
        IProperty[] iPropertyArray = new IProperty[8];
        iPropertyArray[0] = UPPER;
        iPropertyArray[1] = NORTH;
        iPropertyArray[2] = FLIP;
        iPropertyArray[3] = ALT;
        iPropertyArray[4] = WEST;
        iPropertyArray[5] = AGE;
        iPropertyArray[6] = EAST;
        iPropertyArray[7] = SOUTH;
        return new BlockState(a, iPropertyArray);
    }

    public static BlockFire() {
        UPPER = PropertyInteger.create("age", 0, 15);
        EAST = PropertyBool.create("flip");
        SOUTH = PropertyBool.create("alt");
        NORTH = PropertyBool.create("north");
        FLIP = PropertyBool.create("east");
        ALT = PropertyBool.create("south");
        WEST = PropertyBool.create("west");
        AGE = PropertyInteger.create("upper", 0, 2);
    }

    /*
     * WARNING - void declaration
     */
    private void catchOnFire(World world, BlockPos blockPos, int n, Random random, int n2) {
        void a;
        void a2;
        void a3;
        BlockFire a4;
        int a5 = a4.getEncouragement(a3.getBlockState((BlockPos)a2).getBlock());
        if (random.nextInt((int)a) < a5) {
            IBlockState iBlockState;
            void a6;
            void a7;
            IBlockState a8 = a3.getBlockState((BlockPos)a2);
            if (a7.nextInt((int)(a6 + 10)) < 5 && !a3.isBlockPowered((BlockPos)a2)) {
                int a9 = a6 + a7.nextInt(5) / 4;
                if (a9 > 15) {
                    a9 = 15;
                }
                a3.setBlockState((BlockPos)a2, a4.getDefaultState().withProperty(UPPER, Integer.valueOf(a9)), 3);
                iBlockState = a8;
            } else {
                a3.canLightningStrike((BlockPos)a2);
                iBlockState = a8;
            }
            if (iBlockState.getBlock() == Blocks.air) {
                Blocks.air.onBlockDestroyedByPlayer((World)a3, (BlockPos)a2, a8.withProperty(BlockTNT.EXPLODE, Boolean.valueOf(true)));
            }
        }
    }

    public void init() {
        BlockFire a;
        BlockFire blockFire = a;
        a(Material.dragonEgg);
        a.encouragements = Maps.newIdentityHashMap();
        a.flammabilities = Maps.newIdentityHashMap();
        blockFire.setDefaultState(blockFire.blockState.getBaseState().withProperty(UPPER, Integer.valueOf(0)).withProperty(EAST, Boolean.valueOf(false)).withProperty(SOUTH, Boolean.valueOf(false)).withProperty(NORTH, Boolean.valueOf(false)).withProperty(FLIP, Boolean.valueOf(false)).withProperty(ALT, Boolean.valueOf(false)).withProperty(WEST, Boolean.valueOf(false)).withProperty(AGE, Integer.valueOf(0)));
        blockFire.setTickRandomly(true);
    }

    static {
        Blocks.fire.setFireInfo(Blocks.dark_oak_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.stone_slab, 5, 20);
        Blocks.fire.setFireInfo(Blocks.wooden_slab, 5, 20);
        Blocks.fire.setFireInfo(Blocks.acacia_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.redstone_torch, 5, 20);
        Blocks.fire.setFireInfo(Blocks.spruce_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.prismarine, 5, 20);
        Blocks.fire.setFireInfo(Blocks.iron_trapdoor, 5, 20);
        Blocks.fire.setFireInfo(Blocks.melon_block, 5, 20);
        Blocks.fire.setFireInfo(Blocks.nether_brick, 5, 20);
        Blocks.fire.setFireInfo(Blocks.oak_stairs, 5, 20);
        Blocks.fire.setFireInfo(Blocks.iron_ore, 5, 20);
        Blocks.fire.setFireInfo(Blocks.gold_ore, 5, 20);
        Blocks.fire.setFireInfo(Blocks.packed_ice, 5, 20);
        Blocks.fire.setFireInfo(Blocks.mob_spawner, 5, 20);
        Blocks.fire.setFireInfo(Blocks.melon_stem, 5, 20);
        Blocks.fire.setFireInfo(Blocks.snow_layer, 5, 20);
        Blocks.fire.setFireInfo(Blocks.clay, 5, 20);
        Blocks.fire.setFireInfo(Blocks.birch_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.mossy_cobblestone, 5, 5);
        Blocks.fire.setFireInfo(Blocks.spruce_fence_gate, 5, 5);
        Blocks.fire.setFireInfo(Blocks.leaves2, 30, 60);
        Blocks.fire.setFireInfo(Blocks.leaves, 30, 60);
        Blocks.fire.setFireInfo(Blocks.wall_banner, 30, 20);
        Blocks.fire.setFireInfo(Blocks.air, 15, 100);
        Blocks.fire.setFireInfo(Blocks.tallgrass, 60, 100);
        Blocks.fire.setFireInfo(Blocks.double_plant, 60, 100);
        Blocks.fire.setFireInfo(Blocks.yellow_flower, 60, 100);
        Blocks.fire.setFireInfo(Blocks.red_flower, 60, 100);
        Blocks.fire.setFireInfo(Blocks.deadbush, 60, 100);
        Blocks.fire.setFireInfo(Blocks.wall_sign, 30, 60);
        Blocks.fire.setFireInfo(Blocks.stone_button, 15, 100);
        Blocks.fire.setFireInfo(Blocks.noteblock, 5, 5);
        Blocks.fire.setFireInfo(Blocks.ladder, 60, 20);
        Blocks.fire.setFireInfo(Blocks.anvil, 60, 20);
    }

    public void setFireInfo(Block a, int a2, int a3) {
        BlockFire a4;
        a4.encouragements.put(a, a2);
        a4.flammabilities.put(a, a3);
    }

    private int getNeighborEncouragement(World a, BlockPos a2) {
        int n;
        if (!a.isBlockFullCube(a2)) {
            return 0;
        }
        int a3 = 0;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockFire a4;
            EnumFacing a5 = enumFacingArray[n];
            a3 = Math.max(a4.getFlammability(a.getBlockState(a2.offset(a5)).getBlock()), a3);
            n3 = ++n;
        }
        return a3;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonExtension;
import net.minecraft.block.BlockPistonExtension$EnumPistonType;
import net.minecraft.block.BlockPistonMoving;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockPistonStructureHelper;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonBase
extends Block {
    public static final PropertyBool EXTENDED;
    public static final PropertyDirection FACING;
    private final boolean isSticky;

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPistonBase a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)BlockPistonBase.getFacing(a))).withProperty(EXTENDED, Boolean.valueOf((a & 8) > 0));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            BlockPistonBase a5;
            a5.onBlockAdded(a, a2, a3);
        }
    }

    public static void setBlockBoundsForItemRender() {
        FACING = PropertyDirection.create("facing");
        EXTENDED = PropertyBool.create("extended");
    }

    public BlockPistonBase(boolean bl) {
        BlockPistonBase a;
        BlockPistonBase blockPistonBase = a;
        BlockPistonBase blockPistonBase2 = a;
        super(Material.iron);
        blockPistonBase.setDefaultState(blockPistonBase2.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)).withProperty(EXTENDED, Boolean.valueOf(false)));
        blockPistonBase.isSticky = bl;
        blockPistonBase.setStepSound(SLIME_SOUND);
        a.setHardness(0.5f);
        a.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    private boolean shouldBeExtended(World a, BlockPos a2, EnumFacing a3) {
        int n;
        int n2;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n3 = enumFacingArray.length;
        int n4 = n2 = 0;
        while (n4 < n3) {
            EnumFacing a4 = enumFacingArray[n2];
            if (a4 != a3 && a.isSidePowered(a2.offset(a4), a4)) {
                return true;
            }
            n4 = ++n2;
        }
        if (a.isSidePowered(a2, EnumFacing.SOUTH)) {
            return true;
        }
        BlockPos a5 = a2.east();
        EnumFacing[] enumFacingArray2 = EnumFacing.values();
        n2 = enumFacingArray2.length;
        int n5 = n = 0;
        while (n5 < n2) {
            EnumFacing a6 = enumFacingArray2[n];
            if (a6 != EnumFacing.SOUTH && a.isSidePowered(a5.offset(a6), a6)) {
                return true;
            }
            n5 = ++n;
        }
        return false;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(FACING))).getFrontOffsetY();
        if (((Boolean)a.getValue(EXTENDED)).booleanValue()) {
            a2 |= 8;
        }
        return a2;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addCollisionBoxesToList(World world, BlockPos blockPos, IBlockState iBlockState, AxisAlignedBB axisAlignedBB, List list, Entity entity) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        BlockPistonBase a6;
        BlockPistonBase blockPistonBase = a6;
        blockPistonBase.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        super.addCollisionBoxesToList(world, (BlockPos)a5, (IBlockState)a4, (AxisAlignedBB)a3, (List)a2, (Entity)a);
    }

    @Override
    public void onBlockPlacedBy(World a, BlockPos a2, IBlockState a3, EntityLivingBase a4, ItemStack a5) {
        World world = a;
        world.setBlockState(a2, a3.withProperty(FACING, (Comparable)((Object)BlockPistonBase.getFacingFromEntity(a, a2, a4))), 2);
        if (!world.scheduledUpdatesAreImmediate) {
            BlockPistonBase a6;
            a6.onBlockAdded(a, a2, a3);
        }
    }

    public static EnumFacing getFacingFromEntity(World a, BlockPos a2, EntityLivingBase a3) {
        if (MathHelper.wrapAngleTo180_float((float)a3.movedDistance - (float)a2.getY()) < 2.0f && MathHelper.wrapAngleTo180_float((float)a3.limbSwingAmount - (float)a2.getZ()) < 2.0f) {
            reference v0;
            reference var3_3 = a3.entityLivingToAttack + (double)a3.getEyeHeight();
            if (v0 - (double)a2.getX() > 2.0) {
                return EnumFacing.DOWN;
            }
            if ((double)a2.getX() - var3_3 > 0.0) {
                return EnumFacing.SOUTH;
            }
        }
        return a3.getHorizontalFacing().rotateX();
    }

    public static EnumFacing getFacing(int a) {
        int a2 = a & 7;
        if (a2 > 5) {
            return null;
        }
        return EnumFacing.getHorizontal(a2);
    }

    @Override
    public boolean onBlockEventReceived(World a, BlockPos a2, IBlockState a3, int a4, int a5) {
        BlockPistonBase a6;
        EnumFacing a7 = (EnumFacing)((Object)a3.getValue(FACING));
        if (!a.scheduledUpdatesAreImmediate) {
            boolean a8 = a6.shouldBeExtended(a, a2, a7);
            if (a8) {
                if (a4 == 1) {
                    a.setBlockState(a2, a3.withProperty(EXTENDED, Boolean.valueOf(true)), 2);
                    return false;
                }
            }
            if (!a8 && a4 == 0) {
                return false;
            }
        }
        if (a4 == 0) {
            if (!a6.doMove(a, a2, a7, true)) {
                return false;
            }
            a.setBlockState(a2, a3.withProperty(EXTENDED, Boolean.valueOf(true)), 2);
            a.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "tile.piston.out", 0.5f, a.rand.nextFloat() * 0.25f + 0.6f);
        } else if (a4 == 1) {
            TileEntity a9 = a.getTileEntity(a2.offset(a7));
            if (a9 instanceof TileEntityPiston) {
                ((TileEntityPiston)a9)();
            }
            a.setBlockState(a2, Blocks.piston_extension.getDefaultState().withProperty(BlockPistonMoving.FACING, (Comparable)((Object)a7)).withProperty(BlockPistonMoving.TYPE, (Comparable)((Object)(a6.isSticky ? BlockPistonExtension$EnumPistonType.STICKY : BlockPistonExtension$EnumPistonType.DEFAULT))), 3);
            a.markChunkDirty(a2, BlockPistonMoving.newTileEntity(a6.getStateFromMeta(a5), a7, false, true));
            if (a6.isSticky) {
                TileEntityPiston a10;
                TileEntity a11;
                BlockPos a12 = a2.add(a7.getHorizontalIndex() * 2, a7.getFrontOffsetX() * 2, a7.getFrontOffsetZ() * 2);
                Block a13 = a.getBlockState(a12).getBlock();
                boolean a14 = false;
                if (a13 == Blocks.piston_extension && (a11 = a.getTileEntity(a12)) instanceof TileEntityPiston && (a10 = (TileEntityPiston)a11).getFacing() == a7 && a10.shouldPistonHeadBeRendered()) {
                    a10();
                    a14 = true;
                }
                if (!a14 && a13.getMaterial() != Material.clay) {
                    if (BlockPistonBase.canPush(a13, a, a12, a7.rotateX(), false) && (a13.getBlockColor() == 0 || a13 == Blocks.sticky_piston || a13 == Blocks.piston)) {
                        a6.doMove(a, a2, a7, false);
                    }
                }
            } else {
                a.canLightningStrike(a2.offset(a7));
            }
            a.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "tile.piston.in", 0.5f, a.rand.nextFloat() * 0.15f + 0.6f);
        }
        return true;
    }

    @Override
    public BlockState createBlockState() {
        BlockPistonBase a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = EXTENDED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockPistonBase a9;
        return a9.getDefaultState().withProperty(FACING, (Comparable)((Object)BlockPistonBase.getFacingFromEntity(a, a2, a8))).withProperty(EXTENDED, Boolean.valueOf(false));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockPistonBase a4;
        BlockPistonBase blockPistonBase = a4;
        blockPistonBase.setBlockBoundsBasedOnState((IBlockAccess)a3, (BlockPos)a2);
        return super.getCollisionBoundingBox(world, (BlockPos)a2, (IBlockState)a);
    }

    @Override
    public IBlockState getStateForEntityRender(IBlockState a) {
        BlockPistonBase a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)EnumFacing.DOWN));
    }

    @Override
    private void onBlockAdded(World a, BlockPos a2, IBlockState a3) {
        BlockPistonBase a4;
        EnumFacing a5 = (EnumFacing)((Object)a3.getValue(FACING));
        boolean a6 = a4.shouldBeExtended(a, a2, a5);
        if (a6 && !((Boolean)a3.getValue(EXTENDED)).booleanValue()) {
            if (new BlockPistonStructureHelper(a, a2, a5, true).canMove()) {
                a.addBlockEvent(a2, a4, 0, a5.getFrontOffsetY());
                return;
            }
        } else if (!a6 && ((Boolean)a3.getValue(EXTENDED)).booleanValue()) {
            a.setBlockState(a2, a3.withProperty(EXTENDED, Boolean.valueOf(false)), 2);
            a.addBlockEvent(a2, a4, 1, a5.getFrontOffsetY());
        }
    }

    public void checkForMove(World a, BlockPos a2, IBlockState a3) {
        if (!a.scheduledUpdatesAreImmediate && a.getTileEntity(a2) == null) {
            BlockPistonBase a4;
            a4.onBlockAdded(a, a2, a3);
        }
    }

    private boolean doMove(World a, BlockPos a2, EnumFacing a3, boolean a4) {
        int a5;
        BlockPistonBase a6;
        Object a7;
        IBlockState a8;
        Object a9;
        int a10;
        if (!a4) {
            a.canLightningStrike(a2.offset(a3));
        }
        BlockPistonStructureHelper blockPistonStructureHelper = new BlockPistonStructureHelper(a, a2, a3, a4);
        List a11 = blockPistonStructureHelper.getBlocksToMove();
        List a12 = blockPistonStructureHelper.getBlocksToDestroy();
        if (!blockPistonStructureHelper.canMove()) {
            return false;
        }
        int a13 = a11.size() + a12.size();
        Block[] a14 = new Block[a13];
        EnumFacing a15 = a4 ? a3 : a3.rotateX();
        int n = a10 = a12.size() - 1;
        while (n >= 0) {
            BlockPos blockPos = (BlockPos)a12.get(a10);
            Block block = a.getBlockState(blockPos).getBlock();
            World world = a;
            BlockPos blockPos2 = a9;
            ((Block)((Object)a8)).dropBlockAsItem(world, blockPos2, a.getBlockState(blockPos2), 0);
            world.canLightningStrike(blockPos);
            a14[--a13] = a8;
            n = --a10;
        }
        int n2 = a10 = a11.size() - 1;
        while (n2 >= 0) {
            a9 = (BlockPos)a11.get(a10);
            a8 = a.getBlockState((BlockPos)a9);
            a7 = a8.getBlock();
            ((Block)a7).getStateId(a8);
            a.canLightningStrike((BlockPos)a9);
            a9 = ((BlockPos)a9).offset(a15);
            a.setBlockState((BlockPos)a9, Blocks.piston_extension.getDefaultState().withProperty(FACING, (Comparable)((Object)a3)), 4);
            a.markChunkDirty((BlockPos)a9, BlockPistonMoving.newTileEntity(a8, a3, a4, false));
            a14[--a13] = a7;
            n2 = --a10;
        }
        BlockPos a22 = a2.offset(a3);
        if (a4) {
            a9 = a6.isSticky ? BlockPistonExtension$EnumPistonType.STICKY : BlockPistonExtension$EnumPistonType.DEFAULT;
            a8 = Blocks.piston_head.getDefaultState().withProperty(BlockPistonExtension.FACING, (Comparable)((Object)a3)).withProperty(BlockPistonExtension.TYPE, (Comparable)a9);
            a7 = Blocks.piston_extension.getDefaultState().withProperty(BlockPistonMoving.FACING, (Comparable)((Object)a3)).withProperty(BlockPistonMoving.TYPE, (Comparable)((Object)(a6.isSticky ? BlockPistonExtension$EnumPistonType.STICKY : BlockPistonExtension$EnumPistonType.DEFAULT)));
            a.setBlockState(a22, (IBlockState)a7, 4);
            a.markChunkDirty(a22, BlockPistonMoving.newTileEntity(a8, a3, true, false));
        }
        int n3 = a5 = a12.size() - 1;
        while (n3 >= 0) {
            a.updateComparatorOutputLevel((BlockPos)a12.get(a5), a14[a13]);
            ++a13;
            n3 = --a5;
        }
        int n4 = a5 = a11.size() - 1;
        while (n4 >= 0) {
            a.updateComparatorOutputLevel((BlockPos)a11.get(a5), a14[a13]);
            ++a13;
            n4 = --a5;
        }
        if (a4) {
            World world = a;
            world.updateComparatorOutputLevel(a22, Blocks.piston_head);
            world.updateComparatorOutputLevel(a2, a6);
        }
        return true;
    }

    public static boolean canPush(Block a, World a2, BlockPos a3, EnumFacing a4, boolean a5) {
        block13: {
            block14: {
                block15: {
                    if (a == Blocks.crafting_table) {
                        return false;
                    }
                    if (!a2.getWorldBorder().contains(a3)) {
                        return false;
                    }
                    if (a3.getX() < 0 || a4 == EnumFacing.SOUTH && a3.getX() == 0) break block13;
                    if (a3.getX() > a2.getLastLightningBolt() - 1) break block14;
                    if (a4 != EnumFacing.DOWN) break block15;
                    if (a3.getX() == a2.getLastLightningBolt() - 1) break block14;
                }
                if (a != Blocks.sticky_piston && a != Blocks.piston) {
                    if (a.getBlockHardness(a2, a3) == -1.0f) {
                        return false;
                    }
                    if (a.getBlockColor() == 2) {
                        return false;
                    }
                    if (a.getBlockColor() == 1) {
                        if (!a5) {
                            return false;
                        }
                        return true;
                    }
                } else if (((Boolean)a2.getBlockState(a3).getValue(EXTENDED)).booleanValue()) {
                    return false;
                }
                if (!(a instanceof ITileEntityProvider)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockPistonBase a3;
        IBlockState a4 = a.getBlockState(a2);
        if (a4.getBlock() == a3 && ((Boolean)a4.getValue(EXTENDED)).booleanValue()) {
            float a5 = 0.25f;
            EnumFacing a6 = (EnumFacing)((Object)a4.getValue(FACING));
            if (a6 == null) return;
            switch (a6) {
                case SOUTH: {
                    a3.setBlockBounds(0.0f, 0.25f, 0.0f, 1.0f, 1.0f, 1.0f);
                    return;
                }
                case DOWN: {
                    a3.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.75f, 1.0f);
                    return;
                }
                case WEST: {
                    a3.setBlockBounds(0.0f, 0.0f, 0.25f, 1.0f, 1.0f, 1.0f);
                    return;
                }
                case NORTH: {
                    a3.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.75f);
                    return;
                }
                case UP: {
                    a3.setBlockBounds(0.25f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                    return;
                }
                case EAST: {
                    a3.setBlockBounds(0.0f, 0.0f, 0.0f, 0.75f, 1.0f, 1.0f);
                    return;
                }
            }
            return;
        }
        a3.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
}


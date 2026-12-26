/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockButton
extends Block {
    public static final PropertyDirection FACING;
    private final boolean wooden;
    public static final PropertyBool POWERED;

    @Override
    public int getWeakPower(IBlockAccess a, BlockPos a2, IBlockState a3, EnumFacing a4) {
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return 15;
        }
        return 0;
    }

    @Override
    public int tickRate(World a) {
        BlockButton a2;
        if (a2.wooden) {
            return 30;
        }
        return 20;
    }

    /*
     * WARNING - void declaration
     */
    public BlockButton(boolean bl) {
        void a;
        BlockButton a2;
        BlockButton blockButton = a2;
        super(Material.snow);
        blockButton.setDefaultState(blockButton.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)).withProperty(POWERED, Boolean.valueOf(false)));
        blockButton.setTickRandomly(true);
        a2.setCreativeTab(CreativeTabs.tabRedstone);
        a2.wooden = a;
    }

    @Override
    public void randomTick(World a, BlockPos a2, IBlockState a3, Random a4) {
        if (!a.scheduledUpdatesAreImmediate && ((Boolean)a3.getValue(POWERED)).booleanValue()) {
            BlockButton a5;
            if (a5.wooden) {
                a5.breakBlock(a, a2, a3);
                return;
            }
            a.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(false)));
            a5.notifyNeighbors(a, a2, (EnumFacing)((Object)a3.getValue(FACING)));
            BlockPos blockPos = a2;
            World world = a;
            world.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "random.click", 0.3f, 0.5f);
            world.markBlockRangeForRenderUpdate(blockPos, blockPos);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    private void breakBlock(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockButton a4;
        a4.updateBlockBounds((IBlockState)a3);
        boolean a5 = !world.getEntitiesWithinAABB(EntityArrow.class, new AxisAlignedBB((double)a2.getY() + a4.maxY, (double)a2.getX() + a4.minY, (double)a2.getZ() + a4.minX, (double)a2.getY() + a4.minZ, (double)a2.getX() + a4.maxZ, (double)a2.getZ() + a4.maxX)).isEmpty();
        boolean a6 = (Boolean)a3.getValue(POWERED);
        if (a5 && !a6) {
            void v0 = a;
            v0.setBlockState((BlockPos)a2, a3.withProperty(POWERED, Boolean.valueOf(true)));
            a4.notifyNeighbors((World)v0, (BlockPos)a2, (EnumFacing)((Object)a3.getValue(FACING)));
            void v1 = a;
            void v2 = a2;
            v1.markBlockRangeForRenderUpdate((BlockPos)v2, (BlockPos)v2);
            v1.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "random.click", 0.3f, 0.6f);
        }
        if (!a5 && a6) {
            void v3 = a;
            v3.setBlockState((BlockPos)a2, a3.withProperty(POWERED, Boolean.valueOf(false)));
            a4.notifyNeighbors((World)v3, (BlockPos)a2, (EnumFacing)((Object)a3.getValue(FACING)));
            void v4 = a;
            void v5 = a2;
            v4.markBlockRangeForRenderUpdate((BlockPos)v5, (BlockPos)v5);
            v4.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "random.click", 0.3f, 0.5f);
        }
        if (a5) {
            BlockButton blockButton = a4;
            a.scheduleUpdate((BlockPos)a2, blockButton, blockButton.tickRate((World)a));
        }
    }

    @Override
    public boolean isOpaqueCube() {
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public IBlockState getStateFromMeta(int a) {
        boolean bl;
        BlockButton blockButton;
        EnumFacing a2;
        switch (a & 7) {
            case 0: {
                BlockButton a3;
                a2 = EnumFacing.SOUTH;
                blockButton = a3;
                break;
            }
            case 1: {
                BlockButton a3;
                a2 = EnumFacing.EAST;
                blockButton = a3;
                break;
            }
            case 2: {
                BlockButton a3;
                a2 = EnumFacing.UP;
                blockButton = a3;
                break;
            }
            case 3: {
                BlockButton a3;
                a2 = EnumFacing.NORTH;
                blockButton = a3;
                break;
            }
            case 4: {
                BlockButton a3;
                a2 = EnumFacing.WEST;
                blockButton = a3;
                break;
            }
            default: {
                BlockButton a3;
                a2 = EnumFacing.DOWN;
                blockButton = a3;
            }
        }
        IBlockState iBlockState = blockButton.getDefaultState().withProperty(FACING, (Comparable)((Object)a2));
        if ((a & 8) > 0) {
            bl = true;
            return iBlockState.withProperty(POWERED, Boolean.valueOf(bl));
        }
        bl = false;
        return iBlockState.withProperty(POWERED, Boolean.valueOf(bl));
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockButton a3;
        a3.updateBlockBounds(a.getBlockState(a2));
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean canPlaceBlockOnSide(World a, BlockPos a2, EnumFacing a3) {
        return BlockButton.func_181088_a(a, a2, a3.rotateX());
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockButton a9;
        if (BlockButton.func_181088_a(a, a2, a3.rotateX())) {
            return a9.getDefaultState().withProperty(FACING, (Comparable)((Object)a3)).withProperty(POWERED, Boolean.valueOf(false));
        }
        return a9.getDefaultState().withProperty(FACING, (Comparable)((Object)EnumFacing.SOUTH)).withProperty(POWERED, Boolean.valueOf(false));
    }

    public static boolean func_181088_a(World a, BlockPos a2, EnumFacing a3) {
        BlockPos a4 = a2.offset(a3);
        if (a3 == EnumFacing.SOUTH) {
            return World.doesBlockHaveSolidTopSurface(a, a4);
        }
        return a.getBlockState(a4).getBlock().func_181623_g();
    }

    @Override
    public void updateTick(World a, BlockPos a2, IBlockState a3, Random a4) {
    }

    /*
     * Enabled aggressive block sorting
     */
    private void updateBlockBounds(IBlockState a) {
        EnumFacing a2 = (EnumFacing)((Object)a.getValue(FACING));
        boolean a3 = (Boolean)a.getValue(POWERED);
        float a4 = 0.25f;
        float a5 = 0.375f;
        float a6 = (float)(a3 ? 1 : 2) / 16.0f;
        float a7 = 0.125f;
        float a8 = 0.1875f;
        switch (a2) {
            case EAST: {
                BlockButton a9;
                a9.setBlockBounds(0.0f, 0.375f, 0.3125f, a6, 0.625f, 0.6875f);
                return;
            }
            case UP: {
                BlockButton a9;
                a9.setBlockBounds(1.0f - a6, 0.375f, 0.3125f, 1.0f, 0.625f, 0.6875f);
                return;
            }
            case NORTH: {
                BlockButton a9;
                a9.setBlockBounds(0.3125f, 0.375f, 0.0f, 0.6875f, 0.625f, a6);
                return;
            }
            case WEST: {
                BlockButton a9;
                a9.setBlockBounds(0.3125f, 0.375f, 1.0f - a6, 0.6875f, 0.625f, 1.0f);
                return;
            }
            case DOWN: {
                BlockButton a9;
                a9.setBlockBounds(0.3125f, 0.0f, 0.375f, 0.6875f, 0.0f + a6, 0.625f);
                return;
            }
            case SOUTH: {
                BlockButton a9;
                a9.setBlockBounds(0.3125f, 1.0f - a6, 0.375f, 0.6875f, 1.0f, 0.625f);
                return;
            }
        }
    }

    @Override
    public BlockState createBlockState() {
        BlockButton a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = POWERED;
        return new BlockState(a, iPropertyArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int getMetaFromState(IBlockState a) {
        IBlockState iBlockState;
        int a2;
        switch ((EnumFacing)((Object)a.getValue(FACING))) {
            case EAST: {
                a2 = 1;
                iBlockState = a;
                break;
            }
            case UP: {
                a2 = 2;
                iBlockState = a;
                break;
            }
            case NORTH: {
                a2 = 3;
                iBlockState = a;
                break;
            }
            case WEST: {
                a2 = 4;
                iBlockState = a;
                break;
            }
            default: {
                a2 = 5;
                iBlockState = a;
                break;
            }
            case SOUTH: {
                a2 = 0;
                iBlockState = a;
            }
        }
        if (((Boolean)iBlockState.getValue(POWERED)).booleanValue()) {
            a2 |= 8;
        }
        return a2;
    }

    public void checkForArrows(World a, BlockPos a2, IBlockState a3) {
        BlockButton a4;
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            a4.notifyNeighbors(a, a2, (EnumFacing)((Object)a3.getValue(FACING)));
        }
        super.onBlockAdded(a, a2, a3);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        return null;
    }

    public static void setBlockBoundsForItemRender() {
        FACING = PropertyDirection.create("facing");
        POWERED = PropertyBool.create("powered");
    }

    @Override
    public int getStrongPower(IBlockAccess a, BlockPos a2, IBlockState a3, EnumFacing a4) {
        if (!((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return 0;
        }
        if (a3.getValue(FACING) == a4) {
            return 15;
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    private void notifyNeighbors(World world, BlockPos blockPos, EnumFacing enumFacing) {
        void a;
        BlockButton a2;
        void a3;
        void a4;
        void v0 = a4;
        v0.updateComparatorOutputLevel((BlockPos)a3, a2);
        v0.updateComparatorOutputLevel(blockPos.offset(a.rotateX()), a2);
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

    private boolean checkForDrop(World a, BlockPos a2, IBlockState a3) {
        BlockButton a4;
        if (a4.canPlaceBlockAt(a, a2)) {
            return true;
        }
        a4.dropBlockAsItem(a, a2, a3, 0);
        a.canLightningStrike(a2);
        return false;
    }

    @Override
    public void onEntityCollidedWithBlock(World a, BlockPos a2, IBlockState a3, Entity a4) {
        BlockButton a5;
        if (!a.scheduledUpdatesAreImmediate && a5.wooden && !((Boolean)a3.getValue(POWERED)).booleanValue()) {
            a5.breakBlock(a, a2, a3);
        }
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        int n;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a3 = enumFacingArray[n];
            if (BlockButton.func_181088_a(a, a2, a3)) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockButton a5;
        if (a5.checkForDrop(a, a2, a3) && !BlockButton.func_181088_a(a, a2, ((EnumFacing)((Object)a3.getValue(FACING))).rotateX())) {
            World world = a;
            a5.dropBlockAsItem(world, a2, a3, 0);
            world.canLightningStrike(a2);
        }
    }

    @Override
    public boolean canProvidePower() {
        return false;
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockButton a9;
        if (((Boolean)a3.getValue(POWERED)).booleanValue()) {
            return true;
        }
        a.setBlockState(a2, a3.withProperty(POWERED, Boolean.valueOf(true)), 3);
        World world = a;
        BlockPos blockPos = a2;
        world.markBlockRangeForRenderUpdate(blockPos, blockPos);
        world.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, "random.click", 0.3f, 0.6f);
        a9.notifyNeighbors(a, a2, (EnumFacing)((Object)a3.getValue(FACING)));
        BlockButton blockButton = a9;
        a.scheduleUpdate(a2, blockButton, blockButton.tickRate(a));
        return true;
    }
}


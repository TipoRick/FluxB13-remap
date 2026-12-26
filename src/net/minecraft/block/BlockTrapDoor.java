/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor$DoorHalf;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureMineshaftPieces$1;

public class BlockTrapDoor
extends Block {
    public static final PropertyEnum HALF;
    public static final PropertyBool OPEN;
    public static final PropertyDirection FACING;

    public static EnumFacing getFacing(int a) {
        switch (a & 3) {
            case 0: {
                while (false) {
                }
                return EnumFacing.WEST;
            }
            case 1: {
                return EnumFacing.NORTH;
            }
            case 2: {
                return EnumFacing.UP;
            }
            default: {
                return EnumFacing.EAST;
            }
        }
    }

    public static void setBlockBoundsForItemRender() {
        FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);
        OPEN = PropertyBool.create("open");
        HALF = PropertyEnum.create("half", BlockTrapDoor$DoorHalf.class);
    }

    private static boolean isValidSupportBlock(Block a) {
        if (a.blockMaterial.blocksMovement() && a.isOpaqueCube() || a == Blocks.tripwire || a instanceof BlockSlab || a instanceof BlockStairs) {
            return true;
        }
        return false;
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

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (!a.scheduledUpdatesAreImmediate) {
            BlockPos a5 = a2.offset(((EnumFacing)((Object)a3.getValue(FACING))).rotateX());
            if (!BlockTrapDoor.isValidSupportBlock(a.getBlockState(a5).getBlock())) {
                BlockTrapDoor a6;
                a.canLightningStrike(a2);
                a6.dropBlockAsItem(a, a2, a3, 0);
                return;
            }
            boolean a7 = a.checkLight(a2);
            if ((a7 || a4.isTranslucent()) && (Boolean)a3.getValue(OPEN) != a7) {
                BlockPos blockPos;
                int n;
                World world = a;
                world.setBlockState(a2, a3.withProperty(OPEN, Boolean.valueOf(a7)), 2);
                EntityPlayer entityPlayer = null;
                if (a7) {
                    n = 1003;
                    blockPos = a2;
                } else {
                    n = 1006;
                    blockPos = a2;
                }
                world.playAuxSFXAtEntity(entityPlayer, n, blockPos, 0);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int getMetaForFacing(EnumFacing a) {
        switch (StructureMineshaftPieces$1.field_175894_a[a.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
        }
        return 3;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public MovingObjectPosition collisionRayTrace(World world, BlockPos blockPos, Vec3 vec3, Vec3 vec32) {
        void a;
        void a2;
        void a3;
        void a4;
        BlockTrapDoor a5;
        BlockTrapDoor blockTrapDoor = a5;
        blockTrapDoor.setBlockBoundsBasedOnState((IBlockAccess)a4, (BlockPos)a3);
        return super.collisionRayTrace(world, (BlockPos)a3, (Vec3)a2, (Vec3)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getSelectedBoundingBox(World world, BlockPos blockPos) {
        void a;
        void a2;
        BlockTrapDoor a3;
        BlockTrapDoor blockTrapDoor = a3;
        blockTrapDoor.setBlockBoundsBasedOnState((IBlockAccess)a2, (BlockPos)a);
        return super.getSelectedBoundingBox(world, (BlockPos)a);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public BlockState createBlockState() {
        BlockTrapDoor a;
        IProperty[] iPropertyArray = new IProperty[3];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = OPEN;
        iPropertyArray[2] = HALF;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | BlockTrapDoor.getMetaForFacing((EnumFacing)((Object)a.getValue(FACING)));
        if (((Boolean)a.getValue(OPEN)).booleanValue()) {
            a2 |= 4;
        }
        if (a.getValue(HALF) == BlockTrapDoor$DoorHalf.BOTTOM) {
            a2 |= 8;
        }
        return a2;
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockPos blockPos;
        int n;
        BlockTrapDoor a9;
        if (a9.blockMaterial == Material.web) {
            return true;
        }
        a3 = a3.cycleProperty(OPEN);
        World world = a;
        world.setBlockState(a2, a3, 2);
        if (((Boolean)a3.getValue(OPEN)).booleanValue()) {
            n = 1003;
            blockPos = a2;
        } else {
            n = 1006;
            blockPos = a2;
        }
        world.playAuxSFXAtEntity(a4, n, blockPos, 0);
        return true;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockTrapDoor a3;
        a3.setBounds(a.getBlockState(a2));
    }

    /*
     * WARNING - void declaration
     */
    public BlockTrapDoor(Material material) {
        void a;
        BlockTrapDoor a2;
        BlockTrapDoor blockTrapDoor = a2;
        BlockTrapDoor blockTrapDoor2 = a2;
        super((Material)a);
        blockTrapDoor.setDefaultState(blockTrapDoor2.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)).withProperty(OPEN, Boolean.valueOf(false)).withProperty(HALF, (Comparable)((Object)BlockTrapDoor$DoorHalf.TOP)));
        float a3 = 0.5f;
        float a4 = 1.0f;
        blockTrapDoor.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        blockTrapDoor.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    public void setBounds(IBlockState a) {
        BlockTrapDoor a2;
        if (a.getBlock() == a2) {
            Boolean bl;
            boolean a3 = a.getValue(HALF) == BlockTrapDoor$DoorHalf.BOTTOM;
            Boolean a4 = (Boolean)a.getValue(OPEN);
            EnumFacing a5 = (EnumFacing)((Object)a.getValue(FACING));
            float a6 = 0.1875f;
            if (a3) {
                bl = a4;
                a2.setBlockBounds(0.0f, 0.8125f, 0.0f, 1.0f, 1.0f, 1.0f);
            } else {
                a2.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.1875f, 1.0f);
                bl = a4;
            }
            if (bl.booleanValue()) {
                if (a5 == EnumFacing.WEST) {
                    a2.setBlockBounds(0.0f, 0.0f, 0.8125f, 1.0f, 1.0f, 1.0f);
                }
                if (a5 == EnumFacing.NORTH) {
                    a2.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.1875f);
                }
                if (a5 == EnumFacing.UP) {
                    a2.setBlockBounds(0.8125f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                }
                if (a5 == EnumFacing.EAST) {
                    a2.setBlockBounds(0.0f, 0.0f, 0.0f, 0.1875f, 1.0f, 1.0f);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockTrapDoor a4;
        BlockTrapDoor blockTrapDoor = a4;
        blockTrapDoor.setBlockBoundsBasedOnState((IBlockAccess)a3, (BlockPos)a2);
        return super.getCollisionBoundingBox(world, (BlockPos)a2, (IBlockState)a);
    }

    @Override
    public boolean isPassable(IBlockAccess a, BlockPos a2) {
        if (!((Boolean)a.getBlockState(a2).getValue(OPEN)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockTrapDoor a9;
        IBlockState a10 = a9.getDefaultState();
        if (a3.getAxis().isHorizontal()) {
            a10 = a10.withProperty(FACING, (Comparable)((Object)a3)).withProperty(OPEN, Boolean.valueOf(false));
            a10 = a10.withProperty(HALF, (Comparable)((Object)(a5 > 0.5f ? BlockTrapDoor$DoorHalf.BOTTOM : BlockTrapDoor$DoorHalf.TOP)));
        }
        return a10;
    }

    @Override
    public boolean canPlaceBlockOnSide(World a, BlockPos a2, EnumFacing a3) {
        if (!a3.getAxis().isVertical() && BlockTrapDoor.isValidSupportBlock(a.getBlockState(a2.offset(a3.rotateX())).getBlock())) {
            return true;
        }
        return false;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockTrapDoor a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)BlockTrapDoor.getFacing(a))).withProperty(OPEN, Boolean.valueOf((a & 4) != 0)).withProperty(HALF, (Comparable)((Object)((a & 8) == 0 ? BlockTrapDoor$DoorHalf.TOP : BlockTrapDoor$DoorHalf.BOTTOM)));
    }
}


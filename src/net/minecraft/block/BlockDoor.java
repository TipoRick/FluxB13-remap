/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor$EnumDoorHalf;
import net.minecraft.block.BlockDoor$EnumHingePosition;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDoor
extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);
    public static final PropertyEnum HINGE;
    public static final PropertyBool OPEN;
    public static final PropertyEnum HALF;
    public static final PropertyBool POWERED;

    public static int combineMetadata(IBlockAccess a, BlockPos a2) {
        IBlockAccess iBlockAccess = a;
        IBlockState a3 = iBlockAccess.getBlockState(a2);
        int a4 = a3.getBlock().getStateId(a3);
        boolean a5 = BlockDoor.isHingeLeft(a4);
        IBlockState a6 = iBlockAccess.getBlockState(a2.up());
        int a7 = a6.getBlock().getStateId(a6);
        int a8 = a5 ? a7 : a4;
        IBlockState a9 = a.getBlockState(a2.east());
        int a10 = a9.getBlock().getStateId(a9);
        int a11 = a5 ? a4 : a10;
        boolean a12 = (a11 & 1) != 0;
        boolean a13 = (a11 & 2) != 0;
        return BlockDoor.removeHalfBit(a8) | (a5 ? 8 : 0) | (a12 ? 16 : 0) | (a13 ? 32 : 0);
    }

    public static EnumFacing getFacing(int a) {
        return EnumFacing.getFront(a & 3).rotateY();
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    public BlockDoor(Material a) {
        BlockDoor a2;
        BlockDoor blockDoor = a2;
        super(a);
        blockDoor.setDefaultState(blockDoor.blockState.getBaseState().withProperty(FACING, (Comparable)((Object)EnumFacing.WEST)).withProperty(OPEN, Boolean.valueOf(false)).withProperty(HALF, (Comparable)((Object)BlockDoor$EnumHingePosition.LEFT)).withProperty(POWERED, Boolean.valueOf(false)).withProperty(HINGE, (Comparable)((Object)BlockDoor$EnumDoorHalf.UPPER)));
    }

    public static boolean isOpen(int a) {
        if ((a & 0x10) != 0) {
            return true;
        }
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
        BlockDoor a5;
        BlockDoor blockDoor = a5;
        blockDoor.setBlockBoundsBasedOnState((IBlockAccess)a4, (BlockPos)a3);
        return super.collisionRayTrace(world, (BlockPos)a3, (Vec3)a2, (Vec3)a);
    }

    @Override
    public IBlockState getActualState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        BlockDoor a4;
        if (a.getValue(HINGE) == BlockDoor$EnumDoorHalf.UPPER) {
            IBlockState a5 = a2.getBlockState(a3.east());
            if (a5.getBlock() == a4) {
                a = a.withProperty(HALF, a5.getValue(HALF)).withProperty(POWERED, a5.getValue(POWERED));
            }
        } else {
            IBlockState a6 = a2.getBlockState(a3.up());
            if (a6.getBlock() == a4) {
                a = a.withProperty(FACING, a6.getValue(FACING)).withProperty(OPEN, a6.getValue(OPEN));
            }
        }
        return a;
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        BlockDoor a3;
        if (a2.getX() >= 255) {
            return false;
        }
        if (World.doesBlockHaveSolidTopSurface(a, a2.up()) && super.canPlaceBlockAt(a, a2) && super.canPlaceBlockAt(a, a2.east())) {
            return true;
        }
        return false;
    }

    public void toggleDoor(World a, BlockPos a2, boolean a3) {
        BlockDoor a4;
        IBlockState a5 = a.getBlockState(a2);
        if (a5.getBlock() == a4) {
            IBlockState a6;
            BlockPos a7 = a5.getValue(HINGE) == BlockDoor$EnumDoorHalf.UPPER ? a2 : a2.up();
            IBlockState iBlockState = a6 = a2 == a7 ? a5 : a.getBlockState(a7);
            if (a6.getBlock() == a4 && (Boolean)a6.getValue(OPEN) != a3) {
                BlockPos blockPos;
                int n;
                World world = a;
                a.setBlockState(a7, a6.withProperty(OPEN, Boolean.valueOf(a3)), 2);
                world.markBlockRangeForRenderUpdate(a7, a2);
                EntityPlayer entityPlayer = null;
                if (a3) {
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

    public static boolean isTop(int a) {
        if ((a & 4) != 0) {
            return true;
        }
        return false;
    }

    public static EnumFacing getFacing(IBlockAccess a, BlockPos a2) {
        return BlockDoor.getFacing(BlockDoor.combineMetadata(a, a2));
    }

    @Override
    public String getLocalizedName() {
        BlockDoor a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, a.getLocalizedName()).append(".name").toString().replaceAll("tile", "item"));
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockDoor a2;
        if ((a & 8) > 0) {
            return a2.getDefaultState().withProperty(HINGE, (Comparable)((Object)BlockDoor$EnumDoorHalf.LOWER)).withProperty(HALF, (Comparable)((Object)((a & 1) > 0 ? BlockDoor$EnumHingePosition.RIGHT : BlockDoor$EnumHingePosition.LEFT))).withProperty(POWERED, Boolean.valueOf((a & 2) > 0));
        }
        return a2.getDefaultState().withProperty(HINGE, (Comparable)((Object)BlockDoor$EnumDoorHalf.UPPER)).withProperty(FACING, (Comparable)((Object)EnumFacing.getFront(a & 3).rotateY())).withProperty(OPEN, Boolean.valueOf((a & 4) > 0));
    }

    private void setBoundBasedOnMeta(int a) {
        BlockDoor a2;
        float a3 = 0.1875f;
        a2.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 2.0f, 1.0f);
        EnumFacing a4 = BlockDoor.getFacing(a);
        boolean a5 = BlockDoor.isTop(a);
        boolean a6 = BlockDoor.isOpen(a);
        if (a5) {
            if (a4 == EnumFacing.EAST) {
                if (!a6) {
                    a2.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, a3);
                    return;
                }
                a2.setBlockBounds(0.0f, 0.0f, 1.0f - a3, 1.0f, 1.0f, 1.0f);
                return;
            }
            if (a4 == EnumFacing.NORTH) {
                BlockDoor blockDoor = a2;
                if (!a6) {
                    blockDoor.setBlockBounds(1.0f - a3, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                    return;
                }
                blockDoor.setBlockBounds(0.0f, 0.0f, 0.0f, a3, 1.0f, 1.0f);
                return;
            }
            if (a4 == EnumFacing.UP) {
                BlockDoor blockDoor = a2;
                if (!a6) {
                    blockDoor.setBlockBounds(0.0f, 0.0f, 1.0f - a3, 1.0f, 1.0f, 1.0f);
                    return;
                }
                blockDoor.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, a3);
                return;
            }
            if (a4 == EnumFacing.WEST) {
                BlockDoor blockDoor = a2;
                if (!a6) {
                    blockDoor.setBlockBounds(0.0f, 0.0f, 0.0f, a3, 1.0f, 1.0f);
                    return;
                }
                blockDoor.setBlockBounds(1.0f - a3, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
        } else {
            if (a4 == EnumFacing.EAST) {
                a2.setBlockBounds(0.0f, 0.0f, 0.0f, a3, 1.0f, 1.0f);
                return;
            }
            if (a4 == EnumFacing.NORTH) {
                a2.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, a3);
                return;
            }
            if (a4 == EnumFacing.UP) {
                a2.setBlockBounds(1.0f - a3, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            if (a4 == EnumFacing.WEST) {
                a2.setBlockBounds(0.0f, 0.0f, 1.0f - a3, 1.0f, 1.0f, 1.0f);
            }
        }
    }

    public static int removeHalfBit(int a) {
        return a & 7;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        if (a.getValue(HINGE) == BlockDoor$EnumDoorHalf.LOWER) {
            a2 |= 8;
            if (a.getValue(HALF) == BlockDoor$EnumHingePosition.RIGHT) {
                a2 |= 1;
            }
            if (((Boolean)a.getValue(POWERED)).booleanValue()) {
                return a2 |= 2;
            }
        } else {
            a2 |= ((EnumFacing)((Object)a.getValue(FACING))).rotateYCCW().getIndex();
            if (((Boolean)a.getValue(OPEN)).booleanValue()) {
                a2 |= 4;
            }
        }
        return a2;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        BlockDoor a4;
        if (a.getValue(HINGE) == BlockDoor$EnumDoorHalf.LOWER) {
            return null;
        }
        return a4.getItem();
    }

    static {
        OPEN = PropertyBool.create("open");
        HALF = PropertyEnum.create("hinge", BlockDoor$EnumHingePosition.class);
        POWERED = PropertyBool.create("powered");
        HINGE = PropertyEnum.create("half", BlockDoor$EnumDoorHalf.class);
    }

    public static boolean isHingeLeft(int a) {
        if ((a & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockDoor a3;
        a3.setBoundBasedOnMeta(BlockDoor.combineMetadata(a, a2));
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        BlockDoor a3;
        return a3.getItem();
    }

    @Override
    public BlockState createBlockState() {
        BlockDoor a;
        IProperty[] iPropertyArray = new IProperty[5];
        iPropertyArray[0] = HINGE;
        iPropertyArray[1] = FACING;
        iPropertyArray[2] = OPEN;
        iPropertyArray[3] = HALF;
        iPropertyArray[4] = POWERED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public void onBlockHarvested(World a, BlockPos a2, IBlockState a3, EntityPlayer a4) {
        BlockDoor a5;
        BlockPos a6 = a2.up();
        if (a4.capabilities.isCreativeMode && a3.getValue(HINGE) == BlockDoor$EnumDoorHalf.LOWER && a.getBlockState(a6).getBlock() == a5) {
            a.canLightningStrike(a6);
        }
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockPos blockPos;
        int n;
        IBlockState a9;
        BlockDoor a10;
        if (a10.blockMaterial == Material.web) {
            return true;
        }
        BlockPos a11 = a3.getValue(HINGE) == BlockDoor$EnumDoorHalf.UPPER ? a2 : a2.up();
        IBlockState iBlockState = a9 = a2.equals(a11) ? a3 : a.getBlockState(a11);
        if (a9.getBlock() != a10) {
            return false;
        }
        a3 = a9.cycleProperty(OPEN);
        World world = a;
        world.setBlockState(a11, a3, 2);
        a.markBlockRangeForRenderUpdate(a11, a2);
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

    private Item getItem() {
        BlockDoor a;
        if (a == Blocks.potatoes) {
            return Items.chest_minecart;
        }
        if (a == Blocks.farmland) {
            return Items.carrot_on_a_stick;
        }
        if (a == Blocks.lit_pumpkin) {
            return Items.bone;
        }
        if (a == Blocks.stained_hardened_clay) {
            return Items.record_ward;
        }
        if (a == Blocks.glass) {
            return Items.arrow;
        }
        if (a == Blocks.red_sandstone_stairs) {
            return Items.gold_ingot;
        }
        return Items.stone_pickaxe;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getSelectedBoundingBox(World world, BlockPos blockPos) {
        void a;
        void a2;
        BlockDoor a3;
        BlockDoor blockDoor = a3;
        blockDoor.setBlockBoundsBasedOnState((IBlockAccess)a2, (BlockPos)a);
        return super.getSelectedBoundingBox(world, (BlockPos)a);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public static boolean isPassable(IBlockAccess a, BlockPos a2) {
        return BlockDoor.isTop(BlockDoor.combineMetadata(a, a2));
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockDoor a5;
        if (a3.getValue(HINGE) == BlockDoor$EnumDoorHalf.LOWER) {
            BlockPos a6 = a2.up();
            IBlockState a7 = a.getBlockState(a6);
            if (a7.getBlock() != a5) {
                a.canLightningStrike(a2);
                return;
            }
            if (a4 != a5) {
                a5.onNeighborBlockChange(a, a6, a7, a4);
                return;
            }
        } else {
            boolean a8 = false;
            BlockPos a9 = a2.east();
            IBlockState a10 = a.getBlockState(a9);
            if (a10.getBlock() != a5) {
                a.canLightningStrike(a2);
                a8 = true;
            }
            if (!World.doesBlockHaveSolidTopSurface(a, a2.up())) {
                a.canLightningStrike(a2);
                a8 = true;
                if (a10.getBlock() == a5) {
                    a.canLightningStrike(a9);
                }
            }
            if (a8) {
                if (!a.scheduledUpdatesAreImmediate) {
                    a5.dropBlockAsItem(a, a2, a3, 0);
                    return;
                }
            } else {
                boolean a11 = a.checkLight(a2) || a.checkLight(a9);
                if ((a11 || a4.isTranslucent()) && a4 != a5 && a11 != (Boolean)a10.getValue(POWERED)) {
                    a.setBlockState(a9, a10.withProperty(POWERED, Boolean.valueOf(a11)), 2);
                    if (a11 != (Boolean)a3.getValue(OPEN)) {
                        BlockPos blockPos;
                        int n;
                        World world = a;
                        a.setBlockState(a2, a3.withProperty(OPEN, Boolean.valueOf(a11)), 2);
                        BlockPos blockPos2 = a2;
                        world.markBlockRangeForRenderUpdate(blockPos2, blockPos2);
                        EntityPlayer entityPlayer = null;
                        if (a11) {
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
        }
    }

    public boolean isOpen(IBlockAccess a, BlockPos a2) {
        return BlockDoor.isTop(BlockDoor.combineMetadata(a, a2));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        BlockDoor a4;
        BlockDoor blockDoor = a4;
        blockDoor.setBlockBoundsBasedOnState((IBlockAccess)a3, (BlockPos)a2);
        return super.getCollisionBoundingBox(world, (BlockPos)a2, (IBlockState)a);
    }

    @Override
    public int getMobilityFlag() {
        return 1;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.BlockModelRenderer$Orientation;
import net.minecraft.util.EnumFacing;

public final class BlockModelRenderer$EnumNeighborInfo
extends Enum {
    public final float field_178288_h;
    private static final BlockModelRenderer$EnumNeighborInfo[] VALUES;
    public final boolean field_178289_i;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo DOWN;
    public final EnumFacing[] field_178276_g;
    private static final BlockModelRenderer$EnumNeighborInfo[] $VALUES;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo UP;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo NORTH;
    public final BlockModelRenderer$Orientation[] field_178286_j;
    public final BlockModelRenderer$Orientation[] field_178287_k;
    private static final BlockModelRenderer$EnumNeighborInfo[] array;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo SOUTH;
    public final BlockModelRenderer$Orientation[] field_178284_l;
    public final BlockModelRenderer$Orientation[] field_178285_m;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo WEST;
    public static final /* enum */ BlockModelRenderer$EnumNeighborInfo EAST;

    public static BlockModelRenderer$EnumNeighborInfo[] values() {
        return (BlockModelRenderer$EnumNeighborInfo[])array.clone();
    }

    static {
        EnumFacing[] enumFacingArray = new EnumFacing[4];
        enumFacingArray[0] = EnumFacing.UP;
        enumFacingArray[1] = EnumFacing.EAST;
        enumFacingArray[2] = EnumFacing.WEST;
        enumFacingArray[3] = EnumFacing.NORTH;
        NORTH = new BlockModelRenderer$EnumNeighborInfo("DOWN", 0, "DOWN", 0, enumFacingArray, 0.5f, false, new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0]);
        EnumFacing[] enumFacingArray2 = new EnumFacing[4];
        enumFacingArray2[0] = EnumFacing.EAST;
        enumFacingArray2[1] = EnumFacing.UP;
        enumFacingArray2[2] = EnumFacing.WEST;
        enumFacingArray2[3] = EnumFacing.NORTH;
        UP = new BlockModelRenderer$EnumNeighborInfo("UP", 1, "UP", 1, enumFacingArray2, 1.0f, false, new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0], new BlockModelRenderer$Orientation[0]);
        EnumFacing[] enumFacingArray3 = new EnumFacing[4];
        enumFacingArray3[0] = EnumFacing.DOWN;
        enumFacingArray3[1] = EnumFacing.SOUTH;
        enumFacingArray3[2] = EnumFacing.EAST;
        enumFacingArray3[3] = EnumFacing.UP;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray[1] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray[2] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray[3] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray[5] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray[6] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray[7] = BlockModelRenderer$Orientation.FLIP_WEST;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray2 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray2[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray2[1] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray2[2] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray2[3] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray2[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray2[5] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray2[6] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray2[7] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray3 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray3[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray3[1] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray3[2] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray3[3] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray3[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray3[5] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray3[6] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray3[7] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray4 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray4[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray4[1] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray4[2] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray4[3] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray4[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray4[5] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray4[6] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray4[7] = BlockModelRenderer$Orientation.FLIP_WEST;
        SOUTH = new BlockModelRenderer$EnumNeighborInfo("NORTH", 2, "NORTH", 2, enumFacingArray3, 0.8f, true, blockModelRenderer$OrientationArray, blockModelRenderer$OrientationArray2, blockModelRenderer$OrientationArray3, blockModelRenderer$OrientationArray4);
        EnumFacing[] enumFacingArray4 = new EnumFacing[4];
        enumFacingArray4[0] = EnumFacing.UP;
        enumFacingArray4[1] = EnumFacing.EAST;
        enumFacingArray4[2] = EnumFacing.SOUTH;
        enumFacingArray4[3] = EnumFacing.DOWN;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray5 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray5[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray5[1] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray5[2] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray5[3] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray5[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray5[5] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray5[6] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray5[7] = BlockModelRenderer$Orientation.NORTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray6 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray6[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray6[1] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray6[2] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray6[3] = BlockModelRenderer$Orientation.FLIP_WEST;
        blockModelRenderer$OrientationArray6[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray6[5] = BlockModelRenderer$Orientation.NORTH;
        blockModelRenderer$OrientationArray6[6] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray6[7] = BlockModelRenderer$Orientation.NORTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray7 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray7[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray7[1] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray7[2] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray7[3] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray7[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray7[5] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray7[6] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray7[7] = BlockModelRenderer$Orientation.FLIP_EAST;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray8 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray8[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray8[1] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray8[2] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray8[3] = BlockModelRenderer$Orientation.FLIP_SOUTH;
        blockModelRenderer$OrientationArray8[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray8[5] = BlockModelRenderer$Orientation.FLIP_EAST;
        blockModelRenderer$OrientationArray8[6] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray8[7] = BlockModelRenderer$Orientation.FLIP_EAST;
        WEST = new BlockModelRenderer$EnumNeighborInfo("SOUTH", 3, "SOUTH", 3, enumFacingArray4, 0.8f, true, blockModelRenderer$OrientationArray5, blockModelRenderer$OrientationArray6, blockModelRenderer$OrientationArray7, blockModelRenderer$OrientationArray8);
        EnumFacing[] enumFacingArray5 = new EnumFacing[4];
        enumFacingArray5[0] = EnumFacing.DOWN;
        enumFacingArray5[1] = EnumFacing.SOUTH;
        enumFacingArray5[2] = EnumFacing.WEST;
        enumFacingArray5[3] = EnumFacing.NORTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray9 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray9[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray9[1] = BlockModelRenderer$Orientation.FLIP_DOWN;
        blockModelRenderer$OrientationArray9[2] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray9[3] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray9[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray9[5] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray9[6] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray9[7] = BlockModelRenderer$Orientation.FLIP_DOWN;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray10 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray10[0] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray10[1] = BlockModelRenderer$Orientation.UP;
        blockModelRenderer$OrientationArray10[2] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray10[3] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray10[4] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray10[5] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray10[6] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray10[7] = BlockModelRenderer$Orientation.UP;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray11 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray11[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray11[1] = BlockModelRenderer$Orientation.UP;
        blockModelRenderer$OrientationArray11[2] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray11[3] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray11[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray11[5] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray11[6] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray11[7] = BlockModelRenderer$Orientation.UP;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray12 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray12[0] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray12[1] = BlockModelRenderer$Orientation.FLIP_DOWN;
        blockModelRenderer$OrientationArray12[2] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray12[3] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray12[4] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray12[5] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray12[6] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray12[7] = BlockModelRenderer$Orientation.FLIP_DOWN;
        EAST = new BlockModelRenderer$EnumNeighborInfo("WEST", 4, "WEST", 4, enumFacingArray5, 0.6f, true, blockModelRenderer$OrientationArray9, blockModelRenderer$OrientationArray10, blockModelRenderer$OrientationArray11, blockModelRenderer$OrientationArray12);
        EnumFacing[] enumFacingArray6 = new EnumFacing[4];
        enumFacingArray6[0] = EnumFacing.SOUTH;
        enumFacingArray6[1] = EnumFacing.DOWN;
        enumFacingArray6[2] = EnumFacing.WEST;
        enumFacingArray6[3] = EnumFacing.NORTH;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray13 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray13[0] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray13[1] = BlockModelRenderer$Orientation.FLIP_DOWN;
        blockModelRenderer$OrientationArray13[2] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray13[3] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray13[4] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray13[5] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray13[6] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray13[7] = BlockModelRenderer$Orientation.FLIP_DOWN;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray14 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray14[0] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray14[1] = BlockModelRenderer$Orientation.UP;
        blockModelRenderer$OrientationArray14[2] = BlockModelRenderer$Orientation.FLIP_UP;
        blockModelRenderer$OrientationArray14[3] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray14[4] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray14[5] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray14[6] = BlockModelRenderer$Orientation.EAST;
        blockModelRenderer$OrientationArray14[7] = BlockModelRenderer$Orientation.UP;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray15 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray15[0] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray15[1] = BlockModelRenderer$Orientation.UP;
        blockModelRenderer$OrientationArray15[2] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray15[3] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray15[4] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray15[5] = BlockModelRenderer$Orientation.WEST;
        blockModelRenderer$OrientationArray15[6] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray15[7] = BlockModelRenderer$Orientation.UP;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray16 = new BlockModelRenderer$Orientation[8];
        blockModelRenderer$OrientationArray16[0] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray16[1] = BlockModelRenderer$Orientation.FLIP_DOWN;
        blockModelRenderer$OrientationArray16[2] = BlockModelRenderer$Orientation.DOWN;
        blockModelRenderer$OrientationArray16[3] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray16[4] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray16[5] = BlockModelRenderer$Orientation.FLIP_NORTH;
        blockModelRenderer$OrientationArray16[6] = BlockModelRenderer$Orientation.SOUTH;
        blockModelRenderer$OrientationArray16[7] = BlockModelRenderer$Orientation.FLIP_DOWN;
        DOWN = new BlockModelRenderer$EnumNeighborInfo("EAST", 5, "EAST", 5, enumFacingArray6, 0.6f, true, blockModelRenderer$OrientationArray13, blockModelRenderer$OrientationArray14, blockModelRenderer$OrientationArray15, blockModelRenderer$OrientationArray16);
        BlockModelRenderer$EnumNeighborInfo[] blockModelRenderer$EnumNeighborInfoArray = new BlockModelRenderer$EnumNeighborInfo[6];
        blockModelRenderer$EnumNeighborInfoArray[0] = NORTH;
        blockModelRenderer$EnumNeighborInfoArray[1] = UP;
        blockModelRenderer$EnumNeighborInfoArray[2] = SOUTH;
        blockModelRenderer$EnumNeighborInfoArray[3] = WEST;
        blockModelRenderer$EnumNeighborInfoArray[4] = EAST;
        blockModelRenderer$EnumNeighborInfoArray[5] = DOWN;
        array = blockModelRenderer$EnumNeighborInfoArray;
        $VALUES = new BlockModelRenderer$EnumNeighborInfo[6];
        BlockModelRenderer$EnumNeighborInfo[] blockModelRenderer$EnumNeighborInfoArray2 = new BlockModelRenderer$EnumNeighborInfo[6];
        blockModelRenderer$EnumNeighborInfoArray2[0] = NORTH;
        blockModelRenderer$EnumNeighborInfoArray2[1] = UP;
        blockModelRenderer$EnumNeighborInfoArray2[2] = SOUTH;
        blockModelRenderer$EnumNeighborInfoArray2[3] = WEST;
        blockModelRenderer$EnumNeighborInfoArray2[4] = EAST;
        blockModelRenderer$EnumNeighborInfoArray2[5] = DOWN;
        VALUES = blockModelRenderer$EnumNeighborInfoArray2;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.SOUTH.getFrontOffsetY()] = NORTH;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.DOWN.getFrontOffsetY()] = UP;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.WEST.getFrontOffsetY()] = SOUTH;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.NORTH.getFrontOffsetY()] = WEST;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.UP.getFrontOffsetY()] = EAST;
        BlockModelRenderer$EnumNeighborInfo.$VALUES[EnumFacing.EAST.getFrontOffsetY()] = DOWN;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockModelRenderer$EnumNeighborInfo(EnumFacing[] enumFacingArray, float f, boolean bl, BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray, BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray2, BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray3, BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray4) {
        void var11_9;
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void var2_-1;
        void var1_-1;
        BlockModelRenderer$EnumNeighborInfo a7;
        BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo = a7;
        BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo2 = a7;
        BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo3 = a7;
        a7.field_178276_g = a6;
        blockModelRenderer$EnumNeighborInfo3.field_178288_h = a5;
        blockModelRenderer$EnumNeighborInfo3.field_178289_i = a4;
        blockModelRenderer$EnumNeighborInfo2.field_178287_k = a3;
        blockModelRenderer$EnumNeighborInfo2.field_178285_m = a2;
        blockModelRenderer$EnumNeighborInfo.field_178286_j = a;
        blockModelRenderer$EnumNeighborInfo.field_178284_l = var11_9;
    }

    public static BlockModelRenderer$EnumNeighborInfo valueOf(String a) {
        return Enum.valueOf(BlockModelRenderer$EnumNeighborInfo.class, a);
    }

    public static BlockModelRenderer$EnumNeighborInfo getNeighbourInfo(EnumFacing a) {
        return $VALUES[a.getFrontOffsetY()];
    }
}


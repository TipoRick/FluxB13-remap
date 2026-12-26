/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.util.EnumFacing;

public final class BlockModelRenderer$Orientation
extends Enum {
    private static final BlockModelRenderer$Orientation[] $VALUES;
    public static final /* enum */ BlockModelRenderer$Orientation DOWN;
    public static final /* enum */ BlockModelRenderer$Orientation UP;
    public final int field_178229_m;
    public static final /* enum */ BlockModelRenderer$Orientation NORTH;
    public static final /* enum */ BlockModelRenderer$Orientation SOUTH;
    private static final BlockModelRenderer$Orientation[] array;
    public static final /* enum */ BlockModelRenderer$Orientation WEST;
    public static final /* enum */ BlockModelRenderer$Orientation EAST;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_DOWN;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_UP;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_NORTH;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_SOUTH;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_WEST;
    public static final /* enum */ BlockModelRenderer$Orientation FLIP_EAST;

    public static BlockModelRenderer$Orientation valueOf(String a) {
        return Enum.valueOf(BlockModelRenderer$Orientation.class, a);
    }

    public static BlockModelRenderer$Orientation[] values() {
        return (BlockModelRenderer$Orientation[])array.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockModelRenderer$Orientation(EnumFacing enumFacing, boolean bl) {
        void a;
        void var5_3;
        void var2_-1;
        void var1_-1;
        BlockModelRenderer$Orientation a2;
        a2.field_178229_m = var5_3.getFrontOffsetY() + (a != false ? EnumFacing.values().length : 0);
    }

    static {
        EAST = new BlockModelRenderer$Orientation("DOWN", 0, "DOWN", 0, EnumFacing.SOUTH, false);
        SOUTH = new BlockModelRenderer$Orientation("UP", 1, "UP", 1, EnumFacing.DOWN, false);
        UP = new BlockModelRenderer$Orientation("NORTH", 2, "NORTH", 2, EnumFacing.WEST, false);
        FLIP_DOWN = new BlockModelRenderer$Orientation("SOUTH", 3, "SOUTH", 3, EnumFacing.NORTH, false);
        NORTH = new BlockModelRenderer$Orientation("WEST", 4, "WEST", 4, EnumFacing.UP, false);
        FLIP_EAST = new BlockModelRenderer$Orientation("EAST", 5, "EAST", 5, EnumFacing.EAST, false);
        FLIP_UP = new BlockModelRenderer$Orientation("FLIP_DOWN", 6, "FLIP_DOWN", 6, EnumFacing.SOUTH, true);
        DOWN = new BlockModelRenderer$Orientation("FLIP_UP", 7, "FLIP_UP", 7, EnumFacing.DOWN, true);
        WEST = new BlockModelRenderer$Orientation("FLIP_NORTH", 8, "FLIP_NORTH", 8, EnumFacing.WEST, true);
        FLIP_NORTH = new BlockModelRenderer$Orientation("FLIP_SOUTH", 9, "FLIP_SOUTH", 9, EnumFacing.NORTH, true);
        FLIP_WEST = new BlockModelRenderer$Orientation("FLIP_WEST", 10, "FLIP_WEST", 10, EnumFacing.UP, true);
        FLIP_SOUTH = new BlockModelRenderer$Orientation("FLIP_EAST", 11, "FLIP_EAST", 11, EnumFacing.EAST, true);
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray = new BlockModelRenderer$Orientation[12];
        blockModelRenderer$OrientationArray[0] = EAST;
        blockModelRenderer$OrientationArray[1] = SOUTH;
        blockModelRenderer$OrientationArray[2] = UP;
        blockModelRenderer$OrientationArray[3] = FLIP_DOWN;
        blockModelRenderer$OrientationArray[4] = NORTH;
        blockModelRenderer$OrientationArray[5] = FLIP_EAST;
        blockModelRenderer$OrientationArray[6] = FLIP_UP;
        blockModelRenderer$OrientationArray[7] = DOWN;
        blockModelRenderer$OrientationArray[8] = WEST;
        blockModelRenderer$OrientationArray[9] = FLIP_NORTH;
        blockModelRenderer$OrientationArray[10] = FLIP_WEST;
        blockModelRenderer$OrientationArray[11] = FLIP_SOUTH;
        array = blockModelRenderer$OrientationArray;
        BlockModelRenderer$Orientation[] blockModelRenderer$OrientationArray2 = new BlockModelRenderer$Orientation[12];
        blockModelRenderer$OrientationArray2[0] = EAST;
        blockModelRenderer$OrientationArray2[1] = SOUTH;
        blockModelRenderer$OrientationArray2[2] = UP;
        blockModelRenderer$OrientationArray2[3] = FLIP_DOWN;
        blockModelRenderer$OrientationArray2[4] = NORTH;
        blockModelRenderer$OrientationArray2[5] = FLIP_EAST;
        blockModelRenderer$OrientationArray2[6] = FLIP_UP;
        blockModelRenderer$OrientationArray2[7] = DOWN;
        blockModelRenderer$OrientationArray2[8] = WEST;
        blockModelRenderer$OrientationArray2[9] = FLIP_NORTH;
        blockModelRenderer$OrientationArray2[10] = FLIP_WEST;
        blockModelRenderer$OrientationArray2[11] = FLIP_SOUTH;
        $VALUES = blockModelRenderer$OrientationArray2;
    }
}


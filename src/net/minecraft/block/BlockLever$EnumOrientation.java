/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;

public final class BlockLever$EnumOrientation
extends Enum
implements IStringSerializable {
    private final int meta;
    private final String name;
    public static final /* enum */ BlockLever$EnumOrientation DOWN_X;
    public static final /* enum */ BlockLever$EnumOrientation EAST;
    public static final /* enum */ BlockLever$EnumOrientation WEST;
    public static final /* enum */ BlockLever$EnumOrientation SOUTH;
    public static final /* enum */ BlockLever$EnumOrientation NORTH;
    public static final /* enum */ BlockLever$EnumOrientation UP_Z;
    private final EnumFacing facing;
    public static final /* enum */ BlockLever$EnumOrientation UP_X;
    private static final BlockLever$EnumOrientation[] META_LOOKUP;
    public static final /* enum */ BlockLever$EnumOrientation DOWN_Z;
    private static final BlockLever$EnumOrientation[] $VALUES;

    public EnumFacing getFacing() {
        BlockLever$EnumOrientation a;
        return a.facing;
    }

    public int getMetadata() {
        BlockLever$EnumOrientation a;
        return a.meta;
    }

    public static BlockLever$EnumOrientation[] values() {
        return (BlockLever$EnumOrientation[])META_LOOKUP.clone();
    }

    public String toString() {
        BlockLever$EnumOrientation a;
        return a.name;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static BlockLever$EnumOrientation forFacings(EnumFacing a, EnumFacing a2) {
        switch (a) {
            case SOUTH: {
                switch (a2.getAxis()) {
                    case Y: {
                        return WEST;
                    }
                    case X: {
                        return SOUTH;
                    }
                }
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Invalid entityFacing ").append(a2).append(" for facing ").append(a).toString());
            }
            case DOWN: {
                switch (a2.getAxis()) {
                    case Y: {
                        return UP_X;
                    }
                    case X: {
                        return DOWN_Z;
                    }
                }
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Invalid entityFacing ").append(a2).append(" for facing ").append(a).toString());
            }
            case WEST: {
                return NORTH;
            }
            case NORTH: {
                return EAST;
            }
            case UP: {
                return DOWN_X;
            }
            case EAST: {
                return UP_Z;
            }
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, "Invalid facing: ").append(a).toString());
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockLever$EnumOrientation(EnumFacing enumFacing) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockLever$EnumOrientation a3;
        BlockLever$EnumOrientation blockLever$EnumOrientation = a3;
        a3.meta = a2;
        blockLever$EnumOrientation.name = a;
        blockLever$EnumOrientation.facing = var5_3;
    }

    static {
        int n;
        WEST = new BlockLever$EnumOrientation("DOWN_X", 0, 0, "down_x", EnumFacing.SOUTH);
        UP_Z = new BlockLever$EnumOrientation("EAST", 1, 1, "east", EnumFacing.EAST);
        DOWN_X = new BlockLever$EnumOrientation("WEST", 2, 2, "west", EnumFacing.UP);
        EAST = new BlockLever$EnumOrientation("SOUTH", 3, 3, "south", EnumFacing.NORTH);
        NORTH = new BlockLever$EnumOrientation("NORTH", 4, 4, "north", EnumFacing.WEST);
        DOWN_Z = new BlockLever$EnumOrientation("UP_Z", 5, 5, "up_z", EnumFacing.DOWN);
        UP_X = new BlockLever$EnumOrientation("UP_X", 6, 6, "up_x", EnumFacing.DOWN);
        SOUTH = new BlockLever$EnumOrientation("DOWN_Z", 7, 7, "down_z", EnumFacing.SOUTH);
        BlockLever$EnumOrientation[] blockLever$EnumOrientationArray = new BlockLever$EnumOrientation[8];
        blockLever$EnumOrientationArray[0] = WEST;
        blockLever$EnumOrientationArray[1] = UP_Z;
        blockLever$EnumOrientationArray[2] = DOWN_X;
        blockLever$EnumOrientationArray[3] = EAST;
        blockLever$EnumOrientationArray[4] = NORTH;
        blockLever$EnumOrientationArray[5] = DOWN_Z;
        blockLever$EnumOrientationArray[6] = UP_X;
        blockLever$EnumOrientationArray[7] = SOUTH;
        META_LOOKUP = blockLever$EnumOrientationArray;
        $VALUES = new BlockLever$EnumOrientation[BlockLever$EnumOrientation.values().length];
        BlockLever$EnumOrientation[] blockLever$EnumOrientationArray2 = BlockLever$EnumOrientation.values();
        int n2 = blockLever$EnumOrientationArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockLever$EnumOrientation a;
            BlockLever$EnumOrientation.$VALUES[a.getMetadata()] = a = blockLever$EnumOrientationArray2[n];
            n3 = ++n;
        }
    }

    public static BlockLever$EnumOrientation valueOf(String a) {
        return Enum.valueOf(BlockLever$EnumOrientation.class, a);
    }

    @Override
    public String getName() {
        BlockLever$EnumOrientation a;
        return a.name;
    }

    public static BlockLever$EnumOrientation byMetadata(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }
}


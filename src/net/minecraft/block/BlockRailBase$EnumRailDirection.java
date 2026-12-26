/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockRailBase$EnumRailDirection
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockRailBase$EnumRailDirection NORTH_SOUTH;
    private final int meta;
    public static final /* enum */ BlockRailBase$EnumRailDirection EAST_WEST;
    public static final /* enum */ BlockRailBase$EnumRailDirection ASCENDING_EAST;
    private final String name;
    public static final /* enum */ BlockRailBase$EnumRailDirection ASCENDING_WEST;
    public static final /* enum */ BlockRailBase$EnumRailDirection ASCENDING_NORTH;
    public static final /* enum */ BlockRailBase$EnumRailDirection ASCENDING_SOUTH;
    public static final /* enum */ BlockRailBase$EnumRailDirection SOUTH_EAST;
    private static final BlockRailBase$EnumRailDirection[] META_LOOKUP;
    public static final /* enum */ BlockRailBase$EnumRailDirection SOUTH_WEST;
    public static final /* enum */ BlockRailBase$EnumRailDirection NORTH_WEST;
    private static final BlockRailBase$EnumRailDirection[] $VALUES;
    public static final /* enum */ BlockRailBase$EnumRailDirection NORTH_EAST;

    @Override
    public String getName() {
        BlockRailBase$EnumRailDirection a;
        return a.name;
    }

    public int getMetadata() {
        BlockRailBase$EnumRailDirection a;
        return a.meta;
    }

    public static BlockRailBase$EnumRailDirection[] values() {
        return (BlockRailBase$EnumRailDirection[])$VALUES.clone();
    }

    public static BlockRailBase$EnumRailDirection byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    public static BlockRailBase$EnumRailDirection valueOf(String a) {
        return Enum.valueOf(BlockRailBase$EnumRailDirection.class, a);
    }

    public boolean isAscending() {
        BlockRailBase$EnumRailDirection a;
        if (a == NORTH_WEST || a == ASCENDING_NORTH || a == SOUTH_EAST || a == NORTH_SOUTH) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private BlockRailBase$EnumRailDirection() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        BlockRailBase$EnumRailDirection a2;
        BlockRailBase$EnumRailDirection blockRailBase$EnumRailDirection = a2;
        blockRailBase$EnumRailDirection.meta = a;
        blockRailBase$EnumRailDirection.name = var4_1;
    }

    public String toString() {
        BlockRailBase$EnumRailDirection a;
        return a.name;
    }

    static {
        int n;
        ASCENDING_SOUTH = new BlockRailBase$EnumRailDirection("NORTH_SOUTH", 0, 0, "north_south");
        ASCENDING_WEST = new BlockRailBase$EnumRailDirection("EAST_WEST", 1, 1, "east_west");
        ASCENDING_NORTH = new BlockRailBase$EnumRailDirection("ASCENDING_EAST", 2, 2, "ascending_east");
        NORTH_SOUTH = new BlockRailBase$EnumRailDirection("ASCENDING_WEST", 3, 3, "ascending_west");
        NORTH_WEST = new BlockRailBase$EnumRailDirection("ASCENDING_NORTH", 4, 4, "ascending_north");
        SOUTH_EAST = new BlockRailBase$EnumRailDirection("ASCENDING_SOUTH", 5, 5, "ascending_south");
        NORTH_EAST = new BlockRailBase$EnumRailDirection("SOUTH_EAST", 6, 6, "south_east");
        ASCENDING_EAST = new BlockRailBase$EnumRailDirection("SOUTH_WEST", 7, 7, "south_west");
        SOUTH_WEST = new BlockRailBase$EnumRailDirection("NORTH_WEST", 8, 8, "north_west");
        EAST_WEST = new BlockRailBase$EnumRailDirection("NORTH_EAST", 9, 9, "north_east");
        BlockRailBase$EnumRailDirection[] blockRailBase$EnumRailDirectionArray = new BlockRailBase$EnumRailDirection[10];
        blockRailBase$EnumRailDirectionArray[0] = ASCENDING_SOUTH;
        blockRailBase$EnumRailDirectionArray[1] = ASCENDING_WEST;
        blockRailBase$EnumRailDirectionArray[2] = ASCENDING_NORTH;
        blockRailBase$EnumRailDirectionArray[3] = NORTH_SOUTH;
        blockRailBase$EnumRailDirectionArray[4] = NORTH_WEST;
        blockRailBase$EnumRailDirectionArray[5] = SOUTH_EAST;
        blockRailBase$EnumRailDirectionArray[6] = NORTH_EAST;
        blockRailBase$EnumRailDirectionArray[7] = ASCENDING_EAST;
        blockRailBase$EnumRailDirectionArray[8] = SOUTH_WEST;
        blockRailBase$EnumRailDirectionArray[9] = EAST_WEST;
        $VALUES = blockRailBase$EnumRailDirectionArray;
        META_LOOKUP = new BlockRailBase$EnumRailDirection[BlockRailBase$EnumRailDirection.values().length];
        BlockRailBase$EnumRailDirection[] blockRailBase$EnumRailDirectionArray2 = BlockRailBase$EnumRailDirection.values();
        int n2 = blockRailBase$EnumRailDirectionArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockRailBase$EnumRailDirection a;
            BlockRailBase$EnumRailDirection.META_LOOKUP[a.getMetadata()] = a = blockRailBase$EnumRailDirectionArray2[n];
            n3 = ++n;
        }
    }
}


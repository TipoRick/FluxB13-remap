/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockHugeMushroom$EnumType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockHugeMushroom$EnumType NORTH_WEST;
    public static final /* enum */ BlockHugeMushroom$EnumType NORTH;
    public static final /* enum */ BlockHugeMushroom$EnumType NORTH_EAST;
    private final String name;
    public static final /* enum */ BlockHugeMushroom$EnumType WEST;
    public static final /* enum */ BlockHugeMushroom$EnumType CENTER;
    public static final /* enum */ BlockHugeMushroom$EnumType EAST;
    public static final /* enum */ BlockHugeMushroom$EnumType SOUTH_WEST;
    private final int meta;
    public static final /* enum */ BlockHugeMushroom$EnumType SOUTH;
    public static final /* enum */ BlockHugeMushroom$EnumType SOUTH_EAST;
    public static final /* enum */ BlockHugeMushroom$EnumType STEM;
    public static final /* enum */ BlockHugeMushroom$EnumType ALL_INSIDE;
    public static final /* enum */ BlockHugeMushroom$EnumType ALL_OUTSIDE;
    private static final BlockHugeMushroom$EnumType[] META_LOOKUP;
    public static final /* enum */ BlockHugeMushroom$EnumType ALL_STEM;
    private static final BlockHugeMushroom$EnumType[] $VALUES;

    /*
     * WARNING - void declaration
     */
    private BlockHugeMushroom$EnumType() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        BlockHugeMushroom$EnumType a2;
        BlockHugeMushroom$EnumType blockHugeMushroom$EnumType = a2;
        blockHugeMushroom$EnumType.meta = a;
        blockHugeMushroom$EnumType.name = var4_1;
    }

    public String toString() {
        BlockHugeMushroom$EnumType a;
        return a.name;
    }

    public static BlockHugeMushroom$EnumType valueOf(String a) {
        return Enum.valueOf(BlockHugeMushroom$EnumType.class, a);
    }

    public static BlockHugeMushroom$EnumType[] values() {
        return (BlockHugeMushroom$EnumType[])$VALUES.clone();
    }

    static {
        int n;
        SOUTH_EAST = new BlockHugeMushroom$EnumType("NORTH_WEST", 0, 1, "north_west");
        ALL_OUTSIDE = new BlockHugeMushroom$EnumType("NORTH", 1, 2, "north");
        STEM = new BlockHugeMushroom$EnumType("NORTH_EAST", 2, 3, "north_east");
        EAST = new BlockHugeMushroom$EnumType("WEST", 3, 4, "west");
        NORTH_EAST = new BlockHugeMushroom$EnumType("CENTER", 4, 5, "center");
        NORTH = new BlockHugeMushroom$EnumType("EAST", 5, 6, "east");
        NORTH_WEST = new BlockHugeMushroom$EnumType("SOUTH_WEST", 6, 7, "south_west");
        SOUTH = new BlockHugeMushroom$EnumType("SOUTH", 7, 8, "south");
        CENTER = new BlockHugeMushroom$EnumType("SOUTH_EAST", 8, 9, "south_east");
        WEST = new BlockHugeMushroom$EnumType("STEM", 9, 10, "stem");
        SOUTH_WEST = new BlockHugeMushroom$EnumType("ALL_INSIDE", 10, 0, "all_inside");
        ALL_STEM = new BlockHugeMushroom$EnumType("ALL_OUTSIDE", 11, 14, "all_outside");
        ALL_INSIDE = new BlockHugeMushroom$EnumType("ALL_STEM", 12, 15, "all_stem");
        BlockHugeMushroom$EnumType[] blockHugeMushroom$EnumTypeArray = new BlockHugeMushroom$EnumType[13];
        blockHugeMushroom$EnumTypeArray[0] = SOUTH_EAST;
        blockHugeMushroom$EnumTypeArray[1] = ALL_OUTSIDE;
        blockHugeMushroom$EnumTypeArray[2] = STEM;
        blockHugeMushroom$EnumTypeArray[3] = EAST;
        blockHugeMushroom$EnumTypeArray[4] = NORTH_EAST;
        blockHugeMushroom$EnumTypeArray[5] = NORTH;
        blockHugeMushroom$EnumTypeArray[6] = NORTH_WEST;
        blockHugeMushroom$EnumTypeArray[7] = SOUTH;
        blockHugeMushroom$EnumTypeArray[8] = CENTER;
        blockHugeMushroom$EnumTypeArray[9] = WEST;
        blockHugeMushroom$EnumTypeArray[10] = SOUTH_WEST;
        blockHugeMushroom$EnumTypeArray[11] = ALL_STEM;
        blockHugeMushroom$EnumTypeArray[12] = ALL_INSIDE;
        $VALUES = blockHugeMushroom$EnumTypeArray;
        META_LOOKUP = new BlockHugeMushroom$EnumType[16];
        BlockHugeMushroom$EnumType[] blockHugeMushroom$EnumTypeArray2 = BlockHugeMushroom$EnumType.values();
        int n2 = blockHugeMushroom$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockHugeMushroom$EnumType a;
            BlockHugeMushroom$EnumType.META_LOOKUP[a.getMetadata()] = a = blockHugeMushroom$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    @Override
    public String getName() {
        BlockHugeMushroom$EnumType a;
        return a.name;
    }

    public static BlockHugeMushroom$EnumType byMetadata(int a) {
        BlockHugeMushroom$EnumType a2;
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        if ((a2 = META_LOOKUP[a]) == null) {
            return META_LOOKUP[0];
        }
        return a2;
    }

    public int getMetadata() {
        BlockHugeMushroom$EnumType a;
        return a.meta;
    }
}


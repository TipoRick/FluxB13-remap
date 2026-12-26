/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockQuartz$EnumType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockQuartz$EnumType DEFAULT;
    private static final BlockQuartz$EnumType[] META_LOOKUP;
    private final String field_176805_h;
    public static final /* enum */ BlockQuartz$EnumType CHISELED;
    public static final /* enum */ BlockQuartz$EnumType LINES_Y;
    private final String unlocalizedName;
    public static final /* enum */ BlockQuartz$EnumType LINES_X;
    private static final BlockQuartz$EnumType[] $VALUES;
    private final int meta;
    public static final /* enum */ BlockQuartz$EnumType LINES_Z;

    @Override
    public String getName() {
        BlockQuartz$EnumType a;
        return a.unlocalizedName;
    }

    static {
        int n;
        CHISELED = new BlockQuartz$EnumType("DEFAULT", 0, 0, "default", "default");
        DEFAULT = new BlockQuartz$EnumType("CHISELED", 1, 1, "chiseled", "chiseled");
        LINES_Z = new BlockQuartz$EnumType("LINES_Y", 2, 2, "lines_y", "lines");
        LINES_Y = new BlockQuartz$EnumType("LINES_X", 3, 3, "lines_x", "lines");
        LINES_X = new BlockQuartz$EnumType("LINES_Z", 4, 4, "lines_z", "lines");
        BlockQuartz$EnumType[] blockQuartz$EnumTypeArray = new BlockQuartz$EnumType[5];
        blockQuartz$EnumTypeArray[0] = CHISELED;
        blockQuartz$EnumTypeArray[1] = DEFAULT;
        blockQuartz$EnumTypeArray[2] = LINES_Z;
        blockQuartz$EnumTypeArray[3] = LINES_Y;
        blockQuartz$EnumTypeArray[4] = LINES_X;
        META_LOOKUP = blockQuartz$EnumTypeArray;
        $VALUES = new BlockQuartz$EnumType[BlockQuartz$EnumType.values().length];
        BlockQuartz$EnumType[] blockQuartz$EnumTypeArray2 = BlockQuartz$EnumType.values();
        int n2 = blockQuartz$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockQuartz$EnumType a;
            BlockQuartz$EnumType.$VALUES[a.getMetadata()] = a = blockQuartz$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public String toString() {
        BlockQuartz$EnumType a;
        return a.field_176805_h;
    }

    public static BlockQuartz$EnumType byMetadata(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockQuartz$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockQuartz$EnumType a3;
        BlockQuartz$EnumType blockQuartz$EnumType = a3;
        a3.meta = a2;
        blockQuartz$EnumType.unlocalizedName = a;
        blockQuartz$EnumType.field_176805_h = var5_3;
    }

    public int getMetadata() {
        BlockQuartz$EnumType a;
        return a.meta;
    }

    public static BlockQuartz$EnumType valueOf(String a) {
        return Enum.valueOf(BlockQuartz$EnumType.class, a);
    }

    public static BlockQuartz$EnumType[] values() {
        return (BlockQuartz$EnumType[])META_LOOKUP.clone();
    }
}


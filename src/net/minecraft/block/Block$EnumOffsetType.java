/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

public final class Block$EnumOffsetType
extends Enum {
    private static final Block$EnumOffsetType[] $VALUES;
    public static final /* enum */ Block$EnumOffsetType NONE;
    public static final /* enum */ Block$EnumOffsetType XZ;
    public static final /* enum */ Block$EnumOffsetType XYZ;

    public static Block$EnumOffsetType[] values() {
        return (Block$EnumOffsetType[])$VALUES.clone();
    }

    public static Block$EnumOffsetType valueOf(String a) {
        return Enum.valueOf(Block$EnumOffsetType.class, a);
    }

    static {
        XZ = new Block$EnumOffsetType("NONE", 0);
        NONE = new Block$EnumOffsetType("XZ", 1);
        XYZ = new Block$EnumOffsetType("XYZ", 2);
        Block$EnumOffsetType[] block$EnumOffsetTypeArray = new Block$EnumOffsetType[3];
        block$EnumOffsetTypeArray[0] = XZ;
        block$EnumOffsetTypeArray[1] = NONE;
        block$EnumOffsetTypeArray[2] = XYZ;
        $VALUES = block$EnumOffsetTypeArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Block$EnumOffsetType() {
        void var2_-1;
        void var1_-1;
        Block$EnumOffsetType a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockStoneBrick$EnumType
extends Enum
implements IStringSerializable {
    private final String name;
    private final String unlocalizedName;
    private static final BlockStoneBrick$EnumType[] META_LOOKUP;
    private final int meta;
    private static final BlockStoneBrick$EnumType[] $VALUES;
    public static final /* enum */ BlockStoneBrick$EnumType DEFAULT;
    public static final /* enum */ BlockStoneBrick$EnumType MOSSY;
    public static final /* enum */ BlockStoneBrick$EnumType CRACKED;
    public static final /* enum */ BlockStoneBrick$EnumType CHISELED;

    public static BlockStoneBrick$EnumType valueOf(String a) {
        return Enum.valueOf(BlockStoneBrick$EnumType.class, a);
    }

    static {
        int n;
        MOSSY = new BlockStoneBrick$EnumType("DEFAULT", 0, 0, "stonebrick", "default");
        DEFAULT = new BlockStoneBrick$EnumType("MOSSY", 1, 1, "mossy_stonebrick", "mossy");
        CHISELED = new BlockStoneBrick$EnumType("CRACKED", 2, 2, "cracked_stonebrick", "cracked");
        CRACKED = new BlockStoneBrick$EnumType("CHISELED", 3, 3, "chiseled_stonebrick", "chiseled");
        BlockStoneBrick$EnumType[] blockStoneBrick$EnumTypeArray = new BlockStoneBrick$EnumType[4];
        blockStoneBrick$EnumTypeArray[0] = MOSSY;
        blockStoneBrick$EnumTypeArray[1] = DEFAULT;
        blockStoneBrick$EnumTypeArray[2] = CHISELED;
        blockStoneBrick$EnumTypeArray[3] = CRACKED;
        $VALUES = blockStoneBrick$EnumTypeArray;
        META_LOOKUP = new BlockStoneBrick$EnumType[BlockStoneBrick$EnumType.values().length];
        BlockStoneBrick$EnumType[] blockStoneBrick$EnumTypeArray2 = BlockStoneBrick$EnumType.values();
        int n2 = blockStoneBrick$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockStoneBrick$EnumType a;
            BlockStoneBrick$EnumType.META_LOOKUP[a.getMetadata()] = a = blockStoneBrick$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockStoneBrick$EnumType[] values() {
        return (BlockStoneBrick$EnumType[])$VALUES.clone();
    }

    public int getMetadata() {
        BlockStoneBrick$EnumType a;
        return a.meta;
    }

    public static BlockStoneBrick$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStoneBrick$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockStoneBrick$EnumType a3;
        BlockStoneBrick$EnumType blockStoneBrick$EnumType = a3;
        a3.meta = a2;
        blockStoneBrick$EnumType.name = a;
        blockStoneBrick$EnumType.unlocalizedName = var5_3;
    }

    @Override
    public String getName() {
        BlockStoneBrick$EnumType a;
        return a.name;
    }

    public String getUnlocalizedName() {
        BlockStoneBrick$EnumType a;
        return a.unlocalizedName;
    }

    public String toString() {
        BlockStoneBrick$EnumType a;
        return a.name;
    }
}


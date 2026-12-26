/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockTallGrass$EnumType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockTallGrass$EnumType DEAD_BUSH;
    public static final /* enum */ BlockTallGrass$EnumType GRASS;
    private final int meta;
    public static final /* enum */ BlockTallGrass$EnumType FERN;
    private final String name;
    private static final BlockTallGrass$EnumType[] META_LOOKUP;
    private static final BlockTallGrass$EnumType[] $VALUES;

    public static BlockTallGrass$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    public static BlockTallGrass$EnumType[] values() {
        return (BlockTallGrass$EnumType[])$VALUES.clone();
    }

    static {
        int n;
        GRASS = new BlockTallGrass$EnumType("DEAD_BUSH", 0, 0, "dead_bush");
        DEAD_BUSH = new BlockTallGrass$EnumType("GRASS", 1, 1, "tall_grass");
        FERN = new BlockTallGrass$EnumType("FERN", 2, 2, "fern");
        BlockTallGrass$EnumType[] blockTallGrass$EnumTypeArray = new BlockTallGrass$EnumType[3];
        blockTallGrass$EnumTypeArray[0] = GRASS;
        blockTallGrass$EnumTypeArray[1] = DEAD_BUSH;
        blockTallGrass$EnumTypeArray[2] = FERN;
        $VALUES = blockTallGrass$EnumTypeArray;
        META_LOOKUP = new BlockTallGrass$EnumType[BlockTallGrass$EnumType.values().length];
        BlockTallGrass$EnumType[] blockTallGrass$EnumTypeArray2 = BlockTallGrass$EnumType.values();
        int n2 = blockTallGrass$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockTallGrass$EnumType a;
            BlockTallGrass$EnumType.META_LOOKUP[a.getMeta()] = a = blockTallGrass$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public String toString() {
        BlockTallGrass$EnumType a;
        return a.name;
    }

    public static BlockTallGrass$EnumType valueOf(String a) {
        return Enum.valueOf(BlockTallGrass$EnumType.class, a);
    }

    public int getMeta() {
        BlockTallGrass$EnumType a;
        return a.meta;
    }

    @Override
    public String getName() {
        BlockTallGrass$EnumType a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    private BlockTallGrass$EnumType() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        BlockTallGrass$EnumType a2;
        BlockTallGrass$EnumType blockTallGrass$EnumType = a2;
        blockTallGrass$EnumType.meta = a;
        blockTallGrass$EnumType.name = var4_1;
    }
}


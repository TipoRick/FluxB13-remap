/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockWall$EnumType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockWall$EnumType NORMAL;
    private static final BlockWall$EnumType[] META_LOOKUP;
    private final int meta;
    private final String name;
    private String unlocalizedName;
    private static final BlockWall$EnumType[] $VALUES;
    public static final /* enum */ BlockWall$EnumType MOSSY;

    public static BlockWall$EnumType byMetadata(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }

    static {
        int n;
        MOSSY = new BlockWall$EnumType("NORMAL", 0, 0, "cobblestone", "normal");
        NORMAL = new BlockWall$EnumType("MOSSY", 1, 1, "mossy_cobblestone", "mossy");
        BlockWall$EnumType[] blockWall$EnumTypeArray = new BlockWall$EnumType[2];
        blockWall$EnumTypeArray[0] = MOSSY;
        blockWall$EnumTypeArray[1] = NORMAL;
        META_LOOKUP = blockWall$EnumTypeArray;
        $VALUES = new BlockWall$EnumType[BlockWall$EnumType.values().length];
        BlockWall$EnumType[] blockWall$EnumTypeArray2 = BlockWall$EnumType.values();
        int n2 = blockWall$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockWall$EnumType a;
            BlockWall$EnumType.$VALUES[a.getMetadata()] = a = blockWall$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockWall$EnumType[] values() {
        return (BlockWall$EnumType[])META_LOOKUP.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockWall$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockWall$EnumType a3;
        BlockWall$EnumType blockWall$EnumType = a3;
        a3.meta = a2;
        blockWall$EnumType.name = a;
        blockWall$EnumType.unlocalizedName = var5_3;
    }

    @Override
    public String getName() {
        BlockWall$EnumType a;
        return a.name;
    }

    public int getMetadata() {
        BlockWall$EnumType a;
        return a.meta;
    }

    public String toString() {
        BlockWall$EnumType a;
        return a.name;
    }

    public static BlockWall$EnumType valueOf(String a) {
        return Enum.valueOf(BlockWall$EnumType.class, a);
    }

    public String getUnlocalizedName() {
        BlockWall$EnumType a;
        return a.unlocalizedName;
    }
}


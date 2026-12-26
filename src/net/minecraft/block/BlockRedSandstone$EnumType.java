/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockRedSandstone$EnumType
extends Enum
implements IStringSerializable {
    private final int meta;
    public static final /* enum */ BlockRedSandstone$EnumType DEFAULT;
    private final String name;
    private final String unlocalizedName;
    public static final /* enum */ BlockRedSandstone$EnumType CHISELED;
    public static final /* enum */ BlockRedSandstone$EnumType SMOOTH;
    private static final BlockRedSandstone$EnumType[] META_LOOKUP;
    private static final BlockRedSandstone$EnumType[] $VALUES;

    @Override
    public String getName() {
        BlockRedSandstone$EnumType a;
        return a.unlocalizedName;
    }

    public int getMetadata() {
        BlockRedSandstone$EnumType a;
        return a.meta;
    }

    public static BlockRedSandstone$EnumType valueOf(String a) {
        return Enum.valueOf(BlockRedSandstone$EnumType.class, a);
    }

    public String toString() {
        BlockRedSandstone$EnumType a;
        return a.unlocalizedName;
    }

    public static BlockRedSandstone$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    static {
        int n;
        SMOOTH = new BlockRedSandstone$EnumType("DEFAULT", 0, 0, "red_sandstone", "default");
        DEFAULT = new BlockRedSandstone$EnumType("CHISELED", 1, 1, "chiseled_red_sandstone", "chiseled");
        CHISELED = new BlockRedSandstone$EnumType("SMOOTH", 2, 2, "smooth_red_sandstone", "smooth");
        BlockRedSandstone$EnumType[] blockRedSandstone$EnumTypeArray = new BlockRedSandstone$EnumType[3];
        blockRedSandstone$EnumTypeArray[0] = SMOOTH;
        blockRedSandstone$EnumTypeArray[1] = DEFAULT;
        blockRedSandstone$EnumTypeArray[2] = CHISELED;
        $VALUES = blockRedSandstone$EnumTypeArray;
        META_LOOKUP = new BlockRedSandstone$EnumType[BlockRedSandstone$EnumType.values().length];
        BlockRedSandstone$EnumType[] blockRedSandstone$EnumTypeArray2 = BlockRedSandstone$EnumType.values();
        int n2 = blockRedSandstone$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockRedSandstone$EnumType a;
            BlockRedSandstone$EnumType.META_LOOKUP[a.getMetadata()] = a = blockRedSandstone$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public String getUnlocalizedName() {
        BlockRedSandstone$EnumType a;
        return a.name;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockRedSandstone$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockRedSandstone$EnumType a3;
        BlockRedSandstone$EnumType blockRedSandstone$EnumType = a3;
        a3.meta = a2;
        blockRedSandstone$EnumType.unlocalizedName = a;
        blockRedSandstone$EnumType.name = var5_3;
    }

    public static BlockRedSandstone$EnumType[] values() {
        return (BlockRedSandstone$EnumType[])$VALUES.clone();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockSandStone$EnumType
extends Enum
implements IStringSerializable {
    private static final BlockSandStone$EnumType[] META_LOOKUP;
    public static final /* enum */ BlockSandStone$EnumType DEFAULT;
    private final int metadata;
    public static final /* enum */ BlockSandStone$EnumType CHISELED;
    public static final /* enum */ BlockSandStone$EnumType SMOOTH;
    private final String name;
    private final String unlocalizedName;
    private static final BlockSandStone$EnumType[] $VALUES;

    public static BlockSandStone$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    public int getMetadata() {
        BlockSandStone$EnumType a;
        return a.metadata;
    }

    static {
        int n;
        DEFAULT = new BlockSandStone$EnumType("DEFAULT", 0, 0, "sandstone", "default");
        CHISELED = new BlockSandStone$EnumType("CHISELED", 1, 1, "chiseled_sandstone", "chiseled");
        SMOOTH = new BlockSandStone$EnumType("SMOOTH", 2, 2, "smooth_sandstone", "smooth");
        BlockSandStone$EnumType[] blockSandStone$EnumTypeArray = new BlockSandStone$EnumType[3];
        blockSandStone$EnumTypeArray[0] = DEFAULT;
        blockSandStone$EnumTypeArray[1] = CHISELED;
        blockSandStone$EnumTypeArray[2] = SMOOTH;
        $VALUES = blockSandStone$EnumTypeArray;
        META_LOOKUP = new BlockSandStone$EnumType[BlockSandStone$EnumType.values().length];
        BlockSandStone$EnumType[] blockSandStone$EnumTypeArray2 = BlockSandStone$EnumType.values();
        int n2 = blockSandStone$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockSandStone$EnumType a;
            BlockSandStone$EnumType.META_LOOKUP[a.getMetadata()] = a = blockSandStone$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockSandStone$EnumType valueOf(String a) {
        return Enum.valueOf(BlockSandStone$EnumType.class, a);
    }

    public static BlockSandStone$EnumType[] values() {
        return (BlockSandStone$EnumType[])$VALUES.clone();
    }

    @Override
    public String getName() {
        BlockSandStone$EnumType a;
        return a.name;
    }

    public String getUnlocalizedName() {
        BlockSandStone$EnumType a;
        return a.unlocalizedName;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockSandStone$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockSandStone$EnumType a3;
        BlockSandStone$EnumType blockSandStone$EnumType = a3;
        a3.metadata = a2;
        blockSandStone$EnumType.name = a;
        blockSandStone$EnumType.unlocalizedName = var5_3;
    }

    public String toString() {
        BlockSandStone$EnumType a;
        return a.name;
    }
}


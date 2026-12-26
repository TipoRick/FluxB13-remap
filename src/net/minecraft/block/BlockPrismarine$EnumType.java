/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockPrismarine$EnumType
extends Enum
implements IStringSerializable {
    private final int meta;
    public static final /* enum */ BlockPrismarine$EnumType ROUGH;
    private final String name;
    public static final /* enum */ BlockPrismarine$EnumType BRICKS;
    public static final /* enum */ BlockPrismarine$EnumType DARK;
    private final String unlocalizedName;
    private static final BlockPrismarine$EnumType[] META_LOOKUP;
    private static final BlockPrismarine$EnumType[] $VALUES;

    @Override
    public String getName() {
        BlockPrismarine$EnumType a;
        return a.unlocalizedName;
    }

    public static BlockPrismarine$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    static {
        int n;
        DARK = new BlockPrismarine$EnumType("ROUGH", 0, 0, "prismarine", "rough");
        BRICKS = new BlockPrismarine$EnumType("BRICKS", 1, 1, "prismarine_bricks", "bricks");
        ROUGH = new BlockPrismarine$EnumType("DARK", 2, 2, "dark_prismarine", "dark");
        BlockPrismarine$EnumType[] blockPrismarine$EnumTypeArray = new BlockPrismarine$EnumType[3];
        blockPrismarine$EnumTypeArray[0] = DARK;
        blockPrismarine$EnumTypeArray[1] = BRICKS;
        blockPrismarine$EnumTypeArray[2] = ROUGH;
        $VALUES = blockPrismarine$EnumTypeArray;
        META_LOOKUP = new BlockPrismarine$EnumType[BlockPrismarine$EnumType.values().length];
        BlockPrismarine$EnumType[] blockPrismarine$EnumTypeArray2 = BlockPrismarine$EnumType.values();
        int n2 = blockPrismarine$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockPrismarine$EnumType a;
            BlockPrismarine$EnumType.META_LOOKUP[a.getMetadata()] = a = blockPrismarine$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockPrismarine$EnumType[] values() {
        return (BlockPrismarine$EnumType[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockPrismarine$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockPrismarine$EnumType a3;
        BlockPrismarine$EnumType blockPrismarine$EnumType = a3;
        a3.meta = a2;
        blockPrismarine$EnumType.unlocalizedName = a;
        blockPrismarine$EnumType.name = var5_3;
    }

    public static BlockPrismarine$EnumType valueOf(String a) {
        return Enum.valueOf(BlockPrismarine$EnumType.class, a);
    }

    public String getUnlocalizedName() {
        BlockPrismarine$EnumType a;
        return a.name;
    }

    public String toString() {
        BlockPrismarine$EnumType a;
        return a.unlocalizedName;
    }

    public int getMetadata() {
        BlockPrismarine$EnumType a;
        return a.meta;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockSlab$EnumBlockHalf
extends Enum
implements IStringSerializable {
    private final String name;
    public static final /* enum */ BlockSlab$EnumBlockHalf TOP = new BlockSlab$EnumBlockHalf("TOP", 0, "top");
    private static final BlockSlab$EnumBlockHalf[] $VALUES;
    public static final /* enum */ BlockSlab$EnumBlockHalf BOTTOM;

    public static BlockSlab$EnumBlockHalf[] values() {
        return (BlockSlab$EnumBlockHalf[])$VALUES.clone();
    }

    public static BlockSlab$EnumBlockHalf valueOf(String a) {
        return Enum.valueOf(BlockSlab$EnumBlockHalf.class, a);
    }

    @Override
    public String getName() {
        BlockSlab$EnumBlockHalf a;
        return a.name;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockSlab$EnumBlockHalf() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockSlab$EnumBlockHalf a;
        a.name = var3_2;
    }

    public String toString() {
        BlockSlab$EnumBlockHalf a;
        return a.name;
    }

    static {
        BOTTOM = new BlockSlab$EnumBlockHalf("BOTTOM", 1, "bottom");
        BlockSlab$EnumBlockHalf[] blockSlab$EnumBlockHalfArray = new BlockSlab$EnumBlockHalf[2];
        blockSlab$EnumBlockHalfArray[0] = TOP;
        blockSlab$EnumBlockHalfArray[1] = BOTTOM;
        $VALUES = blockSlab$EnumBlockHalfArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockStairs$EnumHalf
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockStairs$EnumHalf TOP;
    private final String name;
    public static final /* enum */ BlockStairs$EnumHalf BOTTOM;
    private static final BlockStairs$EnumHalf[] $VALUES;

    public String toString() {
        BlockStairs$EnumHalf a;
        return a.name;
    }

    public static BlockStairs$EnumHalf[] values() {
        return (BlockStairs$EnumHalf[])$VALUES.clone();
    }

    @Override
    public String getName() {
        BlockStairs$EnumHalf a;
        return a.name;
    }

    static {
        BOTTOM = new BlockStairs$EnumHalf("TOP", 0, "top");
        TOP = new BlockStairs$EnumHalf("BOTTOM", 1, "bottom");
        BlockStairs$EnumHalf[] blockStairs$EnumHalfArray = new BlockStairs$EnumHalf[2];
        blockStairs$EnumHalfArray[0] = BOTTOM;
        blockStairs$EnumHalfArray[1] = TOP;
        $VALUES = blockStairs$EnumHalfArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStairs$EnumHalf() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockStairs$EnumHalf a;
        a.name = var3_2;
    }

    public static BlockStairs$EnumHalf valueOf(String a) {
        return Enum.valueOf(BlockStairs$EnumHalf.class, a);
    }
}


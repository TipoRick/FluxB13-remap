/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockDoublePlant$EnumBlockHalf
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockDoublePlant$EnumBlockHalf UPPER;
    public static final /* enum */ BlockDoublePlant$EnumBlockHalf LOWER;
    private static final BlockDoublePlant$EnumBlockHalf[] $VALUES;

    public static BlockDoublePlant$EnumBlockHalf[] values() {
        return (BlockDoublePlant$EnumBlockHalf[])$VALUES.clone();
    }

    @Override
    public String getName() {
        BlockDoublePlant$EnumBlockHalf a;
        if (a == LOWER) {
            return "upper";
        }
        return "lower";
    }

    static {
        LOWER = new BlockDoublePlant$EnumBlockHalf("UPPER", 0);
        UPPER = new BlockDoublePlant$EnumBlockHalf("LOWER", 1);
        BlockDoublePlant$EnumBlockHalf[] blockDoublePlant$EnumBlockHalfArray = new BlockDoublePlant$EnumBlockHalf[2];
        blockDoublePlant$EnumBlockHalfArray[0] = LOWER;
        blockDoublePlant$EnumBlockHalfArray[1] = UPPER;
        $VALUES = blockDoublePlant$EnumBlockHalfArray;
    }

    public String toString() {
        BlockDoublePlant$EnumBlockHalf a;
        return a.getName();
    }

    public static BlockDoublePlant$EnumBlockHalf valueOf(String a) {
        return Enum.valueOf(BlockDoublePlant$EnumBlockHalf.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDoublePlant$EnumBlockHalf() {
        void var2_-1;
        void var1_-1;
        BlockDoublePlant$EnumBlockHalf a;
    }
}


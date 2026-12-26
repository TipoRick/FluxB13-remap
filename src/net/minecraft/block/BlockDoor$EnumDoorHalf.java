/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockDoor$EnumDoorHalf
extends Enum
implements IStringSerializable {
    private static final BlockDoor$EnumDoorHalf[] $VALUES;
    public static final /* enum */ BlockDoor$EnumDoorHalf UPPER;
    public static final /* enum */ BlockDoor$EnumDoorHalf LOWER;

    static {
        LOWER = new BlockDoor$EnumDoorHalf("UPPER", 0);
        UPPER = new BlockDoor$EnumDoorHalf("LOWER", 1);
        BlockDoor$EnumDoorHalf[] blockDoor$EnumDoorHalfArray = new BlockDoor$EnumDoorHalf[2];
        blockDoor$EnumDoorHalfArray[0] = LOWER;
        blockDoor$EnumDoorHalfArray[1] = UPPER;
        $VALUES = blockDoor$EnumDoorHalfArray;
    }

    public static BlockDoor$EnumDoorHalf valueOf(String a) {
        return Enum.valueOf(BlockDoor$EnumDoorHalf.class, a);
    }

    public static BlockDoor$EnumDoorHalf[] values() {
        return (BlockDoor$EnumDoorHalf[])$VALUES.clone();
    }

    public String toString() {
        BlockDoor$EnumDoorHalf a;
        return a.getName();
    }

    @Override
    public String getName() {
        BlockDoor$EnumDoorHalf a;
        if (a == LOWER) {
            return "upper";
        }
        return "lower";
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDoor$EnumDoorHalf() {
        void var2_-1;
        void var1_-1;
        BlockDoor$EnumDoorHalf a;
    }
}


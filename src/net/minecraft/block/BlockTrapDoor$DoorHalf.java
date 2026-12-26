/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockTrapDoor$DoorHalf
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockTrapDoor$DoorHalf TOP;
    public static final /* enum */ BlockTrapDoor$DoorHalf BOTTOM;
    private final String name;
    private static final BlockTrapDoor$DoorHalf[] $VALUES;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockTrapDoor$DoorHalf() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockTrapDoor$DoorHalf a;
        a.name = var3_2;
    }

    public String toString() {
        BlockTrapDoor$DoorHalf a;
        return a.name;
    }

    static {
        BOTTOM = new BlockTrapDoor$DoorHalf("TOP", 0, "top");
        TOP = new BlockTrapDoor$DoorHalf("BOTTOM", 1, "bottom");
        BlockTrapDoor$DoorHalf[] blockTrapDoor$DoorHalfArray = new BlockTrapDoor$DoorHalf[2];
        blockTrapDoor$DoorHalfArray[0] = BOTTOM;
        blockTrapDoor$DoorHalfArray[1] = TOP;
        $VALUES = blockTrapDoor$DoorHalfArray;
    }

    public static BlockTrapDoor$DoorHalf[] values() {
        return (BlockTrapDoor$DoorHalf[])$VALUES.clone();
    }

    @Override
    public String getName() {
        BlockTrapDoor$DoorHalf a;
        return a.name;
    }

    public static BlockTrapDoor$DoorHalf valueOf(String a) {
        return Enum.valueOf(BlockTrapDoor$DoorHalf.class, a);
    }
}


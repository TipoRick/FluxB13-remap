/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockDoor$EnumHingePosition
extends Enum
implements IStringSerializable {
    private static final BlockDoor$EnumHingePosition[] $VALUES;
    public static final /* enum */ BlockDoor$EnumHingePosition LEFT;
    public static final /* enum */ BlockDoor$EnumHingePosition RIGHT;

    public String toString() {
        BlockDoor$EnumHingePosition a;
        return a.getName();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDoor$EnumHingePosition() {
        void var2_-1;
        void var1_-1;
        BlockDoor$EnumHingePosition a;
    }

    @Override
    public String getName() {
        BlockDoor$EnumHingePosition a;
        if (a == LEFT) {
            return "left";
        }
        return "right";
    }

    public static BlockDoor$EnumHingePosition[] values() {
        return (BlockDoor$EnumHingePosition[])$VALUES.clone();
    }

    static {
        LEFT = new BlockDoor$EnumHingePosition("LEFT", 0);
        RIGHT = new BlockDoor$EnumHingePosition("RIGHT", 1);
        BlockDoor$EnumHingePosition[] blockDoor$EnumHingePositionArray = new BlockDoor$EnumHingePosition[2];
        blockDoor$EnumHingePositionArray[0] = LEFT;
        blockDoor$EnumHingePositionArray[1] = RIGHT;
        $VALUES = blockDoor$EnumHingePositionArray;
    }

    public static BlockDoor$EnumHingePosition valueOf(String a) {
        return Enum.valueOf(BlockDoor$EnumHingePosition.class, a);
    }
}


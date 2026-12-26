/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockRedstoneWire$EnumAttachPosition
extends Enum
implements IStringSerializable {
    private static final BlockRedstoneWire$EnumAttachPosition[] $VALUES;
    public static final /* enum */ BlockRedstoneWire$EnumAttachPosition UP;
    private final String name;
    public static final /* enum */ BlockRedstoneWire$EnumAttachPosition SIDE;
    public static final /* enum */ BlockRedstoneWire$EnumAttachPosition NONE;

    @Override
    public String getName() {
        BlockRedstoneWire$EnumAttachPosition a;
        return a.name;
    }

    static {
        UP = new BlockRedstoneWire$EnumAttachPosition("UP", 0, "up");
        SIDE = new BlockRedstoneWire$EnumAttachPosition("SIDE", 1, "side");
        NONE = new BlockRedstoneWire$EnumAttachPosition("NONE", 2, "none");
        BlockRedstoneWire$EnumAttachPosition[] blockRedstoneWire$EnumAttachPositionArray = new BlockRedstoneWire$EnumAttachPosition[3];
        blockRedstoneWire$EnumAttachPositionArray[0] = UP;
        blockRedstoneWire$EnumAttachPositionArray[1] = SIDE;
        blockRedstoneWire$EnumAttachPositionArray[2] = NONE;
        $VALUES = blockRedstoneWire$EnumAttachPositionArray;
    }

    public String toString() {
        BlockRedstoneWire$EnumAttachPosition a;
        return a.getName();
    }

    public static BlockRedstoneWire$EnumAttachPosition valueOf(String a) {
        return Enum.valueOf(BlockRedstoneWire$EnumAttachPosition.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockRedstoneWire$EnumAttachPosition() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockRedstoneWire$EnumAttachPosition a;
        a.name = var3_2;
    }

    public static BlockRedstoneWire$EnumAttachPosition[] values() {
        return (BlockRedstoneWire$EnumAttachPosition[])$VALUES.clone();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockRedstoneComparator$Mode
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockRedstoneComparator$Mode COMPARE;
    public static final /* enum */ BlockRedstoneComparator$Mode SUBTRACT;
    private static final BlockRedstoneComparator$Mode[] $VALUES;
    private final String name;

    @Override
    public String getName() {
        BlockRedstoneComparator$Mode a;
        return a.name;
    }

    public static BlockRedstoneComparator$Mode valueOf(String a) {
        return Enum.valueOf(BlockRedstoneComparator$Mode.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockRedstoneComparator$Mode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockRedstoneComparator$Mode a;
        a.name = var3_2;
    }

    public static BlockRedstoneComparator$Mode[] values() {
        return (BlockRedstoneComparator$Mode[])$VALUES.clone();
    }

    static {
        SUBTRACT = new BlockRedstoneComparator$Mode("COMPARE", 0, "compare");
        COMPARE = new BlockRedstoneComparator$Mode("SUBTRACT", 1, "subtract");
        BlockRedstoneComparator$Mode[] blockRedstoneComparator$ModeArray = new BlockRedstoneComparator$Mode[2];
        blockRedstoneComparator$ModeArray[0] = SUBTRACT;
        blockRedstoneComparator$ModeArray[1] = COMPARE;
        $VALUES = blockRedstoneComparator$ModeArray;
    }

    public String toString() {
        BlockRedstoneComparator$Mode a;
        return a.name;
    }
}


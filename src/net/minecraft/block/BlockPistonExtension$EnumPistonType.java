/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockPistonExtension$EnumPistonType
extends Enum
implements IStringSerializable {
    private static final BlockPistonExtension$EnumPistonType[] $VALUES;
    private final String VARIANT;
    public static final /* enum */ BlockPistonExtension$EnumPistonType DEFAULT;
    public static final /* enum */ BlockPistonExtension$EnumPistonType STICKY;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockPistonExtension$EnumPistonType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockPistonExtension$EnumPistonType a;
        a.VARIANT = var3_2;
    }

    public static BlockPistonExtension$EnumPistonType valueOf(String a) {
        return Enum.valueOf(BlockPistonExtension$EnumPistonType.class, a);
    }

    @Override
    public String getName() {
        BlockPistonExtension$EnumPistonType a;
        return a.VARIANT;
    }

    public static BlockPistonExtension$EnumPistonType[] values() {
        return (BlockPistonExtension$EnumPistonType[])$VALUES.clone();
    }

    public String toString() {
        BlockPistonExtension$EnumPistonType a;
        return a.VARIANT;
    }

    static {
        DEFAULT = new BlockPistonExtension$EnumPistonType("DEFAULT", 0, "normal");
        STICKY = new BlockPistonExtension$EnumPistonType("STICKY", 1, "sticky");
        BlockPistonExtension$EnumPistonType[] blockPistonExtension$EnumPistonTypeArray = new BlockPistonExtension$EnumPistonType[2];
        blockPistonExtension$EnumPistonTypeArray[0] = DEFAULT;
        blockPistonExtension$EnumPistonTypeArray[1] = STICKY;
        $VALUES = blockPistonExtension$EnumPistonTypeArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockBed$EnumPartType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockBed$EnumPartType HEAD;
    private final String name;
    private static final BlockBed$EnumPartType[] $VALUES;
    public static final /* enum */ BlockBed$EnumPartType FOOT;

    public String toString() {
        BlockBed$EnumPartType a;
        return a.name;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockBed$EnumPartType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockBed$EnumPartType a;
        a.name = var3_2;
    }

    public static BlockBed$EnumPartType valueOf(String a) {
        return Enum.valueOf(BlockBed$EnumPartType.class, a);
    }

    static {
        FOOT = new BlockBed$EnumPartType("HEAD", 0, "head");
        HEAD = new BlockBed$EnumPartType("FOOT", 1, "foot");
        BlockBed$EnumPartType[] blockBed$EnumPartTypeArray = new BlockBed$EnumPartType[2];
        blockBed$EnumPartTypeArray[0] = FOOT;
        blockBed$EnumPartTypeArray[1] = HEAD;
        $VALUES = blockBed$EnumPartTypeArray;
    }

    @Override
    public String getName() {
        BlockBed$EnumPartType a;
        return a.name;
    }

    public static BlockBed$EnumPartType[] values() {
        return (BlockBed$EnumPartType[])$VALUES.clone();
    }
}


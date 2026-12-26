/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

public final class Chunk$EnumCreateEntityType
extends Enum {
    private static final Chunk$EnumCreateEntityType[] $VALUES;
    public static final /* enum */ Chunk$EnumCreateEntityType IMMEDIATE;
    public static final /* enum */ Chunk$EnumCreateEntityType QUEUED;
    public static final /* enum */ Chunk$EnumCreateEntityType CHECK;

    static {
        IMMEDIATE = new Chunk$EnumCreateEntityType("IMMEDIATE", 0);
        QUEUED = new Chunk$EnumCreateEntityType("QUEUED", 1);
        CHECK = new Chunk$EnumCreateEntityType("CHECK", 2);
        Chunk$EnumCreateEntityType[] chunk$EnumCreateEntityTypeArray = new Chunk$EnumCreateEntityType[3];
        chunk$EnumCreateEntityTypeArray[0] = IMMEDIATE;
        chunk$EnumCreateEntityTypeArray[1] = QUEUED;
        chunk$EnumCreateEntityTypeArray[2] = CHECK;
        $VALUES = chunk$EnumCreateEntityTypeArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Chunk$EnumCreateEntityType() {
        void var2_-1;
        void var1_-1;
        Chunk$EnumCreateEntityType a;
    }

    public static Chunk$EnumCreateEntityType[] values() {
        return (Chunk$EnumCreateEntityType[])$VALUES.clone();
    }

    public static Chunk$EnumCreateEntityType valueOf(String a) {
        return Enum.valueOf(Chunk$EnumCreateEntityType.class, a);
    }
}


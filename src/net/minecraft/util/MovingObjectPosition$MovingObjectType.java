/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public final class MovingObjectPosition$MovingObjectType
extends Enum {
    public static final /* enum */ MovingObjectPosition$MovingObjectType MISS;
    public static final /* enum */ MovingObjectPosition$MovingObjectType BLOCK;
    public static final /* enum */ MovingObjectPosition$MovingObjectType ENTITY;
    private static final MovingObjectPosition$MovingObjectType[] $VALUES;

    static {
        BLOCK = new MovingObjectPosition$MovingObjectType("MISS", 0);
        ENTITY = new MovingObjectPosition$MovingObjectType("BLOCK", 1);
        MISS = new MovingObjectPosition$MovingObjectType("ENTITY", 2);
        MovingObjectPosition$MovingObjectType[] movingObjectPosition$MovingObjectTypeArray = new MovingObjectPosition$MovingObjectType[3];
        movingObjectPosition$MovingObjectTypeArray[0] = BLOCK;
        movingObjectPosition$MovingObjectTypeArray[1] = ENTITY;
        movingObjectPosition$MovingObjectTypeArray[2] = MISS;
        $VALUES = movingObjectPosition$MovingObjectTypeArray;
    }

    public static MovingObjectPosition$MovingObjectType[] values() {
        return (MovingObjectPosition$MovingObjectType[])$VALUES.clone();
    }

    public static MovingObjectPosition$MovingObjectType valueOf(String a) {
        return Enum.valueOf(MovingObjectPosition$MovingObjectType.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MovingObjectPosition$MovingObjectType() {
        void var2_-1;
        void var1_-1;
        MovingObjectPosition$MovingObjectType a;
    }
}


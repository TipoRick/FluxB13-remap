/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public final class EnumFacing$AxisDirection
extends Enum {
    private final String description;
    private static final EnumFacing$AxisDirection[] $VALUES;
    private final int offset;
    public static final /* enum */ EnumFacing$AxisDirection POSITIVE;
    public static final /* enum */ EnumFacing$AxisDirection NEGATIVE;
    private static final EnumFacing$AxisDirection[] array;

    static {
        NEGATIVE = new EnumFacing$AxisDirection("POSITIVE", 0, "POSITIVE", 0, 1, "Towards positive");
        POSITIVE = new EnumFacing$AxisDirection("NEGATIVE", 1, "NEGATIVE", 1, -1, "Towards negative");
        EnumFacing$AxisDirection[] enumFacing$AxisDirectionArray = new EnumFacing$AxisDirection[2];
        enumFacing$AxisDirectionArray[0] = NEGATIVE;
        enumFacing$AxisDirectionArray[1] = POSITIVE;
        array = enumFacing$AxisDirectionArray;
        EnumFacing$AxisDirection[] enumFacing$AxisDirectionArray2 = new EnumFacing$AxisDirection[2];
        enumFacing$AxisDirectionArray2[0] = NEGATIVE;
        enumFacing$AxisDirectionArray2[1] = POSITIVE;
        $VALUES = enumFacing$AxisDirectionArray2;
    }

    public int getOffset() {
        EnumFacing$AxisDirection a;
        return a.offset;
    }

    public static EnumFacing$AxisDirection valueOf(String a) {
        return Enum.valueOf(EnumFacing$AxisDirection.class, a);
    }

    public String toString() {
        EnumFacing$AxisDirection a;
        return a.description;
    }

    public static EnumFacing$AxisDirection[] values() {
        return (EnumFacing$AxisDirection[])array.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumFacing$AxisDirection(int n, String string3) {
        void var6_4;
        void a;
        void var2_-1;
        void var1_-1;
        EnumFacing$AxisDirection a2;
        EnumFacing$AxisDirection enumFacing$AxisDirection = a2;
        enumFacing$AxisDirection.offset = a;
        enumFacing$AxisDirection.description = var6_4;
    }
}


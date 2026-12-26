/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.border;

public final class EnumBorderStatus
extends Enum {
    private final int id;
    private static final EnumBorderStatus[] $VALUES;
    public static final /* enum */ EnumBorderStatus GROWING;
    public static final /* enum */ EnumBorderStatus SHRINKING;
    public static final /* enum */ EnumBorderStatus STATIONARY;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumBorderStatus() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        EnumBorderStatus a;
        a.id = var3_2;
    }

    public static EnumBorderStatus[] values() {
        return (EnumBorderStatus[])$VALUES.clone();
    }

    static {
        SHRINKING = new EnumBorderStatus("GROWING", 0, 4259712);
        STATIONARY = new EnumBorderStatus("SHRINKING", 1, 0xFF3030);
        GROWING = new EnumBorderStatus("STATIONARY", 2, 2138367);
        EnumBorderStatus[] enumBorderStatusArray = new EnumBorderStatus[3];
        enumBorderStatusArray[0] = SHRINKING;
        enumBorderStatusArray[1] = STATIONARY;
        enumBorderStatusArray[2] = GROWING;
        $VALUES = enumBorderStatusArray;
    }

    public static EnumBorderStatus valueOf(String a) {
        return Enum.valueOf(EnumBorderStatus.class, a);
    }

    public int getID() {
        EnumBorderStatus a;
        return a.id;
    }
}


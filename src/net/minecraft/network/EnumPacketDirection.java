/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

public final class EnumPacketDirection
extends Enum {
    private static final EnumPacketDirection[] $VALUES;
    public static final /* enum */ EnumPacketDirection SERVERBOUND;
    public static final /* enum */ EnumPacketDirection CLIENTBOUND;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumPacketDirection() {
        void var2_-1;
        void var1_-1;
        EnumPacketDirection a;
    }

    static {
        SERVERBOUND = new EnumPacketDirection("SERVERBOUND", 0);
        CLIENTBOUND = new EnumPacketDirection("CLIENTBOUND", 1);
        EnumPacketDirection[] enumPacketDirectionArray = new EnumPacketDirection[2];
        enumPacketDirectionArray[0] = SERVERBOUND;
        enumPacketDirectionArray[1] = CLIENTBOUND;
        $VALUES = enumPacketDirectionArray;
    }

    public static EnumPacketDirection[] values() {
        return (EnumPacketDirection[])$VALUES.clone();
    }

    public static EnumPacketDirection valueOf(String a) {
        return Enum.valueOf(EnumPacketDirection.class, a);
    }
}


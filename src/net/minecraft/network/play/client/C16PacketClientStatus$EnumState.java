/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

public final class C16PacketClientStatus$EnumState
extends Enum {
    public static final /* enum */ C16PacketClientStatus$EnumState PERFORM_RESPAWN = new C16PacketClientStatus$EnumState("PERFORM_RESPAWN", 0);
    private static final C16PacketClientStatus$EnumState[] $VALUES;
    public static final /* enum */ C16PacketClientStatus$EnumState REQUEST_STATS;
    public static final /* enum */ C16PacketClientStatus$EnumState OPEN_INVENTORY_ACHIEVEMENT;

    public static C16PacketClientStatus$EnumState[] values() {
        return (C16PacketClientStatus$EnumState[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private C16PacketClientStatus$EnumState() {
        void var2_-1;
        void var1_-1;
        C16PacketClientStatus$EnumState a;
    }

    public static C16PacketClientStatus$EnumState valueOf(String a) {
        return Enum.valueOf(C16PacketClientStatus$EnumState.class, a);
    }

    static {
        REQUEST_STATS = new C16PacketClientStatus$EnumState("REQUEST_STATS", 1);
        OPEN_INVENTORY_ACHIEVEMENT = new C16PacketClientStatus$EnumState("OPEN_INVENTORY_ACHIEVEMENT", 2);
        C16PacketClientStatus$EnumState[] c16PacketClientStatus$EnumStateArray = new C16PacketClientStatus$EnumState[3];
        c16PacketClientStatus$EnumStateArray[0] = PERFORM_RESPAWN;
        c16PacketClientStatus$EnumStateArray[1] = REQUEST_STATS;
        c16PacketClientStatus$EnumStateArray[2] = OPEN_INVENTORY_ACHIEVEMENT;
        $VALUES = c16PacketClientStatus$EnumStateArray;
    }
}


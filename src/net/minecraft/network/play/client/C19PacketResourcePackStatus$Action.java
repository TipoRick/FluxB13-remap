/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

public final class C19PacketResourcePackStatus$Action
extends Enum {
    public static final /* enum */ C19PacketResourcePackStatus$Action SUCCESSFULLY_LOADED;
    public static final /* enum */ C19PacketResourcePackStatus$Action DECLINED;
    private static final C19PacketResourcePackStatus$Action[] $VALUES;
    public static final /* enum */ C19PacketResourcePackStatus$Action FAILED_DOWNLOAD;
    public static final /* enum */ C19PacketResourcePackStatus$Action ACCEPTED;

    public static C19PacketResourcePackStatus$Action[] values() {
        return (C19PacketResourcePackStatus$Action[])$VALUES.clone();
    }

    static {
        ACCEPTED = new C19PacketResourcePackStatus$Action("SUCCESSFULLY_LOADED", 0);
        DECLINED = new C19PacketResourcePackStatus$Action("DECLINED", 1);
        FAILED_DOWNLOAD = new C19PacketResourcePackStatus$Action("FAILED_DOWNLOAD", 2);
        SUCCESSFULLY_LOADED = new C19PacketResourcePackStatus$Action("ACCEPTED", 3);
        C19PacketResourcePackStatus$Action[] c19PacketResourcePackStatus$ActionArray = new C19PacketResourcePackStatus$Action[4];
        c19PacketResourcePackStatus$ActionArray[0] = ACCEPTED;
        c19PacketResourcePackStatus$ActionArray[1] = DECLINED;
        c19PacketResourcePackStatus$ActionArray[2] = FAILED_DOWNLOAD;
        c19PacketResourcePackStatus$ActionArray[3] = SUCCESSFULLY_LOADED;
        $VALUES = c19PacketResourcePackStatus$ActionArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private C19PacketResourcePackStatus$Action() {
        void var2_-1;
        void var1_-1;
        C19PacketResourcePackStatus$Action a;
    }

    public static C19PacketResourcePackStatus$Action valueOf(String a) {
        return Enum.valueOf(C19PacketResourcePackStatus$Action.class, a);
    }
}


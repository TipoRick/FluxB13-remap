/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

public final class C02PacketUseEntity$Action
extends Enum {
    public static final /* enum */ C02PacketUseEntity$Action INTERACT;
    private static final C02PacketUseEntity$Action[] $VALUES;
    public static final /* enum */ C02PacketUseEntity$Action ATTACK;
    public static final /* enum */ C02PacketUseEntity$Action INTERACT_AT;

    static {
        ATTACK = new C02PacketUseEntity$Action("INTERACT", 0);
        INTERACT = new C02PacketUseEntity$Action("ATTACK", 1);
        INTERACT_AT = new C02PacketUseEntity$Action("INTERACT_AT", 2);
        C02PacketUseEntity$Action[] c02PacketUseEntity$ActionArray = new C02PacketUseEntity$Action[3];
        c02PacketUseEntity$ActionArray[0] = ATTACK;
        c02PacketUseEntity$ActionArray[1] = INTERACT;
        c02PacketUseEntity$ActionArray[2] = INTERACT_AT;
        $VALUES = c02PacketUseEntity$ActionArray;
    }

    public static C02PacketUseEntity$Action valueOf(String a) {
        return Enum.valueOf(C02PacketUseEntity$Action.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private C02PacketUseEntity$Action() {
        void var2_-1;
        void var1_-1;
        C02PacketUseEntity$Action a;
    }

    public static C02PacketUseEntity$Action[] values() {
        return (C02PacketUseEntity$Action[])$VALUES.clone();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

public final class C0BPacketEntityAction$Action
extends Enum {
    public static final /* enum */ C0BPacketEntityAction$Action START_SNEAKING;
    public static final /* enum */ C0BPacketEntityAction$Action STOP_SNEAKING;
    public static final /* enum */ C0BPacketEntityAction$Action STOP_SLEEPING;
    public static final /* enum */ C0BPacketEntityAction$Action START_SPRINTING;
    public static final /* enum */ C0BPacketEntityAction$Action STOP_SPRINTING;
    public static final /* enum */ C0BPacketEntityAction$Action RIDING_JUMP;
    private static final C0BPacketEntityAction$Action[] $VALUES;
    public static final /* enum */ C0BPacketEntityAction$Action OPEN_INVENTORY;

    public static C0BPacketEntityAction$Action[] values() {
        return (C0BPacketEntityAction$Action[])$VALUES.clone();
    }

    public static C0BPacketEntityAction$Action valueOf(String a) {
        return Enum.valueOf(C0BPacketEntityAction$Action.class, a);
    }

    static {
        STOP_SNEAKING = new C0BPacketEntityAction$Action("START_SNEAKING", 0);
        START_SNEAKING = new C0BPacketEntityAction$Action("STOP_SNEAKING", 1);
        OPEN_INVENTORY = new C0BPacketEntityAction$Action("STOP_SLEEPING", 2);
        STOP_SPRINTING = new C0BPacketEntityAction$Action("START_SPRINTING", 3);
        START_SPRINTING = new C0BPacketEntityAction$Action("STOP_SPRINTING", 4);
        STOP_SLEEPING = new C0BPacketEntityAction$Action("RIDING_JUMP", 5);
        RIDING_JUMP = new C0BPacketEntityAction$Action("OPEN_INVENTORY", 6);
        C0BPacketEntityAction$Action[] c0BPacketEntityAction$ActionArray = new C0BPacketEntityAction$Action[7];
        c0BPacketEntityAction$ActionArray[0] = STOP_SNEAKING;
        c0BPacketEntityAction$ActionArray[1] = START_SNEAKING;
        c0BPacketEntityAction$ActionArray[2] = OPEN_INVENTORY;
        c0BPacketEntityAction$ActionArray[3] = STOP_SPRINTING;
        c0BPacketEntityAction$ActionArray[4] = START_SPRINTING;
        c0BPacketEntityAction$ActionArray[5] = STOP_SLEEPING;
        c0BPacketEntityAction$ActionArray[6] = RIDING_JUMP;
        $VALUES = c0BPacketEntityAction$ActionArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private C0BPacketEntityAction$Action() {
        void var2_-1;
        void var1_-1;
        C0BPacketEntityAction$Action a;
    }
}


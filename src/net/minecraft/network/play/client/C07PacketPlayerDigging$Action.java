/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

public final class C07PacketPlayerDigging$Action
extends Enum {
    private static final C07PacketPlayerDigging$Action[] $VALUES;
    public static final /* enum */ C07PacketPlayerDigging$Action START_DESTROY_BLOCK;
    public static final /* enum */ C07PacketPlayerDigging$Action ABORT_DESTROY_BLOCK;
    public static final /* enum */ C07PacketPlayerDigging$Action STOP_DESTROY_BLOCK;
    public static final /* enum */ C07PacketPlayerDigging$Action DROP_ALL_ITEMS;
    public static final /* enum */ C07PacketPlayerDigging$Action DROP_ITEM;
    public static final /* enum */ C07PacketPlayerDigging$Action RELEASE_USE_ITEM;

    public static C07PacketPlayerDigging$Action valueOf(String a) {
        return Enum.valueOf(C07PacketPlayerDigging$Action.class, a);
    }

    public static C07PacketPlayerDigging$Action[] values() {
        return (C07PacketPlayerDigging$Action[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private C07PacketPlayerDigging$Action() {
        void var2_-1;
        void var1_-1;
        C07PacketPlayerDigging$Action a;
    }

    static {
        DROP_ALL_ITEMS = new C07PacketPlayerDigging$Action("START_DESTROY_BLOCK", 0);
        RELEASE_USE_ITEM = new C07PacketPlayerDigging$Action("ABORT_DESTROY_BLOCK", 1);
        START_DESTROY_BLOCK = new C07PacketPlayerDigging$Action("STOP_DESTROY_BLOCK", 2);
        STOP_DESTROY_BLOCK = new C07PacketPlayerDigging$Action("DROP_ALL_ITEMS", 3);
        DROP_ITEM = new C07PacketPlayerDigging$Action("DROP_ITEM", 4);
        ABORT_DESTROY_BLOCK = new C07PacketPlayerDigging$Action("RELEASE_USE_ITEM", 5);
        C07PacketPlayerDigging$Action[] c07PacketPlayerDigging$ActionArray = new C07PacketPlayerDigging$Action[6];
        c07PacketPlayerDigging$ActionArray[0] = DROP_ALL_ITEMS;
        c07PacketPlayerDigging$ActionArray[1] = RELEASE_USE_ITEM;
        c07PacketPlayerDigging$ActionArray[2] = START_DESTROY_BLOCK;
        c07PacketPlayerDigging$ActionArray[3] = STOP_DESTROY_BLOCK;
        c07PacketPlayerDigging$ActionArray[4] = DROP_ITEM;
        c07PacketPlayerDigging$ActionArray[5] = ABORT_DESTROY_BLOCK;
        $VALUES = c07PacketPlayerDigging$ActionArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.network;

public final class NetHandlerLoginServer$LoginState
extends Enum {
    public static final /* enum */ NetHandlerLoginServer$LoginState HELLO;
    public static final /* enum */ NetHandlerLoginServer$LoginState KEY;
    public static final /* enum */ NetHandlerLoginServer$LoginState AUTHENTICATING;
    public static final /* enum */ NetHandlerLoginServer$LoginState READY_TO_ACCEPT;
    public static final /* enum */ NetHandlerLoginServer$LoginState DELAY_ACCEPT;
    private static final NetHandlerLoginServer$LoginState[] $VALUES;
    public static final /* enum */ NetHandlerLoginServer$LoginState ACCEPTED;

    public static NetHandlerLoginServer$LoginState valueOf(String a) {
        return Enum.valueOf(NetHandlerLoginServer$LoginState.class, a);
    }

    public static NetHandlerLoginServer$LoginState[] values() {
        return (NetHandlerLoginServer$LoginState[])$VALUES.clone();
    }

    static {
        AUTHENTICATING = new NetHandlerLoginServer$LoginState("HELLO", 0);
        DELAY_ACCEPT = new NetHandlerLoginServer$LoginState("KEY", 1);
        READY_TO_ACCEPT = new NetHandlerLoginServer$LoginState("AUTHENTICATING", 2);
        KEY = new NetHandlerLoginServer$LoginState("READY_TO_ACCEPT", 3);
        HELLO = new NetHandlerLoginServer$LoginState("DELAY_ACCEPT", 4);
        ACCEPTED = new NetHandlerLoginServer$LoginState("ACCEPTED", 5);
        NetHandlerLoginServer$LoginState[] netHandlerLoginServer$LoginStateArray = new NetHandlerLoginServer$LoginState[6];
        netHandlerLoginServer$LoginStateArray[0] = AUTHENTICATING;
        netHandlerLoginServer$LoginStateArray[1] = DELAY_ACCEPT;
        netHandlerLoginServer$LoginStateArray[2] = READY_TO_ACCEPT;
        netHandlerLoginServer$LoginStateArray[3] = KEY;
        netHandlerLoginServer$LoginStateArray[4] = HELLO;
        netHandlerLoginServer$LoginStateArray[5] = ACCEPTED;
        $VALUES = netHandlerLoginServer$LoginStateArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NetHandlerLoginServer$LoginState() {
        void var2_-1;
        void var1_-1;
        NetHandlerLoginServer$LoginState a;
    }
}


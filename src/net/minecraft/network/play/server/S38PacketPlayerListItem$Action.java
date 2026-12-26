/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

public final class S38PacketPlayerListItem$Action
extends Enum {
    private static final S38PacketPlayerListItem$Action[] $VALUES;
    public static final /* enum */ S38PacketPlayerListItem$Action ADD_PLAYER;
    public static final /* enum */ S38PacketPlayerListItem$Action UPDATE_GAME_MODE;
    public static final /* enum */ S38PacketPlayerListItem$Action UPDATE_LATENCY;
    public static final /* enum */ S38PacketPlayerListItem$Action UPDATE_DISPLAY_NAME;
    public static final /* enum */ S38PacketPlayerListItem$Action REMOVE_PLAYER;

    public static S38PacketPlayerListItem$Action valueOf(String a) {
        return Enum.valueOf(S38PacketPlayerListItem$Action.class, a);
    }

    static {
        ADD_PLAYER = new S38PacketPlayerListItem$Action("ADD_PLAYER", 0);
        REMOVE_PLAYER = new S38PacketPlayerListItem$Action("UPDATE_GAME_MODE", 1);
        UPDATE_DISPLAY_NAME = new S38PacketPlayerListItem$Action("UPDATE_LATENCY", 2);
        UPDATE_LATENCY = new S38PacketPlayerListItem$Action("UPDATE_DISPLAY_NAME", 3);
        UPDATE_GAME_MODE = new S38PacketPlayerListItem$Action("REMOVE_PLAYER", 4);
        S38PacketPlayerListItem$Action[] s38PacketPlayerListItem$ActionArray = new S38PacketPlayerListItem$Action[5];
        s38PacketPlayerListItem$ActionArray[0] = ADD_PLAYER;
        s38PacketPlayerListItem$ActionArray[1] = REMOVE_PLAYER;
        s38PacketPlayerListItem$ActionArray[2] = UPDATE_DISPLAY_NAME;
        s38PacketPlayerListItem$ActionArray[3] = UPDATE_LATENCY;
        s38PacketPlayerListItem$ActionArray[4] = UPDATE_GAME_MODE;
        $VALUES = s38PacketPlayerListItem$ActionArray;
    }

    public static S38PacketPlayerListItem$Action[] values() {
        return (S38PacketPlayerListItem$Action[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S38PacketPlayerListItem$Action() {
        void var2_-1;
        void var1_-1;
        S38PacketPlayerListItem$Action a;
    }
}


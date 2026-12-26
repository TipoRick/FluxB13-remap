/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class ChatController$EnumChannelState
extends Enum {
    private static final ChatController$EnumChannelState[] $VALUES;
    public static final /* enum */ ChatController$EnumChannelState Created;
    public static final /* enum */ ChatController$EnumChannelState Connecting;
    public static final /* enum */ ChatController$EnumChannelState Connected;
    public static final /* enum */ ChatController$EnumChannelState Disconnecting;
    public static final /* enum */ ChatController$EnumChannelState Disconnected;

    static {
        Disconnected = new ChatController$EnumChannelState("Created", 0);
        Connecting = new ChatController$EnumChannelState("Connecting", 1);
        Created = new ChatController$EnumChannelState("Connected", 2);
        Connected = new ChatController$EnumChannelState("Disconnecting", 3);
        Disconnecting = new ChatController$EnumChannelState("Disconnected", 4);
        ChatController$EnumChannelState[] chatController$EnumChannelStateArray = new ChatController$EnumChannelState[5];
        chatController$EnumChannelStateArray[0] = Disconnected;
        chatController$EnumChannelStateArray[1] = Connecting;
        chatController$EnumChannelStateArray[2] = Created;
        chatController$EnumChannelStateArray[3] = Connected;
        chatController$EnumChannelStateArray[4] = Disconnecting;
        $VALUES = chatController$EnumChannelStateArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChatController$EnumChannelState() {
        void var2_-1;
        void var1_-1;
        ChatController$EnumChannelState a;
    }

    public static ChatController$EnumChannelState valueOf(String a) {
        return Enum.valueOf(ChatController$EnumChannelState.class, a);
    }

    public static ChatController$EnumChannelState[] values() {
        return (ChatController$EnumChannelState[])$VALUES.clone();
    }
}


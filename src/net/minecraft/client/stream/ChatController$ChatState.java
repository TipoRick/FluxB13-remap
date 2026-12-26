/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class ChatController$ChatState
extends Enum {
    public static final /* enum */ ChatController$ChatState Uninitialized = new ChatController$ChatState("Uninitialized", 0);
    public static final /* enum */ ChatController$ChatState Initializing;
    public static final /* enum */ ChatController$ChatState Initialized;
    public static final /* enum */ ChatController$ChatState ShuttingDown;
    private static final ChatController$ChatState[] $VALUES;

    public static ChatController$ChatState[] values() {
        return (ChatController$ChatState[])$VALUES.clone();
    }

    public static ChatController$ChatState valueOf(String a) {
        return Enum.valueOf(ChatController$ChatState.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChatController$ChatState() {
        void var2_-1;
        void var1_-1;
        ChatController$ChatState a;
    }

    static {
        Initialized = new ChatController$ChatState("Initializing", 1);
        ShuttingDown = new ChatController$ChatState("Initialized", 2);
        Initializing = new ChatController$ChatState("ShuttingDown", 3);
        ChatController$ChatState[] chatController$ChatStateArray = new ChatController$ChatState[4];
        chatController$ChatStateArray[0] = Uninitialized;
        chatController$ChatStateArray[1] = Initialized;
        chatController$ChatStateArray[2] = ShuttingDown;
        chatController$ChatStateArray[3] = Initializing;
        $VALUES = chatController$ChatStateArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class ChatController$EnumEmoticonMode
extends Enum {
    public static final /* enum */ ChatController$EnumEmoticonMode None;
    public static final /* enum */ ChatController$EnumEmoticonMode Url;
    private static final ChatController$EnumEmoticonMode[] $VALUES;
    public static final /* enum */ ChatController$EnumEmoticonMode TextureAtlas;

    public static ChatController$EnumEmoticonMode valueOf(String a) {
        return Enum.valueOf(ChatController$EnumEmoticonMode.class, a);
    }

    public static ChatController$EnumEmoticonMode[] values() {
        return (ChatController$EnumEmoticonMode[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChatController$EnumEmoticonMode() {
        void var2_-1;
        void var1_-1;
        ChatController$EnumEmoticonMode a;
    }

    static {
        TextureAtlas = new ChatController$EnumEmoticonMode("None", 0);
        None = new ChatController$EnumEmoticonMode("Url", 1);
        Url = new ChatController$EnumEmoticonMode("TextureAtlas", 2);
        ChatController$EnumEmoticonMode[] chatController$EnumEmoticonModeArray = new ChatController$EnumEmoticonMode[3];
        chatController$EnumEmoticonModeArray[0] = TextureAtlas;
        chatController$EnumEmoticonModeArray[1] = None;
        chatController$EnumEmoticonModeArray[2] = Url;
        $VALUES = chatController$EnumEmoticonModeArray;
    }
}


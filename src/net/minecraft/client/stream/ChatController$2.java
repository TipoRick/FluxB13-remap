/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.chat.ChatEvent
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.ChatController$EnumChannelState;
import net.minecraft.client.stream.ChatController$EnumEmoticonMode;
import tv.twitch.chat.ChatEvent;

public class ChatController$2 {
    public static final int[] field_175976_a;
    public static final int[] field_175974_b;
    public static final int[] field_175975_c;

    static {
        field_175974_b = new int[ChatEvent.values().length];
        try {
            ChatController$2.field_175974_b[ChatEvent.TTV_CHAT_JOINED_CHANNEL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175974_b[ChatEvent.TTV_CHAT_LEFT_CHANNEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_175976_a = new int[ChatController$EnumChannelState.values().length];
        try {
            ChatController$2.field_175976_a[ChatController$EnumChannelState.Created.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175976_a[ChatController$EnumChannelState.Connecting.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175976_a[ChatController$EnumChannelState.Disconnected.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175976_a[ChatController$EnumChannelState.Disconnecting.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175976_a[ChatController$EnumChannelState.Connected.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_175975_c = new int[ChatController$EnumEmoticonMode.values().length];
        try {
            ChatController$2.field_175975_c[ChatController$EnumEmoticonMode.TextureAtlas.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175975_c[ChatController$EnumEmoticonMode.None.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ChatController$2.field_175975_c[ChatController$EnumEmoticonMode.Url.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}


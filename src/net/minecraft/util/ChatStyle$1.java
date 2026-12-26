/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;

public final class ChatStyle$1
extends ChatStyle {
    @Override
    public String getInsertion() {
        return "";
    }

    @Override
    public ClickEvent getChatClickEvent() {
        return null;
    }

    @Override
    public boolean getBold() {
        return false;
    }

    @Override
    public ChatStyle setParentStyle(ChatStyle a) {
        throw new UnsupportedOperationException();
    }

    public ChatStyle$1() {
        ChatStyle$1 a;
    }

    @Override
    public boolean getItalic() {
        return false;
    }

    @Override
    public ChatStyle setChatHoverEvent(HoverEvent a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean getStrikethrough() {
        return false;
    }

    @Override
    public boolean getUnderlined() {
        return false;
    }

    @Override
    public String getFormattingCode() {
        return null;
    }

    @Override
    public ChatStyle setChatClickEvent(ClickEvent a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        return "Style.ROOT";
    }

    @Override
    public ChatStyle setColor(EnumChatFormatting a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ChatStyle setBold(Boolean a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public EnumChatFormatting getColor() {
        return null;
    }

    @Override
    public HoverEvent getChatHoverEvent() {
        return null;
    }

    public ChatStyle createShallowCopy() {
        ChatStyle$1 a;
        return a;
    }

    @Override
    public boolean getObfuscated() {
        return false;
    }

    @Override
    public ChatStyle createDeepCopy() {
        ChatStyle$1 a;
        return a;
    }

    @Override
    public ChatStyle setItalic(Boolean a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ChatStyle setStrikethrough(Boolean a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ChatStyle setUnderlined(Boolean a) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ChatStyle setObfuscated(Boolean a) {
        throw new UnsupportedOperationException();
    }
}


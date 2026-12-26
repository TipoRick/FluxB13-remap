/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Iterator;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.IChatComponent;

public class ChatComponentText
extends ChatComponentStyle {
    private final String text;

    public String getChatComponentText_TextValue() {
        ChatComponentText a;
        return a.text;
    }

    @Override
    public ChatComponentText createCopy() {
        ChatComponentText a;
        ChatComponentText a2 = new ChatComponentText(a.text);
        a2.setChatStyle(a.getChatStyle().getParent());
        Iterator iterator = a.getSiblings().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            IChatComponent a3 = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a2.appendSibling(a3.createCopy());
        }
        return a2;
    }

    @Override
    public String getUnformattedTextForChat() {
        ChatComponentText a;
        return new StringBuilder().insert(0, "TextComponent{text='").append(a.text).append('\'').append(", siblings=").append((Object)a.text).append(", style=").append(a.getChatStyle()).append('}').toString();
    }

    @Override
    public String toString() {
        ChatComponentText a;
        return a.text;
    }

    public ChatComponentText(String string) {
        ChatComponentText a;
        a.text = string;
    }

    @Override
    public boolean equals(Object a) {
        ChatComponentText a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatComponentText)) {
            return false;
        }
        ChatComponentText a3 = (ChatComponentText)a;
        if (a2.text.equals(a3.toString()) && super.equals(a)) {
            return true;
        }
        return false;
    }
}


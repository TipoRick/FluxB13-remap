/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Iterator;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.IChatComponent;

public class ChatComponentSelector
extends ChatComponentStyle {
    private final String selector;

    @Override
    public boolean equals(Object a) {
        ChatComponentSelector a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatComponentSelector)) {
            return false;
        }
        ChatComponentSelector a3 = (ChatComponentSelector)a;
        if (a2.selector.equals(a3.selector) && super.equals(a)) {
            return true;
        }
        return false;
    }

    public String getSelector() {
        ChatComponentSelector a;
        return a.selector;
    }

    @Override
    public String getUnformattedTextForChat() {
        ChatComponentSelector a;
        return a.selector;
    }

    @Override
    public String toString() {
        ChatComponentSelector a;
        return new StringBuilder().insert(0, "SelectorComponent{pattern='").append(a.selector).append('\'').append(", siblings=").append((Object)a.selector).append(", style=").append(a.getChatStyle()).append('}').toString();
    }

    public ChatComponentSelector(String string) {
        ChatComponentSelector a;
        a.selector = string;
    }

    @Override
    public ChatComponentSelector createCopy() {
        ChatComponentSelector a;
        ChatComponentSelector a2 = new ChatComponentSelector(a.selector);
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
}


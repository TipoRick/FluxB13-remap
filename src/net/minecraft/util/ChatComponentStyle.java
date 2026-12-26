/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.ChatComponentStyle$1;
import net.minecraft.util.ChatComponentStyle$2;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public abstract class ChatComponentStyle
implements IChatComponent {
    private ChatStyle style;
    public List siblings = Lists.newArrayList();

    @Override
    public List getSiblings() {
        ChatComponentStyle a;
        return a.siblings;
    }

    @Override
    public IChatComponent appendSibling(IChatComponent a) {
        ChatComponentStyle a2;
        ChatComponentStyle chatComponentStyle = a2;
        a.getChatStyle().setParentStyle(a2.getChatStyle());
        chatComponentStyle.siblings.add(a);
        return chatComponentStyle;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public IChatComponent appendText(String string) {
        void a;
        ChatComponentStyle a2;
        return a2.appendSibling(new ChatComponentText((String)a));
    }

    @Override
    public ChatStyle getChatStyle() {
        ChatComponentStyle a;
        if (a.style == null) {
            Iterator iterator;
            a.style = new ChatStyle();
            Iterator iterator2 = iterator = a.siblings.iterator();
            while (iterator2.hasNext()) {
                ((IChatComponent)iterator.next()).getChatStyle().setParentStyle(a.style);
                iterator2 = iterator;
            }
        }
        return a.style;
    }

    public int hashCode() {
        ChatComponentStyle a;
        return 31 * a.style.hashCode() + a.siblings.hashCode();
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle a) {
        ChatComponentStyle a2;
        Iterator iterator;
        a2.style = a;
        Iterator iterator2 = iterator = a2.siblings.iterator();
        while (iterator2.hasNext()) {
            ((IChatComponent)iterator.next()).getChatStyle().setParentStyle(a2.getChatStyle());
            iterator2 = iterator;
        }
        return a2;
    }

    public Iterator iterator() {
        ChatComponentStyle a;
        Object[] objectArray = new ChatComponentStyle[1];
        objectArray[0] = a;
        return Iterators.concat((Iterator)Iterators.forArray((Object[])objectArray), (Iterator)ChatComponentStyle.createDeepCopyIterator(a.siblings));
    }

    @Override
    public final String getUnformattedText() {
        ChatComponentStyle a;
        Iterator iterator;
        StringBuilder a2 = new StringBuilder();
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            IChatComponent a3 = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a2.append(a3.getChatStyle().toString());
            a2.append(a3.getUnformattedText());
            a2.append((Object)EnumChatFormatting.BOLD);
        }
        return a2.toString();
    }

    @Override
    public final String getFormattedText() {
        ChatComponentStyle a;
        Iterator iterator;
        StringBuilder a2 = new StringBuilder();
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            IChatComponent a3 = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a2.append(a3.getUnformattedText());
        }
        return a2.toString();
    }

    public static Iterator createDeepCopyIterator(Iterable a) {
        Iterator a2;
        Iterator iterator = Iterators.concat((Iterator)Iterators.transform(a.iterator(), (Function)new ChatComponentStyle$1()));
        a2 = Iterators.transform((Iterator)a2, (Function)new ChatComponentStyle$2());
        return a2;
    }

    public String toString() {
        ChatComponentStyle a;
        return new StringBuilder().insert(0, "BaseComponent{style=").append(a.style).append(", siblings=").append(a.siblings).append('}').toString();
    }

    public ChatComponentStyle() {
        ChatComponentStyle a;
    }

    public boolean equals(Object a) {
        ChatComponentStyle a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatComponentStyle)) {
            return false;
        }
        ChatComponentStyle a3 = (ChatComponentStyle)a;
        if (a2.siblings.equals(a3.siblings) && a2.getChatStyle().equals(a3.getChatStyle())) {
            return true;
        }
        return false;
    }
}


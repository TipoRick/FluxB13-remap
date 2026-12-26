/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.List;
import net.minecraft.util.ChatStyle;

public interface IChatComponent
extends Iterable {
    public ChatStyle getChatStyle();

    public IChatComponent appendText(String var1);

    public IChatComponent createCopy();

    public String getUnformattedTextForChat();

    public List getSiblings();

    public String getUnformattedText();

    public IChatComponent setChatStyle(ChatStyle var1);

    public String getFormattedText();

    public IChatComponent appendSibling(IChatComponent var1);
}


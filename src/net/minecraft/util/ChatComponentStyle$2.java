/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.util;

import com.google.common.base.Function;
import net.minecraft.util.IChatComponent;

public final class ChatComponentStyle$2
implements Function {
    public IChatComponent apply(IChatComponent a) {
        IChatComponent iChatComponent = a.createCopy();
        iChatComponent.setChatStyle(iChatComponent.getChatStyle().createDeepCopy());
        return iChatComponent;
    }

    public ChatComponentStyle$2() {
        ChatComponentStyle$2 a;
    }
}


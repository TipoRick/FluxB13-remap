/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.util;

import com.google.common.base.Function;
import java.util.Iterator;
import net.minecraft.util.IChatComponent;

public final class ChatComponentStyle$1
implements Function {
    public Iterator apply(IChatComponent a) {
        return a.iterator();
    }

    public ChatComponentStyle$1() {
        ChatComponentStyle$1 a;
    }
}


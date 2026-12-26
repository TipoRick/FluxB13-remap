/*
 * Decompiled with CFR 0.152.
 */
package com.darkmagician6.eventapi.events.callables;

import net.minecraft.enchantment.EnchantmentHelper$1;
import today.flux.misc.Class515;

public abstract class EventCancellable
implements EnchantmentHelper$1,
Class515 {
    private boolean cancelled;

    public EventCancellable() {
        EventCancellable a;
    }

    public void setCancelled(boolean a) {
        a.cancelled = a;
    }

    public boolean isCancelled() {
        EventCancellable a;
        return a.cancelled;
    }
}


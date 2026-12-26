/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.stats.IStatType;
import net.minecraft.stats.StatBase;

public final class StatBase$4
implements IStatType {
    @Override
    public String format(int a) {
        return StatBase.access$100().format((double)a * 0.1);
    }

    public StatBase$4() {
        StatBase$4 a;
    }
}


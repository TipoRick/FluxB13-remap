/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.stats.IStatType;
import net.minecraft.stats.StatBase;

public final class StatBase$3
implements IStatType {
    public StatBase$3() {
        StatBase$3 a;
    }

    @Override
    public String format(int a) {
        double d;
        double a2 = (double)a / 100.0;
        double a3 = a2 / 1000.0;
        if (d > 0.5) {
            return new StringBuilder().insert(0, StatBase.access$100().format(a3)).append(" km").toString();
        }
        if (a2 > 0.5) {
            return new StringBuilder().insert(0, StatBase.access$100().format(a2)).append(" m").toString();
        }
        return a + " cm";
    }
}


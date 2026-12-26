/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.stats.IStatType;
import net.minecraft.stats.StatBase;

public final class StatBase$2
implements IStatType {
    public StatBase$2() {
        StatBase$2 a;
    }

    @Override
    public String format(int a) {
        StringBuilder stringBuilder;
        double d;
        double a2 = (double)a / 20.0;
        double a3 = a2 / 60.0;
        double a4 = a3 / 60.0;
        double a5 = a4 / 24.0;
        double a6 = a5 / 365.0;
        if (d > 0.5) {
            return new StringBuilder().insert(0, StatBase.access$100().format(a6)).append(" y").toString();
        }
        if (a5 > 0.5) {
            return new StringBuilder().insert(0, StatBase.access$100().format(a5)).append(" d").toString();
        }
        if (a4 > 0.5) {
            return new StringBuilder().insert(0, StatBase.access$100().format(a4)).append(" h").toString();
        }
        if (a3 > 0.5) {
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, StatBase.access$100().format(a3)).append(" m").toString();
        }
        stringBuilder = new StringBuilder();
        return stringBuilder.append(a2).append(" s").toString();
    }
}


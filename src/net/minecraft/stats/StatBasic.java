/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.stats.IStatType;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.IChatComponent;

public class StatBasic
extends StatBase {
    @Override
    public StatBase registerStat() {
        StatBasic a;
        StatBasic statBasic = a;
        super.registerStat();
        StatList.allStats.add(statBasic);
        return statBasic;
    }

    public StatBasic(String a, IChatComponent a2, IStatType a3) {
        super(a, a2, a3);
        StatBasic a4;
    }

    public StatBasic(String a, IChatComponent a2) {
        super(a, a2);
        StatBasic a3;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.achievement;

import java.util.Comparator;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.achievement.GuiStats$StatsItem;
import net.minecraft.item.Item;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatCrafting;
import net.minecraft.stats.StatList;

public class GuiStats$StatsItem$1
implements Comparator {
    public final GuiStats$StatsItem field_148343_b;
    public final GuiStats field_148344_a;

    /*
     * WARNING - void declaration
     */
    public GuiStats$StatsItem$1(GuiStats$StatsItem guiStats$StatsItem, GuiStats guiStats) {
        GuiStats$StatsItem$1 a;
        void a2;
        a.field_148343_b = a2;
        a.field_148344_a = guiStats;
    }

    /*
     * WARNING - void declaration
     */
    public int compare(StatCrafting statCrafting, StatCrafting statCrafting2) {
        StatBase statBase;
        GuiStats$StatsItem$1 a;
        void a2;
        int a3 = Item.getIdFromItem(a2.func_150959_a());
        int a4 = Item.getIdFromItem(statCrafting2.func_150959_a());
        StatBase a5 = null;
        StatBase a6 = null;
        if (a.field_148343_b.field_148217_o == 0) {
            a5 = StatList.mineBlockStatArray[a3];
            a6 = StatList.mineBlockStatArray[a4];
            statBase = a5;
        } else if (a.field_148343_b.field_148217_o == 1) {
            a5 = StatList.objectBreakStats[a3];
            a6 = StatList.objectBreakStats[a4];
            statBase = a5;
        } else {
            if (a.field_148343_b.field_148217_o == 2) {
                a5 = StatList.objectUseStats[a3];
                a6 = StatList.objectUseStats[a4];
            }
            statBase = a5;
        }
        if (statBase != null || a6 != null) {
            int a7;
            if (a5 == null) {
                return 1;
            }
            if (a6 == null) {
                return -1;
            }
            GuiStats$StatsItem$1 guiStats$StatsItem$1 = a;
            int a8 = GuiStats.access$100(guiStats$StatsItem$1.field_148343_b.field_148220_k).readStat(a5);
            if (a8 != (a7 = GuiStats.access$100(guiStats$StatsItem$1.field_148343_b.field_148220_k).readStat(a6))) {
                return (a8 - a7) * a.field_148343_b.field_148218_l;
            }
        }
        return a3 - a4;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.achievement.GuiStats$Stats;
import net.minecraft.client.gui.achievement.GuiStats$StatsItem$1;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.Item;
import net.minecraft.stats.StatCrafting;
import net.minecraft.stats.StatList;

public class GuiStats$StatsItem
extends GuiStats$Stats {
    public final GuiStats field_148220_k;

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiStats$StatsItem a7;
        GuiStats$StatsItem guiStats$StatsItem = a7;
        StatCrafting a8 = guiStats$StatsItem.func_148211_c(a);
        Item a9 = a8.func_150959_a();
        GuiStats.access$1500(guiStats$StatsItem.field_148220_k, a2 + 40, a3, a9);
        int a10 = Item.getIdFromItem(a9);
        guiStats$StatsItem.func_148209_a(StatList.mineBlockStatArray[a10], a2 + 115, a3, a % 2 == 0);
        a7.func_148209_a(StatList.objectBreakStats[a10], a2 + 165, a3, a % 2 == 0);
        a7.func_148209_a(a8, a2 + 215, a3, a % 2 == 0);
    }

    @Override
    public void drawListHeader(int a, int a2, Tessellator a3) {
        GuiStats$StatsItem guiStats$StatsItem;
        GuiStats$StatsItem guiStats$StatsItem2;
        GuiStats$StatsItem a4;
        GuiStats$StatsItem guiStats$StatsItem3 = a4;
        super.drawListHeader(a, a2, a3);
        if (guiStats$StatsItem3.field_148215_p == 0) {
            GuiStats$StatsItem guiStats$StatsItem4 = a4;
            guiStats$StatsItem2 = guiStats$StatsItem4;
            GuiStats.access$400(guiStats$StatsItem4.field_148220_k, a + 115 - 18 + 1, a2 + 1 + 1, 72, 18);
        } else {
            GuiStats$StatsItem guiStats$StatsItem5 = a4;
            guiStats$StatsItem2 = guiStats$StatsItem5;
            GuiStats.access$400(guiStats$StatsItem5.field_148220_k, a + 115 - 18, a2 + 1, 72, 18);
        }
        if (guiStats$StatsItem2.field_148215_p == 1) {
            GuiStats$StatsItem guiStats$StatsItem6 = a4;
            guiStats$StatsItem = guiStats$StatsItem6;
            GuiStats.access$400(guiStats$StatsItem6.field_148220_k, a + 165 - 18 + 1, a2 + 1 + 1, 18, 18);
        } else {
            GuiStats$StatsItem guiStats$StatsItem7 = a4;
            guiStats$StatsItem = guiStats$StatsItem7;
            GuiStats.access$400(guiStats$StatsItem7.field_148220_k, a + 165 - 18, a2 + 1, 18, 18);
        }
        if (guiStats$StatsItem.field_148215_p == 2) {
            GuiStats.access$400(a4.field_148220_k, a + 215 - 18 + 1, a2 + 1 + 1, 36, 18);
            return;
        }
        GuiStats.access$400(a4.field_148220_k, a + 215 - 18, a2 + 1, 36, 18);
    }

    @Override
    public String func_148210_b(int a) {
        if (a == 1) {
            return "stat.crafted";
        }
        if (a == 2) {
            return "stat.used";
        }
        return "stat.depleted";
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats$StatsItem(GuiStats guiStats, Minecraft minecraft) {
        void a;
        GuiStats$StatsItem a2;
        void a3;
        a2.field_148220_k = a3;
        super(guiStats, (Minecraft)a);
        a2.statsHolder = Lists.newArrayList();
        for (StatCrafting a4 : StatList.objectMineStats) {
            boolean bl;
            boolean a5;
            boolean bl2 = false;
            int a6 = Item.getIdFromItem(a4.func_150959_a());
            if (GuiStats.access$100((GuiStats)a3).readStat(a4) > 0) {
                bl = a5 = true;
            } else if (StatList.mineBlockStatArray[a6] != null && GuiStats.access$100((GuiStats)a3).readStat(StatList.mineBlockStatArray[a6]) > 0) {
                bl = a5 = true;
            } else {
                if (StatList.objectBreakStats[a6] != null && GuiStats.access$100((GuiStats)a3).readStat(StatList.objectBreakStats[a6]) > 0) {
                    a5 = true;
                }
                bl = a5;
            }
            if (!bl) continue;
            a2.statsHolder.add(a4);
        }
        a2.statSorter = new GuiStats$StatsItem$1(a2, (GuiStats)a3);
    }
}


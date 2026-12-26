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
import net.minecraft.client.gui.achievement.GuiStats$StatsBlock$1;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.Item;
import net.minecraft.stats.StatCrafting;
import net.minecraft.stats.StatList;

public class GuiStats$StatsBlock
extends GuiStats$Stats {
    public final GuiStats field_148221_k;

    @Override
    public String func_148210_b(int a) {
        if (a == 0) {
            return "stat.crafted";
        }
        if (a == 1) {
            return "stat.used";
        }
        return "stat.mined";
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats$StatsBlock(GuiStats guiStats, Minecraft minecraft) {
        void a;
        GuiStats$StatsBlock a2;
        void a3;
        a2.field_148221_k = a3;
        super(guiStats, (Minecraft)a);
        a2.statsHolder = Lists.newArrayList();
        for (StatCrafting a4 : StatList.itemStats) {
            boolean bl;
            boolean a5;
            boolean bl2 = false;
            int a6 = Item.getIdFromItem(a4.func_150959_a());
            if (GuiStats.access$100((GuiStats)a3).readStat(a4) > 0) {
                bl = a5 = true;
            } else if (StatList.objectUseStats[a6] != null && GuiStats.access$100((GuiStats)a3).readStat(StatList.objectUseStats[a6]) > 0) {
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
        a2.statSorter = new GuiStats$StatsBlock$1(a2, (GuiStats)a3);
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiStats$StatsBlock a7;
        GuiStats$StatsBlock guiStats$StatsBlock = a7;
        StatCrafting a8 = guiStats$StatsBlock.func_148211_c(a);
        Item a9 = a8.func_150959_a();
        GuiStats.access$1500(guiStats$StatsBlock.field_148221_k, a2 + 40, a3, a9);
        int a10 = Item.getIdFromItem(a9);
        guiStats$StatsBlock.func_148209_a(StatList.objectBreakStats[a10], a2 + 115, a3, a % 2 == 0);
        a7.func_148209_a(StatList.objectUseStats[a10], a2 + 165, a3, a % 2 == 0);
        a7.func_148209_a(a8, a2 + 215, a3, a % 2 == 0);
    }

    @Override
    public void drawListHeader(int a, int a2, Tessellator a3) {
        GuiStats$StatsBlock guiStats$StatsBlock;
        GuiStats$StatsBlock guiStats$StatsBlock2;
        GuiStats$StatsBlock a4;
        GuiStats$StatsBlock guiStats$StatsBlock3 = a4;
        super.drawListHeader(a, a2, a3);
        if (guiStats$StatsBlock3.field_148215_p == 0) {
            GuiStats$StatsBlock guiStats$StatsBlock4 = a4;
            guiStats$StatsBlock2 = guiStats$StatsBlock4;
            GuiStats.access$400(guiStats$StatsBlock4.field_148221_k, a + 115 - 18 + 1, a2 + 1 + 1, 18, 18);
        } else {
            GuiStats$StatsBlock guiStats$StatsBlock5 = a4;
            guiStats$StatsBlock2 = guiStats$StatsBlock5;
            GuiStats.access$400(guiStats$StatsBlock5.field_148221_k, a + 115 - 18, a2 + 1, 18, 18);
        }
        if (guiStats$StatsBlock2.field_148215_p == 1) {
            GuiStats$StatsBlock guiStats$StatsBlock6 = a4;
            guiStats$StatsBlock = guiStats$StatsBlock6;
            GuiStats.access$400(guiStats$StatsBlock6.field_148221_k, a + 165 - 18 + 1, a2 + 1 + 1, 36, 18);
        } else {
            GuiStats$StatsBlock guiStats$StatsBlock7 = a4;
            guiStats$StatsBlock = guiStats$StatsBlock7;
            GuiStats.access$400(guiStats$StatsBlock7.field_148221_k, a + 165 - 18, a2 + 1, 36, 18);
        }
        if (guiStats$StatsBlock.field_148215_p == 2) {
            GuiStats.access$400(a4.field_148221_k, a + 215 - 18 + 1, a2 + 1 + 1, 54, 18);
            return;
        }
        GuiStats.access$400(a4.field_148221_k, a + 215 - 18, a2 + 1, 54, 18);
    }
}


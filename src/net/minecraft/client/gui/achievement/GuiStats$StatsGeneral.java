/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.achievement;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;

public class GuiStats$StatsGeneral
extends GuiSlot {
    public final GuiStats field_148208_k;

    @Override
    public void drawBackground() {
        GuiStats$StatsGeneral a;
        a.field_148208_k();
    }

    @Override
    public int getSize() {
        GuiStats$StatsGeneral a;
        return a.getContentHeight() * 10;
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats$StatsGeneral(GuiStats guiStats, Minecraft minecraft) {
        void a;
        void a2;
        GuiStats$StatsGeneral a3;
        GuiStats$StatsGeneral guiStats$StatsGeneral = a3;
        a3.field_148208_k = a2;
        super((Minecraft)a, a3.field_148208_k.eventButton, a2.width, 32, a2.width - 64, 10);
        guiStats$StatsGeneral.setEnabled(false);
    }

    @Override
    public int getContentHeight() {
        return StatList.allStats.size();
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
    }

    @Override
    public boolean isSelected(int a) {
        return false;
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiStats$StatsGeneral a7;
        StatBase a8 = (StatBase)StatList.allStats.get(a);
        GuiStats$StatsGeneral guiStats$StatsGeneral = a7;
        guiStats$StatsGeneral.field_148208_k.drawString(GuiStats.access$1900(guiStats$StatsGeneral.field_148208_k), a8.getStatName().getFormattedText(), a2 + 2, a3 + 1, a % 2 == 0 ? 0xFFFFFF : 0x909090);
        StatBase statBase = a8;
        String a9 = statBase.format(GuiStats.access$100(a7.field_148208_k).readStat(statBase));
        GuiStats$StatsGeneral guiStats$StatsGeneral2 = a7;
        String string = a9;
        guiStats$StatsGeneral2.field_148208_k.drawString(GuiStats.access$500(guiStats$StatsGeneral2.field_148208_k), string, a2 + 2 + 213 - GuiStats.access$2100(a7.field_148208_k).getStringWidth(string), a3 + 1, a % 2 == 0 ? 0xFFFFFF : 0x909090);
    }
}


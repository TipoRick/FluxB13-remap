/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityList$EntityEggInfo;

public class GuiStats$StatsMobsList
extends GuiSlot {
    public final GuiStats field_148223_k;
    private final List field_148222_l;

    @Override
    public void drawBackground() {
        GuiStats$StatsMobsList a;
        a.field_148223_k();
    }

    @Override
    public int getSize() {
        GuiStats$StatsMobsList a;
        return a.field_148222_l.size();
    }

    @Override
    public int getContentHeight() {
        GuiStats$StatsMobsList a;
        return a.getSize() * GuiStats.access$200((GuiStats)a.field_148223_k).FONT_HEIGHT * 4;
    }

    @Override
    public boolean isSelected(int a) {
        return false;
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiStats$StatsMobsList a7;
        EntityList$EntityEggInfo a8 = (EntityList$EntityEggInfo)a7.field_148222_l.get(a);
        String a9 = I18n.format(new StringBuilder().insert(0, "entity.").append(EntityList.getStringFromID(a8.primaryColor)).append(".name").toString(), new Object[0]);
        GuiStats$StatsMobsList guiStats$StatsMobsList = a7;
        int a10 = GuiStats.access$100(guiStats$StatsMobsList.field_148223_k).readStat(a8.field_151512_d);
        int a11 = GuiStats.access$100(guiStats$StatsMobsList.field_148223_k).readStat(a8.field_151513_e);
        Object[] objectArray = new Object[2];
        objectArray[0] = a10;
        objectArray[1] = a9;
        String a12 = I18n.format("stat.entityKills", objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = a9;
        objectArray2[1] = a11;
        String a13 = I18n.format("stat.entityKilledBy", objectArray2);
        if (a10 == 0) {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = a9;
            a12 = I18n.format("stat.entityKills.none", objectArray3);
        }
        if (a11 == 0) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = a9;
            a13 = I18n.format("stat.entityKilledBy.none", objectArray4);
        }
        GuiStats$StatsMobsList guiStats$StatsMobsList2 = a7;
        guiStats$StatsMobsList2.field_148223_k.drawString(GuiStats.access$1800(guiStats$StatsMobsList2.field_148223_k), a9, a2 + 2 - 10, a3 + 1, 0xFFFFFF);
        guiStats$StatsMobsList2.field_148223_k.drawString(GuiStats.access$2000(a7.field_148223_k), a12, a2 + 2, a3 + 1 + GuiStats.access$1700((GuiStats)a7.field_148223_k).FONT_HEIGHT, a10 == 0 ? 0x606060 : 0x909090);
        GuiStats$StatsMobsList guiStats$StatsMobsList3 = a7;
        guiStats$StatsMobsList3.field_148223_k.drawString(GuiStats.access$1100(guiStats$StatsMobsList3.field_148223_k), a13, a2 + 2, a3 + 1 + GuiStats.access$1200((GuiStats)a7.field_148223_k).FONT_HEIGHT * 2, a11 == 0 ? 0x606060 : 0x909090);
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats$StatsMobsList(GuiStats guiStats, Minecraft minecraft) {
        void a;
        void a2;
        GuiStats$StatsMobsList a3;
        GuiStats$StatsMobsList guiStats$StatsMobsList = a3;
        a3.field_148223_k = a2;
        super((Minecraft)a, a3.field_148223_k.eventButton, a2.width, 32, a2.width - 64, GuiStats.access$600((GuiStats)a2).FONT_HEIGHT * 4);
        guiStats$StatsMobsList.field_148222_l = Lists.newArrayList();
        guiStats$StatsMobsList.setEnabled(false);
        for (EntityList$EntityEggInfo a4 : EntityList.classToIDMapping.values()) {
            if (GuiStats.access$100((GuiStats)a2).readStat(a4.field_151512_d) <= 0 && GuiStats.access$100((GuiStats)a2).readStat(a4.field_151513_e) <= 0) continue;
            a3.field_148222_l.add(a4);
        }
    }
}


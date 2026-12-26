/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.ServerListEntryLanDetected;
import net.minecraft.client.gui.ServerListEntryLanScan;
import net.minecraft.client.gui.ServerListEntryNormal;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.LanServerDetector$LanServer;
import today.flux.misc.Class699;

public class ServerSelectionList
extends Class699 {
    private final List field_148198_l;
    private final List field_148199_m;
    private int selectedSlotIndex;
    private final GuiListExtended$IGuiListEntry lanScanEntry;
    private final GuiMultiplayer owner;

    /*
     * WARNING - void declaration
     */
    public ServerSelectionList(GuiMultiplayer guiMultiplayer, Minecraft minecraft, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        ServerSelectionList a7;
        ServerSelectionList serverSelectionList = a7;
        super((Minecraft)a6, (int)a5, (int)a4, (int)a3, (int)a2, (int)a);
        a7.field_148198_l = Lists.newArrayList();
        a7.field_148199_m = Lists.newArrayList();
        ServerSelectionList serverSelectionList2 = a7;
        a7.lanScanEntry = new ServerListEntryLanScan();
        serverSelectionList.selectedSlotIndex = -1;
        serverSelectionList.owner = guiMultiplayer;
    }

    public GuiListExtended$IGuiListEntry getListEntry(int a) {
        ServerSelectionList a2;
        if (a < a2.field_148198_l.size()) {
            return (GuiListExtended$IGuiListEntry)a2.field_148198_l.get(a);
        }
        if ((a -= a2.field_148198_l.size()) == 0) {
            return a2.lanScanEntry;
        }
        return (GuiListExtended$IGuiListEntry)a2.field_148199_m.get(--a);
    }

    @Override
    public int getSize() {
        ServerSelectionList a;
        return a.field_148198_l.size() + 1 + a.field_148199_m.size();
    }

    public int func_148193_k() {
        ServerSelectionList a;
        return super.getSlotHeight() + 85;
    }

    @Override
    public int getScrollBarX() {
        ServerSelectionList a;
        return a.selectedSlotIndex;
    }

    @Override
    public boolean isSelected(int a) {
        ServerSelectionList a2;
        if (a == a2.selectedSlotIndex) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void func_148195_a(ServerList serverList) {
        void a;
        int a2;
        ServerSelectionList a3;
        a3.field_148198_l.clear();
        int n = a2 = 0;
        while (n < a.countServers()) {
            a3.field_148198_l.add(new ServerListEntryNormal(a3.owner, a.getServerData(a2++)));
            n = a2;
        }
    }

    public void func_148194_a(List list) {
        Iterator iterator;
        ServerSelectionList a;
        a.field_148199_m.clear();
        Iterator iterator2 = iterator = list.iterator();
        while (iterator2.hasNext()) {
            LanServerDetector$LanServer a2 = (LanServerDetector$LanServer)iterator.next();
            iterator2 = iterator;
            a.field_148199_m.add(new ServerListEntryLanDetected(a.owner, a2));
        }
    }

    @Override
    public int getListWidth() {
        ServerSelectionList a;
        return super.getAmountScrolled() + 30;
    }

    public void setSelectedSlotIndex(int a) {
        a.selectedSlotIndex = a;
    }
}


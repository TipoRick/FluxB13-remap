/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.util.EnumChatFormatting;
import today.flux.misc.Class699;

public abstract class GuiResourcePackList
extends Class699 {
    public final Minecraft mc;
    public final List field_148204_l;

    /*
     * WARNING - void declaration
     */
    public GuiResourcePackList(Minecraft minecraft, int n, int n2, List list) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiResourcePackList a5;
        GuiResourcePackList guiResourcePackList = a5;
        void v1 = a4;
        void v2 = a3;
        super((Minecraft)v1, (int)a2, (int)v2, 32, (int)(v2 - 55 + 4), 36);
        guiResourcePackList.mc = v1;
        guiResourcePackList.field_148204_l = a;
        a5.showSelectionBox = false;
        a5.setHasListHeader(true, (int)((float)a4.standardGalacticFontRenderer.FONT_HEIGHT * 1.5f));
    }

    public abstract String getListHeader();

    public ResourcePackListEntry getListEntry(int a) {
        GuiResourcePackList a2;
        return (ResourcePackListEntry)a2.getList().get(a);
    }

    @Override
    public int getSize() {
        GuiResourcePackList a;
        return a.left;
    }

    @Override
    public int getListWidth() {
        GuiResourcePackList a;
        return a.getList().size();
    }

    @Override
    public void drawListHeader(int a, int a2, Tessellator a3) {
        GuiResourcePackList a4;
        String a5 = (Object)((Object)EnumChatFormatting.DARK_AQUA) + "" + (Object)((Object)EnumChatFormatting.WHITE) + a4.getListHeader();
        String string = a5;
        a4.mc.standardGalacticFontRenderer.drawString(string, a + a4.left / 2 - a4.mc.standardGalacticFontRenderer.getStringWidth(string) / 2, Math.min(a4.slotHeight + 3, a2), 0xFFFFFF);
    }

    @Override
    public int getScrollBarX() {
        GuiResourcePackList a;
        return a.headerPadding - 6;
    }

    public List getList() {
        GuiResourcePackList a;
        return a.field_148204_l;
    }
}


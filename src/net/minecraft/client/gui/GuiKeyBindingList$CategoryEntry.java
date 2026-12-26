/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiKeyBindingList;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.resources.I18n;

public class GuiKeyBindingList$CategoryEntry
implements GuiListExtended$IGuiListEntry {
    public final GuiKeyBindingList field_148287_a;
    private final String labelText;
    private final int labelWidth;

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiKeyBindingList$CategoryEntry(GuiKeyBindingList guiKeyBindingList, String string) {
        GuiKeyBindingList$CategoryEntry a;
        void a2;
        a.field_148287_a = a2;
        a.labelText = I18n.format(string, new Object[0]);
        a.labelWidth = GuiKeyBindingList.access$100((GuiKeyBindingList)a2).standardGalacticFontRenderer.getStringWidth(a.labelText);
    }

    @Override
    public void drawEntry(int a, int a2, int a3, int a4, int a5, int a6, int a7, boolean a8) {
        GuiKeyBindingList$CategoryEntry a9;
        GuiKeyBindingList$CategoryEntry guiKeyBindingList$CategoryEntry = a9;
        GuiKeyBindingList.access$100((GuiKeyBindingList)a9.field_148287_a).standardGalacticFontRenderer.drawString(guiKeyBindingList$CategoryEntry.labelText, GuiKeyBindingList.access$100((GuiKeyBindingList)guiKeyBindingList$CategoryEntry.field_148287_a).currentScreen.eventButton / 2 - a9.labelWidth / 2, a3 + a5 - GuiKeyBindingList.access$100((GuiKeyBindingList)a9.field_148287_a).standardGalacticFontRenderer.FONT_HEIGHT - 1, 0xFFFFFF);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
    }
}


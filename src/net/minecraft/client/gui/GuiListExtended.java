/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import today.flux.misc.Class2325;

public abstract class GuiListExtended
extends Class2325 {
    public boolean isSelected(int a) {
        return false;
    }

    public void drawBackground() {
    }

    public abstract GuiListExtended$IGuiListEntry getListEntry(int var1);

    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiListExtended a7;
        int n = a5;
        a7.getListEntry(a).drawEntry(a, a2, a3, a7.method2839(), a4, n, a6, a7.method2830(n, a6) == a);
    }

    public GuiListExtended(Minecraft a, int a2, int a3, int a4, int a5, int a6) {
        super(a, a2, a3, a4, a5, a6);
        GuiListExtended a7;
    }

    public boolean mouseClicked(int a, int a2, int a3) {
        GuiListExtended a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.method2848()) {
            GuiListExtended guiListExtended = a4;
            GuiListExtended guiListExtended2 = a4;
            int a6 = guiListExtended.intValue + guiListExtended2.intValue9 / 2 - a4.method2839() / 2 + 2;
            int a7 = guiListExtended.intValue2 + 4 - a4.method2822() + a5 * a4.intValue4 + a4.intValue12;
            int a8 = a - a6;
            int a9 = a2 - a7;
            guiListExtended2.getListEntry(a5).mouseReleased(a5++, a, a2, a3, a8, a9);
            n = a5;
        }
        a4.setFlag3(true);
        return false;
    }

    public void elementClicked(int a, boolean a2, int a3, int a4) {
    }

    public void func_178040_a(int a, int a2, int a3) {
        GuiListExtended a4;
        a4.getListEntry(a).setSelected(a, a2, a3);
    }

    public boolean mouseReleased(int a, int a2, int a3) {
        int a4;
        GuiListExtended a5;
        if (a5.method2827(a2) && (a4 = a5.method2830(a, a2)) >= 0) {
            GuiListExtended guiListExtended = a5;
            GuiListExtended guiListExtended2 = a5;
            int a6 = guiListExtended.intValue + guiListExtended2.intValue9 / 2 - a5.method2839() / 2 + 2;
            int a7 = guiListExtended.intValue2 + 4 - a5.method2822() + a4 * a5.intValue4 + a5.intValue12;
            int a8 = a - a6;
            int a9 = a2 - a7;
            if (guiListExtended2.getListEntry(a4).mousePressed(a4, a, a2, a3, a8, a9)) {
                a5.setFlag3(false);
                return true;
            }
        }
        return false;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiSlot;

public abstract class Class699
extends GuiSlot {
    public boolean method299(int a, int a2, int a3) {
        Class699 a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.getSize()) {
            Class699 class699 = a4;
            Class699 class6992 = a4;
            int a6 = class699.mouseX + class6992.left / 2 - a4.getSlotHeight() / 2 + 2;
            int a7 = class699.slotHeight + 4 - a4.getContentHeight() + a5 * a4.intValue + a4.scrollUpButtonID;
            int a8 = a - a6;
            int a9 = a2 - a7;
            class6992.method304(a5).mouseReleased(a5++, a, a2, a3, a8, a9);
            n = a5;
        }
        a4.setShowSelectionBox(true);
        return false;
    }

    public boolean method300(int a) {
        return false;
    }

    public void method301() {
    }

    public void method302(int a, int a2, int a3, int a4, int a5, int a6) {
        Class699 a7;
        int n = a5;
        a7.method304(a).drawEntry(a, a2, a3, a7.getSlotHeight(), a4, n, a6, a7.getSlotIndexFromScreenCoords(n, a6) == a);
    }

    public void method303(int a, int a2, int a3) {
        Class699 a4;
        a4.method304(a).setSelected(a, a2, a3);
    }

    public abstract GuiListExtended$IGuiListEntry method304(int var1);

    public boolean method305(int a, int a2, int a3) {
        int a4;
        Class699 a5;
        if (a5.isMouseYWithinSlotBounds(a2) && (a4 = a5.getSlotIndexFromScreenCoords(a, a2)) >= 0) {
            Class699 class699 = a5;
            Class699 class6992 = a5;
            int a6 = class699.mouseX + class6992.left / 2 - a5.getSlotHeight() / 2 + 2;
            int a7 = class699.slotHeight + 4 - a5.getContentHeight() + a4 * a5.intValue + a5.scrollUpButtonID;
            int a8 = a - a6;
            int a9 = a2 - a7;
            if (class6992.method304(a4).mousePressed(a4, a, a2, a3, a8, a9)) {
                a5.setShowSelectionBox(false);
                return true;
            }
        }
        return false;
    }

    public Class699(Minecraft a, int a2, int a3, int a4, int a5, int a6) {
        super(a, a2, a3, a4, a5, a6);
        Class699 a7;
    }

    public void method306(int a, boolean a2, int a3, int a4) {
    }
}


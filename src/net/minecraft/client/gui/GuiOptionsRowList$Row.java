/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.settings.GameSettings$Options;

public class GuiOptionsRowList$Row
implements GuiListExtended$IGuiListEntry {
    private final GuiButton field_148323_b;
    private final Minecraft field_148325_a;
    private final GuiButton field_148324_c;

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    /*
     * WARNING - void declaration
     */
    public GuiOptionsRowList$Row(GuiButton guiButton, GuiButton guiButton2) {
        void a;
        GuiOptionsRowList$Row a2;
        GuiOptionsRowList$Row guiOptionsRowList$Row = a2;
        a2.field_148325_a = Minecraft.getMinecraft();
        guiOptionsRowList$Row.field_148323_b = a;
        guiOptionsRowList$Row.field_148324_c = guiButton2;
    }

    @Override
    public void drawEntry(int a, int a2, int a3, int a4, int a5, int a6, int a7, boolean a8) {
        GuiOptionsRowList$Row a9;
        if (a9.field_148323_b != null) {
            a9.field_148323_b.id = a3;
            a9.field_148323_b.drawButton(a9.field_148325_a, a6, a7);
        }
        if (a9.field_148324_c != null) {
            a9.field_148324_c.id = a3;
            a9.field_148324_c.drawButton(a9.field_148325_a, a6, a7);
        }
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiOptionsRowList$Row a7;
        GuiOptionsRowList$Row guiOptionsRowList$Row = a7;
        if (guiOptionsRowList$Row.field_148323_b.mousePressed(guiOptionsRowList$Row.field_148325_a, a2, a3)) {
            if (a7.field_148323_b instanceof GuiOptionButton) {
                a7.field_148325_a.gameSettings.method2905(((GuiOptionButton)a7.field_148323_b).returnEnumOptions(), 1);
                a7.field_148323_b.displayString = a7.field_148325_a.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a7.field_148323_b.width));
            }
            return true;
        }
        if (a7.field_148324_c != null) {
            GuiOptionsRowList$Row guiOptionsRowList$Row2 = a7;
            if (guiOptionsRowList$Row2.field_148324_c.mousePressed(guiOptionsRowList$Row2.field_148325_a, a2, a3)) {
                if (a7.field_148324_c instanceof GuiOptionButton) {
                    a7.field_148325_a.gameSettings.method2905(((GuiOptionButton)a7.field_148324_c).returnEnumOptions(), 1);
                    a7.field_148324_c.displayString = a7.field_148325_a.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a7.field_148324_c.width));
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiOptionsRowList$Row a7;
        if (a7.field_148323_b != null) {
            a7.field_148323_b.drawButtonForegroundLayer(a2, a3);
        }
        if (a7.field_148324_c != null) {
            a7.field_148324_c.drawButtonForegroundLayer(a2, a3);
        }
    }
}


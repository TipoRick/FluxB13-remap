/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiTextField;

public class GuiPageButtonList$GuiEntry
implements GuiListExtended$IGuiListEntry {
    private final Minecraft field_178031_a;
    private Gui field_178029_b;
    private final Gui field_178030_c;
    private final Gui field_178028_d;

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiPageButtonList$GuiEntry a7;
        GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = a7;
        guiPageButtonList$GuiEntry.func_178016_b(guiPageButtonList$GuiEntry.field_178030_c, a2, a3, a4);
        guiPageButtonList$GuiEntry.func_178016_b(guiPageButtonList$GuiEntry.field_178028_d, a2, a3, a4);
    }

    @Override
    public void setSelected(int a, int a2, int a3) {
        GuiPageButtonList$GuiEntry a4;
        GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = a4;
        guiPageButtonList$GuiEntry.func_178017_a(guiPageButtonList$GuiEntry.field_178030_c, a3, 0, 0, true);
        guiPageButtonList$GuiEntry.func_178017_a(guiPageButtonList$GuiEntry.field_178028_d, a3, 0, 0, true);
    }

    /*
     * WARNING - void declaration
     */
    public GuiPageButtonList$GuiEntry(Gui gui, Gui gui2) {
        void a;
        GuiPageButtonList$GuiEntry a2;
        GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = a2;
        a2.field_178031_a = Minecraft.getMinecraft();
        guiPageButtonList$GuiEntry.field_178030_c = a;
        guiPageButtonList$GuiEntry.field_178028_d = gui2;
    }

    private void func_178018_a(GuiTextField a, int a2, int a3, int a4) {
        GuiTextField guiTextField = a;
        guiTextField.mouseClicked(a2, a3, a4);
        if (guiTextField.getEnableBackgroundDrawing()) {
            a.field_178029_b = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void func_178027_a(GuiTextField guiTextField, int n, boolean bl) {
        void a;
        a2.xPosition = a;
        if (!bl) {
            void a2;
            a2.drawTextBox();
        }
    }

    private void func_178016_b(Gui a, int a2, int a3, int a4) {
        if (a != null && a instanceof GuiButton) {
            GuiPageButtonList$GuiEntry a5;
            a5.func_178019_b((GuiButton)a, a2, a3, a4);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void func_178024_a(GuiButton guiButton, int n, int n2, int n3, boolean bl) {
        void a;
        a5.id = a;
        if (!bl) {
            void a2;
            void a3;
            GuiPageButtonList$GuiEntry a4;
            void a5;
            a5.drawButton(a4.field_178031_a, (int)a3, (int)a2);
        }
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiPageButtonList$GuiEntry a7;
        GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = a7;
        boolean a8 = guiPageButtonList$GuiEntry.func_178026_a(guiPageButtonList$GuiEntry.field_178030_c, a2, a3, a4);
        boolean a9 = guiPageButtonList$GuiEntry.func_178026_a(guiPageButtonList$GuiEntry.field_178028_d, a2, a3, a4);
        if (a8 || a9) {
            return true;
        }
        return false;
    }

    public static Gui access$000(GuiPageButtonList$GuiEntry a) {
        return a.field_178028_d;
    }

    private boolean func_178026_a(Gui a, int a2, int a3, int a4) {
        GuiPageButtonList$GuiEntry a5;
        if (a == null) {
            return false;
        }
        if (a instanceof GuiButton) {
            return a5.func_178023_a((GuiButton)a, a2, a3, a4);
        }
        if (a instanceof GuiTextField) {
            a5.func_178018_a((GuiTextField)a, a2, a3, a4);
        }
        return false;
    }

    @Override
    public void drawEntry(int a, int a2, int a3, int a4, int a5, int a6, int a7, boolean a8) {
        GuiPageButtonList$GuiEntry a9;
        GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = a9;
        guiPageButtonList$GuiEntry.func_178017_a(guiPageButtonList$GuiEntry.field_178030_c, a3, a6, a7, false);
        guiPageButtonList$GuiEntry.func_178017_a(guiPageButtonList$GuiEntry.field_178028_d, a3, a6, a7, false);
    }

    private void func_178019_b(GuiButton a, int a2, int a3, int a4) {
        a.drawButtonForegroundLayer(a2, a3);
    }

    public Gui func_178022_a() {
        GuiPageButtonList$GuiEntry a;
        return a.field_178030_c;
    }

    public static Gui access$100(GuiPageButtonList$GuiEntry a) {
        return a.field_178029_b;
    }

    private boolean func_178023_a(GuiButton a, int a2, int a3, int a4) {
        GuiPageButtonList$GuiEntry a5;
        boolean a6 = a.mousePressed(a5.field_178031_a, a2, a3);
        if (a6) {
            a5.field_178029_b = a;
        }
        return a6;
    }

    /*
     * WARNING - void declaration
     */
    private void func_178025_a(GuiLabel guiLabel, int n, int n2, int n3, boolean bl) {
        void a;
        a5.field_146165_q = a;
        if (!bl) {
            void a2;
            void a3;
            GuiPageButtonList$GuiEntry a4;
            void a5;
            a5.drawLabelBackground(a4.field_178031_a, (int)a3, (int)a2);
        }
    }

    public Gui func_178021_b() {
        GuiPageButtonList$GuiEntry a;
        return a.field_178028_d;
    }

    public static Gui access$200(GuiPageButtonList$GuiEntry a) {
        return a.field_178030_c;
    }

    private void func_178017_a(Gui a, int a2, int a3, int a4, boolean a5) {
        if (a != null) {
            GuiPageButtonList$GuiEntry a6;
            if (a instanceof GuiButton) {
                a6.func_178024_a((GuiButton)a, a2, a3, a4, a5);
                return;
            }
            if (a instanceof GuiTextField) {
                a6.func_178027_a((GuiTextField)a, a2, a5);
                return;
            }
            if (a instanceof GuiLabel) {
                a6.func_178025_a((GuiLabel)a, a2, a3, a4, a5);
            }
        }
    }
}


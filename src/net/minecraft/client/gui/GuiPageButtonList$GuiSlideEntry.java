/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiPageButtonList$GuiListEntry;
import net.minecraft.client.gui.GuiSlider$FormatHelper;

public class GuiPageButtonList$GuiSlideEntry
extends GuiPageButtonList$GuiListEntry {
    private final float field_178947_b;
    private final float field_178948_c;
    private final GuiSlider$FormatHelper field_178949_a;
    private final float field_178946_d;

    public GuiSlider$FormatHelper func_178945_a() {
        GuiPageButtonList$GuiSlideEntry a;
        return a.field_178949_a;
    }

    public float func_178943_e() {
        GuiPageButtonList$GuiSlideEntry a;
        return a.field_178948_c;
    }

    /*
     * WARNING - void declaration
     */
    public GuiPageButtonList$GuiSlideEntry(int n, String string, boolean bl, GuiSlider$FormatHelper guiSlider$FormatHelper, float f, float f2, float f3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        GuiPageButtonList$GuiSlideEntry a7;
        GuiPageButtonList$GuiSlideEntry guiPageButtonList$GuiSlideEntry = a7;
        GuiPageButtonList$GuiSlideEntry guiPageButtonList$GuiSlideEntry2 = a7;
        super((int)a6, (String)a5, (boolean)a4);
        guiPageButtonList$GuiSlideEntry2.field_178949_a = a3;
        guiPageButtonList$GuiSlideEntry2.field_178947_b = a2;
        guiPageButtonList$GuiSlideEntry.field_178946_d = a;
        guiPageButtonList$GuiSlideEntry.field_178948_c = f3;
    }

    public float func_178944_f() {
        GuiPageButtonList$GuiSlideEntry a;
        return a.field_178947_b;
    }

    public float func_178942_g() {
        GuiPageButtonList$GuiSlideEntry a;
        return a.field_178946_d;
    }
}


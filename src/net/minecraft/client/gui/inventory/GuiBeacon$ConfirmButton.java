/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBeacon$Button;
import net.minecraft.client.resources.I18n;

public class GuiBeacon$ConfirmButton
extends GuiBeacon$Button {
    public final GuiBeacon field_146147_o;

    @Override
    public void drawButtonForegroundLayer(int a, int a2) {
        GuiBeacon$ConfirmButton a3;
        GuiBeacon.access$300(a3.field_146147_o, I18n.format("gui.done", new Object[0]), a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public GuiBeacon$ConfirmButton(GuiBeacon guiBeacon, int n, int n2, int n3) {
        void a;
        void a2;
        GuiBeacon$ConfirmButton a3;
        void a4;
        a3.field_146147_o = a4;
        super(n, (int)a2, (int)a, GuiBeacon.access$000(), 90, 220);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBeacon$Button;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.potion.Potion;

public class GuiBeacon$PowerButton
extends GuiBeacon$Button {
    private final int field_146149_p;
    public final GuiBeacon field_146150_o;
    private final int field_146148_q;

    @Override
    public void drawButtonForegroundLayer(int a, int a2) {
        GuiBeacon$PowerButton a3;
        String a4 = I18n.format(Potion.potionTypes[a3.field_146149_p].getName(), new Object[0]);
        if (a3.field_146148_q >= 3 && a3.field_146149_p != Potion.regeneration.id) {
            a4 = new StringBuilder().insert(0, a4).append(" II").toString();
        }
        GuiBeacon.access$100(a3.field_146150_o, a4, a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public GuiBeacon$PowerButton(GuiBeacon guiBeacon, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiBeacon$PowerButton a6;
        GuiBeacon$PowerButton guiBeacon$PowerButton = a6;
        a6.field_146150_o = a5;
        super((int)a4, (int)a3, (int)a2, GuiContainer.inventoryBackground, 0 + Potion.potionTypes[a].getStatusIconIndex() % 8 * 18, 198 + Potion.potionTypes[a].getStatusIconIndex() / 8 * 18);
        guiBeacon$PowerButton.field_146149_p = a;
        guiBeacon$PowerButton.field_146148_q = n5;
    }
}


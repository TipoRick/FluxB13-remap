/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.resources.I18n;

public class GuiListButton
extends GuiButton {
    private boolean field_175216_o;
    private String localizationStr;
    private final GuiPageButtonList$GuiResponder guiResponder;

    /*
     * WARNING - void declaration
     */
    public GuiListButton(GuiPageButtonList$GuiResponder guiResponder, int n, int n2, int n3, String string, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiListButton a6;
        GuiListButton guiListButton = a6;
        super((int)a5, (int)a4, (int)a3, 150, 20, "");
        guiListButton.localizationStr = a2;
        guiListButton.field_175216_o = a;
        a6.displayString = a6.buildDisplayString();
        a6.guiResponder = guiResponder;
    }

    public void func_175212_b(boolean a) {
        GuiListButton a2;
        GuiListButton guiListButton = a2;
        guiListButton.field_175216_o = a;
        guiListButton.displayString = guiListButton.buildDisplayString();
        guiListButton.guiResponder.func_175321_a(a2.width, a);
    }

    private String buildDisplayString() {
        GuiListButton a;
        return I18n.format(a.localizationStr, new Object[0]) + ": " + (a.field_175216_o ? I18n.format("gui.yes", new Object[0]) : I18n.format("gui.no", new Object[0]));
    }

    @Override
    public boolean mousePressed(Minecraft a, int a2, int a3) {
        GuiListButton a4;
        if (super.mousePressed(a, a2, a3)) {
            a4.field_175216_o = !a4.field_175216_o;
            GuiListButton guiListButton = a4;
            guiListButton.displayString = guiListButton.buildDisplayString();
            GuiListButton guiListButton2 = a4;
            guiListButton.guiResponder.func_175321_a(guiListButton2.width, guiListButton2.field_175216_o);
            return true;
        }
        return false;
    }
}


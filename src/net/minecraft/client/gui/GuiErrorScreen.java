/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public class GuiErrorScreen
extends GuiScreen {
    private String field_146313_a;
    private String field_146312_f;

    /*
     * WARNING - void declaration
     */
    public GuiErrorScreen(String string, String string2) {
        void a;
        GuiErrorScreen a2;
        GuiErrorScreen guiErrorScreen = a2;
        guiErrorScreen.field_146312_f = a;
        guiErrorScreen.field_146313_a = string2;
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    @Override
    public void initGui() {
        GuiErrorScreen a;
        GuiErrorScreen guiErrorScreen = a;
        super.initGui();
        guiErrorScreen.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, 140, I18n.format("gui.cancel", new Object[0])));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        GuiErrorScreen a3;
        GuiErrorScreen guiErrorScreen = a3;
        GuiErrorScreen guiErrorScreen2 = a3;
        guiErrorScreen2.drawTexturedModalRect(0, 0, guiErrorScreen2.eventButton, a3.width, -12574688, -11530224);
        GuiErrorScreen guiErrorScreen3 = a3;
        guiErrorScreen3.drawCenteredString(guiErrorScreen2.fontRendererObj, a3.field_146312_f, guiErrorScreen3.eventButton / 2, 90, 0xFFFFFF);
        GuiErrorScreen guiErrorScreen4 = a3;
        guiErrorScreen.drawCenteredString(guiErrorScreen.fontRendererObj, guiErrorScreen4.field_146313_a, guiErrorScreen4.eventButton / 2, 110, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiErrorScreen a2;
        a2.mc.displayGuiScreen(null);
    }
}


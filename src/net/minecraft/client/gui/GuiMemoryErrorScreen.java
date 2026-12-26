/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public class GuiMemoryErrorScreen
extends GuiScreen {
    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        GuiMemoryErrorScreen a3;
        GuiMemoryErrorScreen guiMemoryErrorScreen = a3;
        GuiMemoryErrorScreen guiMemoryErrorScreen2 = a3;
        guiMemoryErrorScreen2();
        GuiMemoryErrorScreen guiMemoryErrorScreen3 = a3;
        guiMemoryErrorScreen3.drawCenteredString(guiMemoryErrorScreen2.fontRendererObj, "Out of memory!", guiMemoryErrorScreen3.eventButton / 2, a3.width / 4 - 60 + 20, 0xFFFFFF);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "Minecraft has run out of memory.", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 0, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "This could be caused by a bug in the game or by the", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 18, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "Java Virtual Machine not being allocated enough", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 27, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "memory.", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 36, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "To prevent level corruption, the current game has quit.", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 54, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "We've tried to free up enough memory to let you go back to", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 63, 0xA0A0A0);
        guiMemoryErrorScreen2.drawString(guiMemoryErrorScreen2.fontRendererObj, "the main menu and back to playing, but this may not have worked.", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 72, 0xA0A0A0);
        guiMemoryErrorScreen.drawString(guiMemoryErrorScreen.fontRendererObj, "Please restart the game if you see this message again.", a3.eventButton / 2 - 140, a3.width / 4 - 60 + 60 + 81, 0xA0A0A0);
        super.drawScreen(n, (int)a2, (float)a);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiMemoryErrorScreen a2;
        if (a.width == 0) {
            GuiMainMenu guiMainMenu;
            Minecraft minecraft = a2.mc;
            guiMainMenu.<clinit>();
            minecraft.displayGuiScreen(guiMainMenu);
            return;
        }
        if (a.width == 1) {
            a2.mc.updateFramebufferSize();
        }
    }

    public GuiMemoryErrorScreen() {
        GuiMemoryErrorScreen a;
    }

    @Override
    public void initGui() {
        GuiMemoryErrorScreen a;
        GuiMemoryErrorScreen guiMemoryErrorScreen = a;
        guiMemoryErrorScreen.buttonList.clear();
        guiMemoryErrorScreen.buttonList.add(new GuiOptionButton(0, a.eventButton / 2 - 155, a.width / 4 + 120 + 12, I18n.format("gui.toTitle", new Object[0])));
        a.buttonList.add(new GuiOptionButton(1, a.eventButton / 2 - 155 + 160, a.width / 4 + 120 + 12, I18n.format("menu.quit", new Object[0])));
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class GuiScreenServerList
extends GuiScreen {
    private final GuiScreen field_146303_a;
    private GuiTextField field_146302_g;
    private final ServerData field_146301_f;

    @Override
    public void updateScreen() {
        GuiScreenServerList a;
        Keyboard.enableRepeatEvents((boolean)false);
        GuiScreenServerList guiScreenServerList = a;
        a.mc.gameSettings.text = guiScreenServerList.field_146302_g.getText();
        guiScreenServerList.mc.gameSettings.loadOptions();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiScreenServerList a2;
            if (a.width == 1) {
                a2.field_146303_a.confirmClicked(false, 0);
                return;
            }
            if (a.width == 0) {
                GuiScreenServerList guiScreenServerList = a2;
                a2.field_146301_f.gameVersion = guiScreenServerList.field_146302_g.getText();
                guiScreenServerList.field_146303_a.confirmClicked(true, 0);
            }
        }
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiScreenServerList a4;
        GuiScreenServerList guiScreenServerList = a4;
        guiScreenServerList();
        guiScreenServerList.drawCenteredString(guiScreenServerList.fontRendererObj, I18n.format("selectServer.direct", new Object[0]), a4.eventButton / 2, 20, 0xFFFFFF);
        GuiScreenServerList guiScreenServerList2 = a4;
        guiScreenServerList2.drawString(guiScreenServerList2.fontRendererObj, I18n.format("addServer.enterIp", new Object[0]), a4.eventButton / 2 - 100, 100, 0xA0A0A0);
        GuiScreenServerList guiScreenServerList3 = a4;
        guiScreenServerList3.field_146302_g.drawTextBox();
        super.drawScreen(a, a2, a3);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        block5: {
            GuiScreenServerList a3;
            block4: {
                if (a3.field_146302_g.textboxKeyTyped(a, a2)) {
                    ((GuiButton)a3.buttonList.get((int)0)).enabled = a3.field_146302_g.getText().length() > 0 && a3.field_146302_g.getText().split(":").length > 0;
                    return;
                }
                if (a2 == 28) break block4;
                if (a2 != 156) break block5;
            }
            GuiScreenServerList guiScreenServerList = a3;
            guiScreenServerList.actionPerformed((GuiButton)guiScreenServerList.buttonList.get(0));
        }
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiScreenServerList a4;
        GuiScreenServerList guiScreenServerList = a4;
        super.mouseClicked(a, a2, a3);
        guiScreenServerList.field_146302_g.mouseClicked(a, a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenServerList(GuiScreen guiScreen, ServerData serverData) {
        void a;
        GuiScreenServerList a2;
        GuiScreenServerList guiScreenServerList = a2;
        guiScreenServerList.field_146303_a = a;
        guiScreenServerList.field_146301_f = serverData;
    }

    @Override
    public void initGui() {
        GuiScreenServerList a;
        a.field_146302_g.setCursorPositionEnd();
    }

    @Override
    public void onGuiClosed() {
        GuiScreenServerList a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiScreenServerList guiScreenServerList = a;
        guiScreenServerList.buttonList.clear();
        guiScreenServerList.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 96 + 12, I18n.format("selectServer.select", new Object[0])));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 120 + 12, I18n.format("gui.cancel", new Object[0])));
        GuiScreenServerList guiScreenServerList2 = a;
        GuiScreenServerList guiScreenServerList3 = a;
        guiScreenServerList2.field_146302_g = new GuiTextField(2, guiScreenServerList3.fontRendererObj, guiScreenServerList3.eventButton / 2 - 100, 116, 200, 20);
        a.field_146302_g.moveCursorBy(128);
        guiScreenServerList2.field_146302_g.setVisible(true);
        guiScreenServerList2.field_146302_g.writeText(a.mc.gameSettings.text);
        ((GuiButton)a.buttonList.get((int)0)).enabled = a.field_146302_g.getText().length() > 0 && a.field_146302_g.getText().split(":").length > 0;
    }
}


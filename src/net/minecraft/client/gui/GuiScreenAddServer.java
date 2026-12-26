/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenAddServer$1;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData$ServerResourceMode;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class GuiScreenAddServer
extends GuiScreen {
    private Predicate field_181032_r;
    private GuiTextField serverIPField;
    private GuiButton serverResourcePacks;
    private final GuiScreen parentScreen;
    private final ServerData serverData;
    private GuiTextField serverNameField;

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiScreenAddServer a4;
        GuiScreenAddServer guiScreenAddServer = a4;
        guiScreenAddServer();
        guiScreenAddServer.drawCenteredString(guiScreenAddServer.fontRendererObj, I18n.format("addServer.title", new Object[0]), a4.eventButton / 2, 17, 0xFFFFFF);
        GuiScreenAddServer guiScreenAddServer2 = a4;
        guiScreenAddServer2.drawString(guiScreenAddServer2.fontRendererObj, I18n.format("addServer.enterName", new Object[0]), a4.eventButton / 2 - 100, 53, 0xA0A0A0);
        GuiScreenAddServer guiScreenAddServer3 = a4;
        guiScreenAddServer3.drawString(guiScreenAddServer3.fontRendererObj, I18n.format("addServer.enterIp", new Object[0]), a4.eventButton / 2 - 100, 94, 0xA0A0A0);
        GuiScreenAddServer guiScreenAddServer4 = a4;
        guiScreenAddServer4.serverIPField.drawTextBox();
        guiScreenAddServer4.serverNameField.drawTextBox();
        super.drawScreen(a, a2, a3);
    }

    @Override
    public void updateScreen() {
        GuiScreenAddServer a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiScreenAddServer guiScreenAddServer = a;
        guiScreenAddServer.buttonList.clear();
        guiScreenAddServer.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 96 + 18, I18n.format("addServer.add", new Object[0])));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 120 + 18, I18n.format("gui.cancel", new Object[0])));
        a.serverResourcePacks = new GuiButton(2, a.eventButton / 2 - 100, a.width / 4 + 72, I18n.format("addServer.resourcePack", new Object[0]) + ": " + a.serverData.getResourceMode().getMotd().getUnformattedTextForChat());
        a.buttonList.add(a.serverResourcePacks);
        GuiScreenAddServer guiScreenAddServer2 = a;
        GuiScreenAddServer guiScreenAddServer3 = a;
        guiScreenAddServer2.serverIPField = new GuiTextField(0, guiScreenAddServer3.fontRendererObj, guiScreenAddServer3.eventButton / 2 - 100, 66, 200, 20);
        a.serverIPField.setVisible(true);
        guiScreenAddServer2.serverIPField.writeText(a.serverData.serverIcon);
        GuiScreenAddServer guiScreenAddServer4 = a;
        GuiScreenAddServer guiScreenAddServer5 = a;
        guiScreenAddServer2.serverNameField = new GuiTextField(1, guiScreenAddServer5.fontRendererObj, guiScreenAddServer5.eventButton / 2 - 100, 106, 200, 20);
        guiScreenAddServer2.serverNameField.moveCursorBy(128);
        guiScreenAddServer2.serverNameField.writeText(a.serverData.gameVersion);
        guiScreenAddServer2.serverNameField.func_175205_a(a.field_181032_r);
        ((GuiButton)a.buttonList.get((int)0)).enabled = a.serverNameField.getText().length() > 0 && a.serverNameField.getText().split(":").length > 0 && a.serverIPField.getText().length() > 0;
    }

    @Override
    public void initGui() {
        GuiScreenAddServer a;
        GuiScreenAddServer guiScreenAddServer = a;
        guiScreenAddServer.serverIPField.setCursorPositionEnd();
        guiScreenAddServer.serverNameField.setCursorPositionEnd();
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiScreenAddServer a3;
        block5: {
            block4: {
                int n = a2;
                a3.serverIPField.textboxKeyTyped(a, n);
                a3.serverNameField.textboxKeyTyped(a, a2);
                if (n == 15) {
                    GuiScreenAddServer guiScreenAddServer = a3;
                    guiScreenAddServer.serverIPField.setVisible(!guiScreenAddServer.serverIPField.getEnableBackgroundDrawing());
                    GuiScreenAddServer guiScreenAddServer2 = a3;
                    guiScreenAddServer2.serverNameField.setVisible(!guiScreenAddServer2.serverNameField.getEnableBackgroundDrawing());
                }
                if (a2 == 28) break block4;
                if (a2 != 156) break block5;
            }
            GuiScreenAddServer guiScreenAddServer = a3;
            guiScreenAddServer.actionPerformed((GuiButton)guiScreenAddServer.buttonList.get(0));
        }
        ((GuiButton)a3.buttonList.get((int)0)).enabled = a3.serverNameField.getText().length() > 0 && a3.serverNameField.getText().split(":").length > 0 && a3.serverIPField.getText().length() > 0;
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenAddServer(GuiScreen guiScreen, ServerData serverData) {
        void a;
        GuiScreenAddServer a2;
        GuiScreenAddServer guiScreenAddServer = a2;
        GuiScreenAddServer guiScreenAddServer2 = a2;
        a2.field_181032_r = new GuiScreenAddServer$1(a2);
        guiScreenAddServer.parentScreen = a;
        guiScreenAddServer.serverData = serverData;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiScreenAddServer a2;
            if (a.width == 2) {
                a2.serverData.setResourceMode(ServerData$ServerResourceMode.values()[(a2.serverData.getResourceMode().ordinal() + 1) % ServerData$ServerResourceMode.values().length]);
                a2.serverResourcePacks.displayString = I18n.format("addServer.resourcePack", new Object[0]) + ": " + a2.serverData.getResourceMode().getMotd().getUnformattedTextForChat();
                return;
            }
            if (a.width == 1) {
                a2.parentScreen.confirmClicked(false, 0);
                return;
            }
            if (a.width == 0) {
                GuiScreenAddServer guiScreenAddServer = a2;
                GuiScreenAddServer guiScreenAddServer2 = a2;
                guiScreenAddServer.serverData.serverIcon = guiScreenAddServer2.serverIPField.getText();
                guiScreenAddServer.serverData.gameVersion = a2.serverNameField.getText();
                guiScreenAddServer2.parentScreen.confirmClicked(true, 0);
            }
        }
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiScreenAddServer a4;
        GuiScreenAddServer guiScreenAddServer = a4;
        super.mouseClicked(a, a2, a3);
        guiScreenAddServer.serverNameField.mouseClicked(a, a2, a3);
        guiScreenAddServer.serverIPField.mouseClicked(a, a2, a3);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
    }
}


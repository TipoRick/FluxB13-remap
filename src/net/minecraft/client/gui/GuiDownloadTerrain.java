/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.play.client.C00PacketKeepAlive;

public class GuiDownloadTerrain
extends GuiScreen {
    private int progress;
    private NetHandlerPlayClient netHandlerPlayClient;

    @Override
    public void initGui() {
        GuiDownloadTerrain a;
        a.buttonList.clear();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void updateScreen() {
        GuiDownloadTerrain a;
        GuiDownloadTerrain guiDownloadTerrain = a;
        ++guiDownloadTerrain.progress;
        if (guiDownloadTerrain.progress % 20 == 0) {
            a.netHandlerPlayClient.addToSendQueue(new C00PacketKeepAlive());
        }
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiDownloadTerrain a4;
        GuiDownloadTerrain guiDownloadTerrain = a4;
        guiDownloadTerrain.drawWorldBackground(0);
        guiDownloadTerrain.drawCenteredString(guiDownloadTerrain.fontRendererObj, I18n.format("multiplayer.downloadingTerrain", new Object[0]), a4.eventButton / 2, a4.width / 2 - 50, 0xFFFFFF);
        super.drawScreen(a, a2, a3);
    }

    public GuiDownloadTerrain(NetHandlerPlayClient netHandlerPlayClient) {
        GuiDownloadTerrain a;
        a.netHandlerPlayClient = netHandlerPlayClient;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.network.LanServerDetector$LanServer;
import net.minecraft.client.resources.I18n;

public class ServerListEntryLanDetected
implements GuiListExtended$IGuiListEntry {
    private final GuiMultiplayer field_148292_c;
    public final Minecraft mc;
    private long field_148290_d;
    public final LanServerDetector$LanServer field_148291_b;

    @Override
    public void drawEntry(int a, int a2, int a3, int a4, int a5, int a6, int a7, boolean a8) {
        ServerListEntryLanDetected a9;
        a9.mc.standardGalacticFontRenderer.drawString(I18n.format("lanServer.title", new Object[0]), a2 + 32 + 3, a3 + 1, 0xFFFFFF);
        a9.mc.standardGalacticFontRenderer.drawString(a9.field_148291_b.getServerIpPort(), a2 + 32 + 3, a3 + 12, 0x808080);
        if (a9.mc.gameSettings.flag22) {
            a9.mc.standardGalacticFontRenderer.drawString(I18n.format("selectServer.hiddenAddress", new Object[0]), a2 + 32 + 3, a3 + 12 + 11, 0x303030);
            return;
        }
        a9.mc.standardGalacticFontRenderer.drawString(a9.field_148291_b.getServerMotd(), a2 + 32 + 3, a3 + 12 + 11, 0x303030);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
    }

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    /*
     * WARNING - void declaration
     */
    public ServerListEntryLanDetected(GuiMultiplayer guiMultiplayer, LanServerDetector$LanServer lanServerDetector$LanServer) {
        void a;
        ServerListEntryLanDetected a2;
        ServerListEntryLanDetected serverListEntryLanDetected = a2;
        a2.field_148290_d = 0L;
        serverListEntryLanDetected.field_148292_c = a;
        serverListEntryLanDetected.field_148291_b = lanServerDetector$LanServer;
        serverListEntryLanDetected.mc = Minecraft.getMinecraft();
    }

    public LanServerDetector$LanServer getLanServer() {
        ServerListEntryLanDetected a;
        return a.field_148291_b;
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        ServerListEntryLanDetected a7;
        a7.field_148292_c.selectServer(a);
        if (Minecraft.getSystemTime() - a7.field_148290_d < 250L) {
            a7.field_148292_c.refreshServerList();
        }
        a7.field_148290_d = Minecraft.getSystemTime();
        return false;
    }
}


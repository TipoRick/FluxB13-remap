/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.broadcast.IngestServer
 */
package net.minecraft.client.gui.stream;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.stream.GuiIngestServers;
import net.minecraft.client.stream.IngestServerTester;
import net.minecraft.util.EnumChatFormatting;
import tv.twitch.broadcast.IngestServer;

public class GuiIngestServers$ServerList
extends GuiSlot {
    public final GuiIngestServers field_152435_k;

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiIngestServers$ServerList guiIngestServers$ServerList;
        int n;
        String a7;
        String a8;
        String a9;
        IngestServer a10;
        GuiIngestServers$ServerList a11;
        block7: {
            block9: {
                block5: {
                    block8: {
                        IngestServerTester a12;
                        block6: {
                            GuiIngestServers$ServerList guiIngestServers$ServerList2 = a11;
                            a10 = guiIngestServers$ServerList2.mc.getTwitchStream().func_152925_v()[a];
                            a9 = a10.serverUrl.replaceAll("\\{stream_key\\}", "");
                            a8 = (int)a10.bitrateKbps + " kbps";
                            a7 = null;
                            a12 = guiIngestServers$ServerList2.mc.getTwitchStream().func_152932_y();
                            if (a12 == null) break block5;
                            if (a10 != a12.func_153040_c()) break block6;
                            a9 = (Object)((Object)EnumChatFormatting.BLUE) + a9;
                            a8 = (int)(a12.func_153030_h() * 100.0f) + "%";
                            n = a2;
                            break block7;
                        }
                        if (a >= a12.func_153028_p()) break block8;
                        if (a10.bitrateKbps != 0.0f) break block9;
                        a8 = (Object)((Object)EnumChatFormatting.RED) + "Down!";
                        n = a2;
                        break block7;
                    }
                    a8 = (Object)((Object)EnumChatFormatting.STRIKETHROUGH) + "1234" + (Object)((Object)EnumChatFormatting.BOLD) + " kbps";
                    n = a2;
                    break block7;
                }
                if (a10.bitrateKbps == 0.0f) {
                    a8 = (Object)((Object)EnumChatFormatting.RED) + "Down!";
                }
            }
            n = a2;
        }
        a2 = n - 15;
        if (a11.isSelected(a)) {
            a7 = (Object)((Object)EnumChatFormatting.BLACK) + "(Preferred)";
            guiIngestServers$ServerList = a11;
        } else {
            if (a10.defaultServer) {
                a7 = (Object)((Object)EnumChatFormatting.BLUE) + "(Default)";
            }
            guiIngestServers$ServerList = a11;
        }
        guiIngestServers$ServerList.field_152435_k.drawString(GuiIngestServers.access$100(a11.field_152435_k), a10.serverName, a2 + 2, a3 + 5, 0xFFFFFF);
        GuiIngestServers$ServerList guiIngestServers$ServerList3 = a11;
        a11.field_152435_k.drawString(GuiIngestServers.access$700(guiIngestServers$ServerList3.field_152435_k), a9, a2 + 2, a3 + GuiIngestServers.access$600((GuiIngestServers)a11.field_152435_k).FONT_HEIGHT + 5 + 3, 0x303030);
        String string = a8;
        guiIngestServers$ServerList3.field_152435_k.drawString(GuiIngestServers.access$400(a11.field_152435_k), string, a11.getScrollBarX() - 5 - GuiIngestServers.access$300(a11.field_152435_k).getStringWidth(string), a3 + 5, 0x808080);
        if (a7 != null) {
            GuiIngestServers$ServerList guiIngestServers$ServerList4 = a11;
            String string2 = a7;
            guiIngestServers$ServerList4.field_152435_k.drawString(GuiIngestServers.access$500(guiIngestServers$ServerList4.field_152435_k), string2, a11.getScrollBarX() - 5 - GuiIngestServers.access$200(a11.field_152435_k).getStringWidth(string2), a3 + 5 + 3 + GuiIngestServers.access$000((GuiIngestServers)a11.field_152435_k).FONT_HEIGHT, 0x808080);
        }
    }

    @Override
    public int getSize() {
        GuiIngestServers$ServerList a;
        return a.mc.getTwitchStream().func_152925_v().length;
    }

    @Override
    public boolean isSelected(int a) {
        GuiIngestServers$ServerList a2;
        return a2.mc.getTwitchStream().func_152925_v()[a].serverUrl.equals(a2.mc.gameSettings.text2);
    }

    /*
     * WARNING - void declaration
     */
    public GuiIngestServers$ServerList(GuiIngestServers guiIngestServers, Minecraft minecraft) {
        void a;
        void a2;
        GuiIngestServers$ServerList a3;
        GuiIngestServers$ServerList guiIngestServers$ServerList = a3;
        a3.field_152435_k = a2;
        super((Minecraft)a, a3.field_152435_k.eventButton, a2.width, 32, a2.width - 35, (int)((double)a.standardGalacticFontRenderer.FONT_HEIGHT * 3.5));
        guiIngestServers$ServerList.setEnabled(false);
    }

    @Override
    public void drawBackground() {
    }

    @Override
    public int getScrollBarX() {
        GuiIngestServers$ServerList a;
        return super.getAmountScrolled() + 15;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void elementClicked(int n, boolean bl, int n2, int n3) {
        void a;
        GuiIngestServers$ServerList a2;
        GuiIngestServers$ServerList guiIngestServers$ServerList = a2;
        this.mc.gameSettings.text2 = guiIngestServers$ServerList.mc.getTwitchStream().func_152925_v()[a].serverUrl;
        guiIngestServers$ServerList.mc.gameSettings.loadOptions();
    }
}


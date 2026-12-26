/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufInputStream
 *  io.netty.buffer.Unpooled
 *  io.netty.handler.codec.base64.Base64
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ServerListEntryNormal$1;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ServerListEntryNormal
implements GuiListExtended$IGuiListEntry {
    private static final ResourceLocation UNKNOWN_SERVER;
    private static final Logger logger;
    private final Minecraft mc;
    private final GuiMultiplayer field_148303_c;
    private static final ResourceLocation SERVER_SELECTION_BUTTONS;
    private long field_148298_f;
    private static final ThreadPoolExecutor field_148302_b;
    private DynamicTexture field_148305_h;
    private final ServerData field_148301_e;
    private String field_148299_g;
    private final ResourceLocation field_148306_i;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void prepareServerIcon() {
        BufferedImage a;
        ServerListEntryNormal a2;
        if (a2.field_148301_e.getBase64EncodedIconData() == null) {
            a2.mc.getTextureManager().bindTexture(a2.field_148306_i);
            a2.field_148305_h = null;
            return;
        }
        ByteBuf a3 = Unpooled.copiedBuffer((CharSequence)a2.field_148301_e.getBase64EncodedIconData(), (Charset)Charsets.UTF_8);
        ByteBuf a4 = Base64.decode((ByteBuf)a3);
        try {
            a = TextureUtil.readBufferedImage((InputStream)new ByteBufInputStream(a4));
            Validate.validState((a.getWidth() == 64 ? (char)'\u0001' : '\u0000') != '\u0000', (String)"Must be 64 pixels wide", (Object[])new Object[0]);
            Validate.validState((a.getHeight() == 64 ? (char)'\u0001' : '\u0000') != '\u0000', (String)"Must be 64 pixels high", (Object[])new Object[0]);
        }
        catch (Throwable a5) {
            logger.error(new StringBuilder().insert(0, "Invalid icon for server ").append(a2.field_148301_e.serverIcon).append(" (").append(a2.field_148301_e.gameVersion).append(")").toString(), a5);
            a2.field_148301_e.setBase64EncodedIconData(null);
            return;
        }
        finally {
            a3.release();
            a4.release();
        }
        if (a2.field_148305_h == null) {
            a2.field_148305_h = new DynamicTexture(a.getWidth(), a.getHeight());
            ServerListEntryNormal serverListEntryNormal = a2;
            a2.mc.getTextureManager().loadTexture(serverListEntryNormal.field_148306_i, serverListEntryNormal.field_148305_h);
        }
        a.getRGB(0, 0, a.getWidth(), a.getHeight(), a2.field_148305_h.getTextureData(), 0, a.getWidth());
        a2.field_148305_h.updateDynamicTexture();
    }

    public static ServerData access$000(ServerListEntryNormal a) {
        return a.field_148301_e;
    }

    static {
        logger = LogManager.getLogger();
        field_148302_b = new ScheduledThreadPoolExecutor(5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build());
        UNKNOWN_SERVER = new ResourceLocation("textures/misc/unknown_server.png");
        SERVER_SELECTION_BUTTONS = new ResourceLocation("textures/gui/server_selection.png");
    }

    /*
     * WARNING - void declaration
     */
    public void func_178012_a(int n, int n2, ResourceLocation resourceLocation) {
        void a;
        void a2;
        ServerListEntryNormal a3;
        a3.mc.getTextureManager().deleteTexture((ResourceLocation)a2);
        GlStateManager.enableFog();
        Gui.drawModalRectWithCustomSizedTexture(n, (int)a, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
        GlStateManager.<clinit>();
    }

    public ServerListEntryNormal(GuiMultiplayer a, ServerData a2) {
        ServerListEntryNormal a3;
        ServerListEntryNormal serverListEntryNormal = a3;
        serverListEntryNormal.field_148303_c = a;
        serverListEntryNormal.field_148301_e = a2;
        a3.mc = Minecraft.getMinecraft();
        ServerListEntryNormal serverListEntryNormal2 = a3;
        serverListEntryNormal2.field_148306_i = new ResourceLocation(new StringBuilder().insert(0, "servers/").append(a2.gameVersion).append("/icon").toString());
        a3.field_148305_h = (DynamicTexture)a3.mc.getTextureManager().getTexture(a3.field_148306_i);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
    }

    private boolean func_178013_b() {
        return true;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawEntry(int a, int a, int a, int a, int a, int a, int a, boolean a) {
        block34: {
            if (!a.field_148301_e.field_78841_f) {
                v0 = a;
                v0.field_148301_e.field_78841_f = true;
                v0.field_148301_e.pingToServer = -2L;
                v0.field_148301_e.populationInfo = "";
                v0.field_148301_e.serverMOTD = "";
                ServerListEntryNormal.field_148302_b.submit(new ServerListEntryNormal$1(a));
            }
            a = a.field_148301_e.version > 47;
            a = a.field_148301_e.version < 47;
            a = a || a;
            a.mc.standardGalacticFontRenderer.drawString(a.field_148301_e.serverIcon, a + 32 + 3, a + 1, 0xFFFFFF);
            a = a.mc.standardGalacticFontRenderer.listFormattedStringToWidth(a.field_148301_e.populationInfo, a - 32 - 2);
            var13_13 = false;
            v1 = a;
            while (true) {
                if (v1 >= Math.min(a.size(), 2)) break;
                a.mc.standardGalacticFontRenderer.drawString((String)a.get((int)(++a)), a + 32 + 3, a + 12 + a.mc.standardGalacticFontRenderer.FONT_HEIGHT * a, 0x808080);
                v1 = a;
            }
            a = a != false ? (Object)EnumChatFormatting.UNDERLINE + a.field_148301_e.serverName : a.field_148301_e.serverMOTD;
            v2 = a;
            a = v2.mc.standardGalacticFontRenderer.getStringWidth(a);
            v2.mc.standardGalacticFontRenderer.drawString(a, a + a - a - 15 - 2, a + 1, 0x808080);
            a = 0;
            var16_17 = null;
            if (a) {
                a = 5;
                a = a != false ? "Client out of date!" : "Server out of date!";
                a = a.field_148301_e.playerList;
            } else if (a.field_148301_e.field_78841_f && a.field_148301_e.pingToServer != -2L) {
                if (a.field_148301_e.pingToServer < 0L) {
                    a = 5;
                    v3 = a;
                } else if (a.field_148301_e.pingToServer < 150L) {
                    a = 0;
                    v3 = a;
                } else if (a.field_148301_e.pingToServer < 300L) {
                    a = 1;
                    v3 = a;
                } else if (a.field_148301_e.pingToServer < 600L) {
                    a = 2;
                    v3 = a;
                } else if (a.field_148301_e.pingToServer < 1000L) {
                    a = 3;
                    v3 = a;
                } else {
                    a = 4;
                    v3 = a;
                }
                if (v3.field_148301_e.pingToServer < 0L) {
                    a = "(no connection)";
                } else {
                    a = a.field_148301_e.pingToServer + "ms";
                    a = a.field_148301_e.playerList;
                }
            } else {
                a = 1;
                a = (int)(Minecraft.getSystemTime() / 100L + (long)(a * 2) & 7L);
                if (a > 4) {
                    a = 8 - a;
                }
                a = "Pinging...";
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            v4 = a;
            v4.mc.getTextureManager().deleteTexture(Gui.optionsBackground);
            Gui.drawModalRectWithCustomSizedTexture(a + a - 15, a, a * 10, 176 + a * 8, 10, 8, 256.0f, 256.0f);
            if (v4.field_148301_e.getBase64EncodedIconData() != null && !a.field_148301_e.getBase64EncodedIconData().equals(a.field_148299_g)) {
                v5 = a;
                v5.field_148299_g = v5.field_148301_e.getBase64EncodedIconData();
                v5.prepareServerIcon();
                v5.field_148303_c.getServerList().saveServerList();
            }
            v6 = a;
            if (a.field_148305_h != null) {
                v6.func_178012_a(a, a, a.field_148306_i);
                v7 = a;
            } else {
                v6.func_178012_a(a, a, ServerListEntryNormal.UNKNOWN_SERVER);
                v7 = a;
            }
            a = v7 - a;
            a = a - a;
            if (a < a - 15) ** GOTO lbl-1000
            if (a > a - 5 || a < 0) ** GOTO lbl-1000
            if (a <= 8) {
                v8 = a;
                v9 = v8;
                v8.field_148303_c.setHoveringText(a);
            } else lbl-1000:
            // 3 sources

            {
                if (a >= a - a - 15 - 2) {
                    if (a <= a - 15 - 2 && a >= 0) {
                        if (a <= 8) {
                            a.field_148303_c.setHoveringText(a);
                        }
                    }
                }
                v9 = a;
            }
            if (!v9.mc.gameSettings.flag21 && !a) break block34;
            v10 = a;
            v10.mc.getTextureManager().deleteTexture(ServerListEntryNormal.SERVER_SELECTION_BUTTONS);
            v11 = a;
            Gui.drawRect(v11, a, v11 + 32, a + 32, -1601138544);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            a = a - a;
            a = a - a;
            if (!v10.func_178013_b()) ** GOTO lbl202
            if (a >= 32) ** GOTO lbl-1000
            if (a > 16) {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 0.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                v12 = a;
            } else lbl-1000:
            // 2 sources

            {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 0.0f, 0.0f, 32, 32, 256.0f, 256.0f);
lbl202:
                // 2 sources

                v12 = a;
            }
            if (!v12.field_148303_c.func_175394_b(a, a)) ** GOTO lbl218
            if (a >= 16) ** GOTO lbl-1000
            if (a < 16) {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 96.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                v13 = a;
            } else lbl-1000:
            // 2 sources

            {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 96.0f, 0.0f, 32, 32, 256.0f, 256.0f);
lbl218:
                // 2 sources

                v13 = a;
            }
            if (v13.field_148303_c.func_175392_a(a, a)) {
                if (a < 16) {
                    if (a > 16) {
                        Gui.drawModalRectWithCustomSizedTexture(a, a, 64.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                        return;
                    }
                }
                Gui.drawModalRectWithCustomSizedTexture(a, a, 64.0f, 0.0f, 32, 32, 256.0f, 256.0f);
            }
        }
    }

    public static GuiMultiplayer access$100(ServerListEntryNormal a) {
        return a.field_148303_c;
    }

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    public ServerData getServerData() {
        ServerListEntryNormal a;
        return a.field_148301_e;
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        ServerListEntryNormal a7;
        if (a5 <= 32) {
            if (a5 < 32) {
                if (a5 > 16 && a7.func_178013_b()) {
                    ServerListEntryNormal serverListEntryNormal = a7;
                    serverListEntryNormal.field_148303_c.selectServer(a);
                    serverListEntryNormal.field_148303_c.refreshServerList();
                    return true;
                }
            }
            if (a5 < 16) {
                if (a6 < 16 && a7.field_148303_c.func_175394_b(a7, a)) {
                    a7.field_148303_c.func_175391_a(a7, a, GuiScreen.doesGuiPauseGame());
                    return true;
                }
            }
            if (a5 < 16) {
                if (a6 > 16 && a7.field_148303_c.func_175392_a(a7, a)) {
                    a7.field_148303_c.func_175393_b(a7, a, GuiScreen.doesGuiPauseGame());
                    return true;
                }
            }
        }
        a7.field_148303_c.selectServer(a);
        if (Minecraft.getSystemTime() - a7.field_148298_f < 250L) {
            a7.field_148303_c.refreshServerList();
        }
        a7.field_148298_f = Minecraft.getSystemTime();
        return false;
    }
}


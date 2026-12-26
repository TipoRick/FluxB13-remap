/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.stream;

import java.io.IOException;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.stream.GuiIngestServers$ServerList;
import net.minecraft.client.resources.I18n;

public class GuiIngestServers
extends GuiScreen {
    private final GuiScreen field_152309_a;
    private GuiIngestServers$ServerList field_152311_g;
    private String field_152310_f;

    @Override
    public void initGui() throws IOException {
        GuiIngestServers a;
        GuiIngestServers guiIngestServers = a;
        super.handleKeyboardInput();
        guiIngestServers.field_152311_g.bindAmountScrolled();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiIngestServers a4;
        GuiIngestServers guiIngestServers = a4;
        GuiIngestServers guiIngestServers2 = a4;
        guiIngestServers2();
        guiIngestServers2.field_152311_g.drawScreen((int)a3, (int)a2, (float)a);
        GuiIngestServers guiIngestServers3 = a4;
        guiIngestServers.drawCenteredString(guiIngestServers.fontRendererObj, guiIngestServers3.field_152310_f, guiIngestServers3.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    public static FontRenderer access$000(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$100(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    @Override
    public void handleMouseInput() {
        GuiIngestServers a;
        if (a.mc.getTwitchStream().func_152929_G()) {
            a.mc.getTwitchStream().func_152932_y().func_153041_j();
        }
    }

    public static FontRenderer access$200(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    public GuiIngestServers(GuiScreen guiScreen) {
        GuiIngestServers a;
        a.field_152309_a = guiScreen;
    }

    public static FontRenderer access$300(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$400(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    @Override
    public void onGuiClosed() {
        GuiIngestServers a;
        a.field_152310_f = I18n.format("options.stream.ingest.title", new Object[0]);
        GuiIngestServers guiIngestServers = a;
        a.field_152311_g = new GuiIngestServers$ServerList(guiIngestServers, guiIngestServers.mc);
        if (!a.mc.getTwitchStream().func_152929_G()) {
            a.mc.getTwitchStream().func_152930_t();
        }
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 155, a.width - 24 - 6, 150, 20, I18n.format("gui.done", new Object[0])));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 + 5, a.width - 24 - 6, 150, 20, I18n.format("options.stream.ingest.reset", new Object[0])));
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiIngestServers a2;
            if (a.width == 1) {
                GuiIngestServers guiIngestServers = a2;
                guiIngestServers.mc.displayGuiScreen(guiIngestServers.field_152309_a);
                return;
            }
            a2.mc.gameSettings.text2 = "";
            a2.mc.gameSettings.loadOptions();
        }
    }

    public static FontRenderer access$500(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$600(GuiIngestServers a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$700(GuiIngestServers a) {
        return a.fontRendererObj;
    }
}


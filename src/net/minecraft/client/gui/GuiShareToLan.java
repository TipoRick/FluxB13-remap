/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldSettings$GameType;

public class GuiShareToLan
extends GuiScreen {
    private String field_146599_h;
    private GuiButton field_146596_f;
    private boolean field_146600_i;
    private GuiButton field_146597_g;
    private final GuiScreen field_146598_a;

    @Override
    public void initGui() {
        GuiShareToLan a;
        GuiShareToLan guiShareToLan = a;
        guiShareToLan.buttonList.clear();
        guiShareToLan.buttonList.add(new GuiButton(101, a.eventButton / 2 - 155, a.width - 28, 150, 20, I18n.format("lanServer.start", new Object[0])));
        a.buttonList.add(new GuiButton(102, a.eventButton / 2 + 5, a.width - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        a.field_146597_g = new GuiButton(104, a.eventButton / 2 - 155, 100, 150, 20, I18n.format("selectWorld.gameMode", new Object[0]));
        a.buttonList.add(a.field_146597_g);
        a.field_146596_f = new GuiButton(103, a.eventButton / 2 + 5, 100, 150, 20, I18n.format("selectWorld.allowCommands", new Object[0]));
        a.buttonList.add(a.field_146596_f);
        a.func_146595_g();
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiShareToLan a4;
        GuiShareToLan guiShareToLan = a4;
        guiShareToLan();
        guiShareToLan.drawCenteredString(guiShareToLan.fontRendererObj, I18n.format("lanServer.title", new Object[0]), a4.eventButton / 2, 50, 0xFFFFFF);
        GuiShareToLan guiShareToLan2 = a4;
        guiShareToLan2.drawCenteredString(guiShareToLan2.fontRendererObj, I18n.format("lanServer.otherPlayers", new Object[0]), a4.eventButton / 2, 82, 0xFFFFFF);
        super.drawScreen(a, a2, a3);
    }

    private void func_146595_g() {
        GuiShareToLan a;
        a.field_146597_g.displayString = I18n.format("selectWorld.gameMode", new Object[0]) + " " + I18n.format(new StringBuilder().insert(0, "selectWorld.gameMode.").append(a.field_146599_h).toString(), new Object[0]);
        a.field_146596_f.displayString = I18n.format("selectWorld.allowCommands", new Object[0]) + " ";
        if (a.field_146600_i) {
            a.field_146596_f.displayString = new StringBuilder().insert(0, a.field_146596_f.displayString).append(I18n.format("options.on", new Object[0])).toString();
            return;
        }
        a.field_146596_f.displayString = new StringBuilder().insert(0, a.field_146596_f.displayString).append(I18n.format("options.off", new Object[0])).toString();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiShareToLan a2;
        if (a.width == 102) {
            GuiShareToLan guiShareToLan = a2;
            guiShareToLan.mc.displayGuiScreen(guiShareToLan.field_146598_a);
            return;
        }
        if (a.width == 104) {
            GuiShareToLan guiShareToLan;
            if (a2.field_146599_h.equals("spectator")) {
                guiShareToLan = a2;
                a2.field_146599_h = "creative";
            } else if (a2.field_146599_h.equals("creative")) {
                a2.field_146599_h = "adventure";
                guiShareToLan = a2;
            } else {
                GuiShareToLan guiShareToLan2 = a2;
                if (a2.field_146599_h.equals("adventure")) {
                    guiShareToLan2.field_146599_h = "survival";
                    guiShareToLan = a2;
                } else {
                    guiShareToLan2.field_146599_h = "spectator";
                    guiShareToLan = a2;
                }
            }
            guiShareToLan.func_146595_g();
            return;
        }
        if (a.width == 103) {
            a2.field_146600_i = !a2.field_146600_i;
            a2.func_146595_g();
            return;
        }
        if (a.width == 101) {
            GuiShareToLan guiShareToLan;
            ChatComponentStyle a3;
            a2.mc.displayGuiScreen(null);
            String a4 = a2.mc.getIntegratedServer().shareToLAN(WorldSettings$GameType.getByName(a2.field_146599_h), a2.field_146600_i);
            if (a4 != null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                a3 = new ChatComponentTranslation("commands.publish.started", objectArray);
                guiShareToLan = a2;
            } else {
                a3 = new ChatComponentText("commands.publish.failed");
                guiShareToLan = a2;
            }
            guiShareToLan.mc.ingameGUI.getChatGUI().printChatMessage(a3);
        }
    }

    public GuiShareToLan(GuiScreen guiScreen) {
        GuiShareToLan a;
        GuiShareToLan guiShareToLan = a;
        guiShareToLan.field_146599_h = "survival";
        guiShareToLan.field_146598_a = guiScreen;
    }
}


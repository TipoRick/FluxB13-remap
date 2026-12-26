/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class GuiCommandBlock
extends GuiScreen {
    private GuiTextField commandTextField;
    private GuiTextField previousOutputTextField;
    private GuiButton doneBtn;
    private final CommandBlockLogic localCommandBlock;
    private GuiButton cancelBtn;
    private GuiButton field_175390_s;
    private boolean field_175389_t;
    private static final Logger field_146488_a = LogManager.getLogger();

    @Override
    public void updateScreen() {
        GuiCommandBlock a;
        a.previousOutputTextField.setCursorPositionEnd();
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiCommandBlock a4;
        GuiCommandBlock guiCommandBlock = a4;
        super.mouseClicked(a, a2, a3);
        guiCommandBlock.previousOutputTextField.mouseClicked(a, a2, a3);
        guiCommandBlock.commandTextField.mouseClicked(a, a2, a3);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiCommandBlock a4;
        GuiCommandBlock guiCommandBlock = a4;
        guiCommandBlock();
        guiCommandBlock.drawCenteredString(guiCommandBlock.fontRendererObj, I18n.format("advMode.setCommand", new Object[0]), a4.eventButton / 2, 20, 0xFFFFFF);
        GuiCommandBlock guiCommandBlock2 = a4;
        guiCommandBlock2.drawString(guiCommandBlock2.fontRendererObj, I18n.format("advMode.command", new Object[0]), a4.eventButton / 2 - 150, 37, 0xA0A0A0);
        GuiCommandBlock guiCommandBlock3 = a4;
        guiCommandBlock3.previousOutputTextField.drawTextBox();
        int a5 = 75;
        int a6 = 0;
        guiCommandBlock3.drawString(guiCommandBlock3.fontRendererObj, I18n.format("advMode.nearestPlayer", new Object[0]), a4.eventButton / 2 - 150, a5 + a6++ * a4.fontRendererObj.FONT_HEIGHT, 0xA0A0A0);
        GuiCommandBlock guiCommandBlock4 = a4;
        guiCommandBlock4.drawString(guiCommandBlock4.fontRendererObj, I18n.format("advMode.randomPlayer", new Object[0]), a4.eventButton / 2 - 150, a5 + a6++ * a4.fontRendererObj.FONT_HEIGHT, 0xA0A0A0);
        GuiCommandBlock guiCommandBlock5 = a4;
        guiCommandBlock5.drawString(guiCommandBlock5.fontRendererObj, I18n.format("advMode.allPlayers", new Object[0]), a4.eventButton / 2 - 150, a5 + a6++ * a4.fontRendererObj.FONT_HEIGHT, 0xA0A0A0);
        GuiCommandBlock guiCommandBlock6 = a4;
        guiCommandBlock6.drawString(guiCommandBlock6.fontRendererObj, I18n.format("advMode.allEntities", new Object[0]), a4.eventButton / 2 - 150, a5 + a6++ * a4.fontRendererObj.FONT_HEIGHT, 0xA0A0A0);
        GuiCommandBlock guiCommandBlock7 = a4;
        GuiCommandBlock guiCommandBlock8 = a4;
        guiCommandBlock8.drawString(guiCommandBlock7.fontRendererObj, "", guiCommandBlock8.eventButton / 2 - 150, a5 + a6++ * a4.fontRendererObj.FONT_HEIGHT, 0xA0A0A0);
        if (guiCommandBlock7.commandTextField.getText().length() > 0) {
            a5 = a5 + a6 * a4.fontRendererObj.FONT_HEIGHT + 16;
            GuiCommandBlock guiCommandBlock9 = a4;
            guiCommandBlock9.drawString(guiCommandBlock9.fontRendererObj, I18n.format("advMode.previousOutput", new Object[0]), a4.eventButton / 2 - 150, a5, 0xA0A0A0);
            a4.commandTextField.drawTextBox();
        }
        super.drawScreen(a, a2, a3);
    }

    @Override
    public void initGui() {
        GuiCommandBlock a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiCommandBlock guiCommandBlock = a;
        guiCommandBlock.buttonList.clear();
        a.field_175390_s = new GuiButton(0, a.eventButton / 2 - 4 - 150, a.width / 4 + 120 + 12, 150, 20, I18n.format("gui.done", new Object[0]));
        guiCommandBlock.buttonList.add(a.field_175390_s);
        a.doneBtn = new GuiButton(1, a.eventButton / 2 + 4, a.width / 4 + 120 + 12, 150, 20, I18n.format("gui.cancel", new Object[0]));
        a.buttonList.add(a.doneBtn);
        a.cancelBtn = new GuiButton(4, a.eventButton / 2 + 150 - 20, 150, 20, 20, "O");
        a.buttonList.add(a.cancelBtn);
        GuiCommandBlock guiCommandBlock2 = a;
        GuiCommandBlock guiCommandBlock3 = a;
        guiCommandBlock2.previousOutputTextField = new GuiTextField(2, guiCommandBlock3.fontRendererObj, guiCommandBlock3.eventButton / 2 - 150, 50, 300, 20);
        a.previousOutputTextField.moveCursorBy(Short.MAX_VALUE);
        guiCommandBlock2.previousOutputTextField.setVisible(true);
        guiCommandBlock2.previousOutputTextField.writeText(a.localCommandBlock.getCommand());
        GuiCommandBlock guiCommandBlock4 = a;
        GuiCommandBlock guiCommandBlock5 = a;
        guiCommandBlock2.commandTextField = new GuiTextField(3, guiCommandBlock5.fontRendererObj, guiCommandBlock5.eventButton / 2 - 150, 150, 276, 20);
        guiCommandBlock2.commandTextField.moveCursorBy(Short.MAX_VALUE);
        guiCommandBlock2.commandTextField.setEnableBackgroundDrawing(false);
        guiCommandBlock2.commandTextField.writeText("-");
        guiCommandBlock2.field_175389_t = guiCommandBlock2.localCommandBlock.sendCommandFeedback();
        guiCommandBlock2.func_175388_a();
        a.field_175390_s.enabled = a.previousOutputTextField.getText().trim().length() > 0;
    }

    public GuiCommandBlock(CommandBlockLogic commandBlockLogic) {
        GuiCommandBlock a;
        a.localCommandBlock = commandBlockLogic;
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    private void func_175388_a() {
        GuiCommandBlock a;
        if (a.localCommandBlock.sendCommandFeedback()) {
            a.cancelBtn.displayString = "O";
            if (a.localCommandBlock.getDisplayName() != null) {
                GuiCommandBlock guiCommandBlock = a;
                guiCommandBlock.commandTextField.writeText(guiCommandBlock.localCommandBlock.getDisplayName().getFormattedText());
                return;
            }
        } else {
            a.cancelBtn.displayString = "X";
            a.commandTextField.writeText("-");
        }
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiCommandBlock a2;
            if (a.width == 1) {
                GuiCommandBlock guiCommandBlock = a2;
                a2.localCommandBlock.setTrackOutput(guiCommandBlock.field_175389_t);
                ((Minecraft)((Object)guiCommandBlock.doneBtn)).displayGuiScreen(null);
                return;
            }
            if (a.width == 0) {
                PacketBuffer a3 = new PacketBuffer(Unpooled.buffer());
                GuiCommandBlock guiCommandBlock = a2;
                a3.writeByte(a2.localCommandBlock.getSuccessCount());
                a2.localCommandBlock.func_145757_a(a3);
                a3.writeString(guiCommandBlock.previousOutputTextField.getText());
                a3.writeBoolean(a2.localCommandBlock.sendCommandFeedback());
                ((Minecraft)((Object)a2.doneBtn)).getNetHandler().addToSendQueue(new C17PacketCustomPayload("MC|AdvCdm", a3));
                if (!guiCommandBlock.localCommandBlock.sendCommandFeedback()) {
                    a2.localCommandBlock.setLastOutput(null);
                }
                ((Minecraft)((Object)a2.doneBtn)).displayGuiScreen(null);
                return;
            }
            if (a.width == 4) {
                GuiCommandBlock guiCommandBlock = a2;
                guiCommandBlock.localCommandBlock.setTrackOutput(!guiCommandBlock.localCommandBlock.sendCommandFeedback());
                a2.func_175388_a();
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void keyTyped(char c, int n) throws IOException {
        void a;
        void a2;
        GuiCommandBlock a3;
        this.previousOutputTextField.textboxKeyTyped(c, n);
        a3.commandTextField.textboxKeyTyped((char)a2, (int)a);
        a3.field_175390_s.enabled = a3.previousOutputTextField.getText().trim().length() > 0;
        if (a != 28) {
            if (a != 156) {
                if (a != true) return;
                GuiCommandBlock guiCommandBlock = a3;
                guiCommandBlock.actionPerformed(guiCommandBlock.doneBtn);
                return;
            }
        }
        GuiCommandBlock guiCommandBlock = a3;
        guiCommandBlock.actionPerformed(guiCommandBlock.field_175390_s);
    }
}


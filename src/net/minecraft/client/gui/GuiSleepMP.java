/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;

public class GuiSleepMP
extends GuiChat {
    public GuiSleepMP() {
        GuiSleepMP a;
        GuiSleepMP guiSleepMP = a;
        guiSleepMP.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width - 40, I18n.format("multiplayer.stopSleeping", new Object[0])));
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        String a3;
        GuiSleepMP a4;
        if (a2 == 1) {
            a4.initGui();
            return;
        }
        if (a2 != 28) {
            if (a2 != 156) {
                super.keyTyped(a, a2);
                return;
            }
        }
        if (!(a3 = a4.inputField.getText().trim()).isEmpty()) {
            a4.playerNamesFound.thePlayer.sendChatMessage(a3);
        }
        GuiSleepMP guiSleepMP = a4;
        guiSleepMP.inputField.writeText("");
        guiSleepMP.playerNamesFound.ingameGUI.getChatGUI().refreshChat();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    private void initGui() {
        void a;
        GuiSleepMP a2;
        NetHandlerPlayClient netHandlerPlayClient = a2.playerNamesFound.thePlayer.sendQueue;
        a.addToSendQueue(new C0BPacketEntityAction(a2.playerNamesFound.thePlayer, C0BPacketEntityAction$Action.OPEN_INVENTORY));
    }

    public void wakeFromSleep() {
        GuiSleepMP a;
        super.autocompletePlayerNames();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiSleepMP a2;
        if (a.width == 1) {
            a2.initGui();
            return;
        }
        super.actionPerformed(a);
    }
}


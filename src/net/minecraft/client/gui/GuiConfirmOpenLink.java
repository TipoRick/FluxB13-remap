/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;

public class GuiConfirmOpenLink
extends GuiYesNo {
    private final String openLinkWarning;
    private final String copyLinkButtonText;
    private final String linkText;
    private boolean showSecurityWarning;

    @Override
    public void initGui() {
        GuiConfirmOpenLink a;
        GuiConfirmOpenLink.sendChatMessage(a.openLinkWarning);
    }

    public GuiConfirmOpenLink(GuiYesNoCallback a, String a2, int a3, boolean a4) {
        super(a, I18n.format(a4 ? "chat.link.confirmTrusted" : "chat.link.confirm", new Object[0]), a2, a3);
        GuiConfirmOpenLink a5;
        GuiConfirmOpenLink guiConfirmOpenLink = a5;
        guiConfirmOpenLink.showSecurityWarning = true;
        guiConfirmOpenLink.messageLine1 = I18n.format(a4 ? "chat.link.open" : "gui.yes", new Object[0]);
        a5.confirmButtonText = I18n.format(a4 ? "gui.cancel" : "gui.no", new Object[0]);
        a5.linkText = I18n.format("chat.copy", new Object[0]);
        a5.copyLinkButtonText = I18n.format("chat.link.warning", new Object[0]);
        a5.openLinkWarning = a2;
    }

    public void copyLinkToClipboard() {
        GuiConfirmOpenLink a;
        GuiConfirmOpenLink guiConfirmOpenLink = a;
        super.updateScreen();
        guiConfirmOpenLink.buttonList.clear();
        guiConfirmOpenLink.buttonList.add(new GuiButton(0, a.eventButton / 2 - 50 - 105, a.width / 6 + 96, 100, 20, a.messageLine1));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 - 50, a.width / 6 + 96, 100, 20, a.linkText));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 50 + 105, a.width / 6 + 96, 100, 20, a.confirmButtonText));
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiConfirmOpenLink guiConfirmOpenLink;
        boolean bl;
        GuiConfirmOpenLink a2;
        if (a.width == 2) {
            a2.initGui();
        }
        String string = a2.copyLinkButtonText;
        if (a.width == 0) {
            bl = true;
            guiConfirmOpenLink = a2;
        } else {
            bl = false;
            guiConfirmOpenLink = a2;
        }
        string.confirmClicked(bl, (int)guiConfirmOpenLink.openLinkWarning);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiConfirmOpenLink a4;
        GuiConfirmOpenLink guiConfirmOpenLink = a4;
        super.drawScreen(a, a2, a3);
        if (guiConfirmOpenLink.showSecurityWarning) {
            GuiConfirmOpenLink guiConfirmOpenLink2 = a4;
            GuiConfirmOpenLink guiConfirmOpenLink3 = a4;
            guiConfirmOpenLink3.drawCenteredString(guiConfirmOpenLink2.fontRendererObj, guiConfirmOpenLink2.copyLinkButtonText, guiConfirmOpenLink3.eventButton / 2, 110, 0xFFCCCC);
        }
    }

    public void disableSecurityWarning() {
        a.showSecurityWarning = false;
    }
}


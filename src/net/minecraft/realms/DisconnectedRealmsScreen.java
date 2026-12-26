/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import java.util.Iterator;
import java.util.List;
import net.minecraft.realms.Realms;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsScreen;
import net.minecraft.util.IChatComponent;

public class DisconnectedRealmsScreen
extends RealmsScreen {
    private final RealmsScreen parent;
    private String title;
    private List lines;
    private int textHeight;
    private IChatComponent reason;

    @Override
    public void init() {
        DisconnectedRealmsScreen a;
        Realms.setConnectedToRealms(false);
        DisconnectedRealmsScreen disconnectedRealmsScreen = a;
        DisconnectedRealmsScreen disconnectedRealmsScreen2 = a;
        disconnectedRealmsScreen2.init();
        DisconnectedRealmsScreen disconnectedRealmsScreen3 = a;
        disconnectedRealmsScreen2.lines = disconnectedRealmsScreen3.fontSplit(disconnectedRealmsScreen2.reason.getUnformattedTextForChat(), disconnectedRealmsScreen3.width() - 50);
        disconnectedRealmsScreen.textHeight = disconnectedRealmsScreen.lines.size() * a.fontLineHeight();
        disconnectedRealmsScreen.buttonsRemove(DisconnectedRealmsScreen.newButton(0, a.width() / 2 - 100, a.height() / 2 + a.textHeight / 2 + a.fontLineHeight(), DisconnectedRealmsScreen.getLocalizedString("gui.back")));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void render(int a, int a2, float a3) {
        DisconnectedRealmsScreen a4;
        DisconnectedRealmsScreen disconnectedRealmsScreen = a4;
        disconnectedRealmsScreen.mouseEvent();
        DisconnectedRealmsScreen disconnectedRealmsScreen2 = a4;
        disconnectedRealmsScreen2.drawCenteredString(disconnectedRealmsScreen.title, a4.width() / 2, disconnectedRealmsScreen2.height() / 2 - a4.textHeight / 2 - a4.fontLineHeight() * 2, 0xAAAAAA);
        int a5 = disconnectedRealmsScreen.height() / 2 - a4.textHeight / 2;
        if (disconnectedRealmsScreen.lines != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a4.lines.iterator();
            while (iterator2.hasNext()) {
                void a6;
                String string = (String)iterator.next();
                iterator2 = iterator;
                DisconnectedRealmsScreen disconnectedRealmsScreen3 = a4;
                disconnectedRealmsScreen3.drawCenteredString((String)a6, disconnectedRealmsScreen3.width() / 2, a5, 0xFFFFFF);
                a5 += a4.fontLineHeight();
            }
        }
        super.render(a, a2, a3);
    }

    @Override
    public void keyPressed(char a, int a2) {
        if (a2 == 1) {
            DisconnectedRealmsScreen a3;
            Realms.setScreen(a3.parent);
        }
    }

    @Override
    public void buttonClicked(RealmsButton a) {
        if (a.getWidth() == 0) {
            DisconnectedRealmsScreen a2;
            Realms.setScreen(a2.parent);
        }
    }

    /*
     * WARNING - void declaration
     */
    public DisconnectedRealmsScreen(RealmsScreen realmsScreen, String string, IChatComponent iChatComponent) {
        void a;
        void a2;
        DisconnectedRealmsScreen a3;
        DisconnectedRealmsScreen disconnectedRealmsScreen = a3;
        a3.parent = a2;
        disconnectedRealmsScreen.title = DisconnectedRealmsScreen.getLocalizedString((String)a);
        disconnectedRealmsScreen.reason = iChatComponent;
    }
}


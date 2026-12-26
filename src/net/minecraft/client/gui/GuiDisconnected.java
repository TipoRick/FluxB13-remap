/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;
import today.flux.Flux;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.misc.Class1156;
import today.flux.misc.Class1528;
import today.flux.misc.Class483;

public class GuiDisconnected
extends GuiScreen {
    private GuiButton guiButton;
    private IChatComponent message;
    private List multilineMessage;
    private final GuiScreen parentScreen;
    private int field_175353_i;
    private Class1528 class1528;
    private boolean flag;
    private String reason;
    private GuiButton guiButton2;

    private static Class483[] method289(int a) {
        return new Class483[a];
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    @Override
    public void initGui() {
        GuiDisconnected a;
        GuiDisconnected guiDisconnected = a;
        guiDisconnected.buttonList.clear();
        a.multilineMessage = guiDisconnected.fontRendererObj.listFormattedStringToWidth(a.message.getUnformattedTextForChat(), a.eventButton - 50);
        guiDisconnected.field_175353_i = guiDisconnected.multilineMessage.size() * a.fontRendererObj.FONT_HEIGHT;
        guiDisconnected.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 2 + a.field_175353_i / 2 + a.fontRendererObj.FONT_HEIGHT, I18n.format("gui.toMenu", new Object[0])));
        GuiDisconnected guiDisconnected2 = a;
        GuiDisconnected guiDisconnected3 = a;
        int a2 = guiDisconnected2.width / 2 + guiDisconnected3.field_175353_i / 2 + a.fontRendererObj.FONT_HEIGHT;
        int a3 = guiDisconnected2.eventButton / 2 - 100;
        guiDisconnected3.buttonList.add(new GuiButton(1337, a3, a2 + 24, "Reconnect"));
        a.guiButton2 = new GuiButton(1338, a3, a2 + 48, "Reconnect with a Random Alt");
        a.buttonList.add(a.guiButton2);
        a.guiButton2.enabled = AltManagerScreen.list != null && AltManagerScreen.list.size() > 0;
        if (Flux.array != null && AltManagerScreen.list.stream().filter(GuiDisconnected::method290).count() > 0L) {
            a.guiButton = new GuiButton(9999, a3, a2 + 96, "Delete the alt from AltManager");
            a.buttonList.add(a.guiButton);
        }
    }

    private static boolean method290(Class483 a) {
        if (!a.isFlag2()) {
            if (a.getText3().equals(Flux.array[0])) {
                if (a.method2133().equals(Flux.array[1])) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiDisconnected(GuiScreen guiScreen, String string, IChatComponent iChatComponent) {
        void a;
        void a2;
        GuiDisconnected a3;
        GuiDisconnected guiDisconnected = a3;
        GuiDisconnected guiDisconnected2 = a3;
        guiDisconnected2.class1528 = new Class1528();
        guiDisconnected.parentScreen = a2;
        guiDisconnected.reason = I18n.format(string, new Object[0]);
        a3.message = a;
    }

    private void method291() {
        GuiDisconnected a;
        List a2;
        List list = a2 = AltManagerScreen.list.stream().filter(GuiDisconnected::method293).collect(Collectors.toList());
        Collections.shuffle(list);
        Class483 a3 = (Class483)list.get(0);
        if (Class1156.method443(a3.getText3(), a3.method2133()) == null) {
            a3.method2138(((Minecraft)((Object)a.parentScreen)).getSession().getUsername());
            Flux.fluxClient.getAltStorage().method2759();
            a.flag = true;
            return;
        }
        AltManagerScreen.list.remove(a3);
        Flux.fluxClient.getAltStorage().method2759();
        a.class1528.method1330();
        a.guiButton2.enabled = true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiDisconnected a4;
        if (a4.flag) {
            ((Minecraft)((Object)a4.parentScreen)).displayGuiScreen(new GuiConnecting(null, (Minecraft)((Object)a4.parentScreen), Flux.fluxClient.serverData));
            return;
        }
        GuiDisconnected guiDisconnected = a4;
        guiDisconnected();
        GuiDisconnected guiDisconnected2 = a4;
        guiDisconnected2.drawCenteredString(guiDisconnected.fontRendererObj, a4.reason, guiDisconnected2.eventButton / 2, a4.width / 2 - a4.field_175353_i / 2 - a4.fontRendererObj.FONT_HEIGHT * 2, 0xAAAAAA);
        int a5 = guiDisconnected.width / 2 - a4.field_175353_i / 2;
        if (guiDisconnected.multilineMessage != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a4.multilineMessage.iterator();
            while (iterator2.hasNext()) {
                void a6;
                String string = (String)iterator.next();
                iterator2 = iterator;
                GuiDisconnected guiDisconnected3 = a4;
                guiDisconnected3.drawCenteredString(a4.fontRendererObj, (String)a6, guiDisconnected3.eventButton / 2, a5, 0xFFFFFF);
                a5 += a4.fontRendererObj.FONT_HEIGHT;
            }
        }
        super.drawScreen(a, a2, a3);
        if (Flux.flag && a4.guiButton2.enabled) {
            if (a4.class1528.method1328(5000.0)) {
                a4.guiButton2.displayString = "Reconnect with a Random Alt (0)";
                try {
                    GuiDisconnected guiDisconnected4 = a4;
                    guiDisconnected4.actionPerformed(guiDisconnected4.guiButton2);
                    return;
                }
                catch (Exception a7) {
                    a7.printStackTrace();
                    return;
                }
            }
            if (a4.class1528.method1328(4000.0)) {
                a4.guiButton2.displayString = "Reconnect with a Random Alt (1)";
                return;
            }
            if (a4.class1528.method1328(3000.0)) {
                a4.guiButton2.displayString = "Reconnect with a Random Alt (2)";
                return;
            }
            if (a4.class1528.method1328(2000.0)) {
                a4.guiButton2.displayString = "Reconnect with a Random Alt (3)";
                return;
            }
            GuiDisconnected guiDisconnected5 = a4;
            if (a4.class1528.method1328(1000.0)) {
                guiDisconnected5.guiButton2.displayString = "Reconnect with a Random Alt (4)";
                return;
            }
            guiDisconnected5.guiButton2.displayString = "Reconnect with a Random Alt (5)";
        }
    }

    private static boolean method292(Class483 a) {
        if (!a.isFlag2()) {
            if (a.getText3().equals(Flux.array[0])) {
                if (a.method2133().equals(Flux.array[1])) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean method293(Class483 a) {
        if (!a.isFlag2()) {
            return true;
        }
        return false;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiDisconnected a2;
        if (a.width == 0) {
            GuiDisconnected guiDisconnected = a2;
            ((Minecraft)((Object)guiDisconnected.parentScreen)).displayGuiScreen(guiDisconnected.parentScreen);
        }
        if (a.width == 1337) {
            a2.flag = true;
        }
        if (a.width == 1338) {
            if (Flux.flag && !a2.class1528.method1328(5000.0)) {
                Flux.flag = false;
                a2.guiButton2.displayString = "Reconnect with a Random Alt";
                return;
            }
            Flux.flag = true;
            a2.guiButton2.enabled = false;
            new Thread(a2::method291).start();
        }
        if (a.width == 9999 && a2.guiButton != null && a2.guiButton.enabled) {
            Class483 a3 = ((Class483[])AltManagerScreen.list.stream().filter(GuiDisconnected::method292).toArray(GuiDisconnected::method289))[0];
            AltManagerScreen.list.remove(a3);
            Flux.fluxClient.getAltStorage().method2759();
            a2.guiButton.enabled = false;
        }
    }
}


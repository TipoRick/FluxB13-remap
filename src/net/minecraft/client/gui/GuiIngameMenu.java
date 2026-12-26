/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiShareToLan;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;
import today.flux.Flux;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.misc.Class1156;
import today.flux.misc.Class483;

public class GuiIngameMenu
extends GuiScreen {
    private boolean flag;
    private GuiButton guiButton;

    private static boolean method2857(Class483 a) {
        if (!a.isFlag2()) {
            return true;
        }
        return false;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiIngameMenu a4;
        if (a4.flag) {
            GuiIngameMenu guiIngameMenu = a4;
            a4.mc.theWorld.tick();
            guiIngameMenu.mc.loadWorld(null);
            guiIngameMenu.mc.displayGuiScreen(new GuiConnecting(null, a4.mc, Flux.fluxClient.serverData));
            guiIngameMenu.flag = false;
        }
        GuiIngameMenu guiIngameMenu = a4;
        guiIngameMenu();
        guiIngameMenu.drawCenteredString(guiIngameMenu.fontRendererObj, I18n.format("menu.game", new Object[0]), a4.eventButton / 2, 40, 0xFFFFFF);
        super.drawScreen(a, a2, a3);
    }

    private GuiIngameMenu() {
        List a;
        List list = a = AltManagerScreen.list.stream().filter(GuiIngameMenu::method2857).collect(Collectors.toList());
        Collections.shuffle(list);
        Class483 a2 = (Class483)list.get(0);
        if (Class1156.method443(a2.getText3(), a2.method2133()) == null) {
            GuiIngameMenu a3;
            a2.method2138(a3.mc.getSession().getUsername());
            Flux.fluxClient.getAltStorage().method2759();
            a3.flag = true;
            return;
        }
        a3.guiButton.enabled = true;
    }

    @Override
    public void initGui() {
        GuiIngameMenu a;
        GuiIngameMenu guiIngameMenu = a;
        guiIngameMenu.buttonList.clear();
        int a2 = -16;
        guiIngameMenu.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 120 + a2, I18n.format("menu.returnToMenu", new Object[0])));
        if (!a.mc.isCallingFromMinecraftThread()) {
            ((GuiButton)a.buttonList.get((int)0)).displayString = I18n.format("menu.disconnect", new Object[0]);
        }
        a.buttonList.add(new GuiButton(4, a.eventButton / 2 - 100, a.width / 4 + 24 + a2, I18n.format("menu.returnToGame", new Object[0])));
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 96 + a2, 98, 20, I18n.format("menu.options", new Object[0])));
        GuiButton a3 = new GuiButton(7, a.eventButton / 2 + 2, a.width / 4 + 96 + a2, 98, 20, I18n.format("menu.shareToLan", new Object[0]));
        a.buttonList.add(a3);
        a.buttonList.add(new GuiButton(5, a.eventButton / 2 - 100, a.width / 4 + 48 + a2, 98, 20, I18n.format("gui.achievements", new Object[0])));
        a.buttonList.add(new GuiButton(6, a.eventButton / 2 + 2, a.width / 4 + 48 + a2, 98, 20, I18n.format("gui.stats", new Object[0])));
        a3.enabled = a.mc.isFramerateLimitBelowMax() && !a.mc.getIntegratedServer().getPublic();
        a.guiButton = new GuiButton(1337, 4, a.width - 24, 140, 20, "Reconnect with Random Alt");
        a.buttonList.add(a.guiButton);
    }

    @Override
    public void updateScreen() {
        GuiIngameMenu a;
        super.handleInput();
    }

    @Override
    public void handleMouseInput() {
        GuiIngameMenu a;
        super.handleMouseInput();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiIngameMenu a2;
        switch (a.width) {
            case 0: {
                GuiIngameMenu guiIngameMenu = a2;
                a2.mc.displayGuiScreen(new GuiOptions(guiIngameMenu, guiIngameMenu.mc.gameSettings));
                return;
            }
            case 1: {
                GuiMainMenu guiMainMenu;
                GuiIngameMenu guiIngameMenu = a2;
                boolean a3 = guiIngameMenu.mc.isCallingFromMinecraftThread();
                boolean a4 = guiIngameMenu.mc.func_181540_al();
                a.enabled = false;
                guiIngameMenu.mc.theWorld.tick();
                a2.mc.loadWorld(null);
                if (a3) {
                    GuiMainMenu guiMainMenu2;
                    Minecraft minecraft = a2.mc;
                    guiMainMenu2.<clinit>();
                    minecraft.displayGuiScreen(guiMainMenu2);
                    return;
                }
                if (a4) {
                    void a5;
                    GuiMainMenu guiMainMenu3;
                    RealmsBridge realmsBridge;
                    realmsBridge.init();
                    RealmsBridge realmsBridge2 = realmsBridge;
                    guiMainMenu3.<clinit>();
                    a5.switchToRealms(guiMainMenu3);
                    return;
                }
                Minecraft minecraft = a2.mc;
                guiMainMenu.<clinit>();
                minecraft.displayGuiScreen(new GuiMultiplayer(guiMainMenu));
            }
            default: {
                return;
            }
            case 4: {
                GuiIngameMenu guiIngameMenu = a2;
                guiIngameMenu.mc.displayGuiScreen(null);
                guiIngameMenu.mc.startTimerHackThread();
                return;
            }
            case 5: {
                GuiIngameMenu guiIngameMenu = a2;
                a2.mc.displayGuiScreen(new GuiAchievements(guiIngameMenu, guiIngameMenu.mc.thePlayer.getStatFileWriter()));
                return;
            }
            case 6: {
                GuiIngameMenu guiIngameMenu = a2;
                a2.mc.displayGuiScreen(new GuiStats(guiIngameMenu, guiIngameMenu.mc.thePlayer.getStatFileWriter()));
                return;
            }
            case 7: {
                a2.mc.displayGuiScreen(new GuiShareToLan(a2));
                return;
            }
            case 1337: 
        }
        a2.guiButton.enabled = false;
        new Thread(a2::new).start();
    }
}


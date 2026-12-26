/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLanguage$List;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class GuiLanguage
extends GuiScreen {
    private GuiLanguage$List list;
    private GuiOptionButton forceUnicodeFontBtn;
    public GuiScreen parentScreen;
    private GuiOptionButton confirmSettingsBtn;
    private final LanguageManager languageManager;
    private final GameSettings game_settings_3;

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiLanguage a4;
        GuiLanguage guiLanguage = a4;
        guiLanguage.list.drawScreen(a, a2, a3);
        guiLanguage.drawCenteredString(guiLanguage.fontRendererObj, I18n.format("options.language", new Object[0]), a4.eventButton / 2, 16, 0xFFFFFF);
        GuiLanguage guiLanguage2 = a4;
        guiLanguage2.drawCenteredString(guiLanguage2.fontRendererObj, new StringBuilder().insert(0, "(").append(I18n.format("options.languageWarning", new Object[0])).append(")").toString(), a4.eventButton / 2, a4.width - 56, 0x808080);
        super.drawScreen(a, a2, a3);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            switch (a.width) {
                case 5: {
                    return;
                }
                case 6: {
                    GuiLanguage a2;
                    GuiLanguage guiLanguage = a2;
                    ((Minecraft)((Object)guiLanguage.list)).displayGuiScreen(guiLanguage.parentScreen);
                    return;
                }
                case 100: {
                    ScaledResolution a3;
                    GuiLanguage a2;
                    if (!(a instanceof GuiOptionButton)) break;
                    a2.game_settings_3.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                    a.displayString = a2.game_settings_3.getKeyBinding(GameSettings$Options.gameSettings$Options59);
                    ScaledResolution scaledResolution = a3 = new ScaledResolution((Minecraft)((Object)a2.list));
                    int a4 = scaledResolution.getScaledWidth();
                    int a5 = scaledResolution.getScaleFactor();
                    a2.onResize((Minecraft)((Object)a2.list), a4, a5);
                    return;
                }
                default: {
                    GuiLanguage a2;
                    a2.list.actionPerformed(a);
                }
            }
        }
    }

    public static LanguageManager access$000(GuiLanguage a) {
        return a.languageManager;
    }

    @Override
    public void initGui() {
        GuiLanguage a;
        a.forceUnicodeFontBtn = new GuiOptionButton(100, a.eventButton / 2 - 155, a.width - 38, GameSettings$Options.gameSettings$Options59, a.game_settings_3.getKeyBinding(GameSettings$Options.gameSettings$Options59));
        a.buttonList.add(a.forceUnicodeFontBtn);
        a.confirmSettingsBtn = new GuiOptionButton(6, a.eventButton / 2 - 155 + 160, a.width - 38, I18n.format("gui.done", new Object[0]));
        a.buttonList.add(a.confirmSettingsBtn);
        GuiLanguage guiLanguage = a;
        a.list = new GuiLanguage$List(guiLanguage, (Minecraft)((Object)guiLanguage.list));
        a.list.func_148132_a(7, 8);
    }

    public static GuiOptionButton access$200(GuiLanguage a) {
        return a.confirmSettingsBtn;
    }

    /*
     * WARNING - void declaration
     */
    public GuiLanguage(GuiScreen guiScreen, GameSettings gameSettings, LanguageManager languageManager) {
        void a;
        void a2;
        GuiLanguage a3;
        GuiLanguage guiLanguage = a3;
        a3.parentScreen = a2;
        guiLanguage.game_settings_3 = a;
        guiLanguage.languageManager = languageManager;
    }

    public static GameSettings access$100(GuiLanguage a) {
        return a.game_settings_3;
    }

    @Override
    public void handleMouseInput() throws IOException {
        GuiLanguage a;
        GuiLanguage guiLanguage = a;
        super.handleKeyboardInput();
        guiLanguage.list.bindAmountScrolled();
    }

    public static GuiOptionButton access$300(GuiLanguage a) {
        return a.forceUnicodeFontBtn;
    }
}


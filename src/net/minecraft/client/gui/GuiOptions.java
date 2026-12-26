/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiCustomizeSkin;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiLockIconButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiOptions$1;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenOptionsSounds;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.gui.GuiSnooper;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.ScreenChatOptions;
import net.minecraft.client.gui.stream.GuiStreamOptions;
import net.minecraft.client.gui.stream.GuiStreamUnavailable;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.EnumDifficulty;

public class GuiOptions
extends GuiScreen
implements GuiYesNoCallback {
    private final GuiScreen field_146441_g;
    public String field_146442_a;
    private GuiButton field_175357_i;
    private static final GameSettings$Options[] field_146440_f;
    private final GameSettings game_settings_1;
    private GuiLockIconButton field_175356_r;

    /*
     * WARNING - void declaration
     */
    public GuiOptions(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiOptions a2;
        GuiOptions guiOptions = a2;
        a2.field_146442_a = "Options";
        guiOptions.field_146441_g = a;
        guiOptions.game_settings_1 = gameSettings;
    }

    /*
     * WARNING - void declaration
     */
    public String func_175355_a(EnumDifficulty a) {
        void a2;
        ChatComponentText chatComponentText = new ChatComponentText("");
        a2.appendSibling(new ChatComponentTranslation("options.difficulty", new Object[0]));
        a2.appendText(": ");
        a2.appendSibling(new ChatComponentTranslation(a.getDifficultyResourceKey(), new Object[0]));
        return a2.getUnformattedTextForChat();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiOptions a2;
            Object a3;
            if (a.width < 100 && a instanceof GuiOptionButton) {
                a3 = ((GuiOptionButton)a).returnEnumOptions();
                GuiOptions guiOptions = a2;
                guiOptions.game_settings_1.method2905((GameSettings$Options)((Object)a3), 1);
                a.displayString = guiOptions.game_settings_1.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 108) {
                ((Minecraft)((Object)a2.field_146441_g)).theWorld.getWorldInfo().setDifficulty(EnumDifficulty.getDifficultyEnum(((Minecraft)((Object)a2.field_146441_g)).theWorld.getDifficulty().getDifficultyId() + 1));
                GuiOptions guiOptions = a2;
                a2.field_175357_i.displayString = guiOptions.func_175355_a(((Minecraft)((Object)guiOptions.field_146441_g)).theWorld.getDifficulty());
            }
            if (a.width == 109) {
                Object[] objectArray = new Object[1];
                objectArray[0] = new ChatComponentTranslation(((Minecraft)((Object)a2.field_146441_g)).theWorld.getWorldInfo().getDifficulty().getDifficultyResourceKey(), new Object[0]);
                ((Minecraft)((Object)a2.field_146441_g)).displayGuiScreen(new GuiYesNo(a2, new ChatComponentTranslation("difficulty.lock.title", new Object[0]).getUnformattedText(), new ChatComponentTranslation("difficulty.lock.question", objectArray).getUnformattedText(), 109));
            }
            if (a.width == 110) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiCustomizeSkin(a2));
            }
            if (a.width == 8675309) {
                ((Minecraft)((Object)a2.field_146441_g)).entityRenderer.addRainParticles();
            }
            if (a.width == 101) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions2 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiVideoSettings(guiOptions2, guiOptions2.game_settings_1));
            }
            if (a.width == 100) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions3 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiControls(guiOptions3, guiOptions3.game_settings_1));
            }
            if (a.width == 102) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions4 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiLanguage(guiOptions4, a2.game_settings_1, ((Minecraft)((Object)guiOptions4.field_146441_g)).getLanguageManager()));
            }
            if (a.width == 103) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions5 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new ScreenChatOptions(guiOptions5, guiOptions5.game_settings_1));
            }
            if (a.width == 104) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions6 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiSnooper(guiOptions6, guiOptions6.game_settings_1));
            }
            if (a.width == 200) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(a2.field_146441_g);
            }
            if (a.width == 105) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiScreenResourcePacks(a2));
            }
            if (a.width == 106) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                GuiOptions guiOptions7 = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).displayGuiScreen(new GuiScreenOptionsSounds(guiOptions7, guiOptions7.game_settings_1));
            }
            if (a.width == 107) {
                GuiOptions guiOptions = a2;
                ((Minecraft)((Object)guiOptions.field_146441_g)).gameSettings.loadOptions();
                a3 = ((Minecraft)((Object)guiOptions.field_146441_g)).getTwitchStream();
                if (a3.func_152913_F() && a3.isReadyToBroadcast()) {
                    GuiOptions guiOptions8 = a2;
                    ((Minecraft)((Object)a2.field_146441_g)).displayGuiScreen(new GuiStreamOptions(guiOptions8, guiOptions8.game_settings_1));
                    return;
                }
                GuiStreamUnavailable.func_152321_a(a2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        GuiOptions a3;
        GuiOptions guiOptions = a3;
        a3();
        GuiOptions guiOptions2 = a3;
        guiOptions.drawCenteredString(guiOptions.fontRendererObj, guiOptions2.field_146442_a, guiOptions2.eventButton / 2, 15, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void confirmClicked(boolean bl, int n) {
        void a;
        GuiOptions a2;
        ((Minecraft)((Object)a2.field_146441_g)).displayGuiScreen(a2);
        if (n == 109 && a != false && ((Minecraft)((Object)a2.field_146441_g)).theWorld != null) {
            GuiOptions guiOptions = a2;
            ((Minecraft)((Object)guiOptions.field_146441_g)).theWorld.getWorldInfo().setServerInitialized(true);
            guiOptions.field_175356_r.func_175229_b(true);
            guiOptions.field_175356_r.enabled = false;
            guiOptions.field_175357_i.enabled = false;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void initGui() {
        a = 0;
        a.field_146442_a = I18n.format("options.title", new Object[0]);
        var2_2 /* !! */  = GuiOptions.field_146440_f;
        var3_3 = GuiOptions.field_146440_f.length;
        v0 = var4_4 = 0;
        while (v0 < var3_3) {
            a = var2_2 /* !! */ [var4_4];
            if (a.getEnumFloat()) {
                a.buttonList.add(new GuiOptionSlider(a.returnEnumOrdinal(), a.eventButton / 2 - 155 + a % 2 * 160, a.width / 6 - 12 + 24 * (a >> 1), a));
            } else {
                v1 = a;
                a = new GuiOptionButton(a.returnEnumOrdinal(), a.eventButton / 2 - 155 + a % 2 * 160, a.width / 6 - 12 + 24 * (a >> 1), v1, a.game_settings_1.getKeyBinding(v1));
                a.buttonList.add(a);
            }
            ++a;
            v0 = ++var4_4;
        }
        if (a.field_146441_g.theWorld == null) ** GOTO lbl93
        v2 = a;
        var2_2 /* !! */  = v2.field_146441_g.theWorld.getDifficulty();
        v2.field_175357_i = new GuiButton(108, a.eventButton / 2 - 155 + a % 2 * 160, a.width / 6 - 12 + 24 * (a >> 1), 150, 20, a.func_175355_a((EnumDifficulty)a));
        a.buttonList.add(a.field_175357_i);
        if (v2.field_146441_g.isFramerateLimitBelowMax() && !a.field_146441_g.theWorld.getWorldInfo().areCommandsAllowed()) {
            v3 = a;
            a.field_175357_i.setWidth(v3.field_175357_i.getButtonWidth() - 20);
            v4 = a;
            a.field_175356_r = new GuiLockIconButton(109, a.field_175357_i.height + a.field_175357_i.getButtonWidth(), a.field_175357_i.id);
            v3.buttonList.add(a.field_175356_r);
            v5 = a;
            v5.field_175356_r.func_175229_b(v5.field_146441_g.theWorld.getWorldInfo().isMapFeaturesEnabled());
            a.field_175356_r.enabled = !a.field_175356_r.func_175230_c();
            a.field_175357_i.enabled = !a.field_175356_r.func_175230_c();
            v6 = a;
        } else {
            a.field_175357_i.enabled = false;
lbl93:
            // 2 sources

            v6 = a;
        }
        v6.buttonList.add(new GuiButton(110, a.eventButton / 2 - 155, a.width / 6 + 48 - 6, 150, 20, I18n.format("options.skinCustomisation", new Object[0])));
        v7 = a;
        a.buttonList.add(new GuiOptions$1(v7, 8675309, a.eventButton / 2 + 5, v7.width / 6 + 48 - 6, 150, 20, "Super Secret Settings..."));
        a.buttonList.add(new GuiButton(106, a.eventButton / 2 - 155, a.width / 6 + 72 - 6, 150, 20, I18n.format("options.sounds", new Object[0])));
        a.buttonList.add(new GuiButton(107, a.eventButton / 2 + 5, a.width / 6 + 72 - 6, 150, 20, I18n.format("options.stream", new Object[0])));
        a.buttonList.add(new GuiButton(101, a.eventButton / 2 - 155, a.width / 6 + 96 - 6, 150, 20, I18n.format("options.video", new Object[0])));
        a.buttonList.add(new GuiButton(100, a.eventButton / 2 + 5, a.width / 6 + 96 - 6, 150, 20, I18n.format("options.controls", new Object[0])));
        a.buttonList.add(new GuiButton(102, a.eventButton / 2 - 155, a.width / 6 + 120 - 6, 150, 20, I18n.format("options.language", new Object[0])));
        a.buttonList.add(new GuiButton(103, a.eventButton / 2 + 5, a.width / 6 + 120 - 6, 150, 20, I18n.format("options.chat.title", new Object[0])));
        a.buttonList.add(new GuiButton(105, a.eventButton / 2 - 155, a.width / 6 + 144 - 6, 150, 20, I18n.format("options.resourcepack", new Object[0])));
        a.buttonList.add(new GuiButton(104, a.eventButton / 2 + 5, a.width / 6 + 144 - 6, 150, 20, I18n.format("options.snooper.view", new Object[0])));
        a.buttonList.add(new GuiButton(200, a.eventButton / 2 - 100, a.width / 6 + 168, I18n.format("gui.done", new Object[0])));
    }

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[1];
        gameSettings$OptionsArray[0] = GameSettings$Options.STREAM_FPS;
        field_146440_f = gameSettings$OptionsArray;
    }
}


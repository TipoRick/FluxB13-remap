/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class Class2996
extends GuiScreen {
    private GameSettings gameSettings;
    private GuiScreen guiScreen;
    public String text;
    private static GameSettings$Options[] array;

    /*
     * WARNING - void declaration
     */
    public Class2996(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        Class2996 a2;
        Class2996 class2996 = a2;
        a2.text = "Animation Settings";
        class2996.guiScreen = a;
        class2996.gameSettings = gameSettings;
    }

    public void method3222(GuiButton a) {
        if (a.enabled) {
            Class2996 a2;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a2.gameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a2.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                Class2996 class2996 = a2;
                class2996.mc.gameSettings.loadOptions();
                class2996.mc.displayGuiScreen(a2.guiScreen);
            }
            if (a.width == 210) {
                a2.mc.gameSettings.method2909(true);
            }
            if (a.width == 211) {
                a2.mc.gameSettings.method2909(false);
            }
            if (a.width != GameSettings$Options.gameSettings$Options58.ordinal()) {
                ScaledResolution a3;
                ScaledResolution scaledResolution = a3 = new ScaledResolution(a2.mc);
                int a4 = scaledResolution.getScaledWidth();
                int a5 = scaledResolution.getScaleFactor();
                a2.onResize(a2.mc, a4, a5);
            }
        }
    }

    public void method3223() {
        Class2996 a;
        int n;
        int a2 = 0;
        GameSettings$Options[] gameSettings$OptionsArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a3 = gameSettings$OptionsArray[n];
            Class2996 class2996 = a;
            int a4 = class2996.eventButton / 2 - 155 + a2 % 2 * 160;
            int a5 = class2996.width / 6 + 21 * (a2 / 2) - 10;
            if (!a3.getEnumFloat()) {
                GameSettings$Options gameSettings$Options = a3;
                a.buttonList.add(new GuiOptionButton(a3.returnEnumOrdinal(), a4, a5, gameSettings$Options, a.gameSettings.getKeyBinding(gameSettings$Options)));
            } else {
                a.buttonList.add(new GuiOptionSlider(a3.returnEnumOrdinal(), a4, a5, a3));
            }
            ++a2;
            n3 = ++n;
        }
        Class2996 class2996 = a;
        class2996.buttonList.add(new GuiButton(210, a.eventButton / 2 - 155, a.width / 6 + 168 + 11, 70, 20, "All ON"));
        a.buttonList.add(new GuiButton(211, a.eventButton / 2 - 155 + 80, a.width / 6 + 168 + 11, 70, 20, "All OFF"));
        class2996.buttonList.add(new GuiOptionButton(200, a.eventButton / 2 + 5, a.width / 6 + 168 + 11, I18n.format("gui.done", new Object[0])));
    }

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[18];
        gameSettings$OptionsArray[0] = GameSettings$Options.gameSettings$Options15;
        gameSettings$OptionsArray[1] = GameSettings$Options.FOV;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options36;
        gameSettings$OptionsArray[3] = GameSettings$Options.gameSettings$Options33;
        gameSettings$OptionsArray[4] = GameSettings$Options.gameSettings$Options49;
        gameSettings$OptionsArray[5] = GameSettings$Options.GRAPHICS;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options42;
        gameSettings$OptionsArray[7] = GameSettings$Options.gameSettings$Options37;
        gameSettings$OptionsArray[8] = GameSettings$Options.gameSettings$Options26;
        gameSettings$OptionsArray[9] = GameSettings$Options.GUI_SCALE;
        gameSettings$OptionsArray[10] = GameSettings$Options.SNOOPER_ENABLED;
        gameSettings$OptionsArray[11] = GameSettings$Options.STREAM_CHAT_ENABLED;
        gameSettings$OptionsArray[12] = GameSettings$Options.gameSettings$Options52;
        gameSettings$OptionsArray[13] = GameSettings$Options.gameSettings$Options;
        gameSettings$OptionsArray[14] = GameSettings$Options.gameSettings$Options17;
        gameSettings$OptionsArray[15] = GameSettings$Options.gameSettings$Options46;
        gameSettings$OptionsArray[16] = GameSettings$Options.TOUCHSCREEN;
        gameSettings$OptionsArray[17] = GameSettings$Options.STREAM_KBPS;
        array = gameSettings$OptionsArray;
    }

    /*
     * WARNING - void declaration
     */
    public void method3224(int n, int n2, float f) {
        void a;
        void a2;
        Class2996 a3;
        Class2996 class2996 = a3;
        a3();
        Class2996 class29962 = a3;
        class2996.drawCenteredString(class2996.fontRendererObj, class29962.text, class29962.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class Class2772
extends GuiScreen
implements GuiYesNoCallback {
    private GuiScreen guiScreen;
    private long longValue;
    private GameSettings gameSettings;
    private static GameSettings$Options[] array;
    private int intValue;
    private int intValue2;
    public String text;

    /*
     * WARNING - void declaration
     */
    public Class2772(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        Class2772 a2;
        Class2772 class2772 = a2;
        Class2772 class27722 = a2;
        Class2772 class27723 = a2;
        class27723.text = "Other Settings";
        class27723.intValue2 = 0;
        class27722.intValue = 0;
        class27722.longValue = 0L;
        class2772.guiScreen = a;
        class2772.gameSettings = gameSettings;
    }

    public void method3090() {
        Class2772 a;
        int n;
        int a2 = 0;
        GameSettings$Options[] gameSettings$OptionsArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a3 = gameSettings$OptionsArray[n];
            Class2772 class2772 = a;
            int a4 = class2772.eventButton / 2 - 155 + a2 % 2 * 160;
            int a5 = class2772.width / 6 + 21 * (a2 / 2) - 10;
            if (!a3.getEnumFloat()) {
                GameSettings$Options gameSettings$Options = a3;
                a.buttonList.add(new GuiOptionButton(a3.returnEnumOrdinal(), a4, a5, gameSettings$Options, a.gameSettings.getKeyBinding(gameSettings$Options)));
            } else {
                a.buttonList.add(new GuiOptionSlider(a3.returnEnumOrdinal(), a4, a5, a3));
            }
            ++a2;
            n3 = ++n;
        }
        Class2772 class2772 = a;
        class2772.buttonList.add(new GuiButton(210, a.eventButton / 2 - 100, a.width / 6 + 168 + 11 - 44, "Reset Video Settings..."));
        class2772.buttonList.add(new GuiButton(200, a.eventButton / 2 - 100, a.width / 6 + 168 + 11, I18n.format("gui.done", new Object[0])));
    }

    private String[] method3091(String a) {
        if (a.equals("Autosave")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Autosave interval";
            stringArray[1] = "Default autosave interval (2s) is NOT RECOMMENDED.";
            stringArray[2] = "Autosave causes the famous Lag Spike of Death.";
            return stringArray;
        }
        if (a.equals("Lagometer")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Shows the lagometer on the debug screen (F3).";
            stringArray[1] = "* Orange - Memory garbage collection";
            stringArray[2] = "* Cyan - Tick";
            stringArray[3] = "* Blue - Scheduled executables";
            stringArray[4] = "* Purple - Chunk upload";
            stringArray[5] = "* Red - Chunk updates";
            stringArray[6] = "* Yellow - Visibility check";
            stringArray[7] = "* Green - Render terrain";
            return stringArray;
        }
        if (a.equals("Debug Profiler")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Debug Profiler";
            stringArray[1] = "  ON - debug profiler is active, slower";
            stringArray[2] = "  OFF - debug profiler is not active, faster";
            stringArray[3] = "The debug profiler collects and shows debug information";
            stringArray[4] = "when the debug screen is open (F3)";
            return stringArray;
        }
        if (a.equals("Time")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Time";
            stringArray[1] = " Default - normal day/night cycles";
            stringArray[2] = " Day Only - day only";
            stringArray[3] = " Night Only - night only";
            stringArray[4] = "The time setting is only effective in CREATIVE mode";
            stringArray[5] = "and for local worlds.";
            return stringArray;
        }
        if (a.equals("Weather")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Weather";
            stringArray[1] = "  ON - weather is active, slower";
            stringArray[2] = "  OFF - weather is not active, faster";
            stringArray[3] = "The weather controls rain, snow and thunderstorms.";
            stringArray[4] = "Weather control is only possible for local worlds.";
            return stringArray;
        }
        if (a.equals("Fullscreen")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Fullscreen";
            stringArray[1] = "  ON - use fullscreen mode";
            stringArray[2] = "  OFF - use window mode";
            stringArray[3] = "Fullscreen mode may be faster or slower than";
            stringArray[4] = "window mode, depending on the graphics card.";
            return stringArray;
        }
        if (a.equals("Fullscreen Mode")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Fullscreen mode";
            stringArray[1] = "  Default - use desktop screen resolution, slower";
            stringArray[2] = "  WxH - use custom screen resolution, may be faster";
            stringArray[3] = "The selected resolution is used in fullscreen mode (F11).";
            stringArray[4] = "Lower resolutions should generally be faster.";
            return stringArray;
        }
        if (a.equals("3D Anaglyph")) {
            String[] stringArray = new String[1];
            stringArray[0] = "3D mode used with red-cyan 3D glasses.";
            return stringArray;
        }
        if (a.equals("Show FPS")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Shows compact FPS and render information";
            stringArray[1] = "  C: - chunk renderers";
            stringArray[2] = "  E: - rendered entities + block entities";
            stringArray[3] = "  U: - chunk updates";
            stringArray[4] = "The compact FPS information is only shown when the";
            stringArray[5] = "debug screen is not visible.";
            return stringArray;
        }
        return null;
    }

    private GuiButton method3092(int a, int a2) {
        Class2772 a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.buttonList.size()) {
            GuiButton a5 = (GuiButton)a3.buttonList.get(a4);
            int a6 = GuiVideoSettings.getYPosition(a5);
            int a7 = GuiVideoSettings.getXPosition(a5);
            boolean a8 = a >= a5.height && a2 >= a5.id && a < a5.height + a6 && a2 < a5.id + a7;
            if (a8) {
                return a5;
            }
            n = ++a4;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void method3093(int a, int a2, float a3) {
        Class2772 a4;
        int n = a;
        Class2772 class2772 = a4;
        class2772();
        Class2772 class27722 = a4;
        class27722.drawCenteredString(class2772.fontRendererObj, a4.text, class27722.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, a2, a3);
        if (Math.abs(n - a4.intValue2) <= 5) {
            if (Math.abs(a2 - a4.intValue) <= 5) {
                int a5;
                int a6 = 700;
                if (System.currentTimeMillis() < a4.longValue + (long)a6) return;
                Class2772 class27723 = a4;
                int a7 = class27723.eventButton / 2 - 150;
                int a8 = class27723.width / 6 - 5;
                if (a2 <= a8 + 98) {
                    a8 += 105;
                }
                int a9 = a7 + 150 + 150;
                int a10 = a8 + 84 + 10;
                GuiButton a11 = a4.method3092(a, a2);
                if (a11 == null) return;
                Class2772 class27724 = a4;
                String[] a12 = class27724.method3091(class27724.method3095(a11.displayString));
                if (a12 == null) {
                    return;
                }
                a4.drawTexturedModalRect(a7, a8, a9, a10, -536870912, -536870912);
                int n2 = a5 = 0;
                while (n2 < a12.length) {
                    String a13 = a12[a5];
                    int n3 = a8 + 5 + a5 * 11;
                    a4.fontRendererObj.drawStringWithShadow(a13, a7 + 5, n3, 0xDDDDDD);
                    n2 = ++a5;
                }
                return;
            }
        }
        Class2772 class27725 = a4;
        class27725.intValue2 = a;
        class27725.intValue = a2;
        a4.longValue = System.currentTimeMillis();
    }

    public void method3094(boolean a, int a2) {
        Class2772 a3;
        if (a) {
            a3.longValue.gameSettings.saveOptions();
        }
        a3.longValue.displayGuiScreen(a3);
    }

    private String method3095(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return a;
        }
        return a.substring(0, a2);
    }

    public void method3096(GuiButton a) {
        if (a.enabled) {
            Object a2;
            Class2772 a3;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a3.gameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a3.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                Class2772 class2772 = a3;
                class2772.longValue.gameSettings.loadOptions();
                class2772.longValue.displayGuiScreen(a3.guiScreen);
            }
            if (a.width == 210) {
                a3.longValue.gameSettings.loadOptions();
                Class2772 class2772 = a3;
                a2 = new GuiYesNo(class2772, "Reset all video settings to their default values?", "", 9999);
                class2772.longValue.displayGuiScreen((GuiScreen)a2);
            }
            if (a.width != GameSettings$Options.gameSettings$Options58.ordinal()) {
                a2 = new ScaledResolution((Minecraft)a3.longValue);
                ScaledResolution scaledResolution = a2;
                int a4 = scaledResolution.getScaledWidth();
                int a5 = scaledResolution.getScaleFactor();
                a3.onResize((Minecraft)a3.longValue, a4, a5);
            }
        }
    }

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[8];
        gameSettings$OptionsArray[0] = GameSettings$Options.CHAT_HEIGHT_UNFOCUSED;
        gameSettings$OptionsArray[1] = GameSettings$Options.INVERT_MOUSE;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options23;
        gameSettings$OptionsArray[3] = GameSettings$Options.FRAMERATE_LIMIT;
        gameSettings$OptionsArray[4] = GameSettings$Options.gameSettings$Options21;
        gameSettings$OptionsArray[5] = GameSettings$Options.CHAT_SCALE;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options7;
        gameSettings$OptionsArray[7] = GameSettings$Options.RENDER_CLOUDS;
        array = gameSettings$OptionsArray;
    }
}


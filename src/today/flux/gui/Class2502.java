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
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class Class2502
extends GuiScreen {
    private int intValue;
    public String text;
    private GameSettings gameSettings;
    private long longValue;
    private static GameSettings$Options[] array;
    private int intValue2;
    private GuiScreen guiScreen;

    private String method2913(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return a;
        }
        return a.substring(0, a2);
    }

    public void method2914() {
        Class2502 a;
        int n;
        int a2 = 0;
        GameSettings$Options[] gameSettings$OptionsArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a3 = gameSettings$OptionsArray[n];
            Class2502 class2502 = a;
            int a4 = class2502.eventButton / 2 - 155 + a2 % 2 * 160;
            int a5 = class2502.width / 6 + 21 * (a2 / 2) - 10;
            if (!a3.getEnumFloat()) {
                GameSettings$Options gameSettings$Options = a3;
                a.buttonList.add(new GuiOptionButton(a3.returnEnumOrdinal(), a4, a5, gameSettings$Options, a.gameSettings.getKeyBinding(gameSettings$Options)));
            } else {
                a.buttonList.add(new GuiOptionSlider(a3.returnEnumOrdinal(), a4, a5, a3));
            }
            ++a2;
            n3 = ++n;
        }
        a.buttonList.add(new GuiButton(200, a.eventButton / 2 - 100, a.width / 6 + 168 + 11, I18n.format("gui.done", new Object[0])));
    }

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[7];
        gameSettings$OptionsArray[0] = GameSettings$Options.STREAM_BYTES_PER_PIXEL;
        gameSettings$OptionsArray[1] = GameSettings$Options.gameSettings$Options54;
        gameSettings$OptionsArray[2] = GameSettings$Options.FBO_ENABLE;
        gameSettings$OptionsArray[3] = GameSettings$Options.gameSettings$Options9;
        gameSettings$OptionsArray[4] = GameSettings$Options.CHAT_HEIGHT_FOCUSED;
        gameSettings$OptionsArray[5] = GameSettings$Options.gameSettings$Options6;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options38;
        array = gameSettings$OptionsArray;
    }

    private GuiButton method2915(int a, int a2) {
        Class2502 a3;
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

    private String[] method2916(String a) {
        if (a.equals("Smooth FPS")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Stabilizes FPS by flushing the graphic driver buffers";
            stringArray[1] = "  OFF - no stabilization, FPS may fluctuate";
            stringArray[2] = "  ON - FPS stabilization";
            stringArray[3] = "This option is graphics driver dependant and its effect";
            stringArray[4] = "is not always visible";
            return stringArray;
        }
        if (a.equals("Smooth World")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Removes lag spikes caused by the internal server.";
            stringArray[1] = "  OFF - no stabilization, FPS may fluctuate";
            stringArray[2] = "  ON - FPS stabilization";
            stringArray[3] = "Stabilizes FPS by distributing the internal server load.";
            stringArray[4] = "Effective only for local worlds (single player).";
            return stringArray;
        }
        if (a.equals("Load Far")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Loads the world chunks at distance Far.";
            stringArray[1] = "Switching the render distance does not cause all chunks ";
            stringArray[2] = "to be loaded again.";
            stringArray[3] = "  OFF - world chunks loaded up to render distance";
            stringArray[4] = "  ON - world chunks loaded at distance Far, allows";
            stringArray[5] = "       fast render distance switching";
            return stringArray;
        }
        if (a.equals("Preloaded Chunks")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Defines an area in which no chunks will be loaded";
            stringArray[1] = "  OFF - after 5m new chunks will be loaded";
            stringArray[2] = "  2 - after 32m  new chunks will be loaded";
            stringArray[3] = "  8 - after 128m new chunks will be loaded";
            stringArray[4] = "Higher values need more time to load all the chunks";
            stringArray[5] = "and may decrease the FPS.";
            return stringArray;
        }
        if (a.equals("Chunk Updates")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Chunk updates";
            stringArray[1] = " 1 - slower world loading, higher FPS (default)";
            stringArray[2] = " 3 - faster world loading, lower FPS";
            stringArray[3] = " 5 - fastest world loading, lowest FPS";
            stringArray[4] = "Number of chunk updates per rendered frame,";
            stringArray[5] = "higher values may destabilize the framerate.";
            return stringArray;
        }
        if (a.equals("Dynamic Updates")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Dynamic chunk updates";
            stringArray[1] = " OFF - (default) standard chunk updates per frame";
            stringArray[2] = " ON - more updates while the player is standing still";
            stringArray[3] = "Dynamic updates force more chunk updates while";
            stringArray[4] = "the player is standing still to load the world faster.";
            return stringArray;
        }
        if (a.equals("Lazy Chunk Loading")) {
            String[] stringArray = new String[7];
            stringArray[0] = "Lazy Chunk Loading";
            stringArray[1] = " OFF - default server chunk loading";
            stringArray[2] = " ON - lazy server chunk loading (smoother)";
            stringArray[3] = "Smooths the integrated server chunk loading by";
            stringArray[4] = "distributing the chunks over several ticks.";
            stringArray[5] = "Turn it OFF if parts of the world do not load correctly.";
            stringArray[6] = "Effective only for local worlds and single-core CPU.";
            return stringArray;
        }
        if (a.equals("Fast Math")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Fast Math";
            stringArray[1] = " OFF - standard math (default)";
            stringArray[2] = " ON - faster math";
            stringArray[3] = "Uses optimized sin() and cos() functions which can";
            stringArray[4] = "better utilize the CPU cache and increase the FPS.";
            return stringArray;
        }
        if (a.equals("Fast Render")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Fast Render";
            stringArray[1] = " OFF - standard rendering (default)";
            stringArray[2] = " ON - optimized rendering (faster)";
            stringArray[3] = "Uses optimized rendering algorithm which decreases";
            stringArray[4] = "the GPU load and may substantionally increase the FPS.";
            return stringArray;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void method2917(int a, int a2, float a3) {
        Class2502 a4;
        int n = a;
        Class2502 class2502 = a4;
        class2502();
        Class2502 class25022 = a4;
        class25022.drawCenteredString(class2502.fontRendererObj, a4.text, class25022.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, a2, a3);
        if (Math.abs(n - a4.intValue) <= 5) {
            if (Math.abs(a2 - a4.intValue2) <= 5) {
                int a5;
                int a6 = 700;
                if (System.currentTimeMillis() < a4.longValue + (long)a6) return;
                Class2502 class25023 = a4;
                int a7 = class25023.eventButton / 2 - 150;
                int a8 = class25023.width / 6 - 5;
                if (a2 <= a8 + 98) {
                    a8 += 105;
                }
                int a9 = a7 + 150 + 150;
                int a10 = a8 + 84 + 10;
                GuiButton a11 = a4.method2915(a, a2);
                if (a11 == null) return;
                Class2502 class25024 = a4;
                String[] a12 = class25024.method2916(class25024.method2913(a11.displayString));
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
        Class2502 class25025 = a4;
        class25025.intValue = a;
        class25025.intValue2 = a2;
        a4.longValue = System.currentTimeMillis();
    }

    public void method2918(GuiButton a) {
        if (a.enabled) {
            Class2502 a2;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a2.gameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a2.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                Class2502 class2502 = a2;
                ((Minecraft)((Object)class2502.text)).gameSettings.loadOptions();
                ((Minecraft)((Object)class2502.text)).displayGuiScreen(a2.guiScreen);
            }
            if (a.width != GameSettings$Options.gameSettings$Options58.ordinal()) {
                ScaledResolution a3;
                ScaledResolution scaledResolution = a3 = new ScaledResolution((Minecraft)((Object)a2.text));
                int a4 = scaledResolution.getScaledWidth();
                int a5 = scaledResolution.getScaleFactor();
                a2.onResize((Minecraft)((Object)a2.text), a4, a5);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class2502(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        Class2502 a2;
        Class2502 class2502 = a2;
        Class2502 class25022 = a2;
        Class2502 class25023 = a2;
        class25023.text = "Performance Settings";
        class25023.intValue = 0;
        class25022.intValue2 = 0;
        class25022.longValue = 0L;
        class2502.guiScreen = a;
        class2502.gameSettings = gameSettings;
    }
}


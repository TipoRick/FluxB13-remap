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

public class Class2662
extends GuiScreen {
    public String text;
    private GameSettings gameSettings;
    private GuiScreen guiScreen;
    private long longValue;
    private int intValue;
    private int intValue2;
    private static GameSettings$Options[] array;

    public void method3020() {
        Class2662 a;
        int n;
        int a2 = 0;
        GameSettings$Options[] gameSettings$OptionsArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a3 = gameSettings$OptionsArray[n];
            Class2662 class2662 = a;
            int a4 = class2662.eventButton / 2 - 155 + a2 % 2 * 160;
            int a5 = class2662.width / 6 + 21 * (a2 / 2) - 10;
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

    /*
     * WARNING - void declaration
     */
    public Class2662(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        Class2662 a2;
        Class2662 class2662 = a2;
        Class2662 class26622 = a2;
        Class2662 class26623 = a2;
        class26623.text = "Detail Settings";
        class26623.intValue2 = 0;
        class26622.intValue = 0;
        class26622.longValue = 0L;
        class2662.guiScreen = a;
        class2662.gameSettings = gameSettings;
    }

    private String[] method3021(String a) {
        if (a.equals("Clouds")) {
            String[] stringArray = new String[7];
            stringArray[0] = "Clouds";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast - lower quality, faster";
            stringArray[3] = "  Fancy - higher quality, slower";
            stringArray[4] = "  OFF - no clouds, fastest";
            stringArray[5] = "Fast clouds are rendered 2D.";
            stringArray[6] = "Fancy clouds are rendered 3D.";
            return stringArray;
        }
        if (a.equals("Cloud Height")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Cloud Height";
            stringArray[1] = "  OFF - default height";
            stringArray[2] = "  100% - above world height limit";
            return stringArray;
        }
        if (a.equals("Trees")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Trees";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast - lower quality, faster";
            stringArray[3] = "  Fancy - higher quality, slower";
            stringArray[4] = "Fast trees have opaque leaves.";
            stringArray[5] = "Fancy trees have transparent leaves.";
            return stringArray;
        }
        if (a.equals("Grass")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Grass";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast - lower quality, faster";
            stringArray[3] = "  Fancy - higher quality, slower";
            stringArray[4] = "Fast grass uses default side texture.";
            stringArray[5] = "Fancy grass uses biome side texture.";
            return stringArray;
        }
        if (a.equals("Dropped Items")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Dropped Items";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast - 2D dropped items, faster";
            stringArray[3] = "  Fancy - 3D dropped items, slower";
            return stringArray;
        }
        if (a.equals("Water")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Water";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast  - lower quality, faster";
            stringArray[3] = "  Fancy - higher quality, slower";
            stringArray[4] = "Fast water (1 pass) has some visual artifacts";
            stringArray[5] = "Fancy water (2 pass) has no visual artifacts";
            return stringArray;
        }
        if (a.equals("Rain & Snow")) {
            String[] stringArray = new String[7];
            stringArray[0] = "Rain & Snow";
            stringArray[1] = "  Default - as set by setting Graphics";
            stringArray[2] = "  Fast  - light rain/snow, faster";
            stringArray[3] = "  Fancy - heavy rain/snow, slower";
            stringArray[4] = "  OFF - no rain/snow, fastest";
            stringArray[5] = "When rain is OFF the splashes and rain sounds";
            stringArray[6] = "are still active.";
            return stringArray;
        }
        if (a.equals("Sky")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Sky";
            stringArray[1] = "  ON - sky is visible, slower";
            stringArray[2] = "  OFF  - sky is not visible, faster";
            stringArray[3] = "When sky is OFF the moon and sun are still visible.";
            return stringArray;
        }
        if (a.equals("Sun & Moon")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Sun & Moon";
            stringArray[1] = "  ON - sun and moon are visible (default)";
            stringArray[2] = "  OFF  - sun and moon are not visible (faster)";
            return stringArray;
        }
        if (a.equals("Stars")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Stars";
            stringArray[1] = "  ON - stars are visible, slower";
            stringArray[2] = "  OFF  - stars are not visible, faster";
            return stringArray;
        }
        if (a.equals("Depth Fog")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Depth Fog";
            stringArray[1] = "  ON - fog moves closer at bedrock levels (default)";
            stringArray[2] = "  OFF - same fog at all levels";
            return stringArray;
        }
        if (a.equals("Show Capes")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Show Capes";
            stringArray[1] = "  ON - show player capes (default)";
            stringArray[2] = "  OFF - do not show player capes";
            return stringArray;
        }
        if (a.equals("Held Item Tooltips")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Held item tooltips";
            stringArray[1] = "  ON - show tooltips for held items (default)";
            stringArray[2] = "  OFF - do not show tooltips for held items";
            return stringArray;
        }
        if (a.equals("Translucent Blocks")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Translucent Blocks";
            stringArray[1] = "  Fancy - correct color blending (default)";
            stringArray[2] = "  Fast - fast color blending (faster)";
            stringArray[3] = "Controls the color blending of translucent blocks";
            stringArray[4] = "with different color (stained glass, water, ice)";
            stringArray[5] = "when placed behind each other with air between them.";
            return stringArray;
        }
        if (a.equals("Vignette")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Visual effect which slightly darkens the screen corners";
            stringArray[1] = "  Default - as set by the setting Graphics (default)";
            stringArray[2] = "  Fast - vignette disabled (faster)";
            stringArray[3] = "  Fancy - vignette enabled (slower)";
            stringArray[4] = "The vignette may have a significant effect on the FPS,";
            stringArray[5] = "especially when playing fullscreen.";
            stringArray[6] = "The vignette effect is very subtle and can safely";
            stringArray[7] = "be disabled";
            return stringArray;
        }
        return null;
    }

    private GuiButton method3022(int a, int a2) {
        Class2662 a3;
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

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[13];
        gameSettings$OptionsArray[0] = GameSettings$Options.gameSettings$Options20;
        gameSettings$OptionsArray[1] = GameSettings$Options.gameSettings$Options58;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options34;
        gameSettings$OptionsArray[3] = GameSettings$Options.REDUCED_DEBUG_INFO;
        gameSettings$OptionsArray[4] = GameSettings$Options.gameSettings$Options56;
        gameSettings$OptionsArray[5] = GameSettings$Options.gameSettings$Options16;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options31;
        gameSettings$OptionsArray[7] = GameSettings$Options.gameSettings$Options5;
        gameSettings$OptionsArray[8] = GameSettings$Options.gameSettings$Options4;
        gameSettings$OptionsArray[9] = GameSettings$Options.ENTITY_SHADOWS;
        gameSettings$OptionsArray[10] = GameSettings$Options.STREAM_VOLUME_MIC;
        gameSettings$OptionsArray[11] = GameSettings$Options.gameSettings$Options45;
        gameSettings$OptionsArray[12] = GameSettings$Options.ANAGLYPH;
        array = gameSettings$OptionsArray;
    }

    public void method3023(GuiButton a) {
        if (a.enabled) {
            Class2662 a2;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a2.gameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a2.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                Class2662 class2662 = a2;
                ((Minecraft)((Object)class2662.gameSettings)).gameSettings.loadOptions();
                ((Minecraft)((Object)class2662.gameSettings)).displayGuiScreen(a2.guiScreen);
            }
            if (a.width != GameSettings$Options.gameSettings$Options58.ordinal()) {
                ScaledResolution a3;
                ScaledResolution scaledResolution = a3 = new ScaledResolution((Minecraft)((Object)a2.gameSettings));
                int a4 = scaledResolution.getScaledWidth();
                int a5 = scaledResolution.getScaleFactor();
                a2.onResize((Minecraft)((Object)a2.gameSettings), a4, a5);
            }
        }
    }

    private String method3024(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return a;
        }
        return a.substring(0, a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void method3025(int a, int a2, float a3) {
        Class2662 a4;
        int n = a;
        Class2662 class2662 = a4;
        class2662();
        Class2662 class26622 = a4;
        class26622.drawCenteredString(class2662.fontRendererObj, a4.text, class26622.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, a2, a3);
        if (Math.abs(n - a4.intValue2) <= 5) {
            if (Math.abs(a2 - a4.intValue) <= 5) {
                int a5;
                int a6 = 700;
                if (System.currentTimeMillis() < a4.longValue + (long)a6) return;
                Class2662 class26623 = a4;
                int a7 = class26623.eventButton / 2 - 150;
                int a8 = class26623.width / 6 - 5;
                if (a2 <= a8 + 98) {
                    a8 += 105;
                }
                int a9 = a7 + 150 + 150;
                int a10 = a8 + 84 + 10;
                GuiButton a11 = a4.method3022(a, a2);
                if (a11 == null) return;
                Class2662 class26624 = a4;
                String[] a12 = class26624.method3021(class26624.method3024(a11.displayString));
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
        Class2662 class26625 = a4;
        class26625.intValue2 = a;
        class26625.intValue = a2;
        a4.longValue = System.currentTimeMillis();
    }
}


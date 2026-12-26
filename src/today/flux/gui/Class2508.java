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

public class Class2508
extends GuiScreen {
    public String text;
    private static GameSettings$Options[] array;
    private GameSettings gameSettings;
    private int intValue;
    private int intValue2;
    private long longValue;
    private GuiScreen guiScreen;

    static {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[15];
        gameSettings$OptionsArray[0] = GameSettings$Options.BLOCK_ALTERNATIVES;
        gameSettings$OptionsArray[1] = GameSettings$Options.gameSettings$Options60;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options12;
        gameSettings$OptionsArray[3] = GameSettings$Options.gameSettings$Options53;
        gameSettings$OptionsArray[4] = GameSettings$Options.gameSettings$Options32;
        gameSettings$OptionsArray[5] = GameSettings$Options.ENABLE_VSYNC;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options57;
        gameSettings$OptionsArray[7] = GameSettings$Options.gameSettings$Options14;
        gameSettings$OptionsArray[8] = GameSettings$Options.CHAT_COLOR;
        gameSettings$OptionsArray[9] = GameSettings$Options.gameSettings$Options40;
        gameSettings$OptionsArray[10] = GameSettings$Options.gameSettings$Options48;
        gameSettings$OptionsArray[11] = GameSettings$Options.gameSettings$Options30;
        gameSettings$OptionsArray[12] = GameSettings$Options.USE_FULLSCREEN;
        gameSettings$OptionsArray[13] = GameSettings$Options.CHAT_LINKS_PROMPT;
        gameSettings$OptionsArray[14] = GameSettings$Options.gameSettings$Options39;
        array = gameSettings$OptionsArray;
    }

    public void method1957() {
        Class2508 a;
        int n;
        int a2 = 0;
        GameSettings$Options[] gameSettings$OptionsArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a3 = gameSettings$OptionsArray[n];
            Class2508 class2508 = a;
            int a4 = class2508.eventButton / 2 - 155 + a2 % 2 * 160;
            int a5 = class2508.width / 6 + 21 * (a2 / 2) - 10;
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
     * Enabled aggressive block sorting
     */
    public void method1958(int a, int a2, float a3) {
        Class2508 a4;
        int n = a;
        Class2508 class2508 = a4;
        class2508();
        Class2508 class25082 = a4;
        class25082.drawCenteredString(class2508.fontRendererObj, a4.text, class25082.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, a2, a3);
        if (Math.abs(n - a4.intValue) <= 5) {
            if (Math.abs(a2 - a4.intValue2) <= 5) {
                int a5;
                int a6 = 700;
                if (System.currentTimeMillis() < a4.longValue + (long)a6) return;
                Class2508 class25083 = a4;
                int a7 = class25083.eventButton / 2 - 150;
                int a8 = class25083.width / 6 - 5;
                if (a2 <= a8 + 98) {
                    a8 += 105;
                }
                int a9 = a7 + 150 + 150;
                int a10 = a8 + 84 + 10;
                GuiButton a11 = a4.method1959(a, a2);
                if (a11 == null) return;
                Class2508 class25084 = a4;
                String[] a12 = class25084.method1962(class25084.method1960(a11.displayString));
                if (a12 == null) {
                    return;
                }
                a4.drawTexturedModalRect(a7, a8, a9, a10, -536870912, -536870912);
                int n2 = a5 = 0;
                while (n2 < a12.length) {
                    String a13 = a12[a5];
                    int a14 = 0xDDDDDD;
                    if (a13.endsWith("!")) {
                        a14 = 0xFF2020;
                    }
                    int n3 = a8 + 5 + a5 * 11;
                    a4.fontRendererObj.drawStringWithShadow(a13, a7 + 5, n3, a14);
                    n2 = ++a5;
                }
                return;
            }
        }
        Class2508 class25085 = a4;
        class25085.intValue = a;
        class25085.intValue2 = a2;
        a4.longValue = System.currentTimeMillis();
    }

    private GuiButton method1959(int a, int a2) {
        Class2508 a3;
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

    private String method1960(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return a;
        }
        return a.substring(0, a2);
    }

    public void method1961(GuiButton a) {
        if (a.enabled) {
            Class2508 a2;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a2.gameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a2.gameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                Class2508 class2508 = a2;
                class2508.array.gameSettings.loadOptions();
                class2508.array.displayGuiScreen(a2.guiScreen);
            }
            if (a.width != GameSettings$Options.gameSettings$Options58.ordinal()) {
                ScaledResolution a3;
                ScaledResolution scaledResolution = a3 = new ScaledResolution((Minecraft)a2.array);
                int a4 = scaledResolution.getScaledWidth();
                int a5 = scaledResolution.getScaleFactor();
                a2.onResize((Minecraft)a2.array, a4, a5);
            }
        }
    }

    private String[] method1962(String a) {
        if (a.equals("Mipmap Levels")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Visual effect which makes distant objects look better";
            stringArray[1] = "by smoothing the texture details";
            stringArray[2] = "  OFF - no smoothing";
            stringArray[3] = "  1 - minimum smoothing";
            stringArray[4] = "  4 - maximum smoothing";
            stringArray[5] = "This option usually does not affect the performance.";
            return stringArray;
        }
        if (a.equals("Mipmap Type")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Visual effect which makes distant objects look better";
            stringArray[1] = "by smoothing the texture details";
            stringArray[2] = "  Nearest - rough smoothing (fastest)";
            stringArray[3] = "  Linear - normal smoothing";
            stringArray[4] = "  Bilinear - fine smoothing";
            stringArray[5] = "  Trilinear - finest smoothing (slowest)";
            return stringArray;
        }
        if (a.equals("Anisotropic Filtering")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Anisotropic Filtering";
            stringArray[1] = " OFF - (default) standard texture detail (faster)";
            stringArray[2] = " 2-16 - finer details in mipmapped textures (slower)";
            stringArray[3] = "The Anisotropic Filtering restores details in";
            stringArray[4] = "mipmapped textures.";
            stringArray[5] = "When enabled it may substantially decrease the FPS.";
            return stringArray;
        }
        if (a.equals("Antialiasing")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Antialiasing";
            stringArray[1] = " OFF - (default) no antialiasing (faster)";
            stringArray[2] = " 2-16 - antialiased lines and edges (slower)";
            stringArray[3] = "The Antialiasing smooths jagged lines and ";
            stringArray[4] = "sharp color transitions.";
            stringArray[5] = "When enabled it may substantially decrease the FPS.";
            stringArray[6] = "Not all levels are supported by all graphics cards.";
            stringArray[7] = "Effective after a RESTART!";
            return stringArray;
        }
        if (a.equals("Clear Water")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Clear Water";
            stringArray[1] = "  ON - clear, transparent water";
            stringArray[2] = "  OFF - default water";
            return stringArray;
        }
        if (a.equals("Better Grass")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Better Grass";
            stringArray[1] = "  OFF - default side grass texture, fastest";
            stringArray[2] = "  Fast - full side grass texture, slower";
            stringArray[3] = "  Fancy - dynamic side grass texture, slowest";
            return stringArray;
        }
        if (a.equals("Better Snow")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Better Snow";
            stringArray[1] = "  OFF - default snow, faster";
            stringArray[2] = "  ON - better snow, slower";
            stringArray[3] = "Shows snow under transparent blocks (fence, tall grass)";
            stringArray[4] = "when bordering with snow blocks";
            return stringArray;
        }
        if (a.equals("Random Mobs")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Random Mobs";
            stringArray[1] = "  OFF - no random mobs, faster";
            stringArray[2] = "  ON - random mobs, slower";
            stringArray[3] = "Random mobs uses random textures for the game creatures.";
            stringArray[4] = "It needs a texture pack which has multiple mob textures.";
            return stringArray;
        }
        if (a.equals("Swamp Colors")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Swamp Colors";
            stringArray[1] = "  ON - use swamp colors (default), slower";
            stringArray[2] = "  OFF - do not use swamp colors, faster";
            stringArray[3] = "The swamp colors affect grass, leaves, vines and water.";
            return stringArray;
        }
        if (a.equals("Smooth Biomes")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Smooth Biomes";
            stringArray[1] = "  ON - smoothing of biome borders (default), slower";
            stringArray[2] = "  OFF - no smoothing of biome borders, faster";
            stringArray[3] = "The smoothing of biome borders is done by sampling and";
            stringArray[4] = "averaging the color of all surrounding blocks.";
            stringArray[5] = "Affected are grass, leaves, vines and water.";
            return stringArray;
        }
        if (a.equals("Custom FontManager")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Custom FontManager";
            stringArray[1] = "  ON - uses custom fonts (default), slower";
            stringArray[2] = "  OFF - uses default font, faster";
            stringArray[3] = "The custom fonts are supplied by the current";
            stringArray[4] = "texture pack";
            return stringArray;
        }
        if (a.equals("Custom Colors")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Custom Colors";
            stringArray[1] = "  ON - uses custom colors (default), slower";
            stringArray[2] = "  OFF - uses default colors, faster";
            stringArray[3] = "The custom colors are supplied by the current";
            stringArray[4] = "texture pack";
            return stringArray;
        }
        if (a.equals("Show Capes")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Show Capes";
            stringArray[1] = "  ON - show player capes (default)";
            stringArray[2] = "  OFF - do not show player capes";
            return stringArray;
        }
        if (a.equals("Connected Textures")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Connected Textures";
            stringArray[1] = "  OFF - no connected textures (default)";
            stringArray[2] = "  Fast - fast connected textures";
            stringArray[3] = "  Fancy - fancy connected textures";
            stringArray[4] = "Connected textures joins the textures of glass,";
            stringArray[5] = "sandstone and bookshelves when placed next to";
            stringArray[6] = "each other. The connected textures are supplied";
            stringArray[7] = "by the current texture pack.";
            return stringArray;
        }
        if (a.equals("Far View")) {
            String[] stringArray = new String[7];
            stringArray[0] = "Far View";
            stringArray[1] = " OFF - (default) standard view distance";
            stringArray[2] = " ON - 3x view distance";
            stringArray[3] = "Far View is very resource demanding!";
            stringArray[4] = "3x view distance => 9x chunks to be loaded => FPS / 9";
            stringArray[5] = "Standard view distances: 32, 64, 128, 256";
            stringArray[6] = "Far view distances: 96, 192, 384, 512";
            return stringArray;
        }
        if (a.equals("Natural Textures")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Natural Textures";
            stringArray[1] = "  OFF - no natural textures (default)";
            stringArray[2] = "  ON - use natural textures";
            stringArray[3] = "Natural textures remove the gridlike pattern";
            stringArray[4] = "created by repeating blocks of the same type.";
            stringArray[5] = "It uses rotated and flipped variants of the base";
            stringArray[6] = "block texture. The configuration for the natural";
            stringArray[7] = "textures is supplied by the current texture pack";
            return stringArray;
        }
        if (a.equals("Custom Sky")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Custom Sky";
            stringArray[1] = "  ON - custom sky textures (default), slow";
            stringArray[2] = "  OFF - default sky, faster";
            stringArray[3] = "The custom sky textures are supplied by the current";
            stringArray[4] = "texture pack";
            return stringArray;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public Class2508(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        Class2508 a2;
        Class2508 class2508 = a2;
        Class2508 class25082 = a2;
        Class2508 class25083 = a2;
        class25083.text = "Quality Settings";
        class25083.intValue = 0;
        class25082.intValue2 = 0;
        class25082.longValue = 0L;
        class2508.guiScreen = a;
        class2508.gameSettings = gameSettings;
    }
}


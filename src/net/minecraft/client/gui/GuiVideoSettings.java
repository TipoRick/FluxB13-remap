/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;
import today.flux.gui.Class2502;
import today.flux.gui.Class2508;
import today.flux.gui.Class2662;
import today.flux.gui.Class2772;
import today.flux.gui.Class2996;

public class GuiVideoSettings
extends GuiScreen {
    private int intValue;
    private GuiScreen parentGuiScreen;
    public String screenTitle;
    private boolean flag;
    private GameSettings guiGameSettings;
    private static GameSettings$Options[] videoOptions;
    private int intValue2;
    private long longValue;

    /*
     * WARNING - void declaration
     */
    public GuiVideoSettings(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiVideoSettings a2;
        GuiVideoSettings guiVideoSettings = a2;
        GuiVideoSettings guiVideoSettings2 = a2;
        GuiVideoSettings guiVideoSettings3 = a2;
        guiVideoSettings3.screenTitle = "Video Settings";
        guiVideoSettings3.intValue = 0;
        guiVideoSettings2.intValue2 = 0;
        guiVideoSettings2.longValue = 0L;
        guiVideoSettings.parentGuiScreen = a;
        guiVideoSettings.guiGameSettings = gameSettings;
    }

    @Override
    public void initGui() {
        int a;
        int n;
        GuiVideoSettings a2;
        a2.screenTitle = I18n.format("options.videoTitle", new Object[0]);
        a2.buttonList.clear();
        a2.flag = false;
        String[] stringArray = new String[3];
        stringArray[0] = "sun.arch.data.model";
        stringArray[1] = "com.ibm.vm.bitmode";
        stringArray[2] = "os.arch";
        String[] stringArray2 = stringArray;
        int n2 = stringArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a3 = stringArray2[n];
            String a4 = System.getProperty(a3);
            if (a4 != null && a4.contains("64")) {
                a2.flag = true;
                break;
            }
            n3 = ++n;
        }
        boolean a5 = false;
        boolean a6 = !a2.flag;
        GameSettings$Options[] a7 = videoOptions;
        int a8 = videoOptions.length;
        int a9 = 0;
        int n4 = a9 = 0;
        while (n4 < a8) {
            GameSettings$Options a10 = a7[a9];
            if (a10 != null) {
                GuiVideoSettings guiVideoSettings = a2;
                a = guiVideoSettings.eventButton / 2 - 155 + a9 % 2 * 160;
                int a11 = guiVideoSettings.width / 6 + 21 * (a9 / 2) - 10;
                GuiVideoSettings guiVideoSettings2 = a2;
                if (a10.getEnumFloat()) {
                    guiVideoSettings2.buttonList.add(new GuiOptionSlider(a10.returnEnumOrdinal(), a, a11, a10));
                } else {
                    GameSettings$Options gameSettings$Options = a10;
                    guiVideoSettings2.buttonList.add(new GuiOptionButton(a10.returnEnumOrdinal(), a, a11, gameSettings$Options, a2.guiGameSettings.getKeyBinding(gameSettings$Options)));
                }
            }
            n4 = ++a9;
        }
        GuiVideoSettings guiVideoSettings = a2;
        int a12 = guiVideoSettings.width / 6 + 21 * (a9 / 2) - 10;
        a = 0;
        a = guiVideoSettings.eventButton / 2 - 155 + 160;
        guiVideoSettings.buttonList.add(new GuiOptionButton(202, a, a12, "Quality..."));
        a12 += 21;
        GuiVideoSettings guiVideoSettings3 = a2;
        a = guiVideoSettings3.eventButton / 2 - 155 + 0;
        guiVideoSettings3.buttonList.add(new GuiOptionButton(201, a, a12, "Details..."));
        GuiVideoSettings guiVideoSettings4 = a2;
        a = guiVideoSettings4.eventButton / 2 - 155 + 160;
        guiVideoSettings4.buttonList.add(new GuiOptionButton(212, a, a12, "Performance..."));
        a12 += 21;
        GuiVideoSettings guiVideoSettings5 = a2;
        a = guiVideoSettings5.eventButton / 2 - 155 + 0;
        guiVideoSettings5.buttonList.add(new GuiOptionButton(211, a, a12, "Animations..."));
        GuiVideoSettings guiVideoSettings6 = a2;
        a = guiVideoSettings6.eventButton / 2 - 155 + 160;
        guiVideoSettings6.buttonList.add(new GuiOptionButton(222, a, a12, "Other..."));
        guiVideoSettings.buttonList.add(new GuiButton(200, a2.eventButton / 2 - 100, a2.width / 6 + 168 + 11, I18n.format("gui.done", new Object[0])));
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiVideoSettings a4;
        GuiVideoSettings guiVideoSettings = this;
        guiVideoSettings();
        GuiVideoSettings guiVideoSettings2 = a4;
        guiVideoSettings2.drawCenteredString(guiVideoSettings.fontRendererObj, this.screenTitle, guiVideoSettings2.eventButton / 2, a4.flag ? 20 : 5, 0xFFFFFF);
        if (!a4.flag) {
            if (a4.guiGameSettings.intValue10 > 8) {
                // empty if block
            }
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
        if (Math.abs((int)(a3 - a4.intValue)) <= 5) {
            if (Math.abs((int)(a2 - a4.intValue2)) <= 5) {
                int a5;
                int a6 = 700;
                if (System.currentTimeMillis() < a4.longValue + (long)a6) return;
                GuiVideoSettings guiVideoSettings3 = a4;
                int a7 = guiVideoSettings3.eventButton / 2 - 150;
                int a8 = guiVideoSettings3.width / 6 - 5;
                if (a2 <= a8 + 98) {
                    a8 += 105;
                }
                int a9 = a7 + 150 + 150;
                int a10 = a8 + 84 + 10;
                GuiButton a11 = a4.method1846((int)a3, (int)a2);
                if (a11 == null) return;
                GuiVideoSettings guiVideoSettings4 = a4;
                String[] a12 = guiVideoSettings4.method1844(guiVideoSettings4.method1843(a11.displayString));
                if (a12 == null) {
                    return;
                }
                a4.drawTexturedModalRect(a7, a8, a9, a10, -536870912, -536870912);
                int n3 = a5 = 0;
                while (n3 < a12.length) {
                    String a13 = a12[a5];
                    int n4 = a8 + 5 + a5 * 11;
                    a4.fontRendererObj.drawStringWithShadow(a13, a7 + 5, n4, 0xDDDDDD);
                    n3 = ++a5;
                }
                return;
            }
        }
        GuiVideoSettings guiVideoSettings5 = a4;
        guiVideoSettings5.intValue = a3;
        guiVideoSettings5.intValue2 = a2;
        a4.longValue = System.currentTimeMillis();
    }

    private String method1843(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return a;
        }
        return a.substring(0, a2);
    }

    public static void handleMouseInput() {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[13];
        gameSettings$OptionsArray[0] = GameSettings$Options.MIPMAP_LEVELS;
        gameSettings$OptionsArray[1] = GameSettings$Options.GAMMA;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options35;
        gameSettings$OptionsArray[3] = GameSettings$Options.gameSettings$Options18;
        gameSettings$OptionsArray[4] = GameSettings$Options.CHAT_WIDTH;
        gameSettings$OptionsArray[5] = GameSettings$Options.gameSettings$Options47;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options51;
        gameSettings$OptionsArray[7] = GameSettings$Options.gameSettings$Options19;
        gameSettings$OptionsArray[8] = GameSettings$Options.RENDER_DISTANCE;
        gameSettings$OptionsArray[9] = GameSettings$Options.STREAM_COMPRESSION;
        gameSettings$OptionsArray[10] = GameSettings$Options.gameSettings$Options2;
        gameSettings$OptionsArray[11] = GameSettings$Options.gameSettings$Options25;
        gameSettings$OptionsArray[12] = GameSettings$Options.gameSettings$Options11;
        videoOptions = gameSettings$OptionsArray;
    }

    private String[] method1844(String a) {
        if (a.equals("Graphics")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Visual quality";
            stringArray[1] = "  Fast  - lower quality, faster";
            stringArray[2] = "  Fancy - higher quality, slower";
            stringArray[3] = "Changes the appearance of clouds, leaves, water,";
            stringArray[4] = "shadows and grass sides.";
            return stringArray;
        }
        if (a.equals("Render Distance")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Visible distance";
            stringArray[1] = "  2 Tiny - 32m (fastest)";
            stringArray[2] = "  4 Short - 64m (faster)";
            stringArray[3] = "  8 Old - 128m";
            stringArray[4] = "  16 Far - 256m (slower)";
            stringArray[5] = "  32 Extreme - 512m (slowest!)";
            stringArray[6] = "The Extreme view distance is very resource demanding!";
            stringArray[7] = "Values over 16 Far are only effective in local worlds.";
            return stringArray;
        }
        if (a.equals("Smooth Lighting")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Smooth lighting";
            stringArray[1] = "  OFF - no smooth lighting (faster)";
            stringArray[2] = "  Minimum - simple smooth lighting (slower)";
            stringArray[3] = "  Maximum - complex smooth lighting (slowest)";
            return stringArray;
        }
        if (a.equals("Smooth Lighting Level")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Smooth lighting level";
            stringArray[1] = "  OFF - no shadows";
            stringArray[2] = "  50% - light shadows";
            stringArray[3] = "  100% - dark shadows";
            return stringArray;
        }
        if (a.equals("Max Framerate")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Max framerate";
            stringArray[1] = "  VSync - limit to monitor framerate (60, 30, 20)";
            stringArray[2] = "  5-255 - variable";
            stringArray[3] = "  Unlimited - no limit (fastest)";
            stringArray[4] = "The framerate limit decreases the FPS even if";
            stringArray[5] = "the limit value is not reached.";
            return stringArray;
        }
        if (a.equals("View Bobbing")) {
            String[] stringArray = new String[2];
            stringArray[0] = "More realistic movement.";
            stringArray[1] = "When using mipmaps set it to OFF for best results.";
            return stringArray;
        }
        if (a.equals("GUI Scale")) {
            String[] stringArray = new String[2];
            stringArray[0] = "GUI Scale";
            stringArray[1] = "Smaller GUI might be faster";
            return stringArray;
        }
        if (a.equals("Server Textures")) {
            String[] stringArray = new String[2];
            stringArray[0] = "Server textures";
            stringArray[1] = "Use the resource pack recommended by the server";
            return stringArray;
        }
        if (a.equals("Advanced OpenGL")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Detect and render only visible geometry";
            stringArray[1] = "  OFF - all geometry is rendered (slower)";
            stringArray[2] = "  Fast - only visible geometry is rendered (fastest)";
            stringArray[3] = "  Fancy - conservative, avoids visual artifacts (faster)";
            stringArray[4] = "The option is available only if it is supported by the ";
            stringArray[5] = "graphic card.";
            return stringArray;
        }
        if (a.equals("Fog")) {
            String[] stringArray = new String[6];
            stringArray[0] = "Fog type";
            stringArray[1] = "  Fast - faster fog";
            stringArray[2] = "  Fancy - slower fog, looks better";
            stringArray[3] = "  OFF - no fog, fastest";
            stringArray[4] = "The fancy fog is available only if it is supported by the ";
            stringArray[5] = "graphic card.";
            return stringArray;
        }
        if (a.equals("Fog Start")) {
            String[] stringArray = new String[4];
            stringArray[0] = "Fog start";
            stringArray[1] = "  0.2 - the fog starts near the player";
            stringArray[2] = "  0.8 - the fog starts far from the player";
            stringArray[3] = "This option usually does not affect the performance.";
            return stringArray;
        }
        if (a.equals("Brightness")) {
            String[] stringArray = new String[5];
            stringArray[0] = "Increases the brightness of darker objects";
            stringArray[1] = "  OFF - standard brightness";
            stringArray[2] = "  100% - maximum brightness for darker objects";
            stringArray[3] = "This options does not change the brightness of ";
            stringArray[4] = "fully black objects";
            return stringArray;
        }
        if (a.equals("Chunk Loading")) {
            String[] stringArray = new String[8];
            stringArray[0] = "Chunk Loading";
            stringArray[1] = "  Default - unstable FPS when loading chunks";
            stringArray[2] = "  Smooth - stable FPS";
            stringArray[3] = "  Multi-Core - stable FPS, 3x faster world loading";
            stringArray[4] = "Smooth and Multi-Core remove the stuttering and ";
            stringArray[5] = "freezes caused by chunk loading.";
            stringArray[6] = "Multi-Core can speed up 3x the world loading and";
            stringArray[7] = "increase FPS by using a second CPU core.";
            return stringArray;
        }
        if (a.equals("Alternate Blocks")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Alternate Blocks";
            stringArray[1] = "Uses alternative block models for some blocks.";
            stringArray[2] = "Depends on the selected resource pack.";
            return stringArray;
        }
        if (a.equals("Use VBOs")) {
            String[] stringArray = new String[3];
            stringArray[0] = "Vertex Buffer Objects";
            stringArray[1] = "Uses an alternative rendering model which is usually";
            stringArray[2] = "faster (5-10%) than the default rendering.";
            return stringArray;
        }
        if (a.equals("3D Anaglyph")) {
            String[] stringArray = new String[4];
            stringArray[0] = "3D Anaglyph";
            stringArray[1] = "Enables a stereoscopic 3D effect using different colors";
            stringArray[2] = "for each eye.";
            stringArray[3] = "Requires red-cyan glasses for proper viewing.";
            return stringArray;
        }
        return null;
    }

    public static int getXPosition(GuiButton a) {
        return a.xPosition;
    }

    /*
     * Unable to fully structure code
     */
    private GuiButton method1846(int a, int a) {
        v0 = a = 0;
        while (v0 < a.buttonList.size()) {
            a = (GuiButton)a.buttonList.get(a);
            if (a < a.height || a < a.id) ** GOTO lbl-1000
            v1 = a;
            if (a >= v1.height + v1.yPosition) ** GOTO lbl-1000
            v2 = a;
            if (a < v2.id + v2.xPosition) {
                v3 = true;
            } else lbl-1000:
            // 3 sources

            {
                v3 = false;
            }
            a = v3;
            if (a) {
                return a;
            }
            v0 = ++a;
        }
        return null;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            Object a2;
            GuiVideoSettings a3;
            int a4 = a3.guiGameSettings.intValue27;
            if (a.width < 200 && a instanceof GuiOptionButton) {
                a3.guiGameSettings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a3.guiGameSettings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                GuiVideoSettings guiVideoSettings = a3;
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).gameSettings.loadOptions();
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen(a3.parentGuiScreen);
            }
            if (a3.guiGameSettings.intValue27 != a4) {
                a2 = new ScaledResolution((Minecraft)((Object)a3.screenTitle));
                ScaledResolution scaledResolution = a2;
                int a5 = scaledResolution.getScaledWidth();
                int a6 = scaledResolution.getScaleFactor();
                a3.onResize((Minecraft)((Object)a3.screenTitle), a5, a6);
            }
            if (a.width == 201) {
                ((Minecraft)((Object)a3.screenTitle)).gameSettings.loadOptions();
                GuiVideoSettings guiVideoSettings = a3;
                a2 = new Class2662(guiVideoSettings, a3.guiGameSettings);
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen((GuiScreen)a2);
            }
            if (a.width == 202) {
                ((Minecraft)((Object)a3.screenTitle)).gameSettings.loadOptions();
                GuiVideoSettings guiVideoSettings = a3;
                a2 = new Class2508(guiVideoSettings, a3.guiGameSettings);
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen((GuiScreen)a2);
            }
            if (a.width == 211) {
                ((Minecraft)((Object)a3.screenTitle)).gameSettings.loadOptions();
                GuiVideoSettings guiVideoSettings = a3;
                a2 = new Class2996(guiVideoSettings, a3.guiGameSettings);
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen((GuiScreen)a2);
            }
            if (a.width == 212) {
                ((Minecraft)((Object)a3.screenTitle)).gameSettings.loadOptions();
                GuiVideoSettings guiVideoSettings = a3;
                a2 = new Class2502(guiVideoSettings, a3.guiGameSettings);
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen((GuiScreen)a2);
            }
            if (a.width == 222) {
                ((Minecraft)((Object)a3.screenTitle)).gameSettings.loadOptions();
                GuiVideoSettings guiVideoSettings = a3;
                a2 = new Class2772(guiVideoSettings, a3.guiGameSettings);
                ((Minecraft)((Object)guiVideoSettings.screenTitle)).displayGuiScreen((GuiScreen)a2);
            }
            if (a.width == GameSettings$Options.CHAT_WIDTH.ordinal()) {
                return;
            }
        }
    }

    public static int getYPosition(GuiButton a) {
        return a.yPosition;
    }
}


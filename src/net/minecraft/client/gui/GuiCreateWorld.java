/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateFlatWorld;
import net.minecraft.client.gui.GuiCustomizeWorldScreen;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.input.Keyboard;
import today.flux.misc.Class1406;

public class GuiCreateWorld
extends GuiScreen {
    private String field_146336_i;
    private String gameMode;
    private String field_175300_s;
    private GuiButton btnGameMode;
    private int selectedIndex;
    private boolean field_146341_s;
    private GuiButton btnMoreOptions;
    private GuiTextField field_146333_g;
    private String field_146323_G;
    public String field_146328_H;
    private GuiButton btnMapFeatures;
    private GuiButton btnBonusItems;
    private GuiButton btnMapType;
    private GuiScreen parentScreen;
    private GuiButton btnAllowCommands;
    private boolean allowCheats;
    private boolean field_146339_u;
    private static final String[] disallowedFilenames;
    private GuiButton btnCustomizeType;
    private boolean field_146338_v;
    private String field_146329_I;
    private boolean field_146337_w;
    private GuiTextField field_146335_h;
    private String field_146330_J;
    private String chunkProviderSettingsJson;
    private boolean field_146345_x;
    private boolean field_146344_y;

    @Override
    public void updateScreen() {
        GuiCreateWorld a;
        GuiCreateWorld guiCreateWorld = a;
        guiCreateWorld.field_146333_g.setCursorPositionEnd();
        guiCreateWorld.field_146335_h.setCursorPositionEnd();
    }

    @Override
    public void initGui() {
        GuiCreateWorld a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiCreateWorld guiCreateWorld = a;
        guiCreateWorld.btnMapType.clear();
        guiCreateWorld.btnMapType.add(new GuiButton(0, (int)(a.btnCustomizeType / 2 - 155), a.field_146339_u - 28, 150, 20, I18n.format("selectWorld.create", new Object[0])));
        a.btnMapType.add(new GuiButton(1, (int)(a.btnCustomizeType / 2 + 5), a.field_146339_u - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        a.btnMoreOptions = new GuiButton(2, (int)(a.btnCustomizeType / 2 - 75), 115, 150, 20, I18n.format("selectWorld.gameMode", new Object[0]));
        a.btnMapType.add(a.btnMoreOptions);
        a.btnMapType = new GuiButton(3, (int)(a.btnCustomizeType / 2 - 75), 187, 150, 20, I18n.format("selectWorld.moreWorldOptions", new Object[0]));
        a.btnMapType.add(a.btnMapType);
        a.btnBonusItems = new GuiButton(4, (int)(a.btnCustomizeType / 2 - 155), 100, 150, 20, I18n.format("selectWorld.mapFeatures", new Object[0]));
        a.btnMapType.add(a.btnBonusItems);
        a.btnBonusItems.visible = false;
        a.btnAllowCommands = new GuiButton(7, (int)(a.btnCustomizeType / 2 + 5), 151, 150, 20, I18n.format("selectWorld.bonusItems", new Object[0]));
        a.btnMapType.add(a.btnAllowCommands);
        a.btnAllowCommands.visible = false;
        a.btnMapFeatures = new GuiButton(5, (int)(a.btnCustomizeType / 2 + 5), 100, 150, 20, I18n.format("selectWorld.mapType", new Object[0]));
        a.btnMapType.add(a.btnMapFeatures);
        a.btnMapFeatures.visible = false;
        a.btnGameMode = new GuiButton(6, (int)(a.btnCustomizeType / 2 - 155), 151, 150, 20, I18n.format("selectWorld.allowCommands", new Object[0]));
        a.btnMapType.add(a.btnGameMode);
        a.btnGameMode.visible = false;
        a.btnCustomizeType = new GuiButton(8, (int)(a.btnCustomizeType / 2 + 5), 120, 150, 20, I18n.format("selectWorld.customizeType", new Object[0]));
        a.btnMapType.add(a.btnCustomizeType);
        GuiCreateWorld guiCreateWorld2 = a;
        guiCreateWorld2.btnCustomizeType.visible = false;
        GuiCreateWorld guiCreateWorld3 = a;
        guiCreateWorld2.field_146333_g = new GuiTextField(9, (FontRenderer)((Object)guiCreateWorld3.btnBonusItems), (int)(guiCreateWorld3.btnCustomizeType / 2 - 100), 60, 200, 20);
        a.field_146333_g.setVisible(true);
        guiCreateWorld2.field_146333_g.writeText(a.field_146323_G);
        GuiCreateWorld guiCreateWorld4 = a;
        GuiCreateWorld guiCreateWorld5 = a;
        guiCreateWorld2.field_146335_h = new GuiTextField(10, (FontRenderer)((Object)guiCreateWorld5.btnBonusItems), (int)(guiCreateWorld5.btnCustomizeType / 2 - 100), 60, 200, 20);
        guiCreateWorld2.field_146335_h.writeText(a.gameMode);
        guiCreateWorld2.func_146316_a(guiCreateWorld2.field_146338_v);
        guiCreateWorld2.onGuiClosed();
        guiCreateWorld2.func_146315_i();
    }

    /*
     * WARNING - void declaration
     */
    public GuiCreateWorld(GuiScreen guiScreen) {
        void a;
        GuiCreateWorld a2;
        GuiCreateWorld guiCreateWorld = a2;
        GuiCreateWorld guiCreateWorld2 = a2;
        GuiCreateWorld guiCreateWorld3 = a2;
        guiCreateWorld3.field_146336_i = "survival";
        guiCreateWorld3.allowCheats = true;
        guiCreateWorld2.field_146328_H = "";
        guiCreateWorld2.parentScreen = a;
        guiCreateWorld.gameMode = "";
        guiCreateWorld.field_146323_G = I18n.format("selectWorld.newWorld", new Object[0]);
    }

    public void func_146314_g() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    public static String func_146317_a(ISaveFormat a, String a2) {
        int n;
        a2 = a2.replaceAll("[\\./\"]", "_");
        String[] stringArray = disallowedFilenames;
        int n2 = disallowedFilenames.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a3 = stringArray[n];
            if (a2.equalsIgnoreCase(a3)) {
                a2 = new StringBuilder().insert(0, "_").append(a2).append("_").toString();
            }
            n3 = ++n;
        }
        ISaveFormat iSaveFormat = a;
        while (iSaveFormat.getWorldInfo(a2) != null) {
            a2 = new StringBuilder().insert(0, a2).append("-").toString();
            iSaveFormat = a;
        }
        return a2;
    }

    private void func_146316_a(boolean a) {
        GuiCreateWorld guiCreateWorld;
        GuiCreateWorld a2;
        a2.field_146338_v = a;
        if (WorldType.worldTypes[a2.selectedIndex] == WorldType.LARGE_BIOMES) {
            a2.btnMoreOptions.visible = !a2.field_146338_v;
            a2.btnMoreOptions.enabled = false;
            if (a2.field_175300_s == null) {
                a2.field_175300_s = a2.field_146336_i;
            }
            guiCreateWorld = a2;
            a2.field_146336_i = "spectator";
            a2.btnBonusItems.visible = false;
            a2.btnAllowCommands.visible = false;
            a2.btnMapFeatures.visible = a2.field_146338_v;
            a2.btnGameMode.visible = false;
            a2.btnCustomizeType.visible = false;
        } else {
            a2.btnMoreOptions.visible = !a2.field_146338_v;
            a2.btnMoreOptions.enabled = true;
            if (a2.field_175300_s != null) {
                a2.field_146336_i = a2.field_175300_s;
                a2.field_175300_s = null;
            }
            a2.btnBonusItems.visible = a2.field_146338_v && WorldType.worldTypes[a2.selectedIndex] != WorldType.DEFAULT_1_1;
            a2.btnAllowCommands.visible = a2.field_146338_v;
            a2.btnMapFeatures.visible = a2.field_146338_v;
            a2.btnGameMode.visible = a2.field_146338_v;
            a2.btnCustomizeType.visible = a2.field_146338_v && (WorldType.worldTypes[a2.selectedIndex] == WorldType.CUSTOMIZED || WorldType.worldTypes[a2.selectedIndex] == WorldType.DEFAULT_1_1);
            guiCreateWorld = a2;
        }
        guiCreateWorld.func_146315_i();
        GuiCreateWorld guiCreateWorld2 = a2;
        if (a2.field_146338_v) {
            guiCreateWorld2.btnMapType.displayString = I18n.format("gui.done", new Object[0]);
            return;
        }
        guiCreateWorld2.btnMapType.displayString = I18n.format("selectWorld.moreWorldOptions", new Object[0]);
    }

    private void func_146319_h() {
        GuiCreateWorld a;
        GuiCreateWorld guiCreateWorld = a;
        guiCreateWorld.func_146316_a(!guiCreateWorld.field_146338_v);
    }

    @Override
    private void onGuiClosed() {
        int n;
        GuiCreateWorld a;
        a.chunkProviderSettingsJson = a.field_146333_g.getText().trim();
        char[] cArray = Class1406.array;
        int n2 = Class1406.array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            char a2 = cArray[n];
            a.chunkProviderSettingsJson = a.chunkProviderSettingsJson.replace(a2, '_');
            n3 = ++n;
        }
        if (StringUtils.isEmpty((CharSequence)a.chunkProviderSettingsJson)) {
            a.chunkProviderSettingsJson = "World";
        }
        a.chunkProviderSettingsJson = GuiCreateWorld.func_146317_a(((Minecraft)((Object)a.field_146335_h)).getSaveLoader(), a.chunkProviderSettingsJson);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiCreateWorld a3;
        block7: {
            block6: {
                int n;
                if (a3.field_146333_g.getEnableBackgroundDrawing() && !a3.field_146338_v) {
                    int n2 = a2;
                    n = n2;
                    a3.field_146333_g.textboxKeyTyped(a, n2);
                    a3.field_146323_G = a3.field_146333_g.getText();
                } else {
                    if (a3.field_146335_h.getEnableBackgroundDrawing() && a3.field_146338_v) {
                        a3.field_146335_h.textboxKeyTyped(a, a2);
                        a3.gameMode = a3.field_146335_h.getText();
                    }
                    n = a2;
                }
                if (n == 28) break block6;
                if (a2 != 156) break block7;
            }
            GuiCreateWorld guiCreateWorld = a3;
            guiCreateWorld.actionPerformed((GuiButton)guiCreateWorld.btnMapType.get(0));
        }
        ((GuiButton)a3.btnMapType.get((int)0)).enabled = a3.field_146333_g.getText().length() > 0;
        a3.onGuiClosed();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiCreateWorld a2;
            if (a.width == 1) {
                GuiCreateWorld guiCreateWorld = a2;
                ((Minecraft)((Object)guiCreateWorld.field_146335_h)).displayGuiScreen(guiCreateWorld.parentScreen);
                return;
            }
            if (a.width == 0) {
                ((Minecraft)((Object)a2.field_146335_h)).displayGuiScreen(null);
                if (a2.field_146345_x) {
                    return;
                }
                a2.field_146345_x = true;
                long a3 = new Random().nextLong();
                String a4 = a2.field_146335_h.getText();
                if (!StringUtils.isEmpty((CharSequence)a4)) {
                    try {
                        long a5 = Long.parseLong(a4);
                        if (a5 != 0L) {
                            a3 = a5;
                        }
                    }
                    catch (NumberFormatException a6) {
                        a3 = a4.hashCode();
                    }
                }
                GuiCreateWorld guiCreateWorld = a2;
                WorldSettings$GameType a7 = WorldSettings$GameType.getByName(guiCreateWorld.field_146336_i);
                GuiCreateWorld guiCreateWorld2 = a2;
                WorldSettings a8 = new WorldSettings(a3, a7, guiCreateWorld2.allowCheats, guiCreateWorld2.field_146344_y, WorldType.worldTypes[a2.selectedIndex]);
                a8.setWorldName(a2.field_146328_H);
                if (guiCreateWorld.field_146337_w && !a2.field_146344_y) {
                    a8.enableBonusChest();
                }
                if (a2.field_146339_u && !a2.field_146344_y) {
                    a8.enableCommands();
                }
                GuiCreateWorld guiCreateWorld3 = a2;
                ((Minecraft)((Object)guiCreateWorld3.field_146335_h)).launchIntegratedServer(guiCreateWorld3.chunkProviderSettingsJson, a2.field_146333_g.getText().trim(), a8);
                return;
            }
            if (a.width == 3) {
                a2.func_146319_h();
                return;
            }
            if (a.width == 2) {
                GuiCreateWorld guiCreateWorld;
                if (a2.field_146336_i.equals("survival")) {
                    if (!a2.field_146341_s) {
                        a2.field_146339_u = false;
                    }
                    GuiCreateWorld guiCreateWorld4 = a2;
                    guiCreateWorld = guiCreateWorld4;
                    GuiCreateWorld guiCreateWorld5 = a2;
                    a2.field_146344_y = false;
                    guiCreateWorld5.field_146336_i = "hardcore";
                    guiCreateWorld4.field_146344_y = true;
                    guiCreateWorld5.btnGameMode.enabled = false;
                    guiCreateWorld4.btnAllowCommands.enabled = false;
                    guiCreateWorld4.func_146315_i();
                } else if (a2.field_146336_i.equals("hardcore")) {
                    if (!a2.field_146341_s) {
                        a2.field_146339_u = true;
                    }
                    guiCreateWorld = a2;
                    GuiCreateWorld guiCreateWorld6 = a2;
                    guiCreateWorld6.field_146344_y = false;
                    guiCreateWorld6.field_146336_i = "creative";
                    a2.func_146315_i();
                    a2.field_146344_y = false;
                    a2.btnGameMode.enabled = true;
                    a2.btnAllowCommands.enabled = true;
                } else {
                    if (!a2.field_146341_s) {
                        a2.field_146339_u = false;
                    }
                    guiCreateWorld = a2;
                    GuiCreateWorld guiCreateWorld7 = a2;
                    a2.field_146336_i = "survival";
                    a2.func_146315_i();
                    guiCreateWorld7.btnGameMode.enabled = true;
                    guiCreateWorld7.btnAllowCommands.enabled = true;
                    guiCreateWorld7.field_146344_y = false;
                }
                guiCreateWorld.func_146315_i();
                return;
            }
            if (a.width == 4) {
                a2.allowCheats = !a2.allowCheats;
                a2.func_146315_i();
                return;
            }
            if (a.width == 7) {
                a2.field_146337_w = !a2.field_146337_w;
                a2.func_146315_i();
                return;
            }
            if (a.width == 5) {
                GuiCreateWorld guiCreateWorld = a2;
                ++guiCreateWorld.selectedIndex;
                if (guiCreateWorld.selectedIndex >= WorldType.worldTypes.length) {
                    a2.selectedIndex = 0;
                }
                block2: while (true) {
                    GuiCreateWorld guiCreateWorld8 = a2;
                    while (!guiCreateWorld8.func_175299_g()) {
                        GuiCreateWorld guiCreateWorld9 = a2;
                        ++guiCreateWorld9.selectedIndex;
                        if (guiCreateWorld9.selectedIndex < WorldType.worldTypes.length) continue block2;
                        guiCreateWorld8 = a2;
                        a2.selectedIndex = 0;
                    }
                    break;
                }
                GuiCreateWorld guiCreateWorld10 = a2;
                guiCreateWorld10.field_146328_H = "";
                guiCreateWorld10.func_146315_i();
                guiCreateWorld10.func_146316_a(guiCreateWorld10.field_146338_v);
                return;
            }
            if (a.width == 6) {
                a2.field_146341_s = true;
                a2.field_146339_u = !a2.field_146339_u;
                a2.func_146315_i();
                return;
            }
            if (a.width == 8) {
                if (WorldType.worldTypes[a2.selectedIndex] == WorldType.CUSTOMIZED) {
                    GuiCreateWorld guiCreateWorld = a2;
                    ((Minecraft)((Object)a2.field_146335_h)).displayGuiScreen(new GuiCreateFlatWorld(guiCreateWorld, guiCreateWorld.field_146328_H));
                    return;
                }
                GuiCreateWorld guiCreateWorld = a2;
                ((Minecraft)((Object)a2.field_146335_h)).displayGuiScreen(new GuiCustomizeWorldScreen(guiCreateWorld, guiCreateWorld.field_146328_H));
            }
        }
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiCreateWorld guiCreateWorld;
        block4: {
            GuiCreateWorld a4;
            block3: {
                block2: {
                    GuiCreateWorld guiCreateWorld2 = a4;
                    guiCreateWorld2();
                    guiCreateWorld2.drawCenteredString((FontRenderer)((Object)guiCreateWorld2.btnBonusItems), I18n.format("selectWorld.create", new Object[0]), (int)(a4.btnCustomizeType / 2), 20, -1);
                    if (!a4.field_146338_v) break block2;
                    GuiCreateWorld guiCreateWorld3 = a4;
                    guiCreateWorld3.drawString((FontRenderer)((Object)guiCreateWorld3.btnBonusItems), I18n.format("selectWorld.enterSeed", new Object[0]), (int)(a4.btnCustomizeType / 2 - 100), 47, -6250336);
                    GuiCreateWorld guiCreateWorld4 = a4;
                    guiCreateWorld4.drawString((FontRenderer)((Object)guiCreateWorld4.btnBonusItems), I18n.format("selectWorld.seedInfo", new Object[0]), (int)(a4.btnCustomizeType / 2 - 100), 85, -6250336);
                    if (a4.btnBonusItems.visible) {
                        GuiCreateWorld guiCreateWorld5 = a4;
                        guiCreateWorld5.drawString((FontRenderer)((Object)guiCreateWorld5.btnBonusItems), I18n.format("selectWorld.mapFeatures.info", new Object[0]), (int)(a4.btnCustomizeType / 2 - 150), 122, -6250336);
                    }
                    if (a4.btnGameMode.visible) {
                        GuiCreateWorld guiCreateWorld6 = a4;
                        guiCreateWorld6.drawString((FontRenderer)((Object)guiCreateWorld6.btnBonusItems), I18n.format("selectWorld.allowCommands.info", new Object[0]), (int)(a4.btnCustomizeType / 2 - 150), 172, -6250336);
                    }
                    a4.field_146335_h.drawTextBox();
                    if (!WorldType.worldTypes[a4.selectedIndex].showWorldInfoNotice()) break block3;
                    ((FontRenderer)((Object)a4.btnBonusItems)).drawSplitString(I18n.format(WorldType.worldTypes[a4.selectedIndex].getTranslateName(), new Object[0]), a4.btnMapFeatures.height + 2, a4.btnMapFeatures.id + 22, a4.btnMapFeatures.getButtonWidth(), 0xA0A0A0);
                    guiCreateWorld = a4;
                    break block4;
                }
                GuiCreateWorld guiCreateWorld7 = a4;
                guiCreateWorld7.drawString((FontRenderer)((Object)guiCreateWorld7.btnBonusItems), I18n.format("selectWorld.enterName", new Object[0]), (int)(a4.btnCustomizeType / 2 - 100), 47, -6250336);
                GuiCreateWorld guiCreateWorld8 = a4;
                guiCreateWorld8.drawString((FontRenderer)((Object)guiCreateWorld8.btnBonusItems), I18n.format("selectWorld.resultFolder", new Object[0]) + " " + a4.chunkProviderSettingsJson, (int)(a4.btnCustomizeType / 2 - 100), 85, -6250336);
                GuiCreateWorld guiCreateWorld9 = a4;
                guiCreateWorld9.field_146333_g.drawTextBox();
                GuiCreateWorld guiCreateWorld10 = a4;
                guiCreateWorld10.drawString((FontRenderer)((Object)guiCreateWorld9.btnBonusItems), a4.field_146329_I, (int)(guiCreateWorld10.btnCustomizeType / 2 - 100), 137, -6250336);
                GuiCreateWorld guiCreateWorld11 = a4;
                guiCreateWorld9.drawString((FontRenderer)((Object)guiCreateWorld9.btnBonusItems), guiCreateWorld11.field_146330_J, (int)(guiCreateWorld11.btnCustomizeType / 2 - 100), 149, -6250336);
            }
            guiCreateWorld = a4;
        }
        super.drawScreen(a, a2, a3);
    }

    private boolean func_175299_g() {
        GuiCreateWorld a;
        WorldType a2 = WorldType.worldTypes[a.selectedIndex];
        if (a2 != null && a2.isVersioned()) {
            if (a2 == WorldType.LARGE_BIOMES) {
                return GuiCreateWorld.doesGuiPauseGame();
            }
            return true;
        }
        return false;
    }

    public void func_146318_a(WorldInfo a) {
        GuiCreateWorld a2;
        Object[] objectArray = new Object[1];
        objectArray[0] = a.getGeneratorOptions();
        a2.field_146323_G = I18n.format("selectWorld.newWorld.copyOf", objectArray);
        WorldInfo worldInfo = a;
        GuiCreateWorld guiCreateWorld = a2;
        WorldInfo worldInfo2 = a;
        GuiCreateWorld guiCreateWorld2 = a2;
        guiCreateWorld2.gameMode = a.getSizeOnDisk() + "";
        a2.selectedIndex = worldInfo2.getTerrainType().getWorldTypeID();
        guiCreateWorld.field_146328_H = worldInfo2.getWorldName();
        guiCreateWorld.allowCheats = a.isHardcoreModeEnabled();
        a2.field_146339_u = worldInfo.isInitialized();
        if (worldInfo.areCommandsAllowed()) {
            a2.field_146336_i = "hardcore";
            return;
        }
        if (a.getGameType().isSurvivalOrAdventure()) {
            a2.field_146336_i = "survival";
            return;
        }
        if (a.getGameType().isAdventure()) {
            a2.field_146336_i = "creative";
        }
    }

    private void func_146315_i() {
        GuiCreateWorld guiCreateWorld;
        GuiCreateWorld guiCreateWorld2;
        GuiCreateWorld a;
        a.btnMoreOptions.displayString = I18n.format("selectWorld.gameMode", new Object[0]) + ": " + I18n.format(new StringBuilder().insert(0, "selectWorld.gameMode.").append(a.field_146336_i).toString(), new Object[0]);
        GuiCreateWorld guiCreateWorld3 = a;
        a.field_146329_I = I18n.format("selectWorld.gameMode." + a.field_146336_i + ".line1", new Object[0]);
        GuiCreateWorld guiCreateWorld4 = a;
        a.field_146330_J = I18n.format("selectWorld.gameMode." + a.field_146336_i + ".line2", new Object[0]);
        a.btnBonusItems.displayString = I18n.format("selectWorld.mapFeatures", new Object[0]) + " ";
        if (a.allowCheats) {
            a.btnBonusItems.displayString = new StringBuilder().insert(0, a.btnBonusItems.displayString).append(I18n.format("options.on", new Object[0])).toString();
            guiCreateWorld2 = a;
        } else {
            a.btnBonusItems.displayString = new StringBuilder().insert(0, a.btnBonusItems.displayString).append(I18n.format("options.off", new Object[0])).toString();
            guiCreateWorld2 = a;
        }
        guiCreateWorld2.btnAllowCommands.displayString = I18n.format("selectWorld.bonusItems", new Object[0]) + " ";
        if (a.field_146337_w && !a.field_146344_y) {
            a.btnAllowCommands.displayString = new StringBuilder().insert(0, a.btnAllowCommands.displayString).append(I18n.format("options.on", new Object[0])).toString();
            guiCreateWorld = a;
        } else {
            a.btnAllowCommands.displayString = new StringBuilder().insert(0, a.btnAllowCommands.displayString).append(I18n.format("options.off", new Object[0])).toString();
            guiCreateWorld = a;
        }
        guiCreateWorld.btnMapFeatures.displayString = I18n.format("selectWorld.mapType", new Object[0]) + " " + I18n.format(WorldType.worldTypes[a.selectedIndex].func_151359_c(), new Object[0]);
        a.btnGameMode.displayString = I18n.format("selectWorld.allowCommands", new Object[0]) + " ";
        if (a.field_146339_u && !a.field_146344_y) {
            a.btnGameMode.displayString = new StringBuilder().insert(0, a.btnGameMode.displayString).append(I18n.format("options.on", new Object[0])).toString();
            return;
        }
        a.btnGameMode.displayString = new StringBuilder().insert(0, a.btnGameMode.displayString).append(I18n.format("options.off", new Object[0])).toString();
    }

    static {
        String[] stringArray = new String[24];
        stringArray[0] = "CON";
        stringArray[1] = "COM";
        stringArray[2] = "PRN";
        stringArray[3] = "AUX";
        stringArray[4] = "CLOCK$";
        stringArray[5] = "NUL";
        stringArray[6] = "COM1";
        stringArray[7] = "COM2";
        stringArray[8] = "COM3";
        stringArray[9] = "COM4";
        stringArray[10] = "COM5";
        stringArray[11] = "COM6";
        stringArray[12] = "COM7";
        stringArray[13] = "COM8";
        stringArray[14] = "COM9";
        stringArray[15] = "LPT1";
        stringArray[16] = "LPT2";
        stringArray[17] = "LPT3";
        stringArray[18] = "LPT4";
        stringArray[19] = "LPT5";
        stringArray[20] = "LPT6";
        stringArray[21] = "LPT7";
        stringArray[22] = "LPT8";
        stringArray[23] = "LPT9";
        disallowedFilenames = stringArray;
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiCreateWorld a4;
        GuiCreateWorld guiCreateWorld = a4;
        super.mouseClicked(a, a2, a3);
        if (guiCreateWorld.field_146338_v) {
            a4.field_146335_h.mouseClicked(a, a2, a3);
            return;
        }
        a4.field_146333_g.mouseClicked(a, a2, a3);
    }
}


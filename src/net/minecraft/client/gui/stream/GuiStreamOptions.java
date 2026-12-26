/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.stream;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.stream.GuiIngestServers;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.util.EnumChatFormatting;

public class GuiStreamOptions
extends GuiScreen {
    private boolean field_152315_t;
    private static final GameSettings$Options[] field_152312_a;
    private final GameSettings field_152318_h;
    private static final GameSettings$Options[] field_152316_f;
    private int field_152314_s;
    private final GuiScreen parentScreen;
    private String field_152319_i;
    private String field_152313_r;

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiStreamOptions a4;
        GuiStreamOptions guiStreamOptions = a4;
        guiStreamOptions();
        GuiStreamOptions guiStreamOptions2 = a4;
        guiStreamOptions2.drawCenteredString(guiStreamOptions.fontRendererObj, a4.field_152313_r, guiStreamOptions2.eventButton / 2, 20, 0xFFFFFF);
        GuiStreamOptions guiStreamOptions3 = a4;
        guiStreamOptions.drawCenteredString(guiStreamOptions.fontRendererObj, guiStreamOptions3.field_152319_i, guiStreamOptions3.eventButton / 2, a4.field_152314_s, 0xFFFFFF);
        if (guiStreamOptions.field_152315_t) {
            GuiStreamOptions guiStreamOptions4 = a4;
            guiStreamOptions4.drawCenteredString(guiStreamOptions4.fontRendererObj, (Object)((Object)EnumChatFormatting.RED) + I18n.format("options.stream.changes", new Object[0]), a4.eventButton / 2, 20 + a4.fontRendererObj.FONT_HEIGHT, 0xFFFFFF);
        }
        super.drawScreen(a, a2, a3);
    }

    public static void initGui() {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[8];
        gameSettings$OptionsArray[0] = GameSettings$Options.STREAM_MIC_TOGGLE_BEHAVIOR;
        gameSettings$OptionsArray[1] = GameSettings$Options.SATURATION;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options55;
        gameSettings$OptionsArray[3] = GameSettings$Options.gameSettings$Options27;
        gameSettings$OptionsArray[4] = GameSettings$Options.FORCE_UNICODE_FONT;
        gameSettings$OptionsArray[5] = GameSettings$Options.gameSettings$Options28;
        gameSettings$OptionsArray[6] = GameSettings$Options.gameSettings$Options61;
        gameSettings$OptionsArray[7] = GameSettings$Options.STREAM_CHAT_USER_FILTER;
        field_152312_a = gameSettings$OptionsArray;
        GameSettings$Options[] gameSettings$OptionsArray2 = new GameSettings$Options[2];
        gameSettings$OptionsArray2[0] = GameSettings$Options.gameSettings$Options44;
        gameSettings$OptionsArray2[1] = GameSettings$Options.gameSettings$Options43;
        field_152316_f = gameSettings$OptionsArray2;
    }

    /*
     * WARNING - void declaration
     */
    public GuiStreamOptions(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiStreamOptions a2;
        GuiStreamOptions guiStreamOptions = a2;
        a2.field_152315_t = false;
        guiStreamOptions.parentScreen = a;
        guiStreamOptions.field_152318_h = gameSettings;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        block8: {
            block9: {
                if (!a.enabled) break block8;
                if (a.width >= 100 || !(a instanceof GuiOptionButton)) break block9;
                a = ((GuiOptionButton)a).returnEnumOptions();
                v0 = a;
                v0.field_152318_h.method2905(a, 1);
                a.displayString = v0.field_152318_h.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
                if (v0.field_152318_h.getTwitchStream().isBroadcasting() && a != GameSettings$Options.gameSettings$Options44 && a != GameSettings$Options.gameSettings$Options43) {
                    a.field_152315_t = true;
                }
                ** GOTO lbl30
            }
            if (!(a instanceof GuiOptionSlider)) ** GOTO lbl30
            if (a.width == GameSettings$Options.FORCE_UNICODE_FONT.returnEnumOrdinal()) {
                v1 = a;
                a.field_152318_h.getTwitchStream().func_152922_k();
            } else if (a.width == GameSettings$Options.gameSettings$Options28.returnEnumOrdinal()) {
                v1 = a;
                a.field_152318_h.getTwitchStream().func_152922_k();
            } else {
                if (a.field_152318_h.getTwitchStream().isBroadcasting()) {
                    a.field_152315_t = true;
                }
lbl30:
                // 5 sources

                v1 = a;
            }
            if (v1.width == 200) {
                v2 = a;
                v2.field_152318_h.gameSettings.loadOptions();
                v2.field_152318_h.displayGuiScreen(a.parentScreen);
                return;
            }
            if (a.width == 201) {
                v3 = a;
                v3.field_152318_h.gameSettings.loadOptions();
                v3.field_152318_h.displayGuiScreen(new GuiIngestServers(a));
            }
        }
    }
}


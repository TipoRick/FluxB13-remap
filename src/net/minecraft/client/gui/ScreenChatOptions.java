/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class ScreenChatOptions
extends GuiScreen {
    private String field_146401_i;
    private final GameSettings game_settings;
    private static final GameSettings$Options[] field_146399_a;
    private final GuiScreen parentScreen;

    public static void initGui() {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[10];
        gameSettings$OptionsArray[0] = GameSettings$Options.STREAM_SEND_METADATA;
        gameSettings$OptionsArray[1] = GameSettings$Options.CHAT_VISIBILITY;
        gameSettings$OptionsArray[2] = GameSettings$Options.gameSettings$Options13;
        gameSettings$OptionsArray[3] = GameSettings$Options.VIEW_BOBBING;
        gameSettings$OptionsArray[4] = GameSettings$Options.STREAM_VOLUME_SYSTEM;
        gameSettings$OptionsArray[5] = GameSettings$Options.gameSettings$Options50;
        gameSettings$OptionsArray[6] = GameSettings$Options.CHAT_OPACITY;
        gameSettings$OptionsArray[7] = GameSettings$Options.AMBIENT_OCCLUSION;
        gameSettings$OptionsArray[8] = GameSettings$Options.gameSettings$Options3;
        gameSettings$OptionsArray[9] = GameSettings$Options.gameSettings$Options29;
        field_146399_a = gameSettings$OptionsArray;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        ScreenChatOptions a3;
        ScreenChatOptions screenChatOptions = a3;
        a3();
        ScreenChatOptions screenChatOptions2 = a3;
        screenChatOptions.drawCenteredString(screenChatOptions.fontRendererObj, screenChatOptions2.field_146401_i, screenChatOptions2.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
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

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            ScreenChatOptions a2;
            if (a.width < 100 && a instanceof GuiOptionButton) {
                a2.game_settings.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
                a.displayString = a2.game_settings.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
            }
            if (a.width == 200) {
                ScreenChatOptions screenChatOptions = a2;
                screenChatOptions.mc.gameSettings.loadOptions();
                screenChatOptions.mc.displayGuiScreen(a2.parentScreen);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public ScreenChatOptions(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        ScreenChatOptions a2;
        ScreenChatOptions screenChatOptions = a2;
        screenChatOptions.parentScreen = a;
        screenChatOptions.game_settings = gameSettings;
    }
}


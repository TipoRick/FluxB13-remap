/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiKeyBindingList;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.client.settings.KeyBinding;

public class GuiControls
extends GuiScreen {
    public long time;
    private GuiButton buttonReset;
    public String screenTitle;
    private GuiScreen parentScreen;
    private GuiKeyBindingList keyBindingList;
    private GameSettings options;
    private static final GameSettings$Options[] optionsArr;
    public KeyBinding buttonId;

    @Override
    public void initGui() throws IOException {
        GuiControls a;
        GuiControls guiControls = a;
        super.handleKeyboardInput();
        guiControls.keyBindingList.bindAmountScrolled();
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) {
        GuiControls a4;
        if (a3 != 0 || !a4.keyBindingList.method299(a, a2, a3)) {
            super.mouseReleased(a, a2, a3);
        }
    }

    public static void handleMouseInput() {
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[3];
        gameSettings$OptionsArray[0] = GameSettings$Options.SENSITIVITY;
        gameSettings$OptionsArray[1] = GameSettings$Options.gameSettings$Options8;
        gameSettings$OptionsArray[2] = GameSettings$Options.CHAT_LINKS;
        optionsArr = gameSettings$OptionsArray;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiControls a2;
        if (a.width == 200) {
            GuiControls guiControls = a2;
            ((Minecraft)((Object)guiControls.screenTitle)).displayGuiScreen(guiControls.parentScreen);
            return;
        }
        if (a.width == 201) {
            int n;
            KeyBinding[] keyBindingArray = ((Minecraft)((Object)a2.screenTitle)).gameSettings.keyBindsHotbar;
            int n2 = ((Minecraft)((Object)a2.screenTitle)).gameSettings.keyBindsHotbar.length;
            int n3 = n = 0;
            while (n3 < n2) {
                KeyBinding keyBinding = keyBindingArray[n];
                keyBinding.onTick(keyBinding.getKeyCodeDefault());
                n3 = ++n;
            }
            KeyBinding.<clinit>();
            return;
        }
        if (a.width < 100 && a instanceof GuiOptionButton) {
            a2.options.method2905(((GuiOptionButton)a).returnEnumOptions(), 1);
            a.displayString = a2.options.getKeyBinding(GameSettings$Options.getEnumOptions(a.width));
        }
    }

    @Override
    public void mouseReleased(int a, int a2, int a3) throws IOException {
        GuiControls a4;
        if (a4.buttonId != null) {
            a4.options.setOptionKeyBinding(a4.buttonId, -100 + a3);
            a4.buttonId = null;
            KeyBinding.<clinit>();
            return;
        }
        if (a3 != 0 || !a4.keyBindingList.method305(a, a2, a3)) {
            super.mouseClicked(a, a2, a3);
        }
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiControls a3;
        if (a3.buttonId != null) {
            GuiControls guiControls;
            if (a2 == 1) {
                GuiControls guiControls2 = a3;
                guiControls = guiControls2;
                a3.options.setOptionKeyBinding(guiControls2.buttonId, 0);
            } else if (a2 != 0) {
                GuiControls guiControls3 = a3;
                guiControls = guiControls3;
                a3.options.setOptionKeyBinding(guiControls3.buttonId, a2);
            } else {
                if (a > '\u0000') {
                    GuiControls guiControls4 = a3;
                    guiControls4.options.setOptionKeyBinding(guiControls4.buttonId, a + 256);
                }
                guiControls = a3;
            }
            guiControls.buttonId = null;
            a3.time = Minecraft.getSystemTime();
            KeyBinding.<clinit>();
            return;
        }
        super.keyTyped(a, a2);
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
     * WARNING - void declaration
     */
    public GuiControls(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiControls a2;
        GuiControls guiControls = a2;
        GuiControls guiControls2 = a2;
        guiControls2.screenTitle = "Controls";
        guiControls2.buttonId = null;
        guiControls.parentScreen = a;
        guiControls.options = gameSettings;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        boolean a;
        void a2;
        void a3;
        void a4;
        GuiControls a5;
        block2: {
            GuiControls guiControls;
            int n3;
            GuiControls guiControls2 = a5;
            GuiControls guiControls3 = a5;
            guiControls3();
            guiControls3.keyBindingList.drawScreen((int)a4, (int)a3, (float)a2);
            GuiControls guiControls4 = a5;
            guiControls2.drawCenteredString(guiControls2.fontRendererObj, guiControls4.screenTitle, guiControls4.eventButton / 2, 8, 0xFFFFFF);
            a = true;
            KeyBinding[] keyBindingArray = guiControls2.options.keyBindsHotbar;
            int n4 = guiControls2.options.keyBindsHotbar.length;
            int n5 = n3 = 0;
            while (n5 < n4) {
                KeyBinding a6 = keyBindingArray[n3];
                if (a6.getKeyCode() != a6.getKeyCodeDefault()) {
                    a = false;
                    guiControls = a5;
                    break block2;
                }
                n5 = ++n3;
            }
            guiControls = a5;
        }
        guiControls.buttonReset.enabled = !a;
        super.drawScreen((int)a4, (int)a3, (float)a2);
    }
}


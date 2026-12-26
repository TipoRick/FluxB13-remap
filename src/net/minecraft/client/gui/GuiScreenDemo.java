/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.net.URI;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiScreenDemo
extends GuiScreen {
    private static final Logger logger;
    private static final ResourceLocation field_146348_f;

    public GuiScreenDemo() {
        GuiScreenDemo a;
        GuiScreenDemo guiScreenDemo = a;
        GuiScreenDemo guiScreenDemo2 = a;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        guiScreenDemo.mc.getTextureManager().deleteTexture(field_146348_f);
        int a2 = (guiScreenDemo2.eventButton - 248) / 2;
        int a3 = (guiScreenDemo.width - 166) / 2;
        guiScreenDemo.method2949(a2, a3, 0, 0, 248, 166);
    }

    @Override
    public void initGui() {
        GuiScreenDemo a;
        GuiScreenDemo guiScreenDemo = a;
        guiScreenDemo.buttonList.clear();
        int a2 = -16;
        guiScreenDemo.buttonList.add(new GuiButton(1, a.eventButton / 2 - 116, a.width / 2 + 62 + a2, 114, 20, I18n.format("demo.help.buy", new Object[0])));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 + 2, a.width / 2 + 62 + a2, 114, 20, I18n.format("demo.help.later", new Object[0])));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        switch (a.width) {
            case 1: {
                a.enabled = false;
                try {
                    Class<?> a2 = Class.forName("java.awt.Desktop");
                    Object a3 = a2.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    Class[] classArray = new Class[1];
                    classArray[0] = URI.class;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = new URI("http://www.minecraft.net/store?source=demo");
                    a2.getMethod("browse", classArray).invoke(a3, objectArray);
                    return;
                }
                catch (Throwable a4) {
                    logger.error("Couldn't open link", a4);
                    return;
                }
            }
            case 2: {
                GuiScreenDemo a5;
                a5.mc.displayGuiScreen(null);
                a5.mc.startTimerHackThread();
                return;
            }
        }
    }

    @Override
    public void updateScreen() {
        GuiScreenDemo a;
        super.handleMouseInput();
    }

    public static void drawDefaultBackground() {
        logger = LogManager.getLogger();
        field_146348_f = new ResourceLocation("textures/gui/demo_background.png");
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
    @Override
    public void drawScreen(int a, int a2, float a3) {
        void a4;
        GuiScreenDemo a5;
        GuiScreenDemo guiScreenDemo = a5;
        guiScreenDemo();
        int a6 = (guiScreenDemo.eventButton - 248) / 2 + 10;
        int a7 = (guiScreenDemo.width - 166) / 2 + 8;
        guiScreenDemo.fontRendererObj.drawString(I18n.format("demo.help.title", new Object[0]), a6, a7, 0x1F1F1F);
        a7 += 12;
        GameSettings gameSettings = a5.mc.gameSettings;
        Object[] objectArray = new Object[4];
        objectArray[0] = GameSettings.getKeyDisplayString(a4.keyBindSneak.getKeyCode());
        objectArray[1] = GameSettings.getKeyDisplayString(a4.keyBindDrop.getKeyCode());
        objectArray[2] = GameSettings.getKeyDisplayString(a4.keyBindJump.getKeyCode());
        objectArray[3] = GameSettings.getKeyDisplayString(a4.keyBindUseItem.getKeyCode());
        a5.fontRendererObj.drawString(I18n.format("demo.help.movementShort", objectArray), a6, a7, 0x4F4F4F);
        a5.fontRendererObj.drawString(I18n.format("demo.help.movementMouse", new Object[0]), a6, a7 + 12, 0x4F4F4F);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = GameSettings.getKeyDisplayString(a4.keyBindLeft.getKeyCode());
        a5.fontRendererObj.drawString(I18n.format("demo.help.jump", objectArray2), a6, a7 + 24, 0x4F4F4F);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = GameSettings.getKeyDisplayString(a4.keyBindStreamCommercials.getKeyCode());
        a5.fontRendererObj.drawString(I18n.format("demo.help.inventory", objectArray3), a6, a7 + 36, 0x4F4F4F);
        a5.fontRendererObj.drawSplitString(I18n.format("demo.help.fullWrapped", new Object[0]), a6, a7 + 68, 218, 0x1F1F1F);
        super.drawScreen(a, a2, a3);
    }
}


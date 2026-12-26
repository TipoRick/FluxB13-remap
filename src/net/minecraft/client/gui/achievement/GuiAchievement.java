/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.achievement;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.I18n;
import net.minecraft.stats.Achievement;
import net.minecraft.util.ResourceLocation;

public class GuiAchievement
extends Gui {
    private Minecraft mc;
    private int width;
    private String achievementTitle;
    private int height;
    private String achievementDescription;
    private RenderItem renderItem;
    private long notificationTime;
    private Achievement theAchievement;
    private static final ResourceLocation achievementBg;
    private boolean permanentNotification;

    public void displayAchievement(Achievement a) {
        GuiAchievement a2;
        a2.achievementDescription = I18n.format("achievement.get", new Object[0]);
        GuiAchievement guiAchievement = a2;
        GuiAchievement guiAchievement2 = a2;
        Achievement achievement = a;
        guiAchievement2.achievementTitle = achievement.getStatName().getFormattedText();
        guiAchievement2.notificationTime = Minecraft.getSystemTime();
        guiAchievement.theAchievement = achievement;
        guiAchievement.permanentNotification = false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiAchievement(Minecraft minecraft) {
        void a;
        GuiAchievement a2;
        GuiAchievement guiAchievement = a2;
        guiAchievement.mc = a;
        guiAchievement.renderItem = minecraft.getRenderItem();
    }

    public static void updateAchievementWindowScale() {
        achievementBg = new ResourceLocation("textures/gui/achievement/achievement_background.png");
    }

    public void updateAchievementWindow() {
        GuiAchievement a;
        GuiAchievement guiAchievement = a;
        guiAchievement.theAchievement = null;
        guiAchievement.notificationTime = 0L;
    }

    /*
     * WARNING - void declaration
     */
    public void displayUnformattedAchievement(Achievement achievement) {
        void a;
        GuiAchievement a2;
        GuiAchievement guiAchievement = a2;
        GuiAchievement guiAchievement2 = a2;
        void v2 = a;
        a2.achievementDescription = a.getStatName().getFormattedText();
        guiAchievement2.achievementTitle = v2.getDescription();
        guiAchievement2.notificationTime = Minecraft.getSystemTime() + 2500L;
        guiAchievement.theAchievement = v2;
        guiAchievement.permanentNotification = true;
    }

    private void clearAchievements() {
        GuiAchievement a;
        GlStateManager.viewport(0, 0, a.mc.leftClickCounter, a.mc.tempDisplayHeight);
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        GuiAchievement guiAchievement = a;
        guiAchievement.height = guiAchievement.mc.leftClickCounter;
        guiAchievement.width = guiAchievement.mc.tempDisplayHeight;
        ScaledResolution a2 = new ScaledResolution(a.mc);
        guiAchievement.height = a2.getScaledWidth();
        guiAchievement.width = a2.getScaleFactor();
        GlStateManager.deleteTexture(256);
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        GlStateManager.ortho(0.0, a.height, a.width, 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        GlStateManager.translate(0.0f, 0.0f, -2000.0f);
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
}


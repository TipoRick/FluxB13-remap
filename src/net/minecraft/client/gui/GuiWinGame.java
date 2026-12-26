/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.io.Charsets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.MusicTicker$MusicType;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiWinGame
extends GuiScreen {
    private float field_146578_s = 0.5f;
    private List field_146582_i;
    private static final ResourceLocation MINECRAFT_LOGO;
    private static final Logger logger;
    private int field_146581_h;
    private int field_146579_r;
    private static final ResourceLocation VIGNETTE_TEXTURE;

    private void drawWinGameScreen(int a, int a2, float a3) {
        float f;
        GuiWinGame a4;
        Tessellator a5 = Tessellator.getInstance();
        WorldRenderer a6 = a5.getWorldRenderer();
        GuiWinGame guiWinGame = a4;
        GuiWinGame guiWinGame2 = a4;
        ((Minecraft)((Object)guiWinGame2.MINECRAFT_LOGO)).getTextureManager().deleteTexture(Gui.statIcons);
        a6.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        int a7 = guiWinGame2.eventButton;
        GuiWinGame guiWinGame3 = a4;
        float a8 = 0.0f - ((float)guiWinGame3.field_146581_h + a3) * 0.5f * a4.field_146578_s;
        float a9 = (float)guiWinGame.width - ((float)a4.field_146581_h + a3) * 0.5f * a4.field_146578_s;
        float a10 = 0.015625f;
        float a11 = ((float)guiWinGame3.field_146581_h + a3 - 0.0f) * 0.02f;
        float a12 = ((float)(guiWinGame.field_146579_r + a4.width + a4.width + 24) / a4.field_146578_s - 20.0f - ((float)a4.field_146581_h + a3)) * 0.005f;
        if (f < a11) {
            a11 = a12;
        }
        if (a11 > 1.0f) {
            a11 = 1.0f;
        }
        float f2 = a11;
        a11 = f2 * f2;
        a11 = a11 * 96.0f / 255.0f;
        WorldRenderer worldRenderer = a6;
        WorldRenderer worldRenderer2 = a6;
        float f3 = a11;
        worldRenderer2.pos(0.0, a4.width, (double)a4.VIGNETTE_TEXTURE).tex(0.0, a8 * a10).color(f3, f3, f3, 1.0f).noColor();
        int n = a7;
        float f4 = a11;
        worldRenderer2.pos(a7, a4.width, (double)a4.VIGNETTE_TEXTURE).tex((float)n * a10, a8 * a10).color(f4, f4, f4, 1.0f).noColor();
        float f5 = a11;
        worldRenderer.pos(n, 0.0, (double)a4.VIGNETTE_TEXTURE).tex((float)a7 * a10, a9 * a10).color(f5, f5, f5, 1.0f).noColor();
        float f6 = a11;
        worldRenderer.pos(0.0, 0.0, (double)a4.VIGNETTE_TEXTURE).tex(0.0, a9 * a10).color(f6, f6, f6, 1.0f).noColor();
        a5.<clinit>();
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        if (a2 == 1) {
            GuiWinGame a3;
            a3.<clinit>();
        }
    }

    public GuiWinGame() {
        GuiWinGame a;
    }

    @Override
    public void updateScreen() {
        GuiWinGame a;
        GuiWinGame guiWinGame = a;
        MusicTicker a2 = ((Minecraft)((Object)guiWinGame.MINECRAFT_LOGO)).func_181535_r();
        SoundHandler a3 = ((Minecraft)((Object)guiWinGame.MINECRAFT_LOGO)).getSoundHandler();
        if (guiWinGame.field_146581_h == 0) {
            MusicTicker musicTicker = a2;
            musicTicker.func_181557_a();
            musicTicker.func_181558_a(MusicTicker$MusicType.CREATIVE);
            a3.<clinit>();
        }
        a3.update();
        GuiWinGame guiWinGame2 = a;
        ++guiWinGame2.field_146581_h;
        GuiWinGame guiWinGame3 = a;
        float a4 = (float)(guiWinGame2.field_146579_r + a.width + a.width + 24) / guiWinGame3.field_146578_s;
        if ((float)guiWinGame3.field_146581_h > a4) {
            a.<clinit>();
        }
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        int a4;
        GuiWinGame a5;
        GuiWinGame guiWinGame = a5;
        guiWinGame.drawWinGameScreen(a, a2, a3);
        Tessellator a6 = Tessellator.getInstance();
        WorldRenderer a7 = a6.getWorldRenderer();
        int a8 = 274;
        int a9 = guiWinGame.eventButton / 2 - a8 / 2;
        int a10 = guiWinGame.width + 50;
        float a11 = -((float)guiWinGame.field_146581_h + a3) * a5.field_146578_s;
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(0.0f, a11, 0.0f);
        ((Minecraft)((Object)guiWinGame.MINECRAFT_LOGO)).getTextureManager().deleteTexture(VIGNETTE_TEXTURE);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        guiWinGame.method2949(a9, a10, 0, 0, 155, 44);
        guiWinGame.method2949(a9 + 155, a10, 0, 45, 155, 44);
        int a12 = a10 + 200;
        int n = a4 = 0;
        while (n < a5.field_146582_i.size()) {
            if (a4 == a5.field_146582_i.size() - 1) {
                float f;
                float a13 = (float)a12 + a11 - (float)(a5.width / 2 - 6);
                if (f < 0.0f) {
                    GlStateManager.translate(0.0f, -a13, 0.0f);
                }
            }
            if ((float)a12 + a11 + 12.0f + 8.0f > 0.0f && (float)a12 + a11 < (float)a5.width) {
                String a14 = (String)a5.field_146582_i.get(a4);
                if (a14.startsWith("[C]")) {
                    a5.fontRendererObj.drawStringWithShadow(a14.substring(3), a9 + (a8 - a5.fontRendererObj.getStringWidth(a14.substring(3))) / 2, a12, 0xFFFFFF);
                } else {
                    GuiWinGame guiWinGame2 = a5;
                    guiWinGame2.fontRendererObj.fontRandom.setSeed((long)a4 * 4238972211L + (long)(a5.field_146581_h / 4));
                    guiWinGame2.fontRendererObj.drawStringWithShadow(a14, a9, a12, 0xFFFFFF);
                }
            }
            a12 += 12;
            n = ++a4;
        }
        GlStateManager.pushMatrix();
        GuiWinGame guiWinGame3 = a5;
        GuiWinGame guiWinGame4 = a5;
        ((Minecraft)((Object)guiWinGame4.MINECRAFT_LOGO)).getTextureManager().deleteTexture(MINECRAFT_LOGO);
        GlStateManager.enableFog();
        GlStateManager.blendFunc(0, 769);
        a4 = guiWinGame4.eventButton;
        int a15 = guiWinGame3.width;
        WorldRenderer worldRenderer = a7;
        WorldRenderer worldRenderer2 = a7;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer2.pos(0.0, a15, (double)a5.VIGNETTE_TEXTURE).tex(0.0, 1.0).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        worldRenderer.pos(a4, a15, (double)a5.VIGNETTE_TEXTURE).tex(1.0, 1.0).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        worldRenderer.pos(a4, 0.0, (double)a5.VIGNETTE_TEXTURE).tex(1.0, 0.0).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        a7.pos(0.0, 0.0, (double)a5.VIGNETTE_TEXTURE).tex(0.0, 0.0).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        a6.<clinit>();
        GlStateManager.<clinit>();
        super.drawScreen(a, a2, a3);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return true;
    }

    public static void sendRespawnPacket() {
        logger = LogManager.getLogger();
        VIGNETTE_TEXTURE = new ResourceLocation("textures/gui/title/minecraft.png");
        MINECRAFT_LOGO = new ResourceLocation("textures/misc/vignette.png");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void initGui() {
        GuiWinGame a;
        if (a.field_146582_i == null) {
            a.field_146582_i = Lists.newArrayList();
            try {
                int a2;
                String a3 = "";
                String a4 = new StringBuilder().insert(0, "").append((Object)EnumChatFormatting.DARK_RED).append((Object)EnumChatFormatting.STRIKETHROUGH).append((Object)EnumChatFormatting.BLUE).append((Object)EnumChatFormatting.GRAY).toString();
                int a5 = 274;
                InputStream a6 = ((Minecraft)((Object)a.MINECRAFT_LOGO)).getResourceManager().getResource(new ResourceLocation("texts/end.txt")).getInputStream();
                BufferedReader a7 = new BufferedReader(new InputStreamReader(a6, Charsets.UTF_8));
                Random a8 = new Random(8124371L);
                BufferedReader bufferedReader = a7;
                while ((a3 = bufferedReader.readLine()) != null) {
                    String string = a3 = a3.replaceAll("PLAYERNAME", ((Minecraft)((Object)a.MINECRAFT_LOGO)).getSession().getUsername());
                    while (string.contains(a4)) {
                        String string2 = a3;
                        int a9 = string2.indexOf(a4);
                        String a10 = string2.substring(0, a9);
                        String a11 = string2.substring(a9 + a4.length());
                        string = new StringBuilder().insert(0, a10).append((Object)EnumChatFormatting.DARK_RED).append((Object)EnumChatFormatting.STRIKETHROUGH).append("XXXXXXXX".substring(0, a8.nextInt(4) + 3)).append(a11).toString();
                    }
                    GuiWinGame guiWinGame = a;
                    guiWinGame.field_146582_i.addAll(((Minecraft)((Object)guiWinGame.MINECRAFT_LOGO)).standardGalacticFontRenderer.listFormattedStringToWidth(a3, a5));
                    a.field_146582_i.add("");
                    bufferedReader = a7;
                }
                a6.close();
                int n = a2 = 0;
                while (n < 8) {
                    a.field_146582_i.add("");
                    n = ++a2;
                }
                a6 = ((Minecraft)((Object)a.MINECRAFT_LOGO)).getResourceManager().getResource(new ResourceLocation("texts/credits.txt")).getInputStream();
                BufferedReader bufferedReader2 = a7 = new BufferedReader(new InputStreamReader(a6, Charsets.UTF_8));
                while (true) {
                    if ((a3 = bufferedReader2.readLine()) == null) {
                        a6.close();
                        a.field_146579_r = a.field_146582_i.size() * 12;
                        return;
                    }
                    a3 = a3.replaceAll("PLAYERNAME", ((Minecraft)((Object)a.MINECRAFT_LOGO)).getSession().getUsername());
                    a3 = a3.replaceAll("\t", "    ");
                    bufferedReader2 = a7;
                    GuiWinGame guiWinGame = a;
                    guiWinGame.field_146582_i.addAll(((Minecraft)((Object)guiWinGame.MINECRAFT_LOGO)).standardGalacticFontRenderer.listFormattedStringToWidth(a3, a5));
                    a.field_146582_i.add("");
                }
            }
            catch (Exception a12) {
                logger.error("Couldn't load credits", (Throwable)a12);
            }
        }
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


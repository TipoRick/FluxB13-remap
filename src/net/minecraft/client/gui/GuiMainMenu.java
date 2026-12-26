/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.Project
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.net.URI;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;
import today.flux.Flux;
import today.flux.gui.Class1783;
import today.flux.utility.Resources;

public class GuiMainMenu
extends GuiScreen
implements GuiYesNoCallback {
    private float updateCounter;
    private DynamicTexture viewportTexture;
    public static final String splashText;
    private GuiButton buttonResetDemo;
    private static final ResourceLocation splashTexts;
    private int panoramaTimer;
    private int field_92024_r;
    private static final ResourceLocation[] titlePanoramaPaths;
    private static final Random RANDOM;
    private int field_92023_s;
    private static final ResourceLocation minecraftTitleTextures;
    private int field_92022_t;
    private GuiButton realmsButton;
    private String openGLWarning1;
    private String openGLWarning2;
    private static final Logger logger;
    private int field_92021_u;
    private ResourceLocation backgroundTexture;
    private final Object threadLock;
    private static final AtomicInteger field_175373_f;
    private int field_92020_v;
    private String openGLWarningLink;
    private boolean field_175375_v;
    private int field_92019_w;
    private String field_96138_a;

    private void addSingleplayerMultiplayerButtons(int a, int a2) {
        GuiMainMenu a3;
        a3.field_92023_s.add(new GuiButton(11, (int)(a3.logger / 2 - 100), a, I18n.format("menu.playdemo", new Object[0])));
        a3.buttonResetDemo = new GuiButton(12, (int)(a3.logger / 2 - 100), a + a2 * 1, I18n.format("menu.resetdemo", new Object[0]));
        a3.field_92023_s.add(a3.buttonResetDemo);
        if (((Minecraft)((Object)a3.field_175373_f)).getSaveLoader().getWorldInfo("Demo_World") == null) {
            a3.buttonResetDemo.enabled = false;
        }
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        WorldInfo a2;
        GuiMainMenu a3;
        if (a.width == 0) {
            GuiMainMenu guiMainMenu = a3;
            ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(new GuiOptions(guiMainMenu, ((Minecraft)((Object)guiMainMenu.field_175373_f)).gameSettings));
        }
        if (a.width == 5) {
            GuiMainMenu guiMainMenu = a3;
            ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(new GuiLanguage(guiMainMenu, ((Minecraft)((Object)a3.field_175373_f)).gameSettings, ((Minecraft)((Object)guiMainMenu.field_175373_f)).getLanguageManager()));
        }
        if (a.width == 1) {
            ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(new GuiSelectWorld(a3));
        }
        if (a.width == 2) {
            ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(new GuiMultiplayer(a3));
        }
        if (a.width == 14 && a3.realmsButton.visible) {
            a3.switchToRealms();
        }
        if (a.width == 4) {
            ((Minecraft)((Object)a3.field_175373_f)).updateFramebufferSize();
        }
        if (a.width == 11) {
            ((Minecraft)((Object)a3.field_175373_f)).launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
        }
        if (a.width == 12 && (a2 = ((Minecraft)((Object)a3.field_175373_f)).getSaveLoader().getWorldInfo("Demo_World")) != null) {
            GuiMainMenu guiMainMenu = a3;
            GuiYesNo a4 = GuiSelectWorld.func_152129_a(guiMainMenu, a2.getGeneratorOptions(), 12);
            ((Minecraft)((Object)guiMainMenu.field_175373_f)).displayGuiScreen(a4);
        }
        if (a.width == 1337) {
            ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(new Class1783(a3));
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private void rotateAndBlurSkybox(float f) {
        int a;
        GuiMainMenu a2;
        ((Minecraft)((Object)a2.field_175373_f)).getTextureManager().deleteTexture(a2.backgroundTexture);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glCopyTexSubImage2D((int)3553, (int)0, (int)0, (int)0, (int)0, (int)0, (int)256, (int)256);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorMask(true, true, true, false);
        Tessellator a3 = Tessellator.getInstance();
        WorldRenderer a4 = a3.getWorldRenderer();
        a4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        GlStateManager.enableTexture2D();
        int a5 = 3;
        int n = a = 0;
        while (n < a5) {
            void a6;
            float a7 = 1.0f / (float)(a + 1);
            GuiMainMenu guiMainMenu = a2;
            Logger a8 = guiMainMenu.logger;
            String a9 = guiMainMenu.openGLWarning1;
            float f2 = (float)(a - a5 / 2) / 256.0f;
            WorldRenderer worldRenderer = a4;
            WorldRenderer worldRenderer2 = a4;
            worldRenderer2.pos((double)a8, (double)a9, a2.field_92019_w).tex(0.0f + a6, 1.0).color(1.0f, 1.0f, 1.0f, a7).noColor();
            worldRenderer2.pos((double)a8, 0.0, a2.field_92019_w).tex(1.0f + a6, 1.0).color(1.0f, 1.0f, 1.0f, a7).noColor();
            worldRenderer.pos(0.0, 0.0, a2.field_92019_w).tex(1.0f + a6, 0.0).color(1.0f, 1.0f, 1.0f, a7).noColor();
            worldRenderer.pos(0.0, (double)a9, a2.field_92019_w).tex(0.0f + a6, 0.0).color(1.0f, 1.0f, 1.0f, a7).noColor();
            n = ++a;
        }
        a3.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.colorMask(true, true, true, true);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void confirmClicked(boolean a, int a2) {
        GuiMainMenu a3;
        if (a) {
            if (a2 == 12) {
                void a4;
                ISaveFormat iSaveFormat = ((Minecraft)((Object)a3.field_175373_f)).getSaveLoader();
                void v0 = a4;
                v0.flushCache();
                v0.canLoadWorld("Demo_World");
                ((Minecraft)((Object)a3.field_175373_f)).displayGuiScreen(a3);
                return;
            }
        }
        if (a2 == 13) {
            GuiMainMenu guiMainMenu;
            block6: {
                if (a) {
                    try {
                        Class<?> a5 = Class.forName("java.awt.Desktop");
                        Object a6 = a5.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                        Class[] classArray = new Class[1];
                        classArray[0] = URI.class;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = new URI(a3.openGLWarning1);
                        a5.getMethod("browse", classArray).invoke(a6, objectArray);
                        guiMainMenu = a3;
                        break block6;
                    }
                    catch (Throwable a7) {
                        logger.error("Couldn't open link", a7);
                    }
                }
                guiMainMenu = a3;
            }
            ((Minecraft)((Object)guiMainMenu.field_175373_f)).displayGuiScreen(a3);
        }
    }

    public void drawPanorama(int a, int a2, float a3) {
        GuiMainMenu a4;
        ((Minecraft)((Object)a4.field_175373_f)).getTextureManager().deleteTexture(Resources.resourceLocation5);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiMainMenu guiMainMenu = a4;
        GuiMainMenu guiMainMenu2 = a4;
        GuiMainMenu.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, (int)guiMainMenu.logger, (int)guiMainMenu.openGLWarning1, (int)guiMainMenu2.logger, (int)guiMainMenu2.openGLWarning1, (float)a4.logger, (float)a4.openGLWarning1);
        String a5 = new StringBuilder().insert(0, "Flux b13 [Minecraft 1.8.8] ").append(Flux.intValue > 13 ? (Object)((Object)EnumChatFormatting.RED) + "(Outdated)" : "").toString();
        ((Minecraft)((Object)a4.field_175373_f)).standardGalacticFontRenderer.drawStringWithShadow(a5, 2.0f, (float)(a4.openGLWarning1 - 10), -1);
        String a6 = "Cracked by ho3";
        GuiMainMenu guiMainMenu3 = a4;
        String string = a6;
        ((Minecraft)((Object)a4.field_175373_f)).standardGalacticFontRenderer.drawStringWithShadow(string, (float)(guiMainMenu3.logger - ((Minecraft)((Object)guiMainMenu3.field_175373_f)).standardGalacticFontRenderer.getStringWidth(string) - 2), (float)(a4.openGLWarning1 - 10), -1);
        GuiMainMenu guiMainMenu4 = a4;
        ((Minecraft)((Object)a4.field_175373_f)).standardGalacticFontRenderer.drawStringWithShadow("Flux is made by Ayataka [Cracked By ho3]", (float)(guiMainMenu4.logger - ((Minecraft)((Object)guiMainMenu4.field_175373_f)).standardGalacticFontRenderer.getStringWidth("Flux is made by Ayataka [Cracked by ho3]") - 2), (float)(a4.openGLWarning1 - 20), -1);
        super.drawScreen(a, a2, a3);
    }

    private void addDemoButtons(int a, int a2) {
        GuiMainMenu a3;
        a3.field_92023_s.add(new GuiButton(1, (int)(a3.logger / 2 - 100), a, I18n.format("menu.singleplayer", new Object[0])));
        a3.field_92023_s.add(new GuiButton(2, (int)(a3.logger / 2 - 100), a + a2 * 1, I18n.format("menu.multiplayer", new Object[0])));
        a3.realmsButton = new GuiButton(14, 99999999, 9999999, "Shit");
        a3.field_92023_s.add(a3.realmsButton);
        a3.realmsButton.visible = false;
        a3.field_92023_s.add(new GuiButton(1337, (int)(a3.logger / 2 - 100), a + a2 * 2, "Alt Manager"));
    }

    public GuiMainMenu() {
        GuiMainMenu a;
        ++a.field_92022_t;
    }

    /*
     * WARNING - void declaration
     */
    private void renderSkybox(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiMainMenu a5;
        GuiMainMenu guiMainMenu = a5;
        void v1 = a4;
        GuiMainMenu guiMainMenu2 = a5;
        void v3 = a4;
        GuiMainMenu guiMainMenu3 = a5;
        GuiMainMenu guiMainMenu4 = a5;
        ((Minecraft)((Object)guiMainMenu4.field_175373_f)).getFramebuffer().checkFramebufferComplete();
        GlStateManager.viewport(0, 0, 256, 256);
        guiMainMenu4.drawScreen((int)a3, (int)a2, (float)a4);
        guiMainMenu3.rotateAndBlurSkybox((float)a4);
        guiMainMenu3.rotateAndBlurSkybox((float)a4);
        a5.rotateAndBlurSkybox((float)v3);
        guiMainMenu2.rotateAndBlurSkybox((float)v3);
        guiMainMenu2.rotateAndBlurSkybox((float)a4);
        a5.rotateAndBlurSkybox((float)v1);
        guiMainMenu.rotateAndBlurSkybox((float)v1);
        ((Minecraft)((Object)guiMainMenu.field_175373_f)).getFramebuffer().bindFramebuffer(true);
        GlStateManager.viewport(0, 0, ((Minecraft)((Object)a5.field_175373_f)).leftClickCounter, ((Minecraft)((Object)a5.field_175373_f)).tempDisplayHeight);
        float a6 = guiMainMenu.logger > a5.openGLWarning1 ? 120.0f / (float)a5.logger : 120.0f / (float)a5.openGLWarning1;
        GuiMainMenu guiMainMenu5 = a5;
        float a7 = (float)guiMainMenu5.openGLWarning1 * a6 / 256.0f;
        float a8 = (float)guiMainMenu5.logger * a6 / 256.0f;
        Logger a9 = guiMainMenu5.logger;
        String a10 = guiMainMenu5.openGLWarning1;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v8 = a;
        Logger logger = a9;
        void v10 = a;
        v10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        v10.pos(0.0, (double)a10, a5.field_92019_w).tex(0.5f - a7, 0.5f + a8).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        a.pos((double)logger, (double)a10, a5.field_92019_w).tex(0.5f - a7, 0.5f - a8).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        v8.pos((double)logger, 0.0, a5.field_92019_w).tex(0.5f + a7, 0.5f - a8).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        v8.pos(0.0, 0.0, a5.field_92019_w).tex(0.5f + a7, 0.5f + a8).color(1.0f, 1.0f, 1.0f, 1.0f).noColor();
        tessellator.<clinit>();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiMainMenu a4;
        GuiMainMenu guiMainMenu = a4;
        super.mouseClicked(a, a2, a3);
        Object object = guiMainMenu.threadLock;
        synchronized (object) {
            if (a4.openGLWarningLink.length() > 0 && a >= a4.field_92020_v && a <= a4.field_92019_w && a2 >= a4.field_92024_r && a2 <= a4.field_92023_s) {
                void a5;
                GuiMainMenu guiMainMenu2 = a4;
                GuiConfirmOpenLink guiConfirmOpenLink = new GuiConfirmOpenLink((GuiYesNoCallback)guiMainMenu2, guiMainMenu2.openGLWarning1, 13, true);
                a5.disableSecurityWarning();
                ((Minecraft)((Object)a4.field_175373_f)).displayGuiScreen((GuiScreen)a5);
            }
            return;
        }
    }

    @Override
    private void drawScreen(int a, int a2, float a3) {
        int a4;
        Tessellator a5 = Tessellator.getInstance();
        WorldRenderer a6 = a5.getWorldRenderer();
        GlStateManager.matrixMode(5889);
        GlStateManager.disableRescaleNormal();
        GlStateManager.enablePolygonOffset();
        Project.gluPerspective((float)120.0f, (float)1.0f, (float)0.05f, (float)10.0f);
        GlStateManager.matrixMode(5888);
        GlStateManager.disableRescaleNormal();
        GlStateManager.enablePolygonOffset();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.clearColor(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.enableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        int a7 = 8;
        int n = a4 = 0;
        while (true) {
            int a8;
            GuiMainMenu a9;
            int n2 = a7;
            if (n >= n2 * n2) break;
            GlStateManager.disableRescaleNormal();
            float a10 = ((float)(a4 % a7) / (float)a7 - 0.5f) / 64.0f;
            float a11 = ((float)(a4 / a7) / (float)a7 - 0.5f) / 64.0f;
            float a12 = 0.0f;
            GlStateManager.translate(a10, a11, a12);
            GuiMainMenu guiMainMenu = a9;
            GlStateManager.clearColor(MathHelper.cos(((float)guiMainMenu.field_92022_t + a3) / 400.0f) * 25.0f + 20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(-((float)guiMainMenu.field_92022_t + a3) * 0.1f, 0.0f, 1.0f, 0.0f);
            int n3 = a8 = 0;
            while (true) {
                if (n3 >= 6) break;
                GlStateManager.disableRescaleNormal();
                if (a8 == 1) {
                    GlStateManager.clearColor(90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (a8 == 2) {
                    GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
                }
                if (a8 == 3) {
                    GlStateManager.clearColor(-90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (a8 == 4) {
                    GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (a8 == 5) {
                    GlStateManager.clearColor(-90.0f, 1.0f, 0.0f, 0.0f);
                }
                ((Minecraft)((Object)a9.field_175373_f)).getTextureManager().deleteTexture(titlePanoramaPaths[a8]);
                WorldRenderer worldRenderer = a6;
                WorldRenderer worldRenderer2 = a6;
                worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                int a13 = 255 / (a4 + 1);
                float a14 = 0.0f;
                worldRenderer.pos(-1.0, -1.0, 1.0).tex(0.0, 0.0).color(255, 255, 255, a13).noColor();
                worldRenderer2.pos(1.0, -1.0, 1.0).tex(1.0, 0.0).color(255, 255, 255, a13).noColor();
                worldRenderer.pos(1.0, 1.0, 1.0).tex(1.0, 1.0).color(255, 255, 255, a13).noColor();
                worldRenderer.pos(-1.0, 1.0, 1.0).tex(0.0, 1.0).color(255, 255, 255, a13).noColor();
                a5.<clinit>();
                GlStateManager.pushMatrix();
                n3 = ++a8;
            }
            GlStateManager.pushMatrix();
            GlStateManager.colorMask(true, true, true, false);
            n = ++a4;
        }
        a6.putPosition(0.0, 0.0, 0.0);
        GlStateManager.colorMask(true, true, true, true);
        GlStateManager.matrixMode(5889);
        GlStateManager.pushMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.depthMask(true);
        GlStateManager.disableFog();
        GlStateManager.disableLighting();
    }

    public static void updateScreen() {
        field_175373_f = new AtomicInteger(0);
        logger = LogManager.getLogger();
        RANDOM = new Random();
        minecraftTitleTextures = new ResourceLocation("texts/splashes.txt");
        splashTexts = new ResourceLocation("textures/gui/title/minecraft.png");
        ResourceLocation[] resourceLocationArray = new ResourceLocation[6];
        resourceLocationArray[0] = new ResourceLocation("textures/gui/title/background/panorama_0.png");
        resourceLocationArray[1] = new ResourceLocation("textures/gui/title/background/panorama_1.png");
        resourceLocationArray[2] = new ResourceLocation("textures/gui/title/background/panorama_2.png");
        resourceLocationArray[3] = new ResourceLocation("textures/gui/title/background/panorama_3.png");
        resourceLocationArray[4] = new ResourceLocation("textures/gui/title/background/panorama_4.png");
        resourceLocationArray[5] = new ResourceLocation("textures/gui/title/background/panorama_5.png");
        titlePanoramaPaths = resourceLocationArray;
        splashText = new StringBuilder().insert(0, "Please click ").append((Object)EnumChatFormatting.DARK_AQUA).append("here").append((Object)EnumChatFormatting.BOLD).append(" for more information.").toString();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void initGui() {
        block10: {
            block9: {
                this.viewportTexture = new DynamicTexture(256, 256);
                a.backgroundTexture = this.field_175373_f.getTextureManager().getDynamicTextureLocation("background", a.viewportTexture);
                v0 = a = Calendar.getInstance();
                v1 = a;
                v0.setTime(new Date());
                if (v0.get(2) + 1 != 12) break block9;
                if (a.get(5) != 24) break block9;
                a.openGLWarning2 = "Merry X-mas!";
                break block10;
            }
            if (a.get(2) + 1 != 1) ** GOTO lbl-1000
            if (a.get(5) == 1) {
                a.openGLWarning2 = "Happy new year!";
            } else if (a.get(2) + 1 == 10) {
                if (a.get(5) == 31) {
                    a.openGLWarning2 = "OOoooOOOoooo! Spooky!";
                }
            }
        }
        a = 24;
        v2 = a;
        a = v2.openGLWarning1 / 4 + 48;
        v3 = a;
        if (v2.field_175373_f.isJvm64bit()) {
            v3.addSingleplayerMultiplayerButtons((int)a, 24);
            v4 = a;
        } else {
            v3.addDemoButtons((int)a, 24);
            v4 = a;
        }
        v4.field_92023_s.add(new GuiButton(0, (int)(a.logger / 2 - 100), (int)(a + 72 + 12), 98, 20, I18n.format("menu.options", new Object[0])));
        a.field_92023_s.add(new GuiButton(4, (int)(a.logger / 2 + 2), (int)(a + 72 + 12), 98, 20, I18n.format("menu.quit", new Object[0])));
        var4_4 = a.threadLock;
        synchronized (var4_4) {
            v5 = a;
            v6 = a;
            v5.field_92021_u = v5.RANDOM.getStringWidth(v6.openGLWarningLink);
            v5.panoramaTimer = v6.RANDOM.getStringWidth(a.field_96138_a);
            a = Math.max(v5.field_92021_u, a.panoramaTimer);
            v5.field_92020_v = (int)((v5.logger - a) / 2);
            v5.field_92024_r = ((GuiButton)v5.field_92023_s.get((int)0)).id - 24;
            v7 = a;
            v7.field_92019_w = v7.field_92020_v + a;
            v7.field_92023_s = v7.field_92024_r + 24;
        }
        a.field_175373_f.setConnectedToRealms(false);
    }

    private void switchToRealms() {
        GuiMainMenu a;
        RealmsBridge realmsBridge;
        realmsBridge.init();
        realmsBridge.switchToRealms(a);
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


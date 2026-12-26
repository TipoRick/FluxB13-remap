/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 */
package today.flux.misc;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import today.flux.misc.Class1103;
import today.flux.misc.Class122;
import today.flux.misc.Class1893;
import today.flux.misc.Class1940;
import today.flux.misc.Class1986;
import today.flux.misc.Class2130;
import today.flux.misc.Class236;
import today.flux.misc.Class2595;
import today.flux.misc.Class2827;
import today.flux.utility.SystemInfo;

public class Class655 {
    public static final String text;
    public static final String text2;
    public static final String text3;
    public static TextureAtlasSprite textureAtlasSprite;
    public static TextureAtlasSprite textureAtlasSprite2;
    public static final String text4;
    public static final String text5;
    public static TextureAtlasSprite textureAtlasSprite3;
    public static final String text6;
    public static final String text7;
    public static final String text8;
    public static final String text9;
    public static final String text10;
    public static final String text11;
    public static TextureAtlasSprite textureAtlasSprite4;
    public static final String text12;
    public static final String text13;
    public static final String text14;
    public static final String text15;
    public static final String text16;
    public static TextureAtlasSprite textureAtlasSprite5;
    public static final String text17;
    public static final String text18;
    public static final String text19;
    public static final String text20;
    public static final String text21;
    public static final String text22;
    public static final String text23;
    public static final String text24;
    public static TextureAtlasSprite textureAtlasSprite6;
    public static final String text25;
    public static final String text26;
    public static final String text27;
    public static final String text28;
    public static final String text29;
    public static final String text30;
    public static TextureAtlasSprite textureAtlasSprite7;
    public static final String text31;
    public static final String text32;
    public static final String text33;
    public static final String text34;
    public static final String text35;
    public static final String text36;
    public static final String text37;
    public static final String text38;
    public static final String text39;
    public static TextureAtlasSprite textureAtlasSprite8;
    public static TextureAtlasSprite textureAtlasSprite9;
    public static final String text40;
    public static TextureAtlasSprite textureAtlasSprite10;
    public static final String text41;
    public static final String text42;
    public static final String text43;
    public static final String text44;
    public static final String text45;
    public static final String text46;
    public static final String text47;
    public static final String text48;
    public static final String text49;
    public static final String text50;
    public static TextureAtlasSprite textureAtlasSprite11;
    public static final String text51;
    public static final String text52;
    public static final String text53;
    public static final String text54;
    public static TextureAtlasSprite textureAtlasSprite12;
    public static final String text55;
    public static final String text56;
    public static final String text57;
    public static final String text58;
    public static TextureAtlasSprite textureAtlasSprite13;
    public static final String text59;
    public static final String text60;
    public static final String text61;
    public static TextureAtlasSprite textureAtlasSprite14;
    public static final String text62;
    public static TextureAtlasSprite textureAtlasSprite15;
    public static TextureAtlasSprite textureAtlasSprite16;
    public static final String text63;
    private static IntBuffer intBuffer;
    public static final String text64;

    public static String method258(String a) {
        int a2 = a.lastIndexOf(47);
        if (a2 < 0) {
            return "";
        }
        return a.substring(0, a2);
    }

    public static void method259() {
        TextureMap a = Class655.method262();
        if (a != null) {
            String a2 = "minecraft:blocks/";
            TextureMap textureMap = a;
            textureAtlasSprite5 = a.method1979(a2 + "grass_top");
            textureAtlasSprite13 = textureMap.method1979(a2 + "grass_side");
            TextureMap textureMap2 = a;
            textureAtlasSprite14 = a.method1979(a2 + "grass_side_overlay");
            TextureMap textureMap3 = a;
            textureAtlasSprite16 = textureMap.method1979(a2 + "snow");
            TextureMap textureMap4 = a;
            textureAtlasSprite4 = textureMap.method1979(a2 + "grass_side_snowed");
            TextureMap textureMap5 = a;
            textureAtlasSprite12 = textureMap.method1979(a2 + "mycelium_side");
            TextureMap textureMap6 = a;
            textureAtlasSprite3 = textureMap.method1979(a2 + "mycelium_top");
            TextureMap textureMap7 = a;
            textureAtlasSprite2 = textureMap.method1979(a2 + "water_still");
            TextureMap textureMap8 = a;
            textureAtlasSprite = textureMap.method1979(a2 + "water_flow");
            TextureMap textureMap9 = a;
            textureAtlasSprite9 = textureMap.method1979(a2 + "lava_still");
            TextureMap textureMap10 = a;
            textureAtlasSprite8 = textureMap.method1979(a2 + "lava_flow");
            TextureMap textureMap11 = a;
            textureAtlasSprite10 = textureMap.method1979(a2 + "fire_layer_0");
            TextureMap textureMap12 = a;
            textureAtlasSprite7 = textureMap.method1979(a2 + "fire_layer_1");
            TextureMap textureMap13 = a;
            textureAtlasSprite11 = textureMap.method1979(a2 + "portal");
            TextureMap textureMap14 = a;
            textureAtlasSprite15 = textureMap.method1979(a2 + "glass");
            TextureMap textureMap15 = a;
            textureAtlasSprite6 = textureMap.method1979(a2 + "glass_pane_top");
        }
    }

    public static int method260(int a) {
        int a2;
        int a3 = 1;
        int n = a2 = 0;
        while (n < a) {
            a3 *= 2;
            n = ++a2;
        }
        return a3;
    }

    public static int method261(int a) {
        int a2 = 1;
        int a3 = 0;
        int n = a2;
        while (n < a) {
            ++a3;
            n = a2 *= 2;
        }
        return a3;
    }

    public static TextureMap method262() {
        return Minecraft.getMinecraft().getTextureMapBlocks();
    }

    public Class655() {
        Class655 a;
    }

    /*
     * WARNING - void declaration
     */
    public static BufferedImage method263(String a, BufferedImage a2) {
        if (a.startsWith("/mob/zombie") || a.startsWith("/mob/pigzombie")) {
            BufferedImage bufferedImage = a2;
            int a3 = bufferedImage.getWidth();
            int a4 = bufferedImage.getHeight();
            if (a3 == a4 * 2) {
                void a5;
                BufferedImage a6 = new BufferedImage(a3, a4 * 2, 2);
                Graphics2D graphics2D = a6.createGraphics();
                void v1 = a5;
                v1.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                v1.drawImage(a2, 0, 0, a3, a4, null);
                return a6;
            }
        }
        return a2;
    }

    static {
        text4 = "grass_top";
        text3 = "stone";
        text21 = "dirt";
        text41 = "coarse_dirt";
        text55 = "grass_side";
        text13 = "stone_slab_side";
        text44 = "stone_slab_top";
        text62 = "bedrock";
        text47 = "sand";
        text15 = "gravel";
        text38 = "log_oak";
        text10 = "log_big_oak";
        text32 = "log_acacia";
        text22 = "log_spruce";
        text59 = "log_birch";
        text17 = "log_jungle";
        text51 = "log_oak_top";
        text52 = "log_big_oak_top";
        text63 = "log_acacia_top";
        text29 = "log_spruce_top";
        text28 = "log_birch_top";
        text24 = "log_jungle_top";
        text36 = "leaves_oak";
        text35 = "leaves_big_oak";
        text45 = "leaves_acacia";
        text16 = "leaves_birch";
        text60 = "leaves_spruce";
        text6 = "leaves_jungle";
        text34 = "gold_ore";
        text49 = "iron_ore";
        text31 = "coal_ore";
        text61 = "obsidian";
        text50 = "grass_side_overlay";
        text27 = "snow";
        text5 = "grass_side_snowed";
        text18 = "mycelium_side";
        text37 = "mycelium_top";
        text2 = "diamond_ore";
        text64 = "redstone_ore";
        text12 = "lapis_ore";
        text = "cactus_side";
        text7 = "clay";
        text54 = "farmland_wet";
        text58 = "farmland_dry";
        text40 = "netherrack";
        text43 = "soul_sand";
        text48 = "glowstone";
        text23 = "leaves_spruce";
        text46 = "leaves_spruce_opaque";
        text57 = "end_stone";
        text53 = "sandstone_top";
        text25 = "sandstone_bottom";
        text20 = "redstone_lamp_off";
        text19 = "redstone_lamp_on";
        text42 = "water_still";
        text9 = "water_flow";
        text39 = "lava_still";
        text14 = "lava_flow";
        text26 = "fire_layer_0";
        text33 = "fire_layer_1";
        text8 = "portal";
        text56 = "glass";
        text11 = "glass_pane_top";
        text30 = "minecraft:blocks/";
        intBuffer = GLAllocation.createDirectIntBuffer(256);
    }

    public static ITextureObject method264(String a) {
        return Class655.method271(new ResourceLocation(a));
    }

    public static int method265(int a) {
        int a2;
        int n = a2 = 1;
        while (n < a) {
            n = a2 * 2;
        }
        return a2;
    }

    public static void method266(int a) {
        GlStateManager.disableLight(a);
    }

    public static String method267(String a, String a2) {
        String a3 = "assets/minecraft/";
        if (a.startsWith(a3)) {
            a = a.substring(a3.length());
            return a;
        }
        if (a.startsWith("./")) {
            a = a.substring(2);
            if (!a2.endsWith("/")) {
                a2 = new StringBuilder().insert(0, a2).append("/").toString();
            }
            a = new StringBuilder().insert(0, a2).append(a).toString();
            return a;
        }
        String a4 = "mcpatcher/";
        if (a.startsWith("~/")) {
            a = a.substring(2);
            a = new StringBuilder().insert(0, a4).append(a).toString();
            return a;
        }
        if (a.startsWith("/")) {
            a = new StringBuilder().insert(0, a4).append(a.substring(1)).toString();
            return a;
        }
        return a;
    }

    public static void method268() {
        Object a;
        Object a2;
        IResourceManager a3 = SystemInfo.method2533();
        if (a3 instanceof IReloadableResourceManager) {
            a2 = (IReloadableResourceManager)a3;
            a = new Class2595();
            a2.registerReloadListener((IResourceManagerReloadListener)a);
        }
        a2 = new Class2130();
        a = new ResourceLocation("optifine/TickableTextures");
        SystemInfo.method2498().loadTickableTexture((ResourceLocation)a, (ITickableTextureObject)a2);
    }

    public static BufferedImage method269(BufferedImage a, int a2) {
        if (a == null) {
            return a;
        }
        BufferedImage bufferedImage = a;
        int a3 = bufferedImage.getWidth();
        int a4 = bufferedImage.getHeight();
        int a5 = Math.max(a3, a2);
        if ((a5 = MathHelper.calculateLogBaseTwoDeBruijn(a5)) == a3) {
            return a;
        }
        int a6 = a4 * a5 / a3;
        BufferedImage a7 = new BufferedImage(a5, a6, 2);
        Graphics2D a8 = a7.createGraphics();
        Object a9 = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
        if (a5 % a3 != 0) {
            a9 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
        }
        a8.setRenderingHint(RenderingHints.KEY_INTERPOLATION, a9);
        a8.drawImage(a, 0, 0, a5, a6, null);
        return a7;
    }

    public static boolean method270(int a) {
        if (MathHelper.calculateLogBaseTwoDeBruijn(a) == a) {
            return true;
        }
        return false;
    }

    public static ITextureObject method271(ResourceLocation a) {
        ITextureObject a2 = SystemInfo.method2498().getTexture(a);
        if (a2 != null) {
            return a2;
        }
        if (!SystemInfo.method2521(a)) {
            return null;
        }
        SimpleTexture a3 = new SimpleTexture(a);
        SystemInfo.method2498().loadTexture(a, a3);
        return a3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public static Dimension method272(InputStream a, String a2) {
        Iterator<ImageReader> a3;
        Iterator<ImageReader> iterator = a3 = ImageIO.getImageReadersBySuffix(a2);
        while (iterator.hasNext()) {
            ImageReader a4 = a3.next();
            try {
                void a5;
                ImageInputStream a6 = ImageIO.createImageInputStream(a);
                ImageReader imageReader = a4;
                imageReader.setInput(a6);
                int a7 = imageReader.getWidth(imageReader.getMinIndex());
                int a8 = imageReader.getHeight(imageReader.getMinIndex());
                Dimension dimension = new Dimension(a7, a8);
                return a5;
            }
            catch (IOException a6) {
                iterator = a3;
            }
            finally {
                a4.dispose();
            }
        }
        return null;
    }

    public static void method273() {
    }

    public static void method274() {
        if (GLContext.getCapabilities().GL_EXT_texture_filter_anisotropic) {
            float a = GL11.glGetFloat((int)34047);
            float a2 = SystemInfo.method2609();
            a2 = Math.min(a2, a);
            GL11.glTexParameterf((int)3553, (int)34046, (float)a2);
        }
    }

    public static void method275(IResourceManager a) {
        if (Class655.method262() != null) {
            SystemInfo.method2513("*** Reloading custom textures ***");
            Class1103.method2323();
            Class236.method129();
            Class655.method259();
            Class2827.method1996();
            Class1986.method2643();
            Class1940.method2624();
            Class236.method132();
            Class122.method81();
            Class1103.method2325();
            Class1893.method2451();
            SystemInfo.method2605();
            SystemInfo.method2498().<clinit>();
        }
    }
}


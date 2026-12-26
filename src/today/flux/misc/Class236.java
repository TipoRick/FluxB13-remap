/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class3004;
import today.flux.misc.Class655;
import today.flux.misc.Class834;
import today.flux.utility.SystemInfo;

public class Class236 {
    private static Class3004[] array = null;

    public static Class3004[] method120(IResourcePack[] a) {
        int a2;
        ArrayList<Class3004> a3 = new ArrayList<Class3004>();
        int n = a2 = 0;
        while (n < a.length) {
            Class3004[] a4 = Class236.method121(a[a2]);
            if (a4 != null) {
                a3.addAll(Arrays.asList(a4));
            }
            n = ++a2;
        }
        ArrayList<Class3004> arrayList = a3;
        Class3004[] a22 = arrayList.toArray(new Class3004[arrayList.size()]);
        return a22;
    }

    /*
     * WARNING - void declaration
     */
    public static Class3004[] method121(IResourcePack a) {
        int a2;
        if (!(a instanceof AbstractResourcePack)) {
            return null;
        }
        File a3 = Class834.method2261((AbstractResourcePack)a);
        if (a3 == null) {
            return null;
        }
        if (!a3.exists()) {
            return null;
        }
        String[] a4 = null;
        File file = a3;
        if ((a3.isFile() ? (a4 = Class236.method126(file)) : (a4 = Class236.method127(file))) == null) {
            return null;
        }
        ArrayList<Class3004> a5 = new ArrayList<Class3004>();
        int n = a2 = 0;
        while (n < a4.length) {
            String a6 = a4[a2];
            SystemInfo.method2513(new StringBuilder().insert(0, "Texture animation: ").append(a6).toString());
            try {
                void a7;
                ResourceLocation a8 = new ResourceLocation(a6);
                InputStream a9 = a.getInputStream(a8);
                Properties properties = new Properties();
                void v2 = a7;
                v2.load(a9);
                Class3004 a10 = Class236.method125((Properties)v2, a8);
                if (a10 != null) {
                    if (SystemInfo.method2570(new ResourceLocation(a10.getText2())) != a) {
                        SystemInfo.method2513(new StringBuilder().insert(0, "Skipped: ").append(a6).append(", target texture not loaded from same resource pack").toString());
                    } else {
                        a5.add(a10);
                    }
                }
            }
            catch (FileNotFoundException a11) {
                SystemInfo.method2481(new StringBuilder().insert(0, "File not found: ").append(a11.getMessage()).toString());
            }
            catch (IOException a12) {
                a12.printStackTrace();
            }
            n = ++a2;
        }
        ArrayList<Class3004> arrayList = a5;
        Class3004[] a22 = arrayList.toArray(new Class3004[arrayList.size()]);
        return a22;
    }

    /*
     * WARNING - void declaration
     */
    private static byte[] method122(String a, int a2) {
        BufferedImage a3;
        GameSettings a4;
        block9: {
            InputStream a5;
            block8: {
                a4 = SystemInfo.method2585();
                ResourceLocation a6 = new ResourceLocation(a);
                a5 = SystemInfo.method2550(a6);
                if (a5 != null) break block8;
                return null;
            }
            a3 = Class236.method123(a5);
            if (a3 != null) break block9;
            return null;
        }
        try {
            void a7;
            if (a2 > 0 && a3.getWidth() != a2) {
                BufferedImage bufferedImage = a3;
                double a8 = a3.getHeight() / bufferedImage.getWidth();
                int a9 = (int)((double)a2 * a8);
                a3 = Class236.method124(bufferedImage, a2, a9);
            }
            BufferedImage bufferedImage = a3;
            int a10 = bufferedImage.getWidth();
            int a11 = bufferedImage.getHeight();
            int[] a12 = new int[a10 * a11];
            byte[] a13 = new byte[a10 * a11 * 4];
            bufferedImage.getRGB(0, 0, a10, a11, a12, 0, a10);
            boolean bl = false;
            void v2 = a7;
            while (v2 < a12.length) {
                int a14 = a12[a7] >> 24 & 0xFF;
                int a15 = a12[a7] >> 16 & 0xFF;
                int a16 = a12[a7] >> 8 & 0xFF;
                int a17 = a12[a7] & 0xFF;
                if (a4 != null && a4.flag9) {
                    int a18 = (a15 * 30 + a16 * 59 + a17 * 11) / 100;
                    int a19 = (a15 * 30 + a16 * 70) / 100;
                    int a20 = (a15 * 30 + a17 * 70) / 100;
                    a15 = a18;
                    a16 = a19;
                    a17 = a20;
                }
                void v3 = a7;
                a13[a7 * 4 + false] = (byte)a15;
                a13[a7 * 4 + true] = (byte)a16;
                a13[v3 * 4 + 2] = (byte)a17;
                a13[v3 * 4 + 3] = (byte)a14;
                v2 = ++a7;
            }
            return a13;
        }
        catch (FileNotFoundException a21) {
            return null;
        }
        catch (Exception a22) {
            a22.printStackTrace();
            return null;
        }
    }

    private static BufferedImage method123(InputStream a) throws IOException {
        InputStream inputStream = a;
        BufferedImage a2 = ImageIO.read(inputStream);
        inputStream.close();
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public static BufferedImage method124(BufferedImage a, int a2, int a3) {
        void a4;
        BufferedImage a5 = new BufferedImage(a2, a3, 2);
        Graphics2D graphics2D = a5.createGraphics();
        void v0 = a4;
        v0.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        v0.drawImage(a, 0, 0, a2, a3, null);
        return a5;
    }

    public Class236() {
        Class236 a;
    }

    public static Class3004 method125(Properties a, ResourceLocation a2) {
        Properties properties = a;
        String a3 = properties.getProperty("from");
        String a4 = properties.getProperty("to");
        int a5 = SystemInfo.method2578(properties.getProperty("x"), -1);
        int a6 = SystemInfo.method2578(properties.getProperty("y"), -1);
        int a7 = SystemInfo.method2578(properties.getProperty("w"), -1);
        int a8 = SystemInfo.method2578(properties.getProperty("h"), -1);
        if (a3 != null && a4 != null) {
            if (a5 >= 0 && a6 >= 0 && a7 >= 0 && a8 >= 0) {
                String a9 = Class655.method258(a2.getResourceDomain());
                a3 = Class655.method267(a3, a9);
                a4 = Class655.method267(a4, a9);
                byte[] a10 = Class236.method130(a3, a7);
                if (a10 == null) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "TextureAnimation: Source texture not found: ").append(a4).toString());
                    return null;
                }
                ResourceLocation a11 = new ResourceLocation(a4);
                if (!SystemInfo.method2521(a11)) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "TextureAnimation: Target texture not found: ").append(a4).toString());
                    return null;
                }
                return new Class3004(a3, a10, a4, a11, a5, a6, a7, a8, a, 1);
            }
            SystemInfo.method2481("TextureAnimation: Invalid coordinates");
            return null;
        }
        SystemInfo.method2481("TextureAnimation: Source or target texture not specified");
        return null;
    }

    public static String[] method126(File a) {
        String[] a2;
        ArrayList<String> a3;
        try {
            ZipFile a4 = new ZipFile(a);
            Enumeration<? extends ZipEntry> a5 = a4.entries();
            a3 = new ArrayList<String>();
            while (a5.hasMoreElements()) {
                a2 = a5.nextElement();
                String a6 = a2.getName();
                if (!a6.startsWith("assets/minecraft/mcpatcher/anim/") || a6.startsWith("assets/minecraft/mcpatcher/anim/custom_") || !a6.endsWith(".properties")) continue;
                String a7 = "assets/minecraft/";
                a6 = a6.substring(a7.length());
                a3.add(a6);
            }
        }
        catch (IOException a8) {
            a8.printStackTrace();
            return null;
        }
        ArrayList<String> arrayList = a3;
        a2 = arrayList.toArray(new String[arrayList.size()]);
        return a2;
    }

    public static String[] method127(File a) {
        int a2;
        File a3 = new File(a, "anim");
        if (!a3.exists()) {
            return null;
        }
        if (!a3.isDirectory()) {
            return null;
        }
        File[] a4 = a3.listFiles();
        if (a4 == null) {
            return null;
        }
        ArrayList<String> a5 = new ArrayList<String>();
        int n = a2 = 0;
        while (n < a4.length) {
            File a6 = a4[a2];
            String a7 = a6.getName();
            if (!a7.startsWith("custom_") && a7.endsWith(".properties") && a6.isFile() && a6.canRead()) {
                SystemInfo.method2513(new StringBuilder().insert(0, "TextureAnimation: anim/").append(a6.getName()).toString());
                a5.add("/anim/" + a7);
            }
            n = ++a2;
        }
        ArrayList<String> arrayList = a5;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    public static void method128() {
        if (array != null && SystemInfo.method2525()) {
            Class236.method131();
        }
    }

    public static void method129() {
        array = null;
    }

    public static byte[] method130(String a, int a2) {
        byte[] a3 = Class236.method122(a, a2);
        if (a3 == null) {
            a3 = Class236.method122(new StringBuilder().insert(0, "/anim").append(a).toString(), a2);
        }
        return a3;
    }

    public static void method131() {
        if (array != null) {
            int a;
            int n = a = 0;
            while (n < array.length) {
                array[a++].method3233();
                n = a;
            }
        }
    }

    public static void method132() {
        array = null;
        array = Class236.method120(SystemInfo.method2474());
        if (SystemInfo.method2525()) {
            Class236.method131();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import today.flux.misc.Class1972;
import today.flux.misc.Class2715;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class1103 {
    private static Class1972[][] array = null;

    public Class1103() {
        Class1103 a;
    }

    private static Class1972[][] method2321() {
        int a;
        Class1972[][] a2;
        int a3;
        Class1972[][] a4 = new Class1972[10][0];
        String a5 = "mcpatcher/sky/world";
        int a6 = -1;
        int n = a3 = 0;
        while (n < a4.length) {
            ArrayList<Class1972> arrayList;
            ArrayList<Class1972> a7;
            block11: {
                int a8;
                a2 = new StringBuilder().insert(0, a5).append(a3).append("/sky").toString();
                a7 = new ArrayList<Class1972>();
                int n2 = a8 = 1;
                while (true) {
                    block12: {
                        ITextureObject a9;
                        Class1972 a10;
                        InputStream a11;
                        block13: {
                            String a12;
                            block10: {
                                if (n2 >= 1000) break;
                                a12 = new StringBuilder().insert(0, (String)a2).append(a8).append(".properties").toString();
                                ResourceLocation a13 = new ResourceLocation(a12);
                                a11 = SystemInfo.method2550(a13);
                                if (a11 != null) break block10;
                                arrayList = a7;
                                break block11;
                            }
                            Properties a14 = new Properties();
                            a14.load(a11);
                            SystemInfo.method2513(new StringBuilder().insert(0, "CustomSky properties: ").append(a12).toString());
                            String a15 = new StringBuilder().insert(0, (String)a2).append(a8).append(".png").toString();
                            a10 = new Class1972(a14, a15);
                            if (!a10.method2630(a12)) break block12;
                            ResourceLocation a16 = new ResourceLocation(a10.text);
                            a9 = Class655.method271(a16);
                            if (a9 != null) break block13;
                            SystemInfo.method2536(new StringBuilder().insert(0, "CustomSky: Texture not found: ").append(a16).toString());
                        }
                        try {
                            a10.intValue5 = a9.getGlTextureId();
                            a7.add(a10);
                            a11.close();
                        }
                        catch (FileNotFoundException a13) {
                            arrayList = a7;
                            break block11;
                        }
                        catch (IOException a17) {
                            a17.printStackTrace();
                        }
                    }
                    n2 = ++a8;
                }
                arrayList = a7;
            }
            if (arrayList.size() > 0) {
                ArrayList<Class1972> arrayList2 = a7;
                Class1972[] a18 = arrayList2.toArray(new Class1972[arrayList2.size()]);
                a4[a3] = a18;
            }
            n = ++a3;
        }
        if (a6 < 0) {
            return null;
        }
        a3 = a6 + 1;
        a2 = new Class1972[a3][0];
        int n3 = a = 0;
        while (n3 < a2.length) {
            int n4 = a++;
            a2[n4] = a4[n4];
            n3 = a;
        }
        return a2;
    }

    public static boolean method2322(World a) {
        if (array == null) {
            return false;
        }
        if (SystemInfo.method2585().intValue10 < 8) {
            return false;
        }
        int a2 = a.provider.getAverageGroundLevel();
        if (a2 >= 0 && a2 < array.length) {
            Class1972[] a3 = array[a2];
            if (a3 == null) {
                return false;
            }
            if (a3.length > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void method2323() {
        array = null;
    }

    public static void method2324(World a, TextureManager a2, float a3, float a4) {
        if (array != null) {
            Class1972[] a5;
            int a6;
            if (SystemInfo.method2585().intValue10 >= 8 && (a6 = a.provider.getAverageGroundLevel()) >= 0 && a6 < array.length && (a5 = array[a6]) != null) {
                int a7;
                int a8 = (int)(a.getWorldTime() % 24000L);
                int n = a7 = 0;
                while (n < a5.length) {
                    Class1972 a9 = a5[a7];
                    if (a9.method2638(a8)) {
                        a9.method2634(a8, a3, a4);
                    }
                    n = ++a7;
                }
                Class2715.method3061(a4);
            }
        }
    }

    public static void method2325() {
        Class1103.method2323();
        if (SystemInfo.method2553()) {
            array = Class1103.method2321();
        }
    }
}


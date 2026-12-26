/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class834;

public class Class387 {
    private static String[] method207(File a, String a2, String a3) {
        String[] a4;
        ArrayList<String> a5 = new ArrayList<String>();
        String a6 = "assets/minecraft/";
        try {
            ZipFile a7 = new ZipFile(a);
            Enumeration<? extends ZipEntry> a8 = a7.entries();
            while (a8.hasMoreElements()) {
                a4 = a8.nextElement();
                String a9 = a4.getName();
                if (!a9.startsWith(a6) || !(a9 = a9.substring(a6.length())).startsWith(a2) || !a9.endsWith(a3)) continue;
                a5.add(a9);
            }
        }
        catch (IOException a7) {
            a7.printStackTrace();
            return new String[0];
        }
        a7.close();
        ArrayList<String> arrayList = a5;
        a4 = arrayList.toArray(new String[arrayList.size()]);
        return a4;
    }

    public Class387() {
        Class387 a;
    }

    public static String[] method208(IResourcePack a, String a2, String a3, String[] a4) {
        if (a instanceof DefaultResourcePack) {
            return Class387.method210(a, a4);
        }
        if (!(a instanceof AbstractResourcePack)) {
            return new String[0];
        }
        File a5 = Class834.method2261((AbstractResourcePack)a);
        if (a5 == null) {
            return new String[0];
        }
        File file = a5;
        if (a5.isDirectory()) {
            return Class387.method209(file, "", a2, a3);
        }
        if (file.isFile()) {
            return Class387.method207(a5, a2, a3);
        }
        return new String[0];
    }

    /*
     * WARNING - void declaration
     */
    private static String[] method209(File a, String a2, String a3, String a4) {
        int a5;
        ArrayList<Object> a6 = new ArrayList<Object>();
        String a7 = "assets/minecraft/";
        File[] a8 = a.listFiles();
        if (a8 == null) {
            return new String[0];
        }
        int n = a5 = 0;
        while (n < a8.length) {
            String a9;
            File a10 = a8[a5];
            if (a10.isFile()) {
                a9 = new StringBuilder().insert(0, a2).append(a10.getName()).toString();
                if (a9.startsWith(a7) && (a9 = a9.substring(a7.length())).startsWith(a3) && a9.endsWith(a4)) {
                    a6.add(a9);
                }
            } else if (a10.isDirectory()) {
                int a11;
                a9 = new StringBuilder().insert(0, a2).append(a10.getName()).append("/").toString();
                String[] a12 = Class387.method209(a10, a9, a3, a4);
                int n2 = a11 = 0;
                while (n2 < a12.length) {
                    void a13;
                    String string = a12[a11];
                    a6.add(a13);
                    n2 = ++a11;
                }
            }
            n = ++a5;
        }
        ArrayList<Object> arrayList = a6;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    private static String[] method210(IResourcePack a, String[] a2) {
        int a3;
        if (a2 == null) {
            return new String[0];
        }
        ArrayList<String> a4 = new ArrayList<String>();
        int n = a3 = 0;
        while (n < a2.length) {
            String a5 = a2[a3];
            ResourceLocation a6 = new ResourceLocation(a5);
            if (a.resourceExists(a6)) {
                a4.add(a5);
            }
            n = ++a3;
        }
        ArrayList<String> arrayList = a4;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    public static int method211(int[] a) {
        int a2;
        if (a.length <= 0) {
            return 0;
        }
        int a3 = 0;
        int n = a2 = 0;
        while (n < a.length) {
            int a4 = a[a2];
            a3 += a4;
            n = ++a2;
        }
        a2 = a3 / a.length;
        return a2;
    }

    public static String method212(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2;
        int cfr_ignored_0 = 2 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}


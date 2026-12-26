/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import today.flux.misc.Class1496;
import today.flux.misc.Class2710;
import today.flux.misc.Class393;
import today.flux.misc.Class55;
import today.flux.utility.SystemInfo;

public class Class647 {
    public Class55[] array;
    public ResourceLocation[] array2;
    public String text;
    public String text2;

    public boolean method2234(String a) {
        Object a2;
        int a3;
        Class647 a4;
        if (a4.array2 == null && a4.array == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "No skins specified: ").append(a).toString());
            return false;
        }
        if (a4.array != null) {
            int n = a3 = 0;
            while (n < a4.array.length) {
                a2 = a4.array[a3];
                if (!((Class55)a2).method41(a)) {
                    return false;
                }
                n = ++a3;
            }
        }
        if (a4.array2 != null) {
            int n = a3 = 0;
            while (n < a4.array2.length) {
                a2 = a4.array2[a3];
                if (!SystemInfo.method2521((ResourceLocation)a2)) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Texture not found: ").append(((ResourceLocation)a2).getResourceDomain()).toString());
                    return false;
                }
                n = ++a3;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private Class1496 method2235(Properties properties, int n) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        String a4 = v0.getProperty("minHeight." + (int)a2);
        void v1 = a3;
        String a5 = v0.getProperty("maxHeight." + (int)a2);
        if (a4 == null && a5 == null) {
            return null;
        }
        int a6 = 0;
        if (a4 != null) {
            a6 = SystemInfo.method2578(a4, -1);
            if (a6 < 0) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid minHeight: ").append(a4).toString());
                return null;
            }
        }
        int a7 = 256;
        if (a5 != null) {
            a7 = SystemInfo.method2578(a5, -1);
            if (a7 < 0) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid maxHeight: ").append(a5).toString());
                return null;
            }
        }
        if (a7 < 0) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid minHeight, maxHeight: ").append(a4).append(", ").append(a5).toString());
            return null;
        }
        Class1496 class1496 = new Class1496();
        void v2 = a;
        v2.method1284(new Class393(a6, a7));
        return v2;
    }

    public ResourceLocation method2236(ResourceLocation a, EntityLiving a2) {
        int a3;
        Class647 a4;
        if (a4.array != null) {
            int n = a3 = 0;
            while (n < a4.array.length) {
                Class55 a5 = a4.array[a3];
                if (a5.method40(a2)) {
                    return a5.method39(a, a2.experienceValue);
                }
                n = ++a3;
            }
        }
        if (a4.array2 != null) {
            a3 = a2.experienceValue;
            int a6 = a3 % a4.array2.length;
            return a4.array2[a6];
        }
        return a;
    }

    public Class647(Properties a, String a2, ResourceLocation a3) {
        Class647 a4;
        Class647 class647 = a4;
        Class647 class6472 = a4;
        class6472.text = null;
        class6472.text2 = null;
        class647.array2 = null;
        a4.array = null;
        Class2710 a5 = new Class2710("RandomMobs");
        class647.text = a5.method3060(a2);
        a4.text2 = a5.method3051(a2);
        a4.array = a4.method2237(a, a3, a5);
    }

    /*
     * WARNING - void declaration
     */
    private Class55[] method2237(Properties a, ResourceLocation a2, Class2710 a3) {
        int a4;
        ArrayList<Class55> a5 = new ArrayList<Class55>();
        int a6 = a.size();
        int n = a4 = 0;
        while (n < a6) {
            void a7;
            int n2 = a4 + 1;
            String a8 = a.getProperty("skins." + (int)a7);
            if (a8 != null) {
                Class2710 class2710 = a3;
                int[] a9 = class2710.method3045(a8);
                int[] a10 = class2710.method3045(a.getProperty("weights." + (int)a7));
                BiomeGenBase[] a11 = class2710.method3054(a.getProperty("biomes." + (int)a7));
                Class1496 a12 = class2710.method3042(a.getProperty("heights." + (int)a7));
                if (a12 == null) {
                    Class647 a13;
                    a12 = a13.method2235(a, (int)a7);
                }
                Class55 a14 = new Class55(a2, a9, a10, a11, a12);
                a5.add(a14);
            }
            n = ++a4;
        }
        ArrayList<Class55> arrayList = a5;
        Class55[] a22 = arrayList.toArray(new Class55[arrayList.size()]);
        return a22;
    }

    public static String method2238(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 2 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 1;
        int n4 = n2;
        int n5 = 4 << 4 ^ 1 << 1;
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

    public Class647(String a, ResourceLocation[] a2) {
        Class647 a3;
        Class647 class647 = a3;
        Class647 class6472 = a3;
        Class647 class6473 = a3;
        class6473.text = null;
        class6473.text2 = null;
        class6472.array2 = null;
        class647.array = null;
        Class2710 a4 = new Class2710("RandomMobs");
        class6472.text = a4.method3060(a);
        class647.text2 = a4.method3051(a);
        class647.array2 = a2;
    }
}


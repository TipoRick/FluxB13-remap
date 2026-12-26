/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import today.flux.misc.Class1496;
import today.flux.misc.Class1893;
import today.flux.misc.Class387;
import today.flux.utility.SystemInfo;

public class Class55 {
    private ResourceLocation resourceLocation;
    private ResourceLocation[] array;
    private int[] array2;
    private Class1496 class1496;
    public int intValue;
    public int[] array3;
    private BiomeGenBase[] array4;
    private int[] array5;

    public ResourceLocation method39(ResourceLocation a, int a2) {
        Class55 class55;
        int a3;
        block4: {
            Class55 a4;
            a3 = 0;
            if (a4.array5 == null) {
                a3 = a2 % a4.array.length;
                class55 = a4;
            } else {
                int a5;
                int a6 = a2 % a4.intValue;
                int n = a5 = 0;
                while (n < a4.array3.length) {
                    if (a4.array3[a5] > a6) {
                        a3 = a5;
                        class55 = a4;
                        break block4;
                    }
                    n = ++a5;
                }
                class55 = a4;
            }
        }
        return class55.array[a3];
    }

    /*
     * WARNING - void declaration
     */
    public Class55(ResourceLocation resourceLocation, int[] nArray, int[] nArray2, BiomeGenBase[] biomeGenBaseArray, Class1496 class1496) {
        void a;
        void a2;
        void a3;
        void a4;
        Class55 a5;
        Class55 class55 = a5;
        Class55 class552 = a5;
        Class55 class553 = a5;
        Class55 class554 = a5;
        Class55 class555 = a5;
        Class55 class556 = a5;
        a5.resourceLocation = null;
        class556.array2 = null;
        class556.array = null;
        class555.array5 = null;
        class555.array4 = null;
        class554.class1496 = null;
        class554.array3 = null;
        class553.intValue = 1;
        class553.resourceLocation = a4;
        class552.array2 = a3;
        class552.array5 = a2;
        class55.array4 = a;
        class55.class1496 = class1496;
    }

    public boolean method40(EntityLiving a) {
        Class55 a2;
        if (a2.array4 != null) {
            boolean bl;
            block5: {
                int a3;
                BiomeGenBase a4 = a.biomeGenBase;
                boolean a5 = false;
                int n = a3 = 0;
                while (n < a2.array4.length) {
                    if (a2.array4[a3] == a4) {
                        bl = a5 = true;
                        break block5;
                    }
                    n = ++a3;
                }
                bl = a5;
            }
            if (!bl) {
                return false;
            }
        }
        if (a2.class1496 != null && a.blockPos != null) {
            return a2.class1496.method1283(a.blockPos.getX());
        }
        return true;
    }

    public boolean method41(String a) {
        int a2;
        int a3;
        Class55 a4;
        a4.array = new ResourceLocation[a4.array2.length];
        ResourceLocation a5 = Class1893.method2448(a4.resourceLocation);
        if (a5 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid path: ").append(a4.resourceLocation.getResourceDomain()).toString());
            return false;
        }
        int n = a3 = 0;
        while (n < a4.array.length) {
            a2 = a4.array2[a3];
            if (a2 <= 1) {
                a4.array[a3] = a4.resourceLocation;
            } else {
                ResourceLocation a6 = Class1893.method2452(a5, a2);
                if (a6 == null) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid path: ").append(a4.resourceLocation.getResourceDomain()).toString());
                    return false;
                }
                if (!SystemInfo.method2521(a6)) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Texture not found: ").append(a6.getResourceDomain()).toString());
                    return false;
                }
                a4.array[a3] = a6;
            }
            n = ++a3;
        }
        if (a4.array5 != null) {
            if (a4.array5.length > a4.array.length) {
                SystemInfo.method2481(new StringBuilder().insert(0, "More weights defined than skins, trimming weights: ").append(a).toString());
                int[] a7 = new int[a4.array.length];
                System.arraycopy(a4.array5, 0, a7, 0, a7.length);
                a4.array5 = a7;
            }
            if (a4.array5.length < a4.array.length) {
                int a8;
                SystemInfo.method2481(new StringBuilder().insert(0, "Less weights defined than skins, expanding weights: ").append(a).toString());
                int[] a9 = new int[a4.array.length];
                System.arraycopy(a4.array5, 0, a9, 0, a4.array5.length);
                Class55 class55 = a4;
                a2 = Class387.method211(class55.array5);
                int n2 = a8 = class55.array5.length;
                while (n2 < a9.length) {
                    a9[a8++] = a2;
                    n2 = a8;
                }
                a4.array5 = a9;
            }
            a4.array3 = new int[a4.array5.length];
            a3 = 0;
            int n3 = a2 = 0;
            while (n3 < a4.array5.length) {
                if (a4.array5[a2] < 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid weight: ").append(a4.array5[a2]).toString());
                    return false;
                }
                a4.array3[a2++] = a3 += a4.array5[a2];
                n3 = a2;
            }
            a4.intValue = a3;
            if (a4.intValue <= 0) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid sum of all weights: ").append(a3).toString());
                a4.intValue = 1;
            }
        }
        return true;
    }

    public static String method42(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5;
        int cfr_ignored_0 = 4 << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ 1 << 1;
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


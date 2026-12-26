/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Dimension;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.GLAllocation;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class1134 {
    private Dimension[] array;
    private final int intValue;
    private final int intValue2;
    private final String text;
    private final int[] array2;
    private IntBuffer[] array3;
    private int[][] array4;
    private final boolean flag;

    /*
     * WARNING - void declaration
     */
    public static Dimension[] method2330(int a, int a2, String a3) {
        int a4 = Class655.method265(a);
        int a5 = Class655.method265(a2);
        if (a4 == a && a5 == a2) {
            ArrayList<void> a6 = new ArrayList<void>();
            int a7 = a4;
            int a8 = a5;
            int n = a7;
            while (true) {
                void a9;
                a7 = n / 2;
                if (a7 <= 0 && (a8 /= 2) <= 0) {
                    ArrayList<void> arrayList = a6;
                    Dimension[] a10 = arrayList.toArray(new Dimension[arrayList.size()]);
                    return a10;
                }
                if (a7 <= 0) {
                    a7 = 1;
                }
                if (a8 <= 0) {
                    a8 = 1;
                }
                int a11 = a7 * a8 * 4;
                Dimension dimension = new Dimension(a7, a8);
                n = a7;
                a6.add(a9);
            }
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Mipmaps not possible (power of 2 dimensions needed), texture: ").append(a3).append(", dim: ").append(a).append("x").append(a2).toString());
        return new Dimension[0];
    }

    private static int method2331(int a, int a2) {
        int n;
        int a3 = (a & 0xFF000000) >> 24 & 0xFF;
        int a4 = (a2 & 0xFF000000) >> 24 & 0xFF;
        int a5 = (a3 + a4) / 2;
        if (a3 == 0 && a4 == 0) {
            a3 = 1;
            a4 = 1;
            n = a;
        } else {
            if (a3 == 0) {
                a = a2;
                a5 /= 2;
            }
            if (a4 == 0) {
                a2 = a;
                a5 /= 2;
            }
            n = a;
        }
        int a6 = (n >> 16 & 0xFF) * a3;
        int a7 = (a >> 8 & 0xFF) * a3;
        int a8 = (a & 0xFF) * a3;
        int a9 = (a2 >> 16 & 0xFF) * a4;
        int a10 = (a2 >> 8 & 0xFF) * a4;
        int a11 = (a2 & 0xFF) * a4;
        int a12 = (a6 + a9) / (a3 + a4);
        int a13 = (a7 + a10) / (a3 + a4);
        int a14 = (a8 + a11) / (a3 + a4);
        return a5 << 24 | a12 << 16 | a13 << 8 | a14;
    }

    public static String method2332(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 3 << 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    private int method2333(int a, int a2) {
        int a3 = (a & 0xFF000000) >> 24 & 0xFF;
        int a4 = (a2 & 0xFF000000) >> 24 & 0xFF;
        return (a3 + a4 >> 1 << 24) + ((a & 0xFEFEFE) + (a2 & 0xFEFEFE) >> 1);
    }

    /*
     * WARNING - void declaration
     */
    public Class1134(String string, int n, int n2, int[] nArray, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Class1134 a6;
        Class1134 class1134 = a6;
        Class1134 class11342 = a6;
        Class1134 class11343 = a6;
        a6.text = a5;
        class11343.intValue = a4;
        class11343.intValue2 = a3;
        class11342.array2 = a2;
        class11342.flag = a;
        class1134.array = Class1134.method2330((int)a4, (int)a3, (String)a5);
        class1134.array4 = Class1134.method2337(nArray, (int)a4, (int)a3, a6.array);
        if (bl) {
            a6.array3 = Class1134.method2336(a6.array, a6.array4);
        }
    }

    public static void method2334(int a, int a2, String a3) {
        int a4;
        Dimension[] a5 = Class1134.method2330(a, a2, a3);
        int n = a4 = 0;
        while (n < a5.length) {
            Dimension dimension = a5[a4];
            int a6 = dimension.width;
            int a7 = dimension.height;
            int a8 = a4 + 1;
            GL11.glTexImage2D((int)3553, (int)a8, (int)6408, (int)a6, (int)a7, (int)0, (int)32993, (int)33639, (IntBuffer)null);
            n = ++a4;
        }
    }

    public static int method2335(int a, int a2, int a3, int a4) {
        int a5 = Class1134.method2331(a, a2);
        int a6 = Class1134.method2331(a3, a4);
        return Class1134.method2331(a5, a6);
    }

    public static IntBuffer[] method2336(Dimension[] a, int[][] a2) {
        int a3;
        if (a == null) {
            return null;
        }
        IntBuffer[] a4 = new IntBuffer[a.length];
        int n = a3 = 0;
        while (n < a.length) {
            Dimension dimension = a[a3];
            IntBuffer a5 = GLAllocation.createDirectIntBuffer(dimension.width * dimension.height);
            int[] a6 = a2[a3];
            a5.clear();
            a5.put(a6);
            a5.clear();
            a4[a3++] = a5;
            n = a3;
        }
        return a4;
    }

    public static int[][] method2337(int[] a, int a2, int a3, Dimension[] a4) {
        int a5;
        int[] a6 = a;
        int a7 = a2;
        boolean a8 = true;
        int[][] a9 = new int[a4.length][];
        int n = a5 = 0;
        while (n < a4.length) {
            block8: {
                block7: {
                    Dimension dimension = a4[a5];
                    int a10 = dimension.width;
                    int a11 = dimension.height;
                    int[] a12 = new int[a10 * a11];
                    int n2 = a5;
                    a9[n2] = a12;
                    int a13 = n2 + 1;
                    if (a8) {
                        int a14;
                        int n3 = a14 = 0;
                        while (n3 < a10) {
                            int a15;
                            int n4 = a15 = 0;
                            while (n4 < a11) {
                                int a16 = a6[a14 * 2 + 0 + (a15 * 2 + 0) * a7];
                                int a17 = a6[a14 * 2 + 1 + (a15 * 2 + 0) * a7];
                                int a18 = a6[a14 * 2 + 1 + (a15 * 2 + 1) * a7];
                                int a19 = a6[a14 * 2 + 0 + (a15 * 2 + 1) * a7];
                                int a20 = Class1134.method2335(a16, a17, a18, a19);
                                int n5 = a14 + a15 * a10;
                                a12[n5] = a20;
                                n4 = ++a15;
                            }
                            n3 = ++a14;
                        }
                    }
                    a6 = a12;
                    a7 = a10;
                    if (a10 <= 1) break block7;
                    if (a11 > 1) break block8;
                }
                a8 = false;
            }
            n = ++a5;
        }
        return a9;
    }
}


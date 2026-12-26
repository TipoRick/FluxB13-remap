/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import today.flux.utility.SystemInfo;

public class Class497 {
    public boolean flag;
    public int intValue;
    private Map[] array;

    public boolean method2148() {
        Class497 a;
        if (a.intValue != 2) {
            if (a.intValue != 4) {
                return a.flag;
            }
        }
        return true;
    }

    private int[] method2149(int[] a, int a2, boolean a3) {
        int a4;
        int a5;
        int[] a6 = new int[a.length];
        int n = a5 = 0;
        while (n < a.length) {
            int n2 = a5++;
            a6[n2] = a[n2];
            n = a5;
        }
        a5 = 4 - a2;
        if (a3) {
            a5 += 3;
        }
        a5 %= 4;
        int n3 = a4 = 0;
        while (true) {
            if (n3 >= 4) break;
            int a7 = a4 * 7;
            int n4 = a5 * 7;
            a6[a + 4] = a[a7 + 4];
            a6[a + 4 + true] = a[a7 + 4 + 1];
            if (a3) {
                if (--a5 < 0) {
                    a5 = 3;
                }
            } else if (++a5 > 3) {
                a5 = 0;
            }
            n3 = ++a4;
        }
        return a6;
    }

    public static String method2150(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 5;
        int cfr_ignored_0 = 1 << 3 ^ 4;
        int n5 = 4 << 3 ^ 1;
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

    public synchronized BakedQuad method2151(BakedQuad a, int a2, boolean a3) {
        Class497 a4;
        int a5 = a2;
        if (a3) {
            a5 = a2 | 4;
        }
        if (a5 > 0 && a5 < a4.array.length) {
            BakedQuad a6;
            IdentityHashMap<BakedQuad, BakedQuad> a7 = a4.array[a5];
            if (a7 == null) {
                a4.array[a5] = a7 = new IdentityHashMap<BakedQuad, BakedQuad>(1);
            }
            if ((a6 = (BakedQuad)a7.get(a)) == null) {
                a6 = a4.method2152(a, a2, a3);
                a7.put(a, a6);
            }
            return a6;
        }
        return a;
    }

    private BakedQuad method2152(BakedQuad a, int a2, boolean a3) {
        Class497 a4;
        BakedQuad bakedQuad = a;
        int[] a5 = bakedQuad.getVertexData();
        int a6 = bakedQuad.getTintIndex();
        EnumFacing a7 = bakedQuad.getFace();
        TextureAtlasSprite a8 = bakedQuad.getTextureAtlasSprite();
        a5 = a4.method2149(a5, a2, a3);
        return new BakedQuad(a5, a6, a7, a8);
    }

    /*
     * WARNING - void declaration
     */
    public Class497(String string) {
        void a;
        Class497 a2;
        Class497 class497 = a2;
        a2.intValue = 1;
        class497.flag = false;
        class497.array = new Map[8];
        if (a.equals("4")) {
            a2.intValue = 4;
            return;
        }
        if (a.equals("2")) {
            a2.intValue = 2;
            return;
        }
        if (a.equals("F")) {
            a2.flag = true;
            return;
        }
        if (a.equals("4F")) {
            Class497 class4972 = a2;
            class4972.intValue = 4;
            class4972.flag = true;
            return;
        }
        if (a.equals("2F")) {
            Class497 class4973 = a2;
            class4973.intValue = 2;
            class4973.flag = true;
            return;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "NaturalTextures: Unknown type: ").append((String)a).toString());
    }
}


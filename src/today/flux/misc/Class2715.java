/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.renderer.GlStateManager;
import org.yaml.snakeyaml.events.ImplicitTuple;
import today.flux.utility.SystemInfo;

public class Class2715 {
    public static final int intValue = 5;
    public static final int intValue2 = 6;
    public static final int intValue3 = 1;
    public static final int intValue4 = 1;
    public static final int intValue5 = 3;
    public static final int intValue6 = 0;
    public static final int intValue7 = 4;
    public static final int intValue8 = 7;
    public static final int intValue9 = 2;

    public static void method3061(float a) {
        GlStateManager.enableTexture2D();
        GlStateManager.enableFog();
        GlStateManager.blendFunc(770, 1);
        GlStateManager.color(1.0f, 1.0f, 1.0f, a);
    }

    public static String method3062(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 2 << 3 ^ 2;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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

    public static int method3063(String a) {
        if (a == null) {
            return 1;
        }
        if ((a = a.toLowerCase().trim()).equals("alpha")) {
            return 0;
        }
        if (a.equals(ImplicitTuple.method711("DbA"))) {
            return 1;
        }
        if (a.equals("subtract")) {
            return 2;
        }
        if (a.equals(ImplicitTuple.method711("kPjQoUj\\"))) {
            return 3;
        }
        if (a.equals("dodge")) {
            return 4;
        }
        if (a.equals(ImplicitTuple.method711("dPtK"))) {
            return 5;
        }
        if (a.equals("screen")) {
            return 6;
        }
        if (a.equals(ImplicitTuple.method711("WcUjDe@"))) {
            return 7;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown blend: ").append(a).toString());
        return 1;
    }

    public static void method3064(int a, float a2) {
        switch (a) {
            case 0: {
                GlStateManager.enableTexture2D();
                while (false) {
                }
                GlStateManager.enableFog();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.color(1.0f, 1.0f, 1.0f, a2);
                break;
            }
            case 1: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(770, 1);
                GlStateManager.color(1.0f, 1.0f, 1.0f, a2);
                break;
            }
            case 2: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(775, 0);
                float f = a2;
                GlStateManager.color(f, f, f, 1.0f);
                break;
            }
            case 3: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(774, 771);
                float f = a2;
                GlStateManager.color(f, f, f, f);
                break;
            }
            case 4: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(1, 1);
                float f = a2;
                GlStateManager.color(f, f, f, 1.0f);
                break;
            }
            case 5: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(0, 769);
                float f = a2;
                GlStateManager.color(f, f, f, 1.0f);
                break;
            }
            case 6: {
                GlStateManager.enableTexture2D();
                GlStateManager.enableFog();
                GlStateManager.blendFunc(1, 769);
                float f = a2;
                GlStateManager.color(f, f, f, 1.0f);
                break;
            }
            case 7: {
                GlStateManager.disableTexture2D();
                GlStateManager.<clinit>();
                GlStateManager.color(1.0f, 1.0f, 1.0f, a2);
            }
        }
        GlStateManager.disableNormalize();
    }

    public Class2715() {
        Class2715 a;
    }
}


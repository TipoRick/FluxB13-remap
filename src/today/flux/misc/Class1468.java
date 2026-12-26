/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.misc;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import org.lwjgl.input.Keyboard;
import today.flux.Flux;
import today.flux.misc.Class1528;
import today.flux.misc.Class1566;
import today.flux.misc.Class74;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.implement.Render.Hud;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class Class1468 {
    private static float floatValue = 2.0f;
    private Class1528 class1528;
    private final float floatValue2 = 15.0f;
    private Class1528 class15282;
    private Class1566 class1566;
    private Class1528 class15283;
    private float floatValue3;
    private float floatValue4;
    private Class74 class74;
    private float floatValue5;
    private int intValue;
    private int intValue2;
    private float floatValue6;
    private float floatValue7;
    private float floatValue8;

    private void method1138() {
        Iterator iterator;
        Class1468 a;
        Class1468 class1468 = a;
        float a2 = this.floatValue6 + 1.0f + class1468.floatValue4 + floatValue;
        float a3 = class1468.floatValue3 + 1.0f + (Fonts.fontRenderer3.method2696(a.method1144().name()) + 2.0f) * (float)a.intValue2;
        List a4 = Flux.fluxClient.getClass2798().method3178(a.method1144());
        Module a5 = (Module)a4.get(a.intValue);
        GLUtils.method3118(a2, a3 + (Fonts.fontRenderer3.method2696(a5.getName()) + 2.0f) * a.floatValue8 + 1.0f, 1.5f, Fonts.fontRenderer3.method2696(a5.getName()) - 1.0f, new Color(206, 89, 255, 255));
        float a6 = a2 + 3.0f;
        float a7 = a3 + 1.0f;
        Iterator iterator2 = iterator = a4.iterator();
        while (iterator2.hasNext()) {
            Module a8 = (Module)iterator.next();
            Fonts.fontRenderer3.method2694(a8.getName(), a6, a7, a8.isEnabled() ? new Color(255, 255, 255, 255).getRGB() : new Color(185, 185, 185, 255).getRGB());
            a7 += Fonts.fontRenderer3.method2696(a8.getName()) + 2.0f;
            iterator2 = iterator;
        }
    }

    private float method1139() {
        int n;
        float a = 0.0f;
        Category[] categoryArray = Category.method2459();
        int n2 = categoryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Category a2 = categoryArray[n];
            a = Math.max(a, Fonts.fontRenderer3.method2695(a2.name()));
            n3 = ++n;
        }
        return a;
    }

    private void method1140() {
        Category a;
        int n;
        Class1468 a2;
        Class1468 class1468 = a2;
        float a3 = class1468.floatValue6 + 1.0f;
        float a4 = class1468.floatValue3 + 1.0f;
        String a5 = Category.method2459()[a2.intValue2].name();
        GLUtils.method3118(a3, a4 + (Fonts.fontRenderer3.method2696(a5) + 2.0f) * a2.floatValue5 + 1.0f, 1.5f, Fonts.fontRenderer3.method2696(a5) - 1.0f, new Color(206, 89, 255, 255));
        float a6 = a3 + 3.0f;
        float a7 = a4 + 1.0f;
        Category[] categoryArray = Category.method2459();
        int n2 = categoryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a = categoryArray[n];
            Fonts.fontRenderer3.method2694(a.name(), a6, a7, new Color(185, 185, 185, 255).getRGB());
            a7 += Fonts.fontRenderer3.method2696(a.name()) + 2.0f;
            n3 = ++n;
        }
        GLUtils.method3099(a3, a4 + (Fonts.fontRenderer3.method2696(a5) + 2.0f) * (a2.floatValue5 + 1.0f), a2.floatValue4 - 2.0f, Fonts.fontRenderer3.method2696(a5) + 2.0f);
        a7 = a4 + 1.0f;
        categoryArray = Category.method2459();
        n2 = categoryArray.length;
        int n4 = n = 0;
        while (n4 < n2) {
            a = categoryArray[n];
            Fonts.fontRenderer3.method2694(a.name(), a6, a7, new Color(255, 255, 255, 255).getRGB());
            a7 += Fonts.fontRenderer3.method2696(a.name()) + 2.0f;
            n4 = ++n;
        }
        GLUtils.method3131();
    }

    private float method1141(float a) {
        int n;
        float a2 = 0.0f;
        Category[] categoryArray = Category.method2459();
        int n2 = categoryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Category a3 = categoryArray[n];
            a2 += Fonts.fontRenderer3.method2696(a3.name()) + a;
            n3 = ++n;
        }
        return a2;
    }

    private void method1142() {
        Class1468 a;
        Class1468 class1468 = a;
        Class1468 class14682 = a;
        GLUtils.method3118(class1468.floatValue6, class1468.floatValue3, class14682.floatValue4, class14682.floatValue7, new Color(0, 0, 0, 150));
    }

    private Module method1143() {
        Class1468 a;
        return (Module)Flux.fluxClient.getClass2798().method3178(a.method1144()).get(a.intValue);
    }

    public Class1468() {
        Class1468 a;
        Class1468 class1468 = a;
        a.class74 = Class74.class74;
        Class1468 class14682 = a;
        class1468.class15283 = new Class1528();
        Class1468 class14683 = a;
        class1468.class1566 = new Class1566(8);
        class1468.floatValue2 = 15.0f;
        Class1468 class14684 = a;
        class1468.class15282 = new Class1528();
        Class1468 class14685 = a;
        class14684.class1528 = new Class1528();
        a.floatValue6 = 3.0f;
        a.floatValue3 = 3.0f;
        a.floatValue4 = a.method1139() + 15.0f;
        a.floatValue7 = a.method1141(2.0f) + 2.0f;
    }

    private Category method1144() {
        Class1468 a;
        return Category.method2459()[a.intValue2];
    }

    private float method1145(float a, Category a2) {
        Iterator iterator;
        float a3 = 0.0f;
        Iterator iterator2 = iterator = Flux.fluxClient.getClass2798().method3178(a2).iterator();
        while (iterator2.hasNext()) {
            Module a4 = (Module)iterator.next();
            a3 += Fonts.fontRenderer3.method2696(a4.getName()) + a;
            iterator2 = iterator;
        }
        return a3;
    }

    private void method1146() {
        Class1468 a;
        Class1468 class1468 = a;
        float a2 = class1468.method1147(class1468.method1144()) + 15.0f;
        Class1468 class14682 = a;
        float a3 = class14682.method1145(2.0f, class14682.method1144()) + 2.0f;
        float a4 = class1468.floatValue6 + floatValue + a.floatValue4;
        float a5 = class1468.floatValue3 + (Fonts.fontRenderer3.method2696(a.method1144().name()) + 2.0f) * (float)a.intValue2;
        GLUtils.method3098(a4, a5 + a3, (float)((double)a2 * a.class1566.method1401()), a3);
        GLUtils.method3118(a4, a5, a2, a3, new Color(0, 0, 0, 150));
    }

    private float method1147(Category a) {
        Iterator iterator;
        float a2 = 0.0f;
        Iterator iterator2 = iterator = Flux.fluxClient.getClass2798().method3178(a).iterator();
        while (iterator2.hasNext()) {
            Module a3 = (Module)iterator.next();
            a2 = Math.max(a2, Fonts.fontRenderer3.method2695(a3.getName()));
            iterator2 = iterator;
        }
        return a2;
    }

    public void method1148() {
        Class1468 a;
        if (!Keyboard.isKeyDown((int)208)) {
            a.class15282.method1330();
        }
        if (!Keyboard.isKeyDown((int)200)) {
            a.class1528.method1330();
        }
        if (a.class15282.method1328(500.0)) {
            Class1468 class1468 = a;
            class1468.method1149(208);
            class1468.class15282.method1327(410L);
        }
        if (a.class1528.method1328(500.0)) {
            Class1468 class1468 = a;
            class1468.method1149(200);
            class1468.class1528.method1327(410L);
        }
    }

    public void method1149(int a) {
        Class1468 a2;
        if (a2.class74 == Class74.class74) {
            if (a == 208) {
                if (a2.intValue2 < Category.method2459().length - 1) {
                    ++a2.intValue2;
                }
            }
            if (a == 200 && a2.intValue2 > 0) {
                --a2.intValue2;
            }
            if (a == 205) {
                Class1468 class1468 = a2;
                a2.class74 = Class74.class742;
                class1468.intValue = 0;
                class1468.floatValue8 = 0.0f;
                return;
            }
        }
        if (a2.class74 == Class74.class742) {
            if (a == 208) {
                if (a2.intValue < Flux.fluxClient.getClass2798().method3178(a2.method1144()).size() - 1) {
                    ++a2.intValue;
                }
            }
            if (a == 200 && a2.intValue > 0) {
                --a2.intValue;
            }
            if (a == 203) {
                Class1468 class1468 = a2;
                class1468.class74 = Class74.class74;
                class1468.intValue = 0;
                return;
            }
            if (a == 205) {
                a2.method1143().toggle();
            }
        }
    }

    public void method1150() {
        Class1468 a;
        a.floatValue3 = 3 + (Hud.watermark.getValue().booleanValue() ? 15 : 0);
        Class1468 class1468 = a;
        class1468.method1142();
        class1468.method1140();
        class1468.method1146();
        class1468.method1138();
        GLUtils.method3131();
        class1468.class1566.method1398(a.class74 == Class74.class742);
        if ((float)a.intValue2 != a.floatValue5 && a.class15283.method1328(10.0)) {
            Class1468 class14682 = a;
            a.floatValue5 = a.floatValue5 + (class14682.floatValue5 < (float)class14682.intValue2 ? Math.min(0.15f, (float)a.intValue2 - a.floatValue5) : Math.max(-0.15f, (float)a.intValue2 - a.floatValue5));
            a.class15283.method1330();
        }
        if ((float)a.intValue != a.floatValue8 && a.class15283.method1328(10.0)) {
            Class1468 class14683 = a;
            a.floatValue8 = a.floatValue8 + (class14683.floatValue8 < (float)class14683.intValue ? Math.min(0.15f, (float)a.intValue - a.floatValue8) : Math.max(-0.15f, (float)a.intValue - a.floatValue8));
            a.class15283.method1330();
        }
        a.method1148();
    }
}


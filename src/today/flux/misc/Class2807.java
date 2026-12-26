/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package today.flux.misc;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import today.flux.Flux;
import today.flux.gui.Class317;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Button;
import today.flux.misc.Class1566;
import today.flux.misc.Class1582;
import today.flux.misc.Class1658;
import today.flux.misc.Class3076;
import today.flux.module.Module;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class Class2807
extends Button {
    public Module module;
    private boolean flag;
    private boolean flag2;
    private Class1566 class1566;
    private boolean flag3;

    private boolean method3181(int a, int a2) {
        Class2807 a3;
        Class2807 class2807 = a3;
        return Class1582.method1488(a, a2, a3.intValue2, a3.intValue, a3.intValue2 + 10, class2807.intValue + class2807.flag3);
    }

    public void method3182(int a, int a2) {
        Class2807 a3;
        Class2807 class2807 = a3;
        super.method390(a, a2);
        if (class2807.module != null) {
            a3.flag = a3.module.isEnabled();
            return;
        }
        a3.flag = false;
    }

    public void method3183(int a, int a2) {
        Class2807 a3;
        int a4 = new Color(0xD5D5D5).getRGB();
        Class2807 class2807 = a3;
        class2807.class1566.method1398(Flux.fluxClient.getClass359().method186(new StringBuilder().insert(0, a3.module.getName()).append("_setting").toString()));
        if (class2807.flag) {
            a4 = a3.flag3 ? GLUtils.method3101(a4, 30) : a4;
            Class2807 class28072 = a3;
            float a5 = (float)class28072.intValue2 + 6.5f;
            Class2807 class28073 = a3;
            float a6 = (float)class28072.intValue + (float)class28073.flag3 / 2.0f;
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(a5, a6, 0.0f);
            GlStateManager.clearColor((float)class28073.class1566.method1401() * 90.0f, 0.0f, 0.0f, 1.0f);
            GLUtils.method3105(-1.0, -2.0, 1.0, 0.0, 1.0f, a4);
            GLUtils.method3105(-1.0, 2.0, 1.0, 0.0, 1.0f, a4);
            GlStateManager.translate(-a5, -a6, 0.0f);
            GlStateManager.pushMatrix();
        }
        int a7 = a3.module.isEnabled() ? new Color(206, 89, 255).getRGB() : 0xFFFFFF;
        GLUtils.method3123(a7);
        Class2807 class28074 = a3;
        Class2807 class28075 = a3;
        Fonts.fontRenderer.method2690(class28074.text2, class28074.intValue2 + 12, (float)(class28075.intValue + class28075.flag3 / 2) - Fonts.fontRenderer.method2696(a3.text2) / 2.0f + 1.0f, a7);
    }

    /*
     * Unable to fully structure code
     */
    public void method3184() {
        if (!a.flag2 || a.module == null) ** GOTO lbl9
        if (Mouse.isButtonDown((int)1)) {
            Wrapper.mc.displayGuiScreen(new Class317(a.module, Flux.fluxClient.getClass359()));
            v0 = a;
        } else {
            a.module.toggle();
lbl9:
            // 2 sources

            v0 = a;
        }
        if (v0.flag3 && a.flag) {
            if (!Flux.fluxClient.getClass359().method186(new StringBuilder().insert(0, a.module.getName()).append("_setting").toString())) {
                Flux.fluxClient.getClass359().method187(new StringBuilder().insert(0, a.module.getName()).append("_setting").toString(), true);
                v1 = a;
            } else {
                Flux.fluxClient.getClass359().method187(new StringBuilder().insert(0, a.module.getName()).append("_setting").toString(), false);
                v1 = a;
            }
            v1.flag.method3271();
        }
    }

    public void method3185(int a, int a2, boolean a3) {
        Class2807 a4;
        a4.flag2 = a4.method3186(a, a2) && a4.flag.method3275(a, a2) && a4.flag3;
        a4.flag3 = a4.method3181(a, a2) && a4.flag.method3275(a, a2) && a4.flag3;
        super.method392(a, a2, a3);
    }

    private boolean method3186(int a, int a2) {
        Class2807 a3;
        Class2807 class2807 = a3;
        Class2807 class28072 = a3;
        return Class1582.method1488(a, a2, a3.intValue2 + 11, a3.intValue, class2807.intValue2 + class2807.class1566, class28072.intValue + class28072.flag3);
    }

    /*
     * WARNING - void declaration
     */
    public Class2807(Class3076 class3076, int n, int n2, String string, String string2, Module module) {
        super((Class3076)a5, (int)a4, (int)a3, (String)a2);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Class2807 a6;
        Class2807 class2807 = a6;
        a6.class1566 = new Class1566(15);
        a6.flag = module.isRegistered() || !Class1658.method1596(a.getName()).isEmpty();
        Class2807 class28072 = a6;
        Class2807 class28073 = a6;
        class28073.class1566 = (Class1566)Math.max(Class359.intValue11, a5.intValue6);
        class28073.flag3 = Class359.intValue6;
        class28072.module = a;
        class28072.text3 = "ModuleButton";
    }
}


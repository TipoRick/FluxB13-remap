/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package today.flux.gui.clickgui.classic.component;

import java.awt.Color;
import java.math.BigDecimal;
import org.lwjgl.input.Mouse;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class1582;
import today.flux.misc.Class3076;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class BasicSlider
extends Component {
    public String text;
    public boolean flag;
    public float floatValue;
    public float floatValue2;
    public float floatValue3;
    public float floatValue4;

    public void method2022() {
        BasicSlider a;
        super.method3000();
        if (!Mouse.isButtonDown((int)0)) {
            a.flag = false;
        }
    }

    public void method2023(int a, int a2) {
        BasicSlider a3;
        BasicSlider basicSlider = a3;
        super.method2998(a, a2);
        if (basicSlider.flag) {
            BasicSlider basicSlider2 = a3;
            BasicSlider basicSlider3 = a3;
            basicSlider2.floatValue = Class1582.method1487(a - (a3.intValue2 + 10), 0.0f, basicSlider2.floatValue2 - 22, basicSlider3.floatValue2, basicSlider3.floatValue4);
            BasicSlider basicSlider4 = a3;
            basicSlider2.floatValue -= basicSlider4.floatValue % a3.floatValue3;
            if (basicSlider4.floatValue > a3.floatValue4) {
                a3.floatValue = a3.floatValue4;
            }
            BasicSlider basicSlider5 = a3;
            if (basicSlider5.floatValue < basicSlider5.floatValue2) {
                a3.floatValue = a3.floatValue2;
            }
        }
    }

    public static BigDecimal method2024(float a, int a2) {
        BigDecimal a3 = new BigDecimal(Float.toString(a));
        a3 = a3.setScale(a2, 4);
        return a3;
    }

    public void method2025(int a, int a2, boolean a3) {
        BasicSlider a4;
        a4.flag3 = a4.method3007(a, a2) && a4.floatValue4.method3275(a, a2);
        if (a3 && !a4.flag2 && a4.flag3) {
            a4.flag = true;
        }
        if (!a3) {
            a4.flag = false;
        }
        a4.flag2 = a3;
    }

    /*
     * WARNING - void declaration
     */
    public BasicSlider(Class3076 class3076, int n, int n2, String string, float f, float f2, float f3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        BasicSlider a8;
        BasicSlider basicSlider = a8;
        BasicSlider basicSlider2 = a8;
        super((Class3076)a7, (int)a6, (int)a5, (String)a4);
        a8.floatValue2 = a3;
        basicSlider2.floatValue4 = a2;
        basicSlider2.floatValue3 = a;
        basicSlider2.floatValue2 = Class359.intValue7;
        basicSlider.floatValue3 = 19;
        basicSlider.text3 = "BasicSlider";
    }

    public void method2026(int n, int n2) {
        String a;
        BasicSlider basicSlider;
        BasicSlider a2;
        BasicSlider basicSlider2 = this;
        float a3 = basicSlider2.floatValue2 - 22;
        BasicSlider basicSlider3 = a2;
        float a4 = (basicSlider2.floatValue - this.floatValue2) / (this.floatValue4 - basicSlider3.floatValue2);
        BasicSlider basicSlider4 = a2;
        Fonts.fontRenderer5.method2690(basicSlider4.text2, basicSlider4.intValue2 + 9, a2.intValue + 3, new Color(0xD5D5D5).getRGB());
        BasicSlider basicSlider5 = a2;
        BasicSlider basicSlider6 = a2;
        GLUtils.method3105(a2.intValue2 + 10, basicSlider5.intValue + 16, basicSlider6.intValue2 + basicSlider6.floatValue2 - 10, a2.intValue + 16, 2.0f, new Color(0xBFBFBF).getRGB());
        GLUtils.method3105(basicSlider5.intValue2 + 10, a2.intValue + 16, (float)(a2.intValue2 + 10) + a3 * a4, a2.intValue + 16, 2.0f, Class359.intValue3);
        if (basicSlider3.floatValue % 1.0f != 0.0f) {
            String string = new BigDecimal(a2.floatValue).setScale(1, 4).toString();
            basicSlider = a2;
        } else {
            a = new BigDecimal(a2.floatValue).setScale(0, 4).toString();
            basicSlider = a2;
        }
        if (basicSlider.text != null) {
            a = new StringBuilder().insert(0, a).append(a2.text).toString();
        }
        BasicSlider basicSlider7 = a2;
        String string = a;
        Fonts.fontRenderer5.method2690(string, (float)(basicSlider7.intValue2 + basicSlider7.floatValue2) - Fonts.fontRenderer5.method2695(string) - 9.0f, a2.intValue + 3, new Color(0xD5D5D5).getRGB());
        GLUtils.method3112((float)(a2.intValue2 + 8) + a3 * a4, (float)a2.intValue + 13.5f, 5.0f, 5.0f, 10.0f, new Color(0xD5D5D5).getRGB(), 1.0f, new Color(0xD5D5D5).getRGB());
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class ComboBox
extends Component {
    public int intValue;
    public ModeValue stringSetting;
    public Module module;
    public int intValue2;
    private static final int intValue3 = 11;
    public String text;

    private int method284(int a, int a2) {
        int a3;
        ComboBox a4;
        int a5 = a2 - a4.intValue;
        int a6 = 0;
        int n = a3 = a5;
        while (true) {
            if (n <= 11) break;
            n = a3 -= 11;
            ++a6;
        }
        return a6;
    }

    public void method285(int a, int a2) {
        ComboBox a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.stringSetting.getOptions().length) {
            ComboBox comboBox = a3;
            float a5 = a3.intValue + comboBox.intValue + 11 * a4;
            int a6 = comboBox.intValue2 == a4 ? GLUtils.method3101(Class359.intValue3, -30) : Class359.intValue3;
            Fonts.fontRenderer5.method2690(a3.stringSetting.getOptions()[a4], a3.intValue2 + 17 + 2, a5 + 4.5f, 0xFFFFFF);
            int n2 = a6;
            GLUtils.method3112(a3.intValue2 + 10, a5 + 5.0f, 6.5f, 6.5f, 10.0f, n2, 1.0f, n2);
            if (a3.stringSetting.getValue().equals(a3.stringSetting.getOptions()[a4])) {
                GLUtils.method3112((float)a3.intValue2 + 11.0f, a5 + 6.0f, 4.5f, 4.5f, 10.0f, 0xFFFFFF, 1.0f, 0xFFFFFF);
            }
            n = ++a4;
        }
    }

    public ComboBox(Module a, Class3076 a2, int a3, int a4) {
        a5(a.getModeSetting(), a2, a3, a4, a);
        ComboBox a5;
    }

    public void method286(int a, int a2, boolean a3) {
        ComboBox a4;
        a4.flag3 = a4.method3007(a, a2) && ((Class3076)((Object)a4.text)).method3275(a, a2);
        if (!a4.flag3) {
            a4.intValue2 = -1;
            return;
        }
        a4.intValue2 = a4.method284(a, a2);
        if (a3 && !a4.flag2 && a4.flag3) {
            if (a4.intValue2 != -1) {
                ComboBox comboBox = a4;
                ComboBox comboBox2 = a4;
                comboBox.stringSetting.setValue(comboBox.stringSetting.getOptions()[comboBox2.intValue2]);
                if (comboBox2.module != null && a4.module.isEnabled()) {
                    ComboBox comboBox3 = a4;
                    comboBox3.module.setEnabledWithReset(false);
                    comboBox3.module.setEnabledWithReset(true);
                }
            }
        }
        a4.flag2 = a3;
    }

    public ComboBox(ModeValue a, Class3076 a2, int a3, int a4) {
        a5(a, a2, a3, a4, null);
        ComboBox a5;
    }

    public void method287(int a, int a2) {
        ComboBox a3;
        int n = a;
        super.method2998(n, n);
    }

    /*
     * WARNING - void declaration
     */
    public ComboBox(ModeValue modeValue, Class3076 class3076, int n, int n2, Module module) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        ComboBox a6;
        ComboBox comboBox = a6;
        super((Class3076)a5, (int)a4, (int)a3, "");
        a6.intValue5 = Class359.intValue7;
        comboBox.stringSetting = a2;
        comboBox.intValue6 = 11 * a2.getOptions().length;
        ComboBox comboBox2 = a6;
        comboBox2.stringSetting = "ComboBox";
        comboBox2.module = a;
    }

    /*
     * WARNING - void declaration
     */
    public ComboBox(ModeValue modeValue, Class3076 class3076, int n, int n2, int n3) {
        a5((ModeValue)a4, (Class3076)a3, (int)a2, (int)a, null);
        void a;
        void a2;
        void a3;
        void a4;
        ComboBox a5;
        a5.intValue = n3;
    }
}


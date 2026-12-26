/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.gui.clickgui.classic.component.BasicSlider;
import today.flux.misc.Class3076;
import today.flux.module.value.FloatValue;

public class Class1763
extends BasicSlider {
    public FloatValue numberSetting;
    public String text;

    /*
     * WARNING - void declaration
     */
    public Class1763(FloatValue floatValue, Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Class1763 a6;
        Class1763 class1763 = a6;
        Class1763 class17632 = a6;
        super((Class3076)a5, (int)a4, (int)a3, (String)a2, a.getMin(), a.getMax(), a.getStep());
        class17632.text = a.getSuffix();
        class17632.numberSetting = a;
        class1763.text = "WTF";
        class1763.text3 = "Slider";
    }

    public void method1805(int a, int a2) {
        Class1763 a3;
        Class1763 class1763 = a3;
        super.method2023(a, a2);
        if (class1763.flag) {
            Class1763 class17632 = a3;
            class17632.numberSetting.setValue(class17632.floatValue);
            return;
        }
        a3.floatValue = a3.numberSetting.getFloatValue().floatValue();
    }
}


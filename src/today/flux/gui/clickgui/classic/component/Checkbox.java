/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class Checkbox
extends Component {
    public boolean flag;
    private int intValue;
    public BooleanValue booleanSetting;

    /*
     * WARNING - void declaration
     */
    public Checkbox(BooleanValue booleanValue, Class3076 class3076, int n, int n2, int n3) {
        a5((BooleanValue)a4, (Class3076)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        Checkbox a5;
        a5.intValue = n3;
    }

    public void method2258(int a, int a2) {
        Checkbox a3;
        Checkbox checkbox = a3;
        super.method2998(a, a2);
        checkbox.flag = checkbox.booleanSetting != null && a3.booleanSetting.getValue().booleanValue();
    }

    public void method2259(int a, int a2, boolean a3) {
        Checkbox a4;
        a4.flag3 = a4.method3007(a, a2) && ((Class3076)((Object)a4.booleanSetting)).method3275(a, a2);
        if (a3 && !a4.flag2 && a4.flag3 && a4.booleanSetting != null) {
            a4.flag = !a4.flag;
            Checkbox checkbox = a4;
            a4.booleanSetting.setValue(checkbox.flag);
            if (checkbox.booleanSetting.getModuleName().equals("XRay")) {
                Wrapper.mc.renderGlobal.updateDestroyBlockIcons();
            }
        }
        a4.flag2 = a3;
    }

    /*
     * WARNING - void declaration
     */
    public void method2260(int a, int a2) {
        void a3;
        Checkbox a4;
        Checkbox checkbox = a4;
        Fonts.fontRenderer5.method2690(a4.booleanSetting.getLabel(), a4.intValue2 + 17 + 2, (float)(checkbox.intValue + checkbox.intValue) + 4.5f, 0xFFFFFF);
        int n = a4.flag3 ? GLUtils.method3101(Class359.intValue3, -30) : Class359.intValue3;
        Checkbox checkbox2 = a4;
        GLUtils.method3117(a4.intValue2 + 10, a4.intValue + checkbox2.intValue + 5, 6.5f, 6.5f, (int)a3);
        if (checkbox2.flag) {
            Checkbox checkbox3 = a4;
            float a5 = checkbox3.intValue2 + 10;
            float a6 = checkbox3.intValue + a4.intValue + 5;
            GLUtils.method3105(a5, a6 + 3.0f, a5 + 2.0f, a6 + 6.0f, 1.5f, 0xFFFFFF);
            GLUtils.method3105(a5 + 2.0f, a6 + 6.0f, a5 + 6.5f, a6 + 1.0f, 1.5f, 0xFFFFFF);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Checkbox(BooleanValue booleanValue, Class3076 class3076, int n, int n2) {
        void a;
        void a2;
        void a3;
        void a4;
        Checkbox a5;
        Checkbox checkbox = a5;
        super((Class3076)a4, (int)a3, (int)a2, a.getModuleName());
        a5.intValue5 = Class359.intValue7;
        a5.intValue6 = 11;
        checkbox.booleanSetting = a;
        checkbox.text3 = "Checkbox";
    }
}


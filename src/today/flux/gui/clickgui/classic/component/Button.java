/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public abstract class Button
extends Component {
    public boolean flag;

    public void method390(int a, int a2) {
        Button a3;
        super.method2998(a, a2);
    }

    public void method391(int a, int a2) {
        Button a3;
        if (a3.flag3) {
            Button button = a3;
            GLUtils.method3117(a3.intValue2, a3.intValue, button.intValue5 - (button.flag.flag4 ? Class359.intValue9 : 0), a3.intValue6, 0);
        } else {
            Button button = a3;
            GLUtils.method3117(a3.intValue2, a3.intValue, button.intValue5 - (button.flag.flag4 ? Class359.intValue9 : 0), a3.intValue6, Class359.intValue5);
        }
        Button button = a3;
        Button button2 = a3;
        Fonts.fontRenderer.method2690(button.text2, button.intValue2 + 2, (float)(button2.intValue + button2.intValue6 / 2) - Fonts.fontRenderer.method2696(a3.text2) / 2.0f, a3.flag ? Class359.intValue3 : 0xFFFFFF);
    }

    /*
     * WARNING - void declaration
     */
    public Button(Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        Button a5;
        Button button = a5;
        super((Class3076)a4, (int)a3, (int)a2, (String)a);
        button.intValue5 = Class359.intValue11;
        button.intValue6 = Class359.intValue6;
        button.text3 = "Button";
    }

    public void method392(int a, int a2, boolean a3) {
        Button a4;
        a4.flag3 = a4.method3007(a, a2) && a4.flag.method3275(a, a2);
        if (a3 && !a4.flag2 && a4.flag3) {
            a4.method393();
        }
        a4.flag2 = a3;
    }

    public abstract void method393();
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import java.awt.Color;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class Label
extends Component {
    /*
     * WARNING - void declaration
     */
    public void method223(int a, int a2) {
        Label a3;
        Label label = a3;
        Fonts.fontRenderer5.method2690(label.text2, (int)((float)label.intValue2 + ((float)(a3.intValue5 / 2) - Fonts.fontRenderer5.method2695(a3.text2) / 2.0f)), (float)a3.intValue + ((float)(a3.intValue6 / 2) - Fonts.fontRenderer5.method2696(a3.text2) / 2.0f) + 2.0f, 0xFFFFFF);
        float a4 = (float)a3.intValue5 - Fonts.fontRenderer5.method2695(a3.text2) - 8.0f;
        if (a4 > 2.0f) {
            void a5;
            float f = 0.5f;
            Label label2 = a3;
            GLUtils.method3118(a3.intValue2 + 2, a3.intValue + label2.intValue6 / 2 + 1, a4 / 2.0f, (float)a5, new Color(195, 195, 195));
            Label label3 = a3;
            GLUtils.method3118((float)(label2.intValue2 + a3.intValue5 - 2) - a4 / 2.0f, label3.intValue + label3.intValue6 / 2 + 1, a4 / 2.0f, (float)a5, new Color(195, 195, 195));
        }
    }

    public void method224(int a, int a2, boolean a3) {
    }

    /*
     * WARNING - void declaration
     */
    public Label(Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        Label a5;
        Label label = a5;
        super((Class3076)a4, (int)a3, (int)a2, (String)a);
        label.intValue5 = Class359.intValue7;
        label.intValue6 = (int)(Fonts.fontRenderer5.method2696(a5.text2) + 3.0f);
        label.text3 = "Label";
    }
}


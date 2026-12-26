/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.utility.GLUtils;

/*
 * Renamed from today.flux.gui.clickgui.classic.component.component
 */
public class component_0
extends Component {
    public void method3251(int a, int a2, boolean a3) {
    }

    /*
     * WARNING - void declaration
     */
    public component_0(Class3076 class3076, int n, int n2) {
        void a;
        void a2;
        void a3;
        component_0 a4;
        component_0 component_02 = a4;
        super((Class3076)a3, (int)a2, (int)a, "");
        a4.intValue5 = Class359.intValue7;
        component_02.intValue6 = 1;
        component_02.text3 = "Seplator";
    }

    public void method3252(int a, int a2) {
        component_0 a3;
        component_0 component_02 = a3;
        GLUtils.method3117(a3.intValue2, a3.intValue, component_02.intValue5 - (component_02.class3076.flag4 ? Class359.intValue9 : 0), 1.0f, Class359.intValue5);
        component_0 component_03 = a3;
        GLUtils.method3117(a3.intValue2 + 2, a3.intValue, component_03.intValue5 - (component_03.class3076.flag4 ? Class359.intValue9 : 0) - 4, 1.0f, Class359.intValue3);
    }
}


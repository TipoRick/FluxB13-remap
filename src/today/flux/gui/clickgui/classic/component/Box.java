/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class1566;
import today.flux.misc.Class3076;
import today.flux.utility.GLUtils;

public class Box
extends Component {
    private boolean flag;
    private int intValue;
    private boolean flag2;
    private Class1566 class1566;
    private List list;

    /*
     * WARNING - void declaration
     */
    public void method23(int a, int a2) {
        Iterator iterator;
        Box a3;
        Box box = a3;
        super.method2998(a, a2);
        box.list.forEach(arg_0 -> Box.method33(a, a2, arg_0));
        Box box2 = a3;
        int a4 = box2.intValue;
        int a5 = box2.intValue2;
        Iterator iterator2 = iterator = box2.list.iterator();
        while (iterator2.hasNext()) {
            void a6;
            Component component = (Component)iterator.next();
            iterator2 = iterator;
            void v3 = a6;
            v3.intValue = a4;
            v3.intValue2 = a5;
            a4 += a6.intValue6;
        }
        Box box3 = a3;
        box3.class1566.method1398(box3.flag);
        if (box3.class1566.method1401() == 1.0) {
            return;
        }
        Box box4 = a3;
        a3.class1566 = (Class1566)((int)(box4.class1566.method1401() * (double)a3.intValue));
        ((Class3076)((Object)box4.list)).method3271();
    }

    public void setFlag(boolean a) {
        a.flag = a;
    }

    private static void method25(int a, int a2, Component a3) {
        a3.method3005(a, a2);
    }

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public void method27() {
        Box a;
        a.intValue = a.list.stream().mapToInt(Box::getIntValue6).sum() + (a.flag2 ? 10 : 5);
    }

    /*
     * WARNING - void declaration
     */
    public void method28(Component component) {
        void a;
        Box a2;
        Box box = a2;
        box.method2999();
        a.box = a2;
        component.intValue2 = box.intValue2 + 10;
        box.list.add(a);
    }

    private static void method29(int a, int a2, boolean a3, Component a4) {
        a4.method3002(a, a2, a3);
    }

    private static int getIntValue6(Component a) {
        return a.intValue6;
    }

    public boolean isFlag() {
        Box a;
        return a.flag;
    }

    /*
     * WARNING - void declaration
     */
    public void method32(int a, int a2) {
        void a3;
        float a4;
        float a5;
        float a6;
        Box a7;
        block5: {
            block4: {
                if (!a7.flag && a7.class1566.method1401() == 0.0) {
                    return;
                }
                Box box = a7;
                float f = box.intValue2 + 5;
                Box box2 = a7;
                a6 = Math.min((float)((Class3076)((Object)box.list)).intValue4 + (float)((double)(((Class3076)((Object)a7.list)).intValue2 - Class359.intValue2)) + (float)Class359.intValue2, (float)(a7.class1566 + box2.intValue));
                a5 = box2.flag2 - 10;
                a4 = Math.min(box.intValue + a7.class1566 - (((Class3076)((Object)a7.list)).intValue4 + 12), (int)a7.class1566);
                if (a4 <= 0.0f) break block4;
                float f2 = (float)a7.class1566;
                float f3 = a7.flag2 ? 4.5f : 1.0f;
                if (!(f2 <= f3)) break block5;
            }
            return;
        }
        GLUtils.method3121(a7.intValue2 + 5, a7.intValue, a7.flag2 - 10, (float)a7.class1566 - (a7.flag2 ? 4.5f : 0.0f), 0.5f, new Color(0, 0, 0, 1).getRGB(), new Color(175, 175, 175, 220).getRGB());
        GLUtils.method3131();
        GLUtils.method3098((float)a3, a6, a5, a4);
        a7.list.forEach(arg_0 -> Box.method25(a, a2, arg_0));
        GLUtils.method3131();
        GLUtils.method3098(((Class3076)((Object)a7.list)).floatValue4, ((Class3076)((Object)a7.list)).floatValue2, ((Class3076)((Object)a7.list)).floatValue5, ((Class3076)((Object)a7.list)).floatValue);
    }

    private static void method33(int a, int a2, Component a3) {
        a3.method2998(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public Box(Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        Box a5;
        Box box = a5;
        super((Class3076)a4, (int)a3, (int)a2, (String)a);
        Box box2 = a5;
        a5.list = new ArrayList();
        Box box3 = a5;
        box2.class1566 = new Class1566(15);
        a5.flag2 = Class359.intValue7;
        box.class1566 = (Class1566)false;
        box.text3 = "Box";
    }

    public void method34(int a, int a2, boolean a3) {
        Box a4;
        if (!a4.flag && a4.class1566.method1401() == 0.0) {
            return;
        }
        a4.list.forEach(arg_0 -> Box.method29(a, a2, a3, arg_0));
    }

    public boolean isFlag2() {
        Box a;
        return a.flag2;
    }
}


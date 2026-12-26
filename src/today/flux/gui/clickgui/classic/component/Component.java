/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package today.flux.gui.clickgui.classic.component;

import org.lwjgl.input.Mouse;
import today.flux.gui.clickgui.classic.component.Box;
import today.flux.misc.Class1582;
import today.flux.misc.Class3076;

public abstract class Component {
    public int intValue;
    public boolean flag;
    public int intValue2;
    public boolean flag2;
    public boolean flag3;
    public String text;
    public String text2;
    public String text3;
    private boolean flag4;
    private boolean flag5;
    public int intValue3;
    public Box box;
    public int intValue4;
    public int intValue5;
    public int intValue6;
    public Class3076 class3076;

    public void setFlag5(boolean a) {
        a.flag5 = a;
    }

    /*
     * WARNING - void declaration
     */
    public Component(Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        Component a4;
        Component component = a4;
        Component component2 = a4;
        Component component3 = a4;
        Component component4 = a4;
        Component component5 = a4;
        component5.flag5 = true;
        component5.text3 = "Component";
        component4.flag = true;
        component4.text = "default";
        component3.flag4 = true;
        component3.box = null;
        component2.class3076 = a3;
        component2.intValue3 = a2;
        component.intValue4 = a;
        component.text2 = string;
    }

    public void method2998(int a, int a2) {
        Component a3;
        a3.method2999();
    }

    public void method2999() {
        Component a;
        if (a.box != null) {
            a.intValue -= a.class3076.intValue7;
            return;
        }
        Component component = a;
        a.intValue2 = a.class3076.intValue + component.intValue3;
        a.intValue = component.class3076.intValue4 + a.intValue4 - a.class3076.intValue7;
    }

    public void method3000() {
        Component a;
        Component component = a;
        component.flag3 = false;
        component.flag2 = Mouse.isButtonDown((int)0);
    }

    public void method3001(int a, int a2) {
        Component a3;
        if (!a3.flag4) {
            return;
        }
        a3.method3005(a, a2);
    }

    public abstract void method3002(int var1, int var2, boolean var3);

    public static String method3003(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 1 << 1;
        int n5 = (3 ^ 5) << 3 ^ 2;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public boolean isFlag5() {
        Component a;
        return a.flag5;
    }

    public abstract void method3005(int var1, int var2);

    public boolean isFlag4() {
        Component a;
        return a.flag4;
    }

    public boolean method3007(int a, int a2) {
        Component a3;
        float a4 = a3.text.contains("_setting") ? 5.0f : 0.0f;
        Component component = a3;
        Component component2 = a3;
        return Class1582.method1488(a, a2, (float)a3.intValue2 + a4, a3.intValue, (float)(component.intValue2 + component.intValue5) - a4, component2.intValue + component2.intValue6);
    }

    public void method3008(boolean a) {
        Component a2;
        a2.flag4 = a;
        if (!a2.flag4 && a2 instanceof Box) {
            a2.intValue6 = 0;
        }
    }
}


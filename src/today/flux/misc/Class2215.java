/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class529;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.Value;

public class Class2215
implements Class529 {
    private String text;
    private boolean flag;

    public void method2742(Value a) {
        Class2215 a2;
        if (!(a instanceof BooleanValue) || !a2.text.equalsIgnoreCase(new StringBuilder().insert(0, a.getModuleName()).append("-").append(a.getLabel()).toString())) {
            return;
        }
        if (((BooleanValue)a).getValue() != a2.flag) {
            a.setValue(a2.flag);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class2215(String string, boolean bl) {
        void a;
        Class2215 a2;
        Class2215 class2215 = a2;
        class2215.text = a;
        class2215.flag = bl;
    }

    public boolean isFlag() {
        Class2215 a;
        return a.flag;
    }
}


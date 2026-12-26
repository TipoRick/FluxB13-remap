/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class529;
import today.flux.module.value.FloatValue;
import today.flux.module.value.Value;

public class Class373
implements Class529 {
    private float floatValue;
    private float floatValue2;
    private String text;

    public float getFloatValue2() {
        Class373 a;
        return a.floatValue2;
    }

    public void method197(Value a) {
        float f;
        Class373 a2;
        if (!(a instanceof FloatValue) || !a2.text.equalsIgnoreCase(new StringBuilder().insert(0, a.getModuleName()).append("-").append(a.getLabel()).toString())) {
            return;
        }
        float a3 = ((FloatValue)a).getFloatValue().floatValue();
        if (f > a2.floatValue2) {
            ((FloatValue)a).setValue(a2.floatValue2);
            return;
        }
        if (a3 < a2.floatValue) {
            ((FloatValue)a).setValue(a2.floatValue);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class373(String string, float f, float f2) {
        void a;
        void a2;
        Class373 a3;
        Class373 class373 = a3;
        a3.text = a2;
        class373.floatValue = a;
        class373.floatValue2 = f2;
    }

    public float getFloatValue() {
        Class373 a;
        return a.floatValue;
    }
}


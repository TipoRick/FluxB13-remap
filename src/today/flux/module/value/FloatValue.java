/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.value;

import today.flux.misc.Class1658;
import today.flux.module.value.Value;

public class FloatValue
extends Value {
    private float step;
    private float max;
    private float min;
    private String suffix;

    public String getSuffix() {
        FloatValue a;
        return a.suffix;
    }

    /*
     * WARNING - void declaration
     */
    public FloatValue(String string, String string2, float f, float f2, float f3, float f4) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        FloatValue a6;
        FloatValue floatValue = a6;
        FloatValue floatValue2 = a6;
        FloatValue floatValue3 = a6;
        floatValue3.max = a5;
        floatValue3.min = a4;
        floatValue2.suffix = Float.valueOf((float)a3);
        floatValue2.min = a2;
        floatValue.max = a;
        floatValue.step = f4;
        Class1658.list.add(a6);
    }

    public float getMax() {
        FloatValue a;
        return a.max;
    }

    public float getStep() {
        FloatValue a;
        return a.step;
    }

    public void setValue(float a) {
        FloatValue a2;
        if (a < a2.min) {
            a = a2.min;
        }
        if (a > a2.max) {
            a = a2.max;
        }
        a2.suffix = Float.valueOf(a);
    }

    public float getMin() {
        FloatValue a;
        return a.min;
    }

    /*
     * WARNING - void declaration
     */
    public FloatValue(String string, String string2, float f, float f2, float f3, float f4, String string3) {
        a7((String)a6, (String)a5, (float)a4, (float)a3, (float)a2, (float)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        FloatValue a7;
        a7.suffix = string3;
    }

    public Float getFloatValue() {
        FloatValue a;
        return (Float)((Object)a.suffix);
    }
}


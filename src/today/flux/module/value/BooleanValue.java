/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.value;

import today.flux.misc.Class1658;
import today.flux.module.value.Value;

public class BooleanValue
extends Value {
    @Override
    public Boolean getValue() {
        BooleanValue a;
        return (Boolean)a.value;
    }

    /*
     * WARNING - void declaration
     */
    public BooleanValue(String string, String string2, Boolean bl) {
        void a;
        void a2;
        BooleanValue a3;
        BooleanValue booleanValue = a3;
        a3.moduleName = a2;
        booleanValue.label = a;
        booleanValue.value = bl;
        Class1658.list.add(a3);
    }

    @Override
    public void setValue(Object a) {
        BooleanValue a2;
        super.setValue(a);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.value;

import java.util.ArrayList;
import java.util.Arrays;
import today.flux.misc.Class1658;
import today.flux.module.value.Value;

public class ModeValue
extends Value {
    private String[] options;

    @Override
    public String getValue() {
        ModeValue a;
        return (String)a.options;
    }

    /*
     * WARNING - void declaration
     */
    public ModeValue(String string, String string2, String string3, String ... stringArray) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        ModeValue a6;
        ModeValue modeValue = a6;
        a6.moduleName = a5;
        modeValue.label = a4;
        modeValue.options = string3;
        ArrayList arrayList = new ArrayList();
        void v1 = a3;
        v1.addAll(Arrays.asList(a2));
        if (!v1.contains(a)) {
            a3.add(a);
        }
        void v2 = a3;
        a6.options = v2.toArray(new String[v2.size()]);
        Class1658.list.add(a6);
    }

    public String[] getOptions() {
        ModeValue a;
        return a.options;
    }

    public void setValue(String a) {
        ModeValue a2;
        if (a == null) {
            return;
        }
        if (Arrays.asList(a2.options).contains(a)) {
            a2.options = a;
        }
    }
}


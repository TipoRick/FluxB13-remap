/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Arrays;
import java.util.List;
import today.flux.misc.Class529;
import today.flux.module.value.ModeValue;
import today.flux.module.value.Value;

public class Class351
implements Class529 {
    private String text;
    private List list;

    public void method170(Value a) {
        Class351 a2;
        if (!(a instanceof ModeValue) || !a2.text.equalsIgnoreCase(new StringBuilder().insert(0, a.getModuleName()).append("-").append(a.getLabel()).toString())) {
            return;
        }
        if (a2.list.contains(((ModeValue)a).getValue())) {
            Arrays.stream(((ModeValue)a).getOptions()).filter(a2::method172).findFirst().ifPresent(((ModeValue)a)::setValue);
        }
    }

    public List getList() {
        Class351 a;
        return a.list;
    }

    private boolean method172(String a) {
        Class351 a2;
        if (!a2.list.contains(a)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Class351(String string, String ... stringArray) {
        void a;
        Class351 a2;
        Class351 class351 = a2;
        class351.text = a;
        class351.list = Arrays.asList(stringArray);
    }
}


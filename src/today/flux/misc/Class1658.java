/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.List;
import today.flux.module.value.Value;

public class Class1658 {
    public static ArrayList list = new ArrayList();

    public static Value method1592(String a) {
        for (Value a2 : list) {
            if (!a2.getLabel().equalsIgnoreCase(a)) continue;
            return a2;
        }
        return null;
    }

    public Class1658() {
        Class1658 a;
    }

    public static Value method1593(String a, String a2) {
        for (Value a3 : list) {
            if (!a3.getModuleName().equalsIgnoreCase(a) || !a3.getLabel().equals(a2)) continue;
            return a3;
        }
        return null;
    }

    public static void method1594() {
    }

    public static Value method1595(String a) {
        for (Value a2 : list) {
            if (!a.toLowerCase().equals(new StringBuilder().insert(0, a2.getModuleName().toLowerCase()).append("::").append(a2.getLabel().toLowerCase()).toString())) continue;
            return a2;
        }
        return null;
    }

    public static List method1596(String a) {
        ArrayList<Value> a2 = new ArrayList<Value>();
        for (Value a3 : list) {
            if (!a3.getModuleName().equals(a)) continue;
            a2.add(a3);
        }
        return a2;
    }

    public static List method1597(String a) {
        ArrayList<Value> a2 = new ArrayList<Value>();
        for (Value a3 : list) {
            if (!a3.getModuleName().equalsIgnoreCase(a)) continue;
            a2.add(a3);
        }
        return a2;
    }
}


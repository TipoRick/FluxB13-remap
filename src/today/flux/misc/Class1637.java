/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package today.flux.misc;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;

public class Class1637 {
    private static void method1558(List a, Object a2) {
        a.add(a2);
    }

    public static String method1559(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 1 << 1;
        int cfr_ignored_0 = 5 << 4 ^ (3 ^ 5) << 1;
        int n5 = 2;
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

    public Class1637() {
        Class1637 a;
    }

    private static List method1560(List a, List a2) {
        List list = a;
        list.addAll(a2);
        return list;
    }

    public static Collector method1561() {
        return Collector.of(ArrayList::new, Class1637::method1558, Class1637::method1560, Lists::reverse, new Collector.Characteristics[0]);
    }
}


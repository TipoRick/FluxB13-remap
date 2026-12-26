/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class MapPopulator {
    public static String method1864(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 1;
        int n5 = (3 ^ 5) << 3;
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

    public static Map populateMap(Iterable a, Iterable a2, Map a3) {
        Iterator iterator;
        Iterator a4 = a2.iterator();
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object a5 = iterator3.next();
            a3.put(a5, a4.next());
        }
        if (a4.hasNext()) {
            throw new NoSuchElementException();
        }
        return a3;
    }

    public static Map createMap(Iterable a, Iterable a2) {
        return MapPopulator.populateMap(a, a2, Maps.newLinkedHashMap());
    }

    public MapPopulator() {
        MapPopulator a;
    }
}


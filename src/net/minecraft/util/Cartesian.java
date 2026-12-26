/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.Cartesian$GetList;
import net.minecraft.util.Cartesian$Product;

public class Cartesian {
    public Cartesian() {
        Cartesian a;
    }

    private static Object[] createArray(Class a, int a2) {
        return (Object[])Array.newInstance(a, a2);
    }

    private static Object[] toArray(Class a, Iterable a2) {
        Iterator iterator;
        ArrayList a3 = Lists.newArrayList();
        Iterator iterator2 = iterator = a2.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object a4 = iterator3.next();
            a3.add(a4);
        }
        return a3.toArray(Cartesian.createArray(a, a3.size()));
    }

    public static String method3078(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n5 = (2 ^ 5) << 3 ^ 5;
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

    private static Iterable cartesianProduct(Iterable iterable) {
        Iterable a;
        return Iterables.transform((Iterable)a, (Function)new Cartesian$GetList(null));
    }

    public static Object[] access$200(Class a, int a2) {
        return Cartesian.createArray(a, a2);
    }

    public static Iterable arraysAsLists(Iterable a) {
        return Cartesian.cartesianProduct(Cartesian.cartesianProduct(Object.class, a));
    }

    public static Iterable cartesianProduct(Class a, Iterable a2) {
        return new Cartesian$Product(a, (Iterable[])Cartesian.toArray(Iterable.class, a2), null);
    }
}


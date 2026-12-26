/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.util;

import java.util.ArrayList;

public class ArrayStack {
    private ArrayList stack;

    public boolean isEmpty() {
        ArrayStack a;
        return a.stack.isEmpty();
    }

    /*
     * WARNING - void declaration
     */
    public ArrayStack(int n) {
        void a;
        ArrayStack a2;
        ArrayStack arrayStack = a2;
        arrayStack.stack = new ArrayList((int)a);
    }

    public static String method1157(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 5;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int n5 = 2 << 3 ^ (2 ^ 5);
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

    public void push(Object a) {
        ArrayStack a2;
        a2.stack.add(a);
    }

    public Object pop() {
        ArrayStack a;
        ArrayStack arrayStack = a;
        return arrayStack.stack.remove(arrayStack.stack.size() - 1);
    }

    public void clear() {
        ArrayStack a;
        a.stack.clear();
    }
}


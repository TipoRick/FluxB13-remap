/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;

public class Class935 {
    private float floatValue;
    private int intValue;
    private ArrayList list;
    private int intValue2;

    public Object method339(int a) {
        Class935 a2;
        return a2.list.get(a);
    }

    public Object method340(int a, Object a2) {
        Class935 a3;
        Object a4 = a3.list.set(a, a2);
        if (a2 != a4) {
            if (a4 == null) {
                ++a3.intValue2;
            }
            if (a2 == null) {
                --a3.intValue2;
            }
        }
        return a4;
    }

    public boolean method341(Object a) {
        Class935 a2;
        if (a != null) {
            ++a2.intValue2;
        }
        return a2.list.add(a);
    }

    public Class935() {
        a(10, 0.75f);
        Class935 a;
    }

    public boolean method342(Object a) {
        Class935 a2;
        return a2.list.contains(a);
    }

    public void method343() {
        Class935 a;
        a.list.clear();
        a.intValue2 = 0;
    }

    /*
     * WARNING - void declaration
     */
    public Class935(int n, float f) {
        void a;
        Class935 a2;
        Class935 class935 = a2;
        Class935 class9352 = a2;
        Class935 class9353 = a2;
        class9353.list = null;
        class9353.intValue = 0;
        class9352.floatValue = 1.0f;
        class9352.intValue2 = 0;
        Class935 class9354 = a2;
        class9352.list = new ArrayList((int)a);
        class935.intValue = a;
        class935.floatValue = f;
    }

    public void method344(int a, Object a2) {
        Class935 a3;
        if (a2 != null) {
            ++a3.intValue2;
        }
        a3.list.add(a, a2);
    }

    public boolean method345() {
        Class935 a;
        return a.list.isEmpty();
    }

    public Class935(int a) {
        a2(a, 0.75f);
        Class935 a2;
    }

    public Object method346(int a) {
        Class935 a2;
        Object a3 = a2.list.remove(a);
        if (a3 != null) {
            --a2.intValue2;
        }
        return a3;
    }

    public int method347() {
        Class935 a;
        return a.list.size();
    }

    public void method348() {
        Class935 a;
        if (a.intValue2 <= 0 && a.list.size() <= 0) {
            a.method343();
            return;
        }
        if (a.list.size() > a.intValue && (float)a.intValue2 * 1.0f / (float)a.list.size() <= a.floatValue) {
            int a2;
            int a3 = 0;
            int n = a2 = 0;
            while (n < a.list.size()) {
                Object a4 = a.list.get(a2);
                if (a4 != null) {
                    if (a2 != a3) {
                        a.list.set(a3, a4);
                    }
                    ++a3;
                }
                n = ++a2;
            }
            int n2 = a2 = a.list.size() - 1;
            while (n2 >= a3) {
                a.list.remove(a2--);
                n2 = a2;
            }
        }
    }

    public int getIntValue2() {
        Class935 a;
        return a.intValue2;
    }

    public static String method350(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ (3 ^ 5);
        int n5 = (2 ^ 5) << 3 ^ (3 ^ 5);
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
}


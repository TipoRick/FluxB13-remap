/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.lang.reflect.Method;
import today.flux.misc.Class3104;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class Class708 {
    private Class[] array;
    private Class3104 class3104;
    private Method method;
    private String text;
    private boolean flag;

    public void method307() {
        Class708 a;
        Class708 class708 = a;
        class708.flag = true;
        class708.method = null;
    }

    public static String method308(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ 4 << 1;
        int n5 = 4 << 3;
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

    public Method method309() {
        Method a;
        int a2;
        Class708 a3;
        if (a3.flag) {
            return a3.method;
        }
        a3.flag = true;
        Class a4 = a3.class3104.method3300();
        if (a4 == null) {
            return null;
        }
        Method[] a5 = a4.getDeclaredMethods();
        int n = a2 = 0;
        while (true) {
            if (n >= a5.length) {
                SystemInfo.method2536(new StringBuilder().insert(0, "(Reflector) Method not present: ").append(a4.getName()).append(".").append(a3.text).toString());
                return null;
            }
            a = a5[a2];
            if (a.getName().equals(a3.text)) {
                Class708 class708;
                if (a3.array == null) {
                    class708 = a3;
                    break;
                }
                Class[] a6 = a.getParameterTypes();
                if (ReflectionUtil.method2668(a3.array, a6)) {
                    class708 = a3;
                    break;
                }
            }
            n = ++a2;
        }
        class708.method = a;
        if (!a3.method.isAccessible()) {
            a3.method.setAccessible(true);
        }
        return a3.method;
    }

    public Class708(Class3104 a, String a2) {
        a3(a, a2, null);
        Class708 a3;
    }

    /*
     * WARNING - void declaration
     */
    public Class708(Class3104 class3104, String string, Class[] classArray) {
        void a;
        void a2;
        Class708 a3;
        Class708 class708 = a3;
        Class708 class7082 = a3;
        Class708 class7083 = a3;
        class7083.class3104 = null;
        class7083.text = null;
        class7082.array = null;
        class7082.flag = false;
        class708.method = null;
        class708.class3104 = a2;
        a3.text = a;
        a3.array = classArray;
        Method a4 = a3.method309();
    }

    public Class method310() {
        Class708 a;
        Method a2 = a.method309();
        if (a2 == null) {
            return null;
        }
        return a2.getReturnType();
    }

    public boolean method311() {
        Class708 a;
        if (a.flag) {
            if (a.method != null) {
                return true;
            }
            return false;
        }
        if (a.method309() != null) {
            return true;
        }
        return false;
    }
}


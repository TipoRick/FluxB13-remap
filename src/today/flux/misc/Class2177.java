/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.lang.reflect.Constructor;
import today.flux.misc.Class3104;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class Class2177 {
    private Constructor constructor;
    private Class3104 class3104;
    private Class[] array;
    private boolean flag;

    public boolean method1903() {
        Class2177 a;
        if (a.flag) {
            if (a.constructor != null) {
                return true;
            }
            return false;
        }
        if (a.method1905() != null) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Class2177(Class3104 class3104, Class[] classArray) {
        void a;
        Class2177 a2;
        Class2177 class2177 = a2;
        Class2177 class21772 = a2;
        class21772.class3104 = null;
        class21772.array = null;
        class2177.flag = false;
        class2177.constructor = null;
        a2.class3104 = a;
        a2.array = classArray;
        Constructor constructor = a2.method1905();
    }

    public void method1904() {
        Class2177 a;
        Class2177 class2177 = a;
        class2177.flag = true;
        class2177.constructor = null;
    }

    public Constructor method1905() {
        Class2177 a;
        if (a.flag) {
            return a.constructor;
        }
        a.flag = true;
        Class a2 = a.class3104.method3300();
        if (a2 == null) {
            return null;
        }
        a.constructor = Class2177.method1907(a2, a.array);
        if (a.constructor == null) {
            SystemInfo.method2513(new StringBuilder().insert(0, "(Reflector) Constructor not present: ").append(a2.getName()).append(", params: ").append(SystemInfo.method2546(a.array)).toString());
        }
        if (a.constructor != null && !a.constructor.isAccessible()) {
            a.constructor.setAccessible(true);
        }
        return a.constructor;
    }

    public static String method1906(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 1;
        int n5 = 1 << 3 ^ (3 ^ 5);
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

    private static Constructor method1907(Class a, Class[] a2) {
        int a3;
        Constructor<?>[] a4 = a.getDeclaredConstructors();
        int n = a3 = 0;
        while (n < a4.length) {
            Constructor<?> a5 = a4[a3];
            Class[] a6 = a5.getParameterTypes();
            if (ReflectionUtil.method2668(a2, a6)) {
                return a5;
            }
            n = ++a3;
        }
        return null;
    }
}


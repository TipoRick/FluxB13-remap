/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.lang.reflect.Field;
import today.flux.misc.Class3104;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class Class491 {
    private Class3104 class3104;
    private String text;
    private boolean flag;
    private Field field;

    /*
     * WARNING - void declaration
     */
    public Class491(Class3104 class3104, String string) {
        void a;
        Class491 a2;
        Class491 class491 = a2;
        Class491 class4912 = a2;
        class4912.class3104 = null;
        class4912.text = null;
        class491.flag = false;
        class491.field = null;
        a2.class3104 = a;
        a2.text = string;
        Field field = a2.method2146();
    }

    public static String method2143(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 5;
        int n5 = 3 << 3 ^ 5;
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

    public boolean method2144() {
        Class491 a;
        if (a.flag) {
            if (a.field != null) {
                return true;
            }
            return false;
        }
        if (a.method2146() != null) {
            return true;
        }
        return false;
    }

    public void method2145(Object a) {
        Class491 a2;
        ReflectionUtil.method2648(null, a2, a);
    }

    public Field method2146() {
        Class491 class491;
        block6: {
            Class491 a;
            if (a.flag) {
                return a.field;
            }
            a.flag = true;
            Class a2 = a.class3104.method3300();
            if (a2 == null) {
                return null;
            }
            try {
                a.field = a2.getDeclaredField(a.text);
                if (!a.field.isAccessible()) {
                    a.field.setAccessible(true);
                }
            }
            catch (SecurityException a3) {
                class491 = a;
                a3.printStackTrace();
                break block6;
            }
            catch (NoSuchFieldException a4) {
                SystemInfo.method2536(new StringBuilder().insert(0, "(Reflector) Field not present: ").append(a2.getName()).append(".").append(a.text).toString());
            }
            class491 = a;
        }
        return class491.field;
    }

    public Object method2147() {
        Class491 a;
        return ReflectionUtil.method2652(null, a);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.utility.SystemInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class Class3104 {
    private Class class;
    private boolean flag;
    private String text;

    public Class3104(String string) {
        Class3104 a;
        Class3104 class3104 = a;
        class3104.text = null;
        class3104.flag = false;
        a.class = null;
        a.text = string;
        Class clazz = a.method3300();
    }

    public Class method3300() {
        Class3104 class3104;
        Class3104 a;
        if (a.flag) {
            return a.class;
        }
        a.flag = true;
        try {
            a.class = Class.forName(a.text);
            class3104 = a;
        }
        catch (ClassNotFoundException a2) {
            SystemInfo.method2536(new StringBuilder().insert(0, "(Reflector) Class not present: ").append(a.text).toString());
            class3104 = a;
        }
        catch (Throwable a3) {
            class3104 = a;
            a3.printStackTrace();
        }
        return class3104.class;
    }

    public String getText() {
        Class3104 a;
        return a.text;
    }

    public boolean method3302() {
        Class3104 a;
        if (a.method3300() != null) {
            return true;
        }
        return false;
    }

    public static String method3303(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 2;
        int cfr_ignored_0 = 3 << 3 ^ 5;
        int n5 = 5 << 4 ^ 2 << 1;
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

    /*
     * WARNING - void declaration
     */
    public Class3104(Class clazz) {
        void a;
        Class3104 a2;
        Class3104 class3104 = a2;
        Class3104 class31042 = a2;
        a2.text = null;
        class31042.flag = false;
        class31042.class = null;
        a2.class = a;
        class3104.text = a2.class.getName();
        class3104.flag = true;
    }
}


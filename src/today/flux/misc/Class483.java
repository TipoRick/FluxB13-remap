/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class483 {
    private boolean flag;
    private String text;
    private String text2;
    private boolean flag2;
    private boolean flag3;
    private String text3;

    public Class483(String a, String a2, String a3) {
        a4(a, a2, a3, false);
        Class483 a4;
    }

    /*
     * WARNING - void declaration
     */
    public Class483(String string, String string2, String string3, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        Class483 a5;
        Class483 class483 = a5;
        class483.text3 = a4;
        class483.flag3 = a3;
        if (string2 == null || a2.isEmpty()) {
            Class483 class4832 = a5;
            a5.flag2 = true;
            class4832.flag = false;
            class4832.text = a4;
            a5.text2 = null;
            return;
        }
        a5.flag2 = false;
        a5.flag = a == null || a.isEmpty();
        Class483 class4833 = a5;
        class4833.text = a;
        class4833.text2 = a2;
    }

    public String method2133() {
        Class483 a;
        if (a.text2 == null || a.text2.isEmpty()) {
            a.flag2 = true;
            return "";
        }
        return a.text2;
    }

    public String getText() {
        Class483 a;
        return a.text;
    }

    public boolean isFlag2() {
        Class483 a;
        return a.flag2;
    }

    public boolean isFlag() {
        Class483 a;
        return a.flag;
    }

    public String getText3() {
        Class483 a;
        return a.text3;
    }

    /*
     * WARNING - void declaration
     */
    public void method2138(String string) {
        void a;
        Class483 a2;
        Class483 class483 = a2;
        class483.text = a;
        class483.flag = false;
    }

    public static String method2139(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 5 << 3 ^ (2 ^ 5);
        int n5 = (3 ^ 5) << 3 ^ 3;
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

    public String method2140() {
        Class483 a;
        if (a.flag) {
            return a.text3;
        }
        return a.text;
    }

    public void setFlag3(boolean a) {
        a.flag3 = a;
    }

    public boolean isFlag3() {
        Class483 a;
        return a.flag3;
    }
}


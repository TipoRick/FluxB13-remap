/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class505 {
    private String text;
    private String text2;

    /*
     * WARNING - void declaration
     */
    public Class505(String string, String string2) {
        void a;
        Class505 a2;
        Class505 class505 = a2;
        Class505 class5052 = a2;
        class5052.text2 = null;
        class5052.text = null;
        class505.text2 = a;
        class505.text = string2;
    }

    public boolean method2157(String a, String a2) {
        return false;
    }

    public static String method2158(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 3;
        int cfr_ignored_0 = 5 << 3 ^ 2;
        int n5 = 5 << 4 ^ 1 << 1;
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


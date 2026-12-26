/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

public class Language
implements Comparable {
    private final String languageCode;
    private final String region;
    private final boolean bidirectional;
    private final String name;

    public int compareTo(Language a) {
        Language a2;
        return a2.region.compareTo(a.region);
    }

    public boolean equals(Object a) {
        Language a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof Language)) {
            return false;
        }
        return a2.region.equals(((Language)a).region);
    }

    public String getLanguageCode() {
        Language a;
        return a.region;
    }

    /*
     * WARNING - void declaration
     */
    public Language(String string, String string2, String string3, boolean bl) {
        void a;
        void a2;
        void a3;
        Language a4;
        Language language = a4;
        Language language2 = a4;
        language2.region = a3;
        language2.name = a2;
        language.languageCode = a;
        language.bidirectional = bl;
    }

    public boolean isBidirectional() {
        Language a;
        return a.bidirectional;
    }

    public static String method377(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 5;
        int cfr_ignored_0 = 4 << 3;
        int n5 = 4 << 4 ^ (3 << 2 ^ 3);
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

    public String toString() {
        Language a;
        Object[] objectArray = new Object[2];
        objectArray[0] = a.languageCode;
        objectArray[1] = a.name;
        return String.format("%s (%s)", objectArray);
    }

    public int hashCode() {
        Language a;
        return a.region.hashCode();
    }
}


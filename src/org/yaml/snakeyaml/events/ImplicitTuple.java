/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

public class ImplicitTuple {
    private final boolean plain;
    private final boolean nonPlain;

    public String toString() {
        ImplicitTuple a;
        return new StringBuilder().insert(0, "implicit=[").append(a.nonPlain).append(", ").append(a.plain).append("]").toString();
    }

    public static String method711(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 ^ 5;
        int n4 = n2;
        int n5 = 4 << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public boolean canOmitTagInPlainScalar() {
        ImplicitTuple a;
        return a.plain;
    }

    public boolean canOmitTagInNonPlainScalar() {
        ImplicitTuple a;
        if (!a.nonPlain && !a.plain) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ImplicitTuple(boolean bl, boolean bl2) {
        void a;
        ImplicitTuple a2;
        ImplicitTuple implicitTuple = a2;
        implicitTuple.nonPlain = a;
        implicitTuple.plain = bl2;
    }

    public boolean bothFalse() {
        ImplicitTuple a;
        return a.nonPlain;
    }
}


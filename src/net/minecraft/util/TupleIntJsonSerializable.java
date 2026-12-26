/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.IJsonSerializable;

public class TupleIntJsonSerializable {
    private int integerValue;
    private IJsonSerializable jsonSerializableValue;

    public int getIntegerValue() {
        TupleIntJsonSerializable a;
        return a.integerValue;
    }

    public void setJsonSerializableValue(IJsonSerializable a) {
        a.jsonSerializableValue = a;
    }

    public TupleIntJsonSerializable() {
        TupleIntJsonSerializable a;
    }

    public void setIntegerValue(int a) {
        a.integerValue = a;
    }

    public IJsonSerializable getJsonSerializableValue() {
        TupleIntJsonSerializable a;
        return a.jsonSerializableValue;
    }

    public static String method2016(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 3;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 4;
        int n5 = 2;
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


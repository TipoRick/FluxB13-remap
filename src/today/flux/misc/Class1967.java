/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
package today.flux.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

public class Class1967 {
    public static String method1830(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 2 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3;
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

    public static boolean method1831(JsonObject a, String a2, boolean a3) {
        JsonElement a4 = a.get(a2);
        if (a4 == null) {
            return a3;
        }
        return a4.getAsBoolean();
    }

    public static int[] method1832(JsonElement a, int a2, int[] a3) {
        int a4;
        if (a == null) {
            return a3;
        }
        JsonArray a5 = a.getAsJsonArray();
        if (a5.size() != a2) {
            throw new JsonParseException(new StringBuilder().insert(0, "Wrong array length: ").append(a5.size()).append(", should be: ").append(a2).append(", array: ").append(a5).toString());
        }
        int[] a6 = new int[a5.size()];
        int n = a4 = 0;
        while (n < a6.length) {
            int n2 = a4++;
            a6[n2] = a5.get(n2).getAsInt();
            n = a4;
        }
        return a6;
    }

    public static float[] method1833(JsonElement a, int a2, float[] a3) {
        int a4;
        if (a == null) {
            return a3;
        }
        JsonArray a5 = a.getAsJsonArray();
        if (a5.size() != a2) {
            throw new JsonParseException(new StringBuilder().insert(0, "Wrong array length: ").append(a5.size()).append(", should be: ").append(a2).append(", array: ").append(a5).toString());
        }
        float[] a6 = new float[a5.size()];
        int n = a4 = 0;
        while (n < a6.length) {
            int n2 = a4++;
            a6[n2] = a5.get(n2).getAsFloat();
            n = a4;
        }
        return a6;
    }

    public Class1967() {
        Class1967 a;
    }

    public static float method1834(JsonObject a, String a2, float a3) {
        JsonElement a4 = a.get(a2);
        if (a4 == null) {
            return a3;
        }
        return a4.getAsFloat();
    }

    public static int[] method1835(JsonElement a, int a2) {
        return Class1967.method1832(a, a2, null);
    }

    public static String method1836(JsonObject a, String a2) {
        return Class1967.method1837(a, a2, null);
    }

    public static String method1837(JsonObject a, String a2, String a3) {
        JsonElement a4 = a.get(a2);
        if (a4 == null) {
            return a3;
        }
        return a4.getAsString();
    }

    public static float[] method1838(JsonElement a, int a2) {
        return Class1967.method1833(a, a2, null);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.minecraft.server.management;

import com.google.gson.JsonObject;

public class UserListEntry {
    private final Object value;

    public UserListEntry(Object object) {
        UserListEntry a;
        a.value = object;
    }

    public boolean hasBanExpired() {
        return false;
    }

    public Object getValue() {
        UserListEntry a;
        return a.value;
    }

    public UserListEntry(Object object, JsonObject jsonObject) {
        UserListEntry a;
        a.value = object;
    }

    public void onSerialization(JsonObject a) {
    }

    public static String method1840(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5 << 1;
        int n5 = 1 << 3 ^ 1;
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


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.util;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class ResourceLocation {
    public final String resourceDomain;
    public final String resourcePath;

    public boolean equals(Object a) {
        ResourceLocation a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ResourceLocation)) {
            return false;
        }
        ResourceLocation a3 = (ResourceLocation)a;
        if (a2.resourceDomain.equals(a3.resourceDomain) && a2.resourcePath.equals(a3.resourcePath)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        ResourceLocation a;
        return 31 * a.resourceDomain.hashCode() + a.resourcePath.hashCode();
    }

    public String getResourcePath() {
        ResourceLocation a;
        return new StringBuilder().insert(0, a.resourceDomain).append(':').append(a.resourcePath).toString();
    }

    /*
     * WARNING - void declaration
     */
    public ResourceLocation(int n, String ... stringArray) {
        void a;
        ResourceLocation a2;
        a2.resourceDomain = StringUtils.isEmpty((CharSequence)stringArray[0]) ? "minecraft" : a[0].toLowerCase();
        a2.resourcePath = a[1];
        Validate.notNull((Object)a2.resourcePath);
    }

    public String getResourceDomain() {
        ResourceLocation a;
        return a.resourcePath;
    }

    public static String method2439(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 3 << 1;
        int cfr_ignored_0 = 3 << 3 ^ 1;
        int n5 = (3 ^ 5) << 3 ^ 2;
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

    public static String[] splitObjectName(String a) {
        String[] stringArray = new String[2];
        stringArray[0] = null;
        stringArray[1] = a;
        String[] a2 = stringArray;
        int a3 = a.indexOf(58);
        if (a3 >= 0) {
            int n = a3;
            String string = a;
            a2[1] = string.substring(n + 1, string.length());
            if (n > 1) {
                a2[0] = a.substring(0, a3);
            }
        }
        return a2;
    }

    public ResourceLocation(String a, String a2) {
        ResourceLocation a3;
        String[] stringArray = new String[2];
        stringArray[0] = a;
        stringArray[1] = a2;
        a3(0, stringArray);
    }

    public ResourceLocation(String a) {
        a2(0, ResourceLocation.splitObjectName(a));
        ResourceLocation a2;
    }

    public String toString() {
        ResourceLocation a;
        return a.resourceDomain;
    }
}


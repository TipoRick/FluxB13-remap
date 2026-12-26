/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.util;

import java.util.regex.Pattern;

public class StringUtils {
    private static final Pattern patternControlCode = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

    public static boolean isNullOrEmpty(String a) {
        return org.apache.commons.lang3.StringUtils.isEmpty((CharSequence)a);
    }

    public StringUtils() {
        StringUtils a;
    }

    public static String ticksToElapsedTime(int a) {
        int a2 = a / 20;
        int a3 = a2 / 60;
        if ((a2 %= 60) < 10) {
            return a3 + ":0" + a2;
        }
        return a3 + ":" + a2;
    }

    public static String stripControlCodes(String a) {
        return patternControlCode.matcher(a).replaceAll("");
    }
}


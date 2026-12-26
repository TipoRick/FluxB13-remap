/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.ChatComponentTranslation;

public class ChatComponentTranslationFormatException
extends IllegalArgumentException {
    public ChatComponentTranslationFormatException(ChatComponentTranslation a, int a2) {
        ChatComponentTranslationFormatException a3;
        Object[] objectArray = new Object[2];
        objectArray[0] = a2;
        objectArray[1] = a;
        super(String.format("Invalid index %d requested for %s", objectArray));
    }

    public ChatComponentTranslationFormatException(ChatComponentTranslation a, Throwable a2) {
        ChatComponentTranslationFormatException a3;
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        super(String.format("Error while parsing: %s", objectArray), a2);
    }

    public ChatComponentTranslationFormatException(ChatComponentTranslation a, String a2) {
        ChatComponentTranslationFormatException a3;
        Object[] objectArray = new Object[2];
        objectArray[0] = a;
        objectArray[1] = a2;
        super(String.format("Error parsing: %s: %s", objectArray));
    }

    public static String method3238(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 5 << 3 ^ (3 ^ 5);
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
}


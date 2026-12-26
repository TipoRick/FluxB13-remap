/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import today.flux.misc.Class1406;

public class RealmsSharedConstants {
    public static char[] ILLEGAL_FILE_CHARACTERS;
    public static String VERSION_STRING;
    public static int NETWORK_PROTOCOL_VERSION;
    public static int TICKS_PER_SECOND;

    public RealmsSharedConstants() {
        RealmsSharedConstants a;
    }

    static {
        NETWORK_PROTOCOL_VERSION = 47;
        TICKS_PER_SECOND = 20;
        VERSION_STRING = "1.8.8";
        ILLEGAL_FILE_CHARACTERS = Class1406.array;
    }
}


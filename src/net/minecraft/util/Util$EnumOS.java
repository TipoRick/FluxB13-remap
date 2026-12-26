/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public final class Util$EnumOS
extends Enum {
    public static final /* enum */ Util$EnumOS LINUX = new Util$EnumOS("LINUX", 0);
    public static final /* enum */ Util$EnumOS SOLARIS;
    public static final /* enum */ Util$EnumOS WINDOWS;
    private static final Util$EnumOS[] $VALUES;
    public static final /* enum */ Util$EnumOS OSX;
    public static final /* enum */ Util$EnumOS UNKNOWN;

    public static Util$EnumOS[] values() {
        return (Util$EnumOS[])$VALUES.clone();
    }

    public static Util$EnumOS valueOf(String a) {
        return Enum.valueOf(Util$EnumOS.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Util$EnumOS() {
        void var2_-1;
        void var1_-1;
        Util$EnumOS a;
    }

    static {
        WINDOWS = new Util$EnumOS("SOLARIS", 1);
        SOLARIS = new Util$EnumOS("WINDOWS", 2);
        OSX = new Util$EnumOS("OSX", 3);
        UNKNOWN = new Util$EnumOS("UNKNOWN", 4);
        Util$EnumOS[] util$EnumOSArray = new Util$EnumOS[5];
        util$EnumOSArray[0] = LINUX;
        util$EnumOSArray[1] = WINDOWS;
        util$EnumOSArray[2] = SOLARIS;
        util$EnumOSArray[3] = OSX;
        util$EnumOSArray[4] = UNKNOWN;
        $VALUES = util$EnumOSArray;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

public final class S45PacketTitle$Type
extends Enum {
    public static final /* enum */ S45PacketTitle$Type TITLE;
    public static final /* enum */ S45PacketTitle$Type SUBTITLE;
    public static final /* enum */ S45PacketTitle$Type TIMES;
    public static final /* enum */ S45PacketTitle$Type CLEAR;
    private static final S45PacketTitle$Type[] $VALUES;
    public static final /* enum */ S45PacketTitle$Type RESET;

    public static S45PacketTitle$Type byName(String a) {
        int n;
        S45PacketTitle$Type[] s45PacketTitle$TypeArray = S45PacketTitle$Type.values();
        int n2 = s45PacketTitle$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            S45PacketTitle$Type a2 = s45PacketTitle$TypeArray[n];
            if (a2.name().equalsIgnoreCase(a)) {
                return a2;
            }
            n3 = ++n;
        }
        return RESET;
    }

    public static S45PacketTitle$Type[] values() {
        return (S45PacketTitle$Type[])$VALUES.clone();
    }

    public static S45PacketTitle$Type valueOf(String a) {
        return Enum.valueOf(S45PacketTitle$Type.class, a);
    }

    static {
        RESET = new S45PacketTitle$Type("TITLE", 0);
        TITLE = new S45PacketTitle$Type("SUBTITLE", 1);
        SUBTITLE = new S45PacketTitle$Type("TIMES", 2);
        TIMES = new S45PacketTitle$Type("CLEAR", 3);
        CLEAR = new S45PacketTitle$Type("RESET", 4);
        S45PacketTitle$Type[] s45PacketTitle$TypeArray = new S45PacketTitle$Type[5];
        s45PacketTitle$TypeArray[0] = RESET;
        s45PacketTitle$TypeArray[1] = TITLE;
        s45PacketTitle$TypeArray[2] = SUBTITLE;
        s45PacketTitle$TypeArray[3] = TIMES;
        s45PacketTitle$TypeArray[4] = CLEAR;
        $VALUES = s45PacketTitle$TypeArray;
    }

    public static String[] getNames() {
        int n;
        String[] a = new String[S45PacketTitle$Type.values().length];
        int a2 = 0;
        S45PacketTitle$Type[] s45PacketTitle$TypeArray = S45PacketTitle$Type.values();
        int n2 = s45PacketTitle$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            S45PacketTitle$Type a3 = s45PacketTitle$TypeArray[n];
            a[a2++] = a3.name().toLowerCase();
            n3 = ++n;
        }
        return a;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S45PacketTitle$Type() {
        void var2_-1;
        void var1_-1;
        S45PacketTitle$Type a;
    }
}


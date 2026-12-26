/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

public final class S08PacketPlayerPosLook$EnumFlags
extends Enum {
    private int field_180058_f;
    private static final S08PacketPlayerPosLook$EnumFlags[] $VALUES;
    public static final /* enum */ S08PacketPlayerPosLook$EnumFlags X;
    public static final /* enum */ S08PacketPlayerPosLook$EnumFlags Y;
    public static final /* enum */ S08PacketPlayerPosLook$EnumFlags Z;
    public static final /* enum */ S08PacketPlayerPosLook$EnumFlags Y_ROT;
    public static final /* enum */ S08PacketPlayerPosLook$EnumFlags X_ROT;

    static {
        X = new S08PacketPlayerPosLook$EnumFlags("X", 0, 0);
        Z = new S08PacketPlayerPosLook$EnumFlags("Y", 1, 1);
        X_ROT = new S08PacketPlayerPosLook$EnumFlags("Z", 2, 2);
        Y = new S08PacketPlayerPosLook$EnumFlags("Y_ROT", 3, 3);
        Y_ROT = new S08PacketPlayerPosLook$EnumFlags("X_ROT", 4, 4);
        S08PacketPlayerPosLook$EnumFlags[] s08PacketPlayerPosLook$EnumFlagsArray = new S08PacketPlayerPosLook$EnumFlags[5];
        s08PacketPlayerPosLook$EnumFlagsArray[0] = X;
        s08PacketPlayerPosLook$EnumFlagsArray[1] = Z;
        s08PacketPlayerPosLook$EnumFlagsArray[2] = X_ROT;
        s08PacketPlayerPosLook$EnumFlagsArray[3] = Y;
        s08PacketPlayerPosLook$EnumFlagsArray[4] = Y_ROT;
        $VALUES = s08PacketPlayerPosLook$EnumFlagsArray;
    }

    public static Set func_180053_a(int a) {
        int n;
        EnumSet<S08PacketPlayerPosLook$EnumFlags> a2 = EnumSet.noneOf(S08PacketPlayerPosLook$EnumFlags.class);
        S08PacketPlayerPosLook$EnumFlags[] s08PacketPlayerPosLook$EnumFlagsArray = S08PacketPlayerPosLook$EnumFlags.values();
        int n2 = s08PacketPlayerPosLook$EnumFlagsArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            S08PacketPlayerPosLook$EnumFlags a3 = s08PacketPlayerPosLook$EnumFlagsArray[n];
            if (a3.func_180054_b(a)) {
                a2.add(a3);
            }
            n3 = ++n;
        }
        return a2;
    }

    public static S08PacketPlayerPosLook$EnumFlags valueOf(String a) {
        return Enum.valueOf(S08PacketPlayerPosLook$EnumFlags.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S08PacketPlayerPosLook$EnumFlags() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        S08PacketPlayerPosLook$EnumFlags a;
        a.field_180058_f = var3_2;
    }

    public static S08PacketPlayerPosLook$EnumFlags[] values() {
        return (S08PacketPlayerPosLook$EnumFlags[])$VALUES.clone();
    }

    public static int func_180056_a(Set a) {
        Iterator iterator;
        int a2 = 0;
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            S08PacketPlayerPosLook$EnumFlags a3 = (S08PacketPlayerPosLook$EnumFlags)((Object)iterator.next());
            a2 |= a3.func_180055_a();
            iterator2 = iterator;
        }
        return a2;
    }

    private int func_180055_a() {
        S08PacketPlayerPosLook$EnumFlags a;
        return 1 << a.field_180058_f;
    }

    private boolean func_180054_b(int a) {
        S08PacketPlayerPosLook$EnumFlags a2;
        if ((a & a2.func_180055_a()) == a2.func_180055_a()) {
            return true;
        }
        return false;
    }
}


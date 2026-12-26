/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;

public final class CrashReportCategory$2
implements Callable {
    public final int field_85063_a;

    public String call() throws Exception {
        CrashReportCategory$2 a;
        if (a.field_85063_a < 0) {
            return new StringBuilder().insert(0, "Unknown? (Got ").append(a.field_85063_a).append(")").toString();
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = Integer.toBinaryString(a.field_85063_a);
        String a2 = String.format("%4s", objectArray).replace(" ", "0");
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = a.field_85063_a;
        objectArray2[1] = a2;
        return String.format("%1$d / 0x%1$X / 0b%2$s", objectArray2);
    }

    public CrashReportCategory$2(int n) {
        CrashReportCategory$2 a;
        a.field_85063_a = n;
    }
}


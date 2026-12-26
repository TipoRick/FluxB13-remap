/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$5
implements Callable {
    public final CrashReport field_71486_a;

    public String call() {
        Runtime runtime = Runtime.getRuntime();
        long a = runtime.maxMemory();
        long a2 = runtime.totalMemory();
        long a3 = runtime.freeMemory();
        long a4 = a / 1024L / 1024L;
        long a5 = a2 / 1024L / 1024L;
        long a6 = a3 / 1024L / 1024L;
        return a3 + " bytes (" + a6 + " MB) / " + a2 + " bytes (" + a5 + " MB) up to " + a + " bytes (" + a4 + " MB)";
    }

    public CrashReport$5(CrashReport a) {
        CrashReport$5 a2;
        a2.field_71486_a = a;
    }
}


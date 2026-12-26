/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$3
implements Callable {
    public final CrashReport field_71490_a;

    public CrashReport$3(CrashReport a) {
        CrashReport$3 a2;
        a2.field_71490_a = a;
    }

    public String call() {
        return new StringBuilder().insert(0, System.getProperty("java.version")).append(", ").append(System.getProperty("java.vendor")).toString();
    }
}


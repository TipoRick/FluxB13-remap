/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$2
implements Callable {
    public final CrashReport field_71496_a;

    public CrashReport$2(CrashReport a) {
        CrashReport$2 a2;
        a2.field_71496_a = a;
    }

    public String call() {
        return new StringBuilder().insert(0, System.getProperty("os.name")).append(" (").append(System.getProperty("os.arch")).append(") version ").append(System.getProperty("os.version")).toString();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$4
implements Callable {
    public final CrashReport field_71492_a;

    public CrashReport$4(CrashReport a) {
        CrashReport$4 a2;
        a2.field_71492_a = a;
    }

    public String call() {
        return new StringBuilder().insert(0, System.getProperty("java.vm.name")).append(" (").append(System.getProperty("java.vm.info")).append("), ").append(System.getProperty("java.vm.vendor")).toString();
    }
}


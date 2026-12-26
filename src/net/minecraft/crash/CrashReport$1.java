/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$1
implements Callable {
    public final CrashReport field_71494_a;

    public CrashReport$1(CrashReport a) {
        CrashReport$1 a2;
        a2.field_71494_a = a;
    }

    public String call() {
        return "1.8.8";
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;

public final class CrashReportCategory$7
implements Callable {
    public final BlockPos field_175752_a;

    public CrashReportCategory$7(BlockPos blockPos) {
        CrashReportCategory$7 a;
        a.field_175752_a = blockPos;
    }

    public String call() throws Exception {
        CrashReportCategory$7 a;
        return CrashReportCategory.getCoordinateInfo(a.field_175752_a);
    }
}


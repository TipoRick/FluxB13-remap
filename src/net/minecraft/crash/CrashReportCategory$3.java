/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;

public final class CrashReportCategory$3
implements Callable {
    public final BlockPos field_175749_a;

    public CrashReportCategory$3(BlockPos blockPos) {
        CrashReportCategory$3 a;
        a.field_175749_a = blockPos;
    }

    public String call() throws Exception {
        CrashReportCategory$3 a;
        return CrashReportCategory.getCoordinateInfo(a.field_175749_a);
    }
}


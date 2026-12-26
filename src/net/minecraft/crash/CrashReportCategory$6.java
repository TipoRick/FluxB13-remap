/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.block.state.IBlockState;

public final class CrashReportCategory$6
implements Callable {
    public final IBlockState field_175754_a;

    public CrashReportCategory$6(IBlockState iBlockState) {
        CrashReportCategory$6 a;
        a.field_175754_a = iBlockState;
    }

    public String call() throws Exception {
        CrashReportCategory$6 a;
        return a.field_175754_a.toString();
    }
}


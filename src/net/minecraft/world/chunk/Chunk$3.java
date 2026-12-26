/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public class Chunk$3
implements Callable {
    public final BlockPos field_177450_a;
    public final Chunk field_177449_b;

    /*
     * WARNING - void declaration
     */
    public Chunk$3(Chunk chunk, BlockPos blockPos) {
        Chunk$3 a;
        void a2;
        a.field_177449_b = a2;
        a.field_177450_a = blockPos;
    }

    public String call() throws Exception {
        Chunk$3 a;
        return CrashReportCategory.getCoordinateInfo(a.field_177450_a);
    }
}


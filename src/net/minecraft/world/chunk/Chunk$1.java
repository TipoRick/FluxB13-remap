/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public class Chunk$1
implements Callable {
    public final int field_150824_a;
    public final int field_150822_b;
    public final Chunk field_150821_d;
    public final int field_150823_c;

    /*
     * WARNING - void declaration
     */
    public Chunk$1(Chunk chunk, int n, int n2, int n3) {
        void a;
        Chunk$1 a2;
        Chunk$1 chunk$1 = a2;
        chunk$1.field_150821_d = a;
        chunk$1.field_150824_a = n;
        a2.field_150823_c = n2;
        a2.field_150822_b = n3;
    }

    public String call() throws Exception {
        Chunk$1 a;
        Chunk$1 chunk$1 = a;
        return CrashReportCategory.getCoordinateInfo(new BlockPos(a.field_150821_d.zPosition * 16 + a.field_150824_a, chunk$1.field_150823_c, chunk$1.field_150821_d.queuedLightChecks * 16 + a.field_150822_b));
    }
}


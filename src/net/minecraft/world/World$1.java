/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class World$1
implements Callable {
    public final BlockPos field_180253_a;
    public final World field_77485_a;

    public String call() throws Exception {
        World$1 a;
        return CrashReportCategory.getCoordinateInfo(a.field_180253_a);
    }

    /*
     * WARNING - void declaration
     */
    public World$1(World world, BlockPos blockPos) {
        World$1 a;
        void a2;
        a.field_77485_a = a2;
        a.field_180253_a = blockPos;
    }
}


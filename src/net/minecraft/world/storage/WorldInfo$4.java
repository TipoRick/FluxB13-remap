/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$4
implements Callable {
    public final WorldInfo field_85135_a;

    public WorldInfo$4(WorldInfo a) {
        WorldInfo$4 a2;
        a2.field_85135_a = a;
    }

    public String call() throws Exception {
        WorldInfo$4 a;
        return CrashReportCategory.getCoordinateInfo(WorldInfo.access$1000(a.field_85135_a), WorldInfo.access$900(a.field_85135_a), WorldInfo.access$800(a.field_85135_a));
    }
}


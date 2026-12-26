/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;

public final class CrashReportCategory$1
implements Callable {
    public final int field_85080_a;
    public final Block field_147151_b;

    public String call() throws Exception {
        CrashReportCategory$1 a;
        try {
            Object[] objectArray = new Object[3];
            objectArray[0] = a.field_85080_a;
            objectArray[1] = a.field_147151_b.getLocalizedName();
            objectArray[2] = a.field_147151_b.getClass().getCanonicalName();
            return String.format("ID #%d (%s // %s)", objectArray);
        }
        catch (Throwable a2) {
            return new StringBuilder().insert(0, "ID #").append(a.field_85080_a).toString();
        }
    }

    public CrashReportCategory$1(int n, Block block) {
        CrashReportCategory$1 a;
        a.field_85080_a = n;
        a.field_147151_b = block;
    }
}


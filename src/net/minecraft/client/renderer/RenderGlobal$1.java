/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.crash.CrashReportCategory;

public class RenderGlobal$1
implements Callable {
    public final double field_85101_a;
    public final double field_85099_b;
    public final RenderGlobal field_85098_d;
    public final double field_85100_c;

    /*
     * WARNING - void declaration
     */
    public RenderGlobal$1(RenderGlobal renderGlobal, double d, double d2, double d3) {
        void a;
        RenderGlobal$1 a2;
        RenderGlobal$1 renderGlobal$1 = a2;
        renderGlobal$1.field_85098_d = a;
        renderGlobal$1.field_85100_c = d;
        a2.field_85099_b = d2;
        a2.field_85101_a = d3;
    }

    public String call() throws Exception {
        RenderGlobal$1 a;
        return CrashReportCategory.getCoordinateInfo(a.field_85100_c, a.field_85099_b, a.field_85101_a);
    }
}


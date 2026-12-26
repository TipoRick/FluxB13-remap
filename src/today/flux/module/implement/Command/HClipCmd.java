/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.misc.Class1582;
import today.flux.module.Command;

public class HClipCmd
extends Command {
    public HClipCmd() {
        super("hclip", "Teleport in the horizontal direction", "<distance>");
        HClipCmd a;
    }

    public void method1858(String[] a) throws Error {
        HClipCmd a2;
        if (a.length > 1) {
            a2.method2859();
            return;
        }
        if (a.length == 1) {
            if (Class1582.method1492(a[0])) {
                float a3 = Float.parseFloat(a[0]);
                HClipCmd hClipCmd = a2;
                double a4 = Math.cos(Math.toRadians((double)(hClipCmd.mc.thePlayer.clientBrand + 90.0f)));
                double a5 = Math.sin(Math.toRadians((double)(hClipCmd.mc.thePlayer.clientBrand + 90.0f)));
                double a6 = (double)(1.0f * a3) * a4 + (double)(0.0f * a3) * a5;
                double a7 = (double)(1.0f * a3) * a5 - (double)(0.0f * a3) * a4;
                hClipCmd.mc.thePlayer.getEntityBoundingBox().method1912(a6, 0.0, a7);
                return;
            }
            a2.method2859();
            return;
        }
        a2.method2859();
    }
}


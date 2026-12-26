/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.misc.Class1582;
import today.flux.module.Command;

public class VClipCmd
extends Command {
    public VClipCmd() {
        super("vclip", "Teleport in the vertical direction", "<distance>");
        VClipCmd a;
    }

    public void method2991(String[] a) throws Error {
        VClipCmd a2;
        if (a.length > 1) {
            a2.method2859();
            return;
        }
        if (a.length == 1) {
            if (Class1582.method1492(a[0])) {
                a2.mc.thePlayer.setPosition((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY + Double.parseDouble(a[0]), a2.mc.thePlayer.limbSwingAmount);
                return;
            }
            a2.method2859();
            return;
        }
        a2.method2859();
    }
}


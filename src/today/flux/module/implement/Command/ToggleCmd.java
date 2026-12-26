/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.Flux;
import today.flux.module.Command;
import today.flux.module.Module;
import today.flux.utility.ChatUtils;

public class ToggleCmd
extends Command {
    public ToggleCmd() {
        super("t", "Toggle a module", "<module>");
        ToggleCmd a;
    }

    public void method1968(String[] a) throws Error {
        if (a.length < 1) {
            ToggleCmd a2;
            a2.method2859();
            return;
        }
        Module a3 = Flux.fluxClient.getClass2798().method3176(a[0]);
        if (a3 != null) {
            a3.toggle();
            return;
        }
        ChatUtils.method1044(new StringBuilder().insert(0, "Invalid module (").append(a[0]).append(")").toString());
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.Flux;
import today.flux.misc.Class969;
import today.flux.module.Command;
import today.flux.module.Module;
import today.flux.utility.ChatUtils;

public class Hide
extends Command {
    public void method1655(String[] a) throws Error {
        Hide a2;
        if (a.length >= 1) {
            Module a3;
            if (a[0].equalsIgnoreCase("clear")) {
                Class969.method2290().clear();
                ChatUtils.method1044("All modules are shown");
                Flux.fluxClient.getAltStorage().method2774();
            }
            if ((a3 = Flux.fluxClient.getClass2798().method3176(a[0])) != null) {
                if (Class969.method2290().contains(a3.getClass())) {
                    Class969.method2290().remove(a3.getClass());
                    ChatUtils.method1044("The module is shown");
                    Flux.fluxClient.getAltStorage().method2774();
                    return;
                }
                Class969.method2290().add(a3.getClass());
                ChatUtils.method1044("The module is hidden");
                Flux.fluxClient.getAltStorage().method2774();
                return;
            }
            ChatUtils.method1044(new StringBuilder().insert(0, "Unknown module (").append(a[0]).append(")").toString());
            return;
        }
        a2.method2859();
    }

    public Hide() {
        super("hide", "Hide a module in Arraylist", "<module> | clear");
        Hide a;
    }
}


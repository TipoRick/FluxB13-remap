/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import today.flux.Flux;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Panic
extends Module {
    public void method1914() {
        for (Module a : Flux.fluxClient.getClass2798().getList()) {
            if (!a.isEnabled()) continue;
            a.setEnabled(false);
        }
    }

    public Panic() {
        super("Panic", Category.category2, false, new SubModule[0]);
        Panic a;
    }
}


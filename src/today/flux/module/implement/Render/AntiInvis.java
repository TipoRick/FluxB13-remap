/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class AntiInvis
extends Module {
    public static BooleanValue transperent = new BooleanValue("AntiInvis", "Transperent", true);

    public AntiInvis() {
        super("AntiInvis", Category.category5, false, new SubModule[0]);
        AntiInvis a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.MoveEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class SafeWalk
extends Module {
    @EventTarget
    public void onEvent137(MoveEvent a) {
        a.setFlag(true);
    }

    public SafeWalk() {
        super("SafeWalk", Category.category3, false, new SubModule[0]);
        SafeWalk a;
    }
}


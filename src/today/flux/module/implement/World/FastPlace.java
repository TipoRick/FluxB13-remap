/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.Event365;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class FastPlace
extends Module {
    private boolean flag;

    public FastPlace() {
        super("FastPlace", Category.category6, false, new SubModule[0]);
        FastPlace a;
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        block4: {
            FastPlace a2;
            block3: {
                if (a2.mc.getGLMaximumTextureSize() < 4) break block3;
                if (!a2.flag) break block4;
                if (a2.mc.getGLMaximumTextureSize() >= 5) break block4;
            }
            FastPlace fastPlace = a2;
            fastPlace.mc.setDisplayHeight(0);
            fastPlace.flag = !fastPlace.flag;
        }
    }
}


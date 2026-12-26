/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.player.EntityPlayer;
import today.flux.event.MiddleClickEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class MClickDelete
extends Module {
    public MClickDelete() {
        super("MClickDelete", Category.category2, false, new SubModule[0]);
        MClickDelete a;
    }

    @EventTarget
    public void onEvent883(MiddleClickEvent a) {
        MClickDelete a2;
        if (a2.mc.objectMouseOver.entityHit instanceof EntityPlayer) {
            a2.mc.theWorld.onEntityRemoved(a2.mc.objectMouseOver.entityHit);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.PreUpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class AirJump
extends Module {
    public AirJump() {
        super("AirJump", Category.category3, false, new SubModule[0]);
        AirJump a;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        AirJump a2;
        AirJump airJump = a2;
        airJump.mc.thePlayer.xpCooldown = true;
        airJump.mc.thePlayer.resourceLocation = false;
        airJump.mc.thePlayer.experienceLevel = 0.0f;
    }
}


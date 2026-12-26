/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.PreUpdateEvent;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class Sprint
extends Module {
    public static BooleanValue multidir = new BooleanValue("Sprint", "MultiDir", true);

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Sprint a2;
        if (a2.mc.thePlayer.movementInput.moveStrafe != 1.0f && !multidir.getValue().booleanValue()) {
            return;
        }
        if (Class2798.scaffold.isEnabled() && Class2798.scaffold.getModeSetting().getValue().equals("AAC")) {
            return;
        }
        if (a2.mc.thePlayer.movementInput.moveStrafe != 0.0f || a2.mc.thePlayer.movementInput.moveForward != 0.0f) {
            if (a2.mc.thePlayer.getFoodStats().getPrevFoodLevel() > 6 && !a2.mc.thePlayer.isUser()) {
                a2.mc.thePlayer.setSprinting(true);
            }
        }
    }

    public Sprint() {
        super("Sprint", Category.category3, false, new SubModule[0]);
        Sprint a;
    }
}


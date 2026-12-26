/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;

public class Swift
extends SubModule {
    private int intValue;

    public Swift() {
        super("Swift", "Speed");
        Swift a;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Swift a2;
        if (a2.mc.thePlayer.xpCooldown) {
            Swift swift;
            Swift swift2 = a2;
            ++swift2.intValue;
            swift2.intValue %= 2;
            if (swift2.intValue == 1) {
                Swift swift3 = a2;
                swift = swift3;
                swift3.mc.thePlayer.flyToggleTimer *= 2.58;
                swift3.mc.thePlayer.prevPosX *= 2.58;
            } else {
                Swift swift4 = a2;
                swift = swift4;
                swift4.mc.thePlayer.flyToggleTimer /= 1.5;
                swift4.mc.thePlayer.prevPosX /= 1.5;
            }
            swift.mc.thePlayer.chasingPosX *= 0.0f;
            a2.mc.thePlayer.mc = (Minecraft)0.001;
        }
        a2.mc.thePlayer.resourceLocation = false;
    }
}


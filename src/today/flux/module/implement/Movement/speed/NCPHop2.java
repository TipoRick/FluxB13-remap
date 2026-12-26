/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class NCPHop2
extends SubModule {
    public boolean flag;
    private double doubleValue = 0.0;

    public NCPHop2() {
        super("NCPHop2", "Speed");
        NCPHop2 a;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        NCPHop2 a2;
        if (a2.flag.thePlayer.movementInput.moveForward == 0.0f && a2.flag.thePlayer.movementInput.moveStrafe == 0.0f) {
            return;
        }
        if (a2.flag.thePlayer.xpCooldown && a2.flag.thePlayer.sprintingTicksLeft != 0) {
            NCPHop2 nCPHop2;
            a2.flag.thePlayer.mc = (Minecraft)((double)0.42f);
            a.setDoubleValue3(0.42f);
            if (a2.flag) {
                nCPHop2 = a2;
                a2.doubleValue = Speed.method1010() * 1.5;
            } else {
                nCPHop2 = a2;
                a2.doubleValue = Speed.method1010();
            }
            nCPHop2.flag = !a2.flag;
        }
        NCPHop2 nCPHop2 = a2;
        nCPHop2.doubleValue -= 0.02;
        nCPHop2.doubleValue = Math.max(nCPHop2.doubleValue, Speed.method1010());
        Speed.method1011(a, a2.doubleValue);
    }

    public void method2994() {
        NCPHop2 a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue = Speed.method1010();
        a.flag.thePlayer.theInventoryEnderChest = 0.6f;
    }

    public void method2995() {
        NCPHop2 a;
        NCPHop2 nCPHop2 = a;
        super.register();
        nCPHop2.flag.thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        nCPHop2.doubleValue = 0.0;
    }
}


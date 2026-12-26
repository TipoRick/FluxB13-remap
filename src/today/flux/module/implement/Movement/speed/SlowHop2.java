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

public class SlowHop2
extends SubModule {
    private double doubleValue;
    private final double doubleValue2 = 1.4;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        SlowHop2 a2;
        if (a2.doubleValue.thePlayer.movementInput.moveForward == 0.0f && a2.doubleValue.thePlayer.movementInput.moveStrafe == 0.0f) {
            return;
        }
        if (a2.doubleValue.thePlayer.xpCooldown && a2.doubleValue.thePlayer.sprintingTicksLeft != 0) {
            a2.doubleValue.thePlayer.mc = (Minecraft)((double)0.42f);
            a.setDoubleValue3(0.42f);
        }
        a2.doubleValue = Math.max(a2.doubleValue, Speed.method1010());
        Speed.method1011(a, a2.doubleValue);
    }

    public SlowHop2() {
        super("SlowHop2", "Speed");
        SlowHop2 a;
    }

    public void method2747() {
        SlowHop2 a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue = Speed.method1010();
        a.doubleValue.thePlayer.theInventoryEnderChest = 0.6f;
    }

    public void method2748() {
        SlowHop2 a;
        SlowHop2 slowHop2 = a;
        super.register();
        slowHop2.doubleValue.thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        slowHop2.doubleValue = 0.0;
    }
}


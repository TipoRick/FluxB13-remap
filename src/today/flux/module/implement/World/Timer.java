/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Timer
extends SubModule {
    public Timer() {
        super("Timer", "Speed");
        Timer a;
    }

    public void method3236() {
        Timer a;
        super.unregister();
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Timer a2;
        if (a2.isEnabled()) {
            a2.mc.getTimer().renderPartialTicks = Speed.speedTimer.getFloatValue().floatValue();
            return;
        }
        a2.mc.getTimer().renderPartialTicks = 1.0f;
    }
}


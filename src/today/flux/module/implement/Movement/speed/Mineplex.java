/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.potion.Potion;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Mineplex
extends SubModule {
    public void method2431() {
        Mineplex a;
        super.unregister();
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        Mineplex a;
        a.mc.getTimer().renderPartialTicks = 1.2f;
        Speed.method1011(moveEvent, a.method2433() * 1.2);
    }

    public Mineplex() {
        super("Mineplex", "Speed");
        Mineplex a;
    }

    private double method2433() {
        Mineplex a;
        double a2 = 0.2872;
        if (a.mc.thePlayer.isPotionActive(Potion.harm)) {
            int a3 = a.mc.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a2 *= 1.0 + 0.2 * (double)(a3 + 1);
        }
        return a2;
    }
}


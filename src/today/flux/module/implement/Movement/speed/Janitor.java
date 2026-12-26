/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.Potion;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Janitor
extends SubModule {
    private double method36() {
        Janitor a;
        double a2 = 0.2872;
        if (a.mc.thePlayer.isPotionActive(Potion.harm)) {
            int a3 = a.mc.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a2 *= 1.0 + 0.2 * (double)(a3 + 1);
        }
        return a2;
    }

    public Janitor() {
        super("Janitor", "Speed");
        Janitor a;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Janitor a2;
        float a3 = 0.05f;
        if (a2.mc.thePlayer.xpCooldown && (a2.mc.thePlayer.landMovementFactor != 0.0f || a2.mc.thePlayer.chasingPosX != 0.0f)) {
            a2.mc.thePlayer.mc = (Minecraft)0.4;
            a.setDoubleValue3(0.4);
            a3 = 0.704f;
        }
        if (!a2.mc.thePlayer.xpCooldown) {
            if (a2.mc.thePlayer.prevRenderArmPitch % 2 == false) {
                a3 = 0.704f;
            }
        }
        Speed.method1011(a, a3);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.potion.Potion;
import today.flux.event.MoveEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class Strafe
extends Module {
    @EventTarget
    private void onEvent137(MoveEvent a) {
        if (Class2798.speed.isEnabled() || Class2798.longJump.isEnabled()) {
            return;
        }
        Speed.method1011(a, Strafe.method3248());
    }

    public static double method3248() {
        double a;
        double d = a = Class1393.method869() || Wrapper.method2415().canBeCollidedWith() || Wrapper.method2415().isUser() ? 0.1 : 0.2873;
        if (Wrapper.mc.thePlayer.isPotionActive(Potion.harm)) {
            int a2 = Wrapper.mc.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a *= 1.0 + 0.2 * (double)(a2 + 1);
        }
        return a;
    }

    public Strafe() {
        super("Strafe", Category.category3, false, new SubModule[0]);
        Strafe a;
    }
}


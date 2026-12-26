/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.potion.Potion;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class Hypixel
extends SubModule {
    private double doubleValue;
    private double doubleValue2;
    private double doubleValue3;

    public void method3254() {
        Hypixel a;
        Hypixel hypixel = a;
        super.register();
        if (hypixel.doubleValue2.thePlayer != null) {
            a.doubleValue2 = a.method3255();
        }
        a.doubleValue = 0.0;
        a.doubleValue3 = 2.0;
    }

    private double method3255() {
        Hypixel a;
        double a2 = 0.2872;
        if (a.doubleValue2.thePlayer.isPotionActive(Potion.harm)) {
            int a3 = a.doubleValue2.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a2 *= 1.0 + 0.2 * (double)(a3 + 1);
        }
        return a2;
    }

    public Hypixel() {
        super("Hypixel", "Speed");
        Hypixel a;
    }

    public void method3256() {
        Hypixel a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Hypixel a2;
        if (a2.doubleValue3 == 3.0) {
            a.doubleValue3 += 0.3994;
        }
        Hypixel hypixel = a2;
        reference var2_2 = a2.doubleValue2.thePlayer.statWriter - hypixel.doubleValue2.thePlayer.inventoryContainer;
        double a4 = hypixel.doubleValue2.thePlayer.limbSwingAmount - a2.doubleValue2.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a4;
        a2.doubleValue = Math.sqrt((double)(v1 * v1 + d * d));
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        block1: {
            MoveEvent moveEvent;
            Hypixel a2;
            block4: {
                block6: {
                    block2: {
                        block5: {
                            block3: {
                                if (!a2.doubleValue2.thePlayer.xpCooldown && a2.doubleValue3 != 3.0) break block1;
                                Wrapper.timer.renderPartialTicks = 1.32f;
                                if ((a2.doubleValue2.thePlayer.randomYawVelocity || a2.doubleValue2.thePlayer.landMovementFactor == 0.0f) && a2.doubleValue2.thePlayer.chasingPosX == 0.0f) break block2;
                                if (a2.doubleValue3 != 2.0) break block3;
                                moveEvent = a;
                                a2.doubleValue2 *= (double)1.507f;
                                a2.doubleValue3 = 3.0;
                                break block4;
                            }
                            if (a2.doubleValue3 != 3.0) break block5;
                            moveEvent = a;
                            a2.doubleValue3 = 2.0;
                            double a3 = 0.88 * (a2.doubleValue - a2.method3255());
                            a2.doubleValue2 = a2.doubleValue - a3;
                            break block4;
                        }
                        List a4 = a2.doubleValue2.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue2.thePlayer, a2.doubleValue2.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue2.thePlayer.mc, 0.0));
                        if (a4.size() > 0 || a2.doubleValue2.thePlayer.sprintingTicksLeft != 0) {
                            a2.doubleValue3 = 1.0;
                        }
                        break block6;
                    }
                    Wrapper.timer.renderPartialTicks = 1.0f;
                }
                moveEvent = a;
            }
            a2.doubleValue2 = Math.max(a2.doubleValue2, a2.method3255());
            Speed.method1011(moveEvent, a2.doubleValue2);
        }
    }
}


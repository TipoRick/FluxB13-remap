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

public class Latest
extends SubModule {
    private double doubleValue;
    private double doubleValue2;
    private double doubleValue3;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        block1: {
            MoveEvent moveEvent;
            Latest a2;
            block4: {
                block6: {
                    block2: {
                        block5: {
                            block3: {
                                if (!a2.doubleValue2.thePlayer.xpCooldown && a2.doubleValue3 != 3.0) break block1;
                                if ((a2.doubleValue2.thePlayer.randomYawVelocity || a2.doubleValue2.thePlayer.landMovementFactor == 0.0f) && a2.doubleValue2.thePlayer.chasingPosX == 0.0f) break block2;
                                if (a2.doubleValue3 != 2.0) break block3;
                                moveEvent = a;
                                a2.doubleValue *= (double)1.48f;
                                a2.doubleValue3 = 3.0;
                                Wrapper.timer.renderPartialTicks = 1.08f;
                                break block4;
                            }
                            if (a2.doubleValue3 != 3.0) break block5;
                            moveEvent = a;
                            a2.doubleValue3 = 2.0;
                            double a3 = 0.88 * (a2.doubleValue2 - a2.method2757());
                            a2.doubleValue = a2.doubleValue2 - a3;
                            Wrapper.timer.renderPartialTicks = 1.08f;
                            break block4;
                        }
                        List a4 = Wrapper.mc.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue2.thePlayer, a2.doubleValue2.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue2.thePlayer.mc, 0.0));
                        if (a4.size() > 0 || a2.doubleValue2.thePlayer.sprintingTicksLeft != 0) {
                            a2.doubleValue3 = 1.0;
                        }
                        break block6;
                    }
                    Wrapper.timer.renderPartialTicks = 1.0f;
                }
                moveEvent = a;
            }
            a2.doubleValue = Math.max(a2.doubleValue, a2.method2757());
            Speed.method1011(moveEvent, a2.doubleValue);
        }
    }

    public void method2754() {
        Latest a;
        Latest latest = a;
        super.register();
        if (latest.doubleValue2.thePlayer != null) {
            a.doubleValue = a.method2757();
        }
        a.doubleValue2 = 0.0;
        a.doubleValue3 = 2.0;
    }

    public void method2755() {
        Latest a;
        Latest latest = a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        latest.doubleValue = latest.method2757();
        latest.doubleValue2.thePlayer.flyToggleTimer = 0.0;
        latest.doubleValue2.thePlayer.prevPosX = 0.0;
        latest.doubleValue2.thePlayer.theInventoryEnderChest = 0.6f;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Latest a2;
        if (a2.doubleValue3 == 3.0) {
            a.doubleValue3 += 0.3994;
        }
        reference var2_2 = Wrapper.mc.thePlayer.statWriter - a2.doubleValue2.thePlayer.inventoryContainer;
        double a4 = Wrapper.mc.thePlayer.limbSwingAmount - a2.doubleValue2.thePlayer.landMovementFactor;
        reference v0 = var2_2;
        double d = a4;
        a2.doubleValue2 = Math.sqrt((double)(v0 * v0 + d * d));
    }

    public Latest() {
        super("Latest", "Speed");
        Latest a;
    }

    private double method2757() {
        Latest a;
        double a2 = 0.2872;
        if (a.doubleValue2.thePlayer.isPotionActive(Potion.harm)) {
            int a3 = a.doubleValue2.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a2 *= 1.0 + 0.2 * (double)(a3 + 1);
        }
        return a2;
    }
}


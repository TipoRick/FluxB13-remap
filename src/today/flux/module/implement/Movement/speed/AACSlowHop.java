/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class AACSlowHop
extends SubModule {
    private final double doubleValue = 1.2;
    private int intValue;
    private double doubleValue2;
    private boolean flag;
    private double doubleValue3;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        AACSlowHop a2;
        block12: {
            AACSlowHop aACSlowHop;
            block11: {
                block9: {
                    block10: {
                        if (!a2.flag.thePlayer.xpCooldown) {
                            if (a2.flag.thePlayer.playerInfo == 9) {
                                a2.flag = true;
                            }
                        }
                        if (a2.flag && a2.flag.thePlayer.xpCooldown) {
                            a2.flag = false;
                        }
                        if (a2.flag.thePlayer.canBeCollidedWith() || a2.flag.thePlayer.canBePushed() || a2.flag.thePlayer.prevRenderArmPitch.disableDamage) {
                            return;
                        }
                        if (a2.flag.thePlayer.xpCooldown && a2.flag.thePlayer.sprintingTicksLeft != 0) {
                            a2.intValue = 2;
                        }
                        if (a2.intValue == 2 && a2.flag.thePlayer.landMovementFactor != 0.0f) break block9;
                        if (a2.intValue != 3) break block10;
                        double a3 = 0.66 * (a2.doubleValue2 - Speed.method1010());
                        AACSlowHop aACSlowHop2 = a2;
                        aACSlowHop2.doubleValue3 = aACSlowHop2.doubleValue2 - a3;
                        if (aACSlowHop2.doubleValue3 < 0.3) {
                            a2.doubleValue3 = 0.3;
                        }
                        break block11;
                    }
                    if (a2.flag.theWorld.getEntitiesWithinAABBExcludingEntity(a2.flag.thePlayer, a2.flag.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.flag.thePlayer.mc, 0.0)).size() > 0 || a2.flag.thePlayer.xpCooldown) {
                        a2.intValue = 1;
                    }
                    AACSlowHop aACSlowHop3 = a2;
                    aACSlowHop = aACSlowHop3;
                    a2.doubleValue3 = aACSlowHop3.doubleValue2 - a2.doubleValue2 / 159.0;
                    break block12;
                }
                if (a2.flag.thePlayer.xpCooldown && a2.flag.thePlayer.sprintingTicksLeft != 0) {
                    a2.flag.thePlayer.mc = (Minecraft)0.42;
                    a.setDoubleValue3(0.42);
                    a2.doubleValue3 *= 1.2;
                }
            }
            aACSlowHop = a2;
        }
        aACSlowHop.doubleValue3 = Math.max(a2.doubleValue3, Speed.method1010());
        if (a2.flag.thePlayer.landMovementFactor != 0.0f) {
            Speed.method1009(a, a2.doubleValue3 * (a2.flag ? 0.0 : 1.0));
        }
        ++a2.intValue;
    }

    public AACSlowHop() {
        super("AACSlowHop", "Speed");
        AACSlowHop a;
    }

    public void method2730() {
        AACSlowHop a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue3 = Speed.method1010();
        a.flag.thePlayer.theInventoryEnderChest = 0.6f;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        AACSlowHop a2;
        if (a2.flag.thePlayer.canBeCollidedWith() || a2.flag.thePlayer.canBePushed() || Class1393.method876()) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            a2.doubleValue2 = 0.0;
            return;
        }
        AACSlowHop aACSlowHop = a2;
        reference var2_2 = a2.flag.thePlayer.statWriter - aACSlowHop.flag.thePlayer.inventoryContainer;
        double a4 = aACSlowHop.flag.thePlayer.limbSwingAmount - a2.flag.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a4;
        a2.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }

    public void method2732() {
        AACSlowHop a;
        AACSlowHop aACSlowHop = a;
        AACSlowHop aACSlowHop2 = a;
        super.register();
        aACSlowHop2.flag.thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        aACSlowHop2.doubleValue2 = 0.0;
        aACSlowHop.intValue = 0;
        aACSlowHop.doubleValue3 = 0.0;
    }
}


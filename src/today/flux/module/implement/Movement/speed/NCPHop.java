/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1582;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class NCPHop
extends SubModule {
    private final double doubleValue = 2.1;
    private double doubleValue2;
    private double doubleValue3;
    private int intValue;

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        NCPHop a2;
        if (a2.doubleValue3.thePlayer.canBeCollidedWith() || a2.doubleValue3.thePlayer.canBePushed()) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            a2.doubleValue2 = 0.0;
            return;
        }
        NCPHop nCPHop = a2;
        reference var2_2 = a2.doubleValue3.thePlayer.statWriter - nCPHop.doubleValue3.thePlayer.inventoryContainer;
        double a4 = nCPHop.doubleValue3.thePlayer.limbSwingAmount - a2.doubleValue3.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a4;
        a2.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        NCPHop a2;
        block9: {
            NCPHop nCPHop;
            block8: {
                block6: {
                    block7: {
                        if (a2.doubleValue3.thePlayer.canBeCollidedWith() || a2.doubleValue3.thePlayer.canBePushed() || a2.doubleValue3.thePlayer.prevRenderArmPitch.disableDamage) {
                            Wrapper.timer.renderPartialTicks = 1.0f;
                            return;
                        }
                        if (a2.doubleValue3.thePlayer.xpCooldown && a2.doubleValue3.thePlayer.sprintingTicksLeft != 0) {
                            a2.intValue = 2;
                            Wrapper.timer.renderPartialTicks = 1.0f;
                        }
                        if (Class1582.method1480(a2.doubleValue3.thePlayer.renderOffsetY - (double)((int)a2.doubleValue3.thePlayer.renderOffsetY), 3) == Class1582.method1480(0.138, 3)) {
                            MoveEvent moveEvent = a;
                            NCPHop nCPHop2 = a2;
                            nCPHop2.doubleValue3.thePlayer.mc -= 1.0;
                            moveEvent.setDoubleValue3(moveEvent.getDoubleValue3() - 0.0931);
                            nCPHop2.doubleValue3.thePlayer.renderOffsetY -= 0.0931;
                        }
                        if (a2.intValue == 2 && (a2.doubleValue3.thePlayer.landMovementFactor != 0.0f || a2.doubleValue3.thePlayer.chasingPosX != 0.0f)) break block6;
                        if (a2.intValue != 3) break block7;
                        double a3 = 0.66 * (a2.doubleValue2 - Speed.method1010());
                        NCPHop nCPHop3 = a2;
                        nCPHop3.doubleValue3 = nCPHop3.doubleValue2 - a3;
                        if (nCPHop3.doubleValue3 < 0.3) {
                            a2.doubleValue3 = 0.3;
                        }
                        break block8;
                    }
                    if (a2.doubleValue3.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue3.thePlayer, a2.doubleValue3.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue3.thePlayer.mc, 0.0)).size() > 0 || a2.doubleValue3.thePlayer.xpCooldown) {
                        a2.intValue = 1;
                    }
                    NCPHop nCPHop4 = a2;
                    nCPHop = nCPHop4;
                    a2.doubleValue3 = nCPHop4.doubleValue2 - a2.doubleValue2 / 159.0;
                    break block9;
                }
                if (a2.doubleValue3.thePlayer.xpCooldown && a2.doubleValue3.thePlayer.sprintingTicksLeft != 0) {
                    a2.doubleValue3.thePlayer.mc = (Minecraft)0.415;
                    a.setDoubleValue3(0.415);
                    a2.doubleValue3 *= 2.1;
                    Wrapper.timer.renderPartialTicks = 1.08f;
                }
            }
            nCPHop = a2;
        }
        nCPHop.doubleValue3 = Math.max(a2.doubleValue3, Speed.method1010());
        NCPHop nCPHop = a2;
        Speed.method1011(a, nCPHop.doubleValue3);
        ++nCPHop.intValue;
    }

    public void method3082() {
        NCPHop a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue3 = Speed.method1010();
    }

    public void method3083() {
        NCPHop a;
        NCPHop nCPHop = a;
        super.register();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue2 = 0.0;
        nCPHop.intValue = 0;
        nCPHop.doubleValue3 = 0.0;
    }

    public NCPHop() {
        super("NCPHop", "Speed");
        NCPHop a;
    }
}


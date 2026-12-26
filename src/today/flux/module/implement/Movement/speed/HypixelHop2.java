/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1582;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class HypixelHop2
extends SubModule {
    private double doubleValue;
    private double doubleValue2;
    private final double doubleValue3 = 1.55;
    private int intValue;

    public HypixelHop2() {
        super("HypixelHop2", "Speed");
        HypixelHop2 a;
    }

    private double method2085() {
        HypixelHop2 a;
        return Class1582.method1480(a.doubleValue3.thePlayer.renderOffsetY - (double)((int)a.doubleValue3.thePlayer.renderOffsetY), 2);
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        HypixelHop2 hypixelHop2;
        HypixelHop2 hypixelHop22;
        HypixelHop2 a2;
        if (a2.doubleValue3.thePlayer.canBeCollidedWith() || a2.doubleValue3.thePlayer.canBePushed() || a2.doubleValue3.thePlayer.prevRenderArmPitch.disableDamage) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            return;
        }
        if (a2.doubleValue3.thePlayer.xpCooldown && a2.doubleValue3.thePlayer.sprintingTicksLeft != 0) {
            a2.intValue = 2;
            Wrapper.timer.renderPartialTicks = 1.0f;
        }
        if (a2.method2085() == 0.4) {
            a2.doubleValue3.thePlayer.mc = (Minecraft)0.312;
            a.setDoubleValue3(0.312);
            hypixelHop22 = a2;
        } else if (a2.method2085() == 0.71) {
            a2.doubleValue3.thePlayer.mc = (Minecraft)0.065;
            a.setDoubleValue3(0.065);
            hypixelHop22 = a2;
        } else if (a2.method2085() == 0.78) {
            a2.doubleValue3.thePlayer.mc = (Minecraft)-0.245;
            a.setDoubleValue3(-0.245);
            hypixelHop22 = a2;
        } else {
            if (a2.method2085() == 0.53) {
                a2.doubleValue3.thePlayer.mc = (Minecraft)-0.17;
                a.setDoubleValue3(-0.17);
            }
            hypixelHop22 = a2;
        }
        if (hypixelHop22.intValue != 2 || a2.doubleValue3.thePlayer.landMovementFactor == 0.0f && a2.doubleValue3.thePlayer.chasingPosX == 0.0f) {
            if (a2.intValue == 3) {
                double a3 = 0.66 * (a2.doubleValue - Speed.method1010());
                HypixelHop2 hypixelHop23 = a2;
                hypixelHop2 = hypixelHop23;
                hypixelHop23.doubleValue2 = hypixelHop23.doubleValue - a3;
            } else {
                if (a2.doubleValue3.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue3.thePlayer, a2.doubleValue3.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue3.thePlayer.mc, 0.0)).size() > 0 || a2.doubleValue3.thePlayer.xpCooldown) {
                    a2.intValue = 1;
                }
                HypixelHop2 hypixelHop24 = a2;
                hypixelHop2 = hypixelHop24;
                a2.doubleValue2 = hypixelHop24.doubleValue - a2.doubleValue / 160.0;
            }
        } else {
            if (a2.doubleValue3.thePlayer.xpCooldown && a2.doubleValue3.thePlayer.sprintingTicksLeft != 0) {
                a.setDoubleValue3(0.4);
                a2.doubleValue3.thePlayer.mc = (Minecraft)0.4;
                a2.doubleValue2 *= 1.55;
                Wrapper.timer.renderPartialTicks = 1.08f;
            }
            hypixelHop2 = a2;
        }
        hypixelHop2.doubleValue2 = Math.max(a2.doubleValue2, Speed.method1010());
        HypixelHop2 hypixelHop25 = a2;
        Speed.method1011(a, hypixelHop25.doubleValue2);
        ++hypixelHop25.intValue;
    }

    public void method2087() {
        HypixelHop2 a;
        HypixelHop2 hypixelHop2 = a;
        HypixelHop2 hypixelHop22 = a;
        super.register();
        hypixelHop22.doubleValue3.thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        hypixelHop22.doubleValue = 0.0;
        hypixelHop2.intValue = 0;
        hypixelHop2.doubleValue2 = 0.0;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        HypixelHop2 a2;
        if (a2.doubleValue3.thePlayer.canBeCollidedWith() || a2.doubleValue3.thePlayer.canBePushed() || Class1393.method876()) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            a2.doubleValue = 0.0;
            return;
        }
        HypixelHop2 hypixelHop2 = a2;
        reference var2_2 = a2.doubleValue3.thePlayer.statWriter - hypixelHop2.doubleValue3.thePlayer.inventoryContainer;
        double a4 = hypixelHop2.doubleValue3.thePlayer.limbSwingAmount - a2.doubleValue3.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a4;
        a2.doubleValue = Math.sqrt((double)(v1 * v1 + d * d));
    }

    public void method2089() {
        HypixelHop2 a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue2 = Speed.method1010();
        a.doubleValue3.thePlayer.theInventoryEnderChest = 0.6f;
    }
}


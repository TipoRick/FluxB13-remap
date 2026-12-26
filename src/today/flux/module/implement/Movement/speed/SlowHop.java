/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class SlowHop
extends SubModule {
    private int intValue;
    private final double doubleValue = 1.48;
    private double doubleValue2;
    private Class1528 class1528;
    private double doubleValue3;

    public void method1279() {
        SlowHop a;
        SlowHop slowHop = a;
        SlowHop slowHop2 = a;
        super.register();
        ((Minecraft)((Object)slowHop2.class1528)).thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        slowHop2.doubleValue3 = 0.0;
        slowHop.intValue = 0;
        slowHop.doubleValue2 = 0.0;
    }

    public void method1280() {
        SlowHop a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue2 = Speed.method1010();
        ((Minecraft)((Object)a.class1528)).thePlayer.theInventoryEnderChest = 0.6f;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        SlowHop a2;
        block8: {
            SlowHop slowHop;
            block7: {
                block5: {
                    block6: {
                        if (((Minecraft)((Object)a2.class1528)).thePlayer.canBeCollidedWith() || ((Minecraft)((Object)a2.class1528)).thePlayer.canBePushed() || ((Minecraft)((Object)a2.class1528)).thePlayer.prevRenderArmPitch.disableDamage) {
                            Wrapper.timer.renderPartialTicks = 1.0f;
                            return;
                        }
                        if (((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown && ((Minecraft)((Object)a2.class1528)).thePlayer.sprintingTicksLeft != 0) {
                            a2.intValue = 2;
                            Wrapper.timer.renderPartialTicks = 1.0f;
                        }
                        if (a2.intValue == 2 && (((Minecraft)((Object)a2.class1528)).thePlayer.landMovementFactor != 0.0f || ((Minecraft)((Object)a2.class1528)).thePlayer.chasingPosX != 0.0f)) break block5;
                        if (a2.intValue != 3) break block6;
                        double a3 = 0.66 * (a2.doubleValue3 - Speed.method1010());
                        SlowHop slowHop2 = a2;
                        slowHop2.doubleValue2 = slowHop2.doubleValue3 - a3;
                        if (slowHop2.doubleValue2 < 0.3) {
                            a2.doubleValue2 = 0.3;
                        }
                        break block7;
                    }
                    if (((Minecraft)((Object)a2.class1528)).theWorld.getEntitiesWithinAABBExcludingEntity(((Minecraft)((Object)a2.class1528)).thePlayer, ((Minecraft)((Object)a2.class1528)).thePlayer.getEntityBoundingBox().expand(0.0, (double)((Minecraft)((Object)a2.class1528)).thePlayer.mc, 0.0)).size() > 0 || ((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown) {
                        a2.intValue = 1;
                    }
                    SlowHop slowHop3 = a2;
                    slowHop = slowHop3;
                    a2.doubleValue2 = slowHop3.doubleValue3 - a2.doubleValue3 / 159.0;
                    break block8;
                }
                if (((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown && ((Minecraft)((Object)a2.class1528)).thePlayer.sprintingTicksLeft != 0) {
                    ((Minecraft)((Object)a2.class1528)).thePlayer.mc = (Minecraft)0.42;
                    a.setDoubleValue3(0.42);
                    a2.doubleValue2 *= 1.48;
                    Wrapper.timer.renderPartialTicks = 1.06f;
                }
            }
            slowHop = a2;
        }
        slowHop.doubleValue2 = Math.max(a2.doubleValue2, Speed.method1010());
        SlowHop slowHop = a2;
        Speed.method1011(a, slowHop.doubleValue2);
        ++slowHop.intValue;
    }

    public SlowHop() {
        super("SlowHop", "Speed");
        SlowHop a;
        SlowHop slowHop = a;
        slowHop.class1528 = new Class1528();
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        SlowHop a2;
        if (((Minecraft)((Object)a2.class1528)).thePlayer.canBeCollidedWith() || ((Minecraft)((Object)a2.class1528)).thePlayer.canBePushed() || Class1393.method876()) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            a2.doubleValue3 = 0.0;
            return;
        }
        SlowHop slowHop = a2;
        reference var2_2 = ((Minecraft)((Object)a2.class1528)).thePlayer.statWriter - ((Minecraft)((Object)slowHop.class1528)).thePlayer.inventoryContainer;
        double a4 = ((Minecraft)((Object)slowHop.class1528)).thePlayer.limbSwingAmount - ((Minecraft)((Object)a2.class1528)).thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a4;
        a2.doubleValue3 = Math.sqrt((double)(v1 * v1 + d * d));
    }
}


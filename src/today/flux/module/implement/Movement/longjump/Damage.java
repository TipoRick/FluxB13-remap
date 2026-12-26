/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.longjump;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1317;
import today.flux.misc.Class1582;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.LongJump;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class Damage
extends SubModule {
    private int intValue;
    private double doubleValue;
    private boolean flag;
    private double doubleValue2;
    private double doubleValue3;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Damage damage;
        Damage a2;
        a2.doubleValue2.getTimer().renderPartialTicks = 1.0f;
        if (Class1582.method1476(a2.doubleValue2.thePlayer.renderOffsetY - (double)((int)a2.doubleValue2.thePlayer.renderOffsetY), 3) == Class1582.method1476(0.41, 3)) {
            a2.doubleValue2.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.doubleValue2.thePlayer.chasingPosX < 0.0f && a2.doubleValue2.thePlayer.landMovementFactor < 0.0f) {
            a2.intValue = 1;
        }
        if (Class1582.method1480(a2.doubleValue2.thePlayer.renderOffsetY - (double)((int)a2.doubleValue2.thePlayer.renderOffsetY), 3) == Class1582.method1480(0.943, 3)) {
            a2.doubleValue2.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.intValue == 1 && (a2.doubleValue2.thePlayer.landMovementFactor != 0.0f || a2.doubleValue2.thePlayer.chasingPosX != 0.0f) && a2.doubleValue2.thePlayer.sprintingTicksLeft != 0) {
            damage = a2;
            a2.intValue = 2;
            a2.doubleValue = a2.doubleValue3 * 0.1873 - 0.01;
            a2.doubleValue2.getTimer().renderPartialTicks = 0.1f;
            Class1317.method765(70);
            a2.doubleValue2.getTimer().renderPartialTicks = 1.0f;
        } else if (a2.intValue == 2) {
            Damage damage2 = a2;
            damage = damage2;
            Damage damage3 = a2;
            damage3.intValue = 3;
            damage3.doubleValue2.thePlayer.mc = (Minecraft)0.399;
            a.doubleValue3 = 0.399;
            damage2.doubleValue *= 2.149802;
            damage2.flag = true;
        } else if (a2.intValue == 3) {
            damage = a2;
            a2.intValue = 4;
            double a3 = 0.66 * (a2.doubleValue2 - 0.1873);
            a2.doubleValue = a2.doubleValue2 - a3;
        } else {
            if (a2.intValue == 4) {
                Damage damage4 = a2;
                a2.doubleValue = damage4.doubleValue2 - a2.doubleValue2 / 159.0;
                if (damage4.doubleValue2.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue2.thePlayer, a2.doubleValue2.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue2.thePlayer.mc, 0.0)).size() > 0 || a2.doubleValue2.thePlayer.sprintingTicksLeft != 0) {
                    a2.intValue = 1;
                    if (LongJump.autoToggle.getValue().booleanValue() && a2.flag) {
                        Class2798.longJump.toggle();
                    }
                    if (a.doubleValue3 < 0.0) {
                        a.doubleValue3 *= 0.2;
                    }
                }
            }
            damage = a2;
        }
        damage.doubleValue = Math.max(a2.doubleValue, 0.1873);
        Speed.method1011(a, a2.doubleValue);
    }

    public Damage() {
        Damage a;
        Damage damage = a;
        super("Damage", "LongJump");
        a.doubleValue3 = 6.5;
        damage.intValue = 1;
        damage.doubleValue = 0.1873;
    }

    public void method387() {
        Damage a;
        Damage damage = a;
        Damage damage2 = a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        damage2.doubleValue = 0.1873;
        damage2.doubleValue2 = 0.0;
        damage.intValue = 4;
        damage.flag = false;
        damage.doubleValue2.getTimer().renderPartialTicks = 1.0f;
    }

    public void method388() {
        Damage a;
        Damage damage = a;
        super.register();
        a.intValue = 1;
        damage.doubleValue = 0.1873;
        damage.flag = false;
        damage.doubleValue2.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent updateEvent) {
        Damage a;
        Damage damage = this;
        reference var2_2 = damage.doubleValue2.thePlayer.statWriter - this.doubleValue2.thePlayer.inventoryContainer;
        double a3 = damage.doubleValue2.thePlayer.limbSwingAmount - a.doubleValue2.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a3;
        a.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }
}


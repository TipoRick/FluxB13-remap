/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.longjump;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1582;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.LongJump;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class Old
extends SubModule {
    private double doubleValue;
    private int intValue;
    private double doubleValue2;
    private boolean flag;
    private double doubleValue3;

    public Old() {
        Old a;
        Old old = a;
        super("Old", "LongJump");
        a.doubleValue3 = 4.4;
        old.intValue = 1;
        old.doubleValue = 0.1873;
    }

    public void method3016() {
        Old a;
        Old old = a;
        super.register();
        a.intValue = 1;
        old.doubleValue = 0.1873;
        old.flag = false;
    }

    public void method3017() {
        Old a;
        Old old = a;
        Old old2 = a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        old2.doubleValue = 0.1873;
        old2.doubleValue2 = 0.0;
        old.intValue = 4;
        old.flag = false;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent updateEvent) {
        Old a;
        Old old = this;
        reference var2_2 = old.flag.thePlayer.statWriter - this.flag.thePlayer.inventoryContainer;
        double a3 = old.flag.thePlayer.limbSwingAmount - a.flag.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a3;
        a.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Old old;
        Old a2;
        if (Class1582.method1476(a2.flag.thePlayer.renderOffsetY - (double)((int)a2.flag.thePlayer.renderOffsetY), 3) == Class1582.method1476(0.41, 3)) {
            a2.flag.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.flag.thePlayer.chasingPosX < 0.0f && a2.flag.thePlayer.landMovementFactor < 0.0f) {
            a2.intValue = 1;
        }
        if (Class1582.method1480(a2.flag.thePlayer.renderOffsetY - (double)((int)a2.flag.thePlayer.renderOffsetY), 3) == Class1582.method1480(0.943, 3)) {
            a2.flag.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.intValue == 1 && (a2.flag.thePlayer.landMovementFactor != 0.0f || a2.flag.thePlayer.chasingPosX != 0.0f) && a2.flag.thePlayer.sprintingTicksLeft != 0) {
            Old old2 = a2;
            old = old2;
            old2.intValue = 2;
            old2.doubleValue = old2.doubleValue3 * 0.1873 - 0.01;
        } else if (a2.intValue == 2) {
            Old old3 = a2;
            old = old3;
            Old old4 = a2;
            old4.intValue = 3;
            old4.flag.thePlayer.mc = (Minecraft)0.399;
            a.doubleValue3 = 0.399;
            old3.doubleValue *= 2.149802;
            old3.flag = true;
        } else if (a2.intValue == 3) {
            old = a2;
            a2.intValue = 4;
            double a3 = 0.66 * (a2.doubleValue2 - 0.1873);
            a2.doubleValue = a2.doubleValue2 - a3;
        } else {
            if (a2.intValue == 4) {
                Old old5 = a2;
                a2.doubleValue = old5.doubleValue2 - a2.doubleValue2 / 159.0;
                if (old5.flag.theWorld.getEntitiesWithinAABBExcludingEntity(a2.flag.thePlayer, a2.flag.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.flag.thePlayer.mc, 0.0)).size() > 0 || a2.flag.thePlayer.sprintingTicksLeft != 0) {
                    a2.intValue = 1;
                    if (LongJump.autoToggle.getValue().booleanValue() && a2.flag) {
                        Class2798.longJump.toggle();
                    }
                }
                if (a.doubleValue3 < 0.0) {
                    a.doubleValue3 *= 0.7;
                }
            }
            old = a2;
        }
        old.doubleValue = Math.max(a2.doubleValue, 0.1873);
        Speed.method1011(a, a2.doubleValue);
    }
}


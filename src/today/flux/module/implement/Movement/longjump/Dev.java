/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.longjump;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.LongJump;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.ChatUtils;
import today.flux.utility.Wrapper;

public class Dev
extends SubModule {
    private int intValue;
    private double doubleValue;
    private double doubleValue2;
    private boolean flag;
    private double doubleValue3;

    public Dev() {
        Dev a;
        Dev dev = a;
        super("Dev", "LongJump");
        a.doubleValue3 = 4.0;
        dev.intValue = 1;
        dev.doubleValue2 = 0.1873;
    }

    public void method2441() {
        Dev a;
        Dev dev = a;
        super.register();
        a.intValue = 1;
        dev.doubleValue2 = 0.1873;
        dev.flag = false;
        dev.flag.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent updateEvent) {
        Dev a;
        Dev dev = this;
        reference var2_2 = dev.flag.thePlayer.statWriter - this.flag.thePlayer.inventoryContainer;
        double a3 = dev.flag.thePlayer.limbSwingAmount - a.flag.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a3;
        a.doubleValue = Math.sqrt((double)(v1 * v1 + d * d));
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Dev dev;
        Dev a2;
        if (a2.flag.thePlayer.chasingPosX < 0.0f && a2.flag.thePlayer.landMovementFactor < 0.0f) {
            a2.intValue = 1;
        }
        if (a2.intValue == 1 && (a2.flag.thePlayer.landMovementFactor != 0.0f || a2.flag.thePlayer.chasingPosX != 0.0f) && a2.flag.thePlayer.sprintingTicksLeft != 0) {
            Dev dev2 = a2;
            dev = dev2;
            dev2.intValue = 2;
            dev2.doubleValue2 = dev2.doubleValue3 * 0.1873;
        } else if (a2.intValue == 2) {
            Dev dev3 = a2;
            dev = dev3;
            Dev dev4 = a2;
            dev4.intValue = 3;
            dev4.flag.thePlayer.mc = (Minecraft)0.42;
            a.doubleValue3 = 0.42;
            dev3.doubleValue2 *= 2.0;
            dev3.flag = true;
        } else if (a2.intValue == 3) {
            dev = a2;
            a2.intValue = 4;
            double a3 = 0.66 * (a2.doubleValue - 0.1873);
            a2.doubleValue2 = a2.doubleValue - a3;
        } else {
            if (a2.intValue == 4) {
                Dev dev5 = a2;
                a2.doubleValue2 = dev5.doubleValue - a2.doubleValue / 159.0;
                if (dev5.flag.theWorld.getEntitiesWithinAABBExcludingEntity(a2.flag.thePlayer, a2.flag.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.flag.thePlayer.mc, 0.0)).size() > 0 || a2.flag.thePlayer.sprintingTicksLeft != 0) {
                    a2.intValue = 1;
                    if (LongJump.autoToggle.getValue().booleanValue() && a2.flag) {
                        Class2798.longJump.toggle();
                    }
                }
            }
            dev = a2;
        }
        dev.doubleValue2 = Math.max(a2.doubleValue2, 0.1873);
        Dev dev6 = a2;
        Speed.method1011(a, dev6.doubleValue2);
        ChatUtils.method1046(dev6.doubleValue2);
    }

    public void method2444() {
        Dev a;
        Dev dev = a;
        Dev dev2 = a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        dev2.doubleValue2 = 0.1873;
        dev2.doubleValue = 0.0;
        dev.intValue = 4;
        dev.flag = false;
        dev.flag.getTimer().renderPartialTicks = 1.0f;
    }
}


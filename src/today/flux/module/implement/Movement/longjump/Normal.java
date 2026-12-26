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
import today.flux.utility.ChatUtils;
import today.flux.utility.Wrapper;

public class Normal
extends SubModule {
    private double doubleValue;
    private boolean flag;
    private double doubleValue2;
    private int intValue;
    private double doubleValue3;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Normal normal;
        Normal a2;
        a2.intValue.getTimer().renderPartialTicks = 1.0f;
        if (Class1582.method1476(a2.intValue.thePlayer.renderOffsetY - (double)((int)a2.intValue.thePlayer.renderOffsetY), 3) == Class1582.method1476(0.41, 3)) {
            a2.intValue.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.intValue.thePlayer.chasingPosX < 0.0f && a2.intValue.thePlayer.landMovementFactor < 0.0f) {
            a2.intValue = 1;
        }
        if (Class1582.method1480(a2.intValue.thePlayer.renderOffsetY - (double)((int)a2.intValue.thePlayer.renderOffsetY), 3) == Class1582.method1480(0.943, 3)) {
            a2.intValue.thePlayer.mc = (Minecraft)0.0;
        }
        if (a2.intValue == 1 && (a2.intValue.thePlayer.landMovementFactor != 0.0f || a2.intValue.thePlayer.chasingPosX != 0.0f) && a2.intValue.thePlayer.sprintingTicksLeft != 0) {
            Normal normal2 = a2;
            normal = normal2;
            normal2.intValue = 2;
            normal2.doubleValue3 = normal2.doubleValue * 0.1873 - 0.01;
        } else if (a2.intValue == 2) {
            Normal normal3 = a2;
            normal = normal3;
            Normal normal4 = a2;
            normal4.intValue = 3;
            normal4.intValue.thePlayer.mc = (Minecraft)0.399;
            a.doubleValue3 = 0.399;
            normal3.doubleValue3 *= 2.149802;
            normal3.flag = true;
        } else if (a2.intValue == 3) {
            normal = a2;
            a2.intValue = 4;
            double a3 = 0.66 * (a2.doubleValue2 - 0.1873);
            a2.doubleValue3 = a2.doubleValue2 - a3;
        } else {
            if (a2.intValue == 4) {
                Normal normal5 = a2;
                normal5.intValue.getTimer().renderPartialTicks = 0.7f;
                a2.doubleValue3 = normal5.doubleValue2 - a2.doubleValue2 / 159.0;
                if (normal5.intValue.theWorld.getEntitiesWithinAABBExcludingEntity(a2.intValue.thePlayer, a2.intValue.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.intValue.thePlayer.mc, 0.0)).size() > 0 || a2.intValue.thePlayer.sprintingTicksLeft != 0) {
                    a2.intValue = 1;
                    if (LongJump.autoToggle.getValue().booleanValue() && a2.flag) {
                        Class2798.longJump.toggle();
                    }
                    if (a.doubleValue3 < 0.0) {
                        a.doubleValue3 *= 0.5;
                    }
                }
            }
            normal = a2;
        }
        normal.doubleValue3 = Math.max(a2.doubleValue3, 0.1873);
        Normal normal6 = a2;
        Speed.method1011(a, normal6.doubleValue3);
        ChatUtils.method1046(normal6.doubleValue3);
    }

    @EventTarget
    public void onEvent1669(UpdateEvent updateEvent) {
        Normal a;
        Normal normal = this;
        reference var2_2 = normal.intValue.thePlayer.statWriter - this.intValue.thePlayer.inventoryContainer;
        double a3 = normal.intValue.thePlayer.limbSwingAmount - a.intValue.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a3;
        a.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }

    public void method1404() {
        Normal a;
        Normal normal = a;
        Normal normal2 = a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        normal2.doubleValue3 = 0.1873;
        normal2.doubleValue2 = 0.0;
        normal.intValue = 4;
        normal.flag = false;
        normal.intValue.getTimer().renderPartialTicks = 1.0f;
    }

    public void method1405() {
        Normal a;
        Normal normal = a;
        super.register();
        a.intValue = 1;
        normal.doubleValue3 = 0.1873;
        normal.flag = false;
        normal.intValue.getTimer().renderPartialTicks = 1.0f;
    }

    public Normal() {
        Normal a;
        Normal normal = a;
        super("Normal", "LongJump");
        a.doubleValue = 5.0;
        normal.intValue = 1;
        normal.doubleValue3 = 0.1873;
    }
}


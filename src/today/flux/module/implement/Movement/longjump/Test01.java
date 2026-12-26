/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.longjump;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class Test01
extends SubModule {
    private double doubleValue;

    public void method2009() {
        Test01 a;
        Test01 test01 = a;
        super.register();
        test01.mc.thePlayer.theInventoryEnderChest = 0.0f;
        Wrapper.timer.renderPartialTicks = 1.0f;
        test01.doubleValue = 0.0;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Test01 a2;
        if (a2.mc.thePlayer.movementInput.moveForward == 0.0f && a2.mc.thePlayer.movementInput.moveStrafe == 0.0f) {
            return;
        }
        if (a2.mc.thePlayer.xpCooldown && a2.mc.thePlayer.sprintingTicksLeft != 0) {
            a2.mc.thePlayer.mc = (Minecraft)((double)0.42f);
            a.setDoubleValue3(0.42f);
            a2.doubleValue = Speed.method1010() * 2.22;
        }
        a2.doubleValue -= 0.02;
        if (a.doubleValue3 < 0.0) {
            // empty if block
        }
        a2.doubleValue = Math.max(a2.doubleValue, Speed.method1010());
        Speed.method1011(a, a2.doubleValue);
    }

    public Test01() {
        super("Test01", "LongJump");
        Test01 a;
    }

    public void method2011() {
        Test01 a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.doubleValue = Speed.method1010();
        a.mc.thePlayer.theInventoryEnderChest = 0.6f;
    }
}


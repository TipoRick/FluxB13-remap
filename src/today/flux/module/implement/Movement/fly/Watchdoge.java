/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Watchdoge
extends SubModule {
    public int intValue;

    public void method1963() {
        Watchdoge a;
        super.unregister();
        a.intValue = 0;
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        Watchdoge a;
        MoveEvent moveEvent2 = moveEvent;
        Watchdoge watchdoge = a;
        watchdoge.mc.thePlayer.experienceLevel = 0.0f;
        watchdoge.mc.thePlayer.mc = (Minecraft)0.0;
        moveEvent2.setFlag2(false);
        Speed.method1011(moveEvent2, Speed.method1010());
    }

    public void method1965() {
        Watchdoge a;
        super.register();
        a.intValue = 0;
        a.mc.getTimer().renderPartialTicks = 2.5f;
    }

    public Watchdoge() {
        super("Watchdoge", "Fly");
        Watchdoge a;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent1372(MoveEvent moveEvent) {
        Watchdoge a;
        void a2;
        a2.setDoubleValue3(0.0);
        if (this.mc.thePlayer.prevRenderArmPitch % 2 == false) {
            a2.setDoubleValue3(2.0E-4);
        }
        if (a.mc.thePlayer.prevRenderArmPitch % 4 == false) {
            a2.setDoubleValue3(5.0E-4);
        }
    }
}


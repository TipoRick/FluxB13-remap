/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Hypixel
extends SubModule {
    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        a.flag = false;
    }

    public void method2275() {
        Hypixel a;
        super.register();
        a.mc.getTimer().renderPartialTicks = 1.1f;
    }

    public Hypixel() {
        super("Hypixel", "Fly");
        Hypixel a;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        Hypixel a;
        void a2;
        a2.setDoubleValue3(0.0);
        if (this.mc.thePlayer.prevRenderArmPitch % 2 == false) {
            a2.setDoubleValue3(2.0E-4);
        }
        if (a.mc.thePlayer.prevRenderArmPitch % 4 == false) {
            a2.setDoubleValue3(5.0E-4);
        }
    }

    @EventTarget
    public void onEvent1372(MoveEvent moveEvent) {
        Hypixel a;
        MoveEvent moveEvent2 = moveEvent;
        Hypixel hypixel = a;
        hypixel.mc.thePlayer.experienceLevel = 0.0f;
        hypixel.mc.thePlayer.mc = (Minecraft)0.0;
        moveEvent2.setFlag2(true);
        Speed.method1011(moveEvent2, Speed.method1010());
    }

    public void method2278() {
        Hypixel a;
        super.unregister();
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }
}


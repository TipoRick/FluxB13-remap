/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class HyperThonk
extends SubModule {
    public HyperThonk() {
        super("HyperThonk", "Fly");
        HyperThonk a;
    }

    public void method1892() {
        HyperThonk a;
        super.unregister();
        Wrapper.mc.getTimer().renderPartialTicks = 1.0f;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        HyperThonk a;
        void a2;
        void v0 = a2;
        a2.setFlag2(true);
        Speed.method1011((MoveEvent)v0, Speed.method1010());
        v0.setDoubleValue3(0.0);
        if (this.mc.thePlayer.movementInput.jump) {
            a2.setDoubleValue3(0.1);
        }
        if (a.mc.thePlayer.movementInput.sneak) {
            a2.setDoubleValue3(-0.2);
        }
        Wrapper.mc.getTimer().renderPartialTicks = 3.0f;
        a.mc.thePlayer.mc = (Minecraft)0.0;
    }
}


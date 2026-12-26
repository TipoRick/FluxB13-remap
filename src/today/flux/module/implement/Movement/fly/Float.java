/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class Float
extends SubModule {
    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        void a;
        void v0 = a;
        a.setFlag2(true);
        v0.setDoubleValue3(0.0);
        this.mc.thePlayer.mc = (Minecraft)0.0;
        Speed.method1011((MoveEvent)v0, Speed.method1010());
    }

    public Float() {
        super("Float", "Fly");
        Float a;
    }
}


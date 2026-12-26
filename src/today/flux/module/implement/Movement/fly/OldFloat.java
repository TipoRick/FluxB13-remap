/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;

public class OldFloat
extends SubModule {
    public OldFloat() {
        super("OldFloat", "Fly");
        OldFloat a;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        OldFloat a;
        void a2;
        a2.setDoubleValue3(0.0);
        if (this.mc.thePlayer.prevRenderArmPitch % 3 == false) {
            a2.setDoubleValue3(-1.0E-9);
        }
        a.mc.thePlayer.setPosition((double)a.mc.thePlayer.statWriter, a.mc.thePlayer.renderOffsetY + 1.0E-9, a.mc.thePlayer.limbSwingAmount);
    }

    public void method1990() {
        OldFloat a;
        super.unregister();
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }

    public void method1991() {
        OldFloat a;
        super.register();
        a.mc.getTimer().renderPartialTicks = 1.1f;
    }

    @EventTarget
    public void onEvent1372(MoveEvent a) {
        OldFloat a2;
        a2.mc.thePlayer.experienceLevel = 0.0f;
        a2.mc.thePlayer.mc = (Minecraft)0.0;
        a2.mc.thePlayer.xpCooldown = a2.mc.thePlayer.prevRenderArmPitch % 3 == false;
        Speed.method1011(a, Speed.method1010());
    }
}


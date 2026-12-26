/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.world.WorldSettings$GameType;
import today.flux.event.UpdateEvent;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Fly;

public class Vanilla
extends SubModule {
    public void method2393() {
        Vanilla a;
        if (a.mc.theWorld == null) {
            return;
        }
        super.register();
    }

    public void method2394() {
        Vanilla a;
        Vanilla vanilla = a;
        super.unregister();
        if (vanilla.mc.theWorld == null) {
            return;
        }
        if (a.mc.playerController.getCurrentGameType() != WorldSettings$GameType.SURVIVAL && a.mc.playerController.getCurrentGameType() != WorldSettings$GameType.SPECTATOR) {
            Vanilla vanilla2 = a;
            vanilla2.mc.thePlayer.prevRenderArmPitch.isFlying = false;
            vanilla2.mc.thePlayer.prevRenderArmPitch.disableDamage = false;
        }
    }

    @EventTarget
    private void onEvent1669(UpdateEvent a) {
        Vanilla a2;
        if (a2.mc.playerController.getCurrentGameType() != WorldSettings$GameType.SURVIVAL && a2.mc.playerController.getCurrentGameType() != WorldSettings$GameType.SPECTATOR) {
            a2.mc.thePlayer.prevRenderArmPitch.isFlying = true;
            a2.mc.thePlayer.prevRenderArmPitch.disableDamage = true;
            a2.mc.thePlayer.prevRenderArmPitch.setFlySpeed(Fly.speedVanilla.getFloatValue().floatValue() * 0.05f);
        }
    }

    public Vanilla() {
        super("Vanilla", "Fly");
        Vanilla a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C03PacketPlayer;
import today.flux.event.Event365;
import today.flux.event.PacketSendEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Ghost
extends Module {
    private boolean flag = true;

    @EventTarget
    public void onEvent2317(PacketSendEvent a) {
        Ghost a2;
        if (a2.flag && a.getPacket() instanceof C03PacketPlayer) {
            a.setCancelled(true);
        }
    }

    public void method1899() {
        Ghost a;
        Ghost ghost = a;
        super.onDisable();
        ghost.mc.thePlayer.onUpdateWalkingPlayer();
        ghost.flag = false;
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        Ghost a2;
        if (a2.mc.theWorld == null) {
            return;
        }
        if (a2.mc.thePlayer.getSoundPitch() == 0.0f) {
            a2.mc.thePlayer.setAbsorptionAmount(20.0f);
            a2.mc.thePlayer.startMinecartRidingCoordinate = false;
            a2.flag = true;
            a2.mc.displayGuiScreen(null);
            a2.mc.thePlayer.setVelocity((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount);
        }
    }

    public void method1901() {
        Ghost a;
        super.onEnable();
    }

    public Ghost() {
        super("Ghost", Category.category2, false, new SubModule[0]);
        Ghost a;
    }
}


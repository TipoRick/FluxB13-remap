/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1339;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.value.ModeValue;

public class NoSlow
extends Module {
    public static ModeValue mode;

    @EventTarget(\ue680=4)
    public void onEvent2047(PreUpdateEvent a) {
        NoSlow a2;
        if (mode.getValue().equals("Hypixel")) {
            return;
        }
        if (Class1339.method790() && (a2.mc.thePlayer.sendCommandFeedback() || KillAura.flag2) && (a2.mc.thePlayer.flyToggleTimer != 0.0 || a2.mc.thePlayer.prevPosX != 0.0) && !a2.mc.thePlayer.isUser() && (a2.mc.gameSettings.keyBindTogglePerspective.isKeyDown() || KillAura.flag2)) {
            a2.mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
            KillAura.flag2 = false;
        }
    }

    @EventTarget(\ue680=4)
    public void onEvent1669(UpdateEvent a) {
        NoSlow a2;
        if (mode.getValue().equals("Hypixel")) {
            return;
        }
        if (!(!Class1339.method790() || !a2.mc.thePlayer.sendCommandFeedback() && KillAura.flag2 || a2.mc.thePlayer.flyToggleTimer == 0.0 && a2.mc.thePlayer.prevPosX == 0.0 || a2.mc.thePlayer.isUser() || !a2.mc.gameSettings.keyBindTogglePerspective.isKeyDown() && !KillAura.flag2)) {
            a2.mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(a2.mc.thePlayer.inventory.getItemStack()));
            KillAura.flag2 = true;
        }
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "Hypixel";
        mode = new ModeValue("NoSlow", "Mode", "Normal", stringArray);
    }

    public NoSlow() {
        super("NoSlow", Category.category3, mode);
        NoSlow a;
    }
}


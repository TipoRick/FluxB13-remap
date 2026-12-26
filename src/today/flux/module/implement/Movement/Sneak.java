/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Sneak
extends Module {
    public Sneak() {
        super("Sneak", Category.category3, false, new SubModule[0]);
        Sneak a;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Sneak a2;
        a2.mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(a2.mc.thePlayer, C0BPacketEntityAction$Action.START_SNEAKING));
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Sneak a2;
        a2.mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(a2.mc.thePlayer, C0BPacketEntityAction$Action.STOP_SNEAKING));
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Ghost;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.event.LoopEvent;
import today.flux.misc.Class1452;
import today.flux.misc.Class1528;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.value.FloatValue;

public class TriggerBot
extends Module {
    private Class1528 class1528;
    public static FloatValue aps = new FloatValue("TriggerBot", "APS", 10.0f, 1.0f, 20.0f, 1.0f);

    @EventTarget
    public void onEvent787(LoopEvent a) {
        TriggerBot a2;
        if (a2.mc.theWorld == null || a2.mc.objectMouseOver.entityHit == null || Class2798.killAura.isEnabled()) {
            return;
        }
        if (a2.mc.objectMouseOver.entityHit instanceof EntityPlayer && KillAura.team.getValue().booleanValue() && Class1452.method1086((EntityPlayer)a2.mc.objectMouseOver.entityHit)) {
            return;
        }
        if (a2.class1528.method1328(1000.0f / aps.getFloatValue().floatValue())) {
            TriggerBot triggerBot = a2;
            if (a2.mc.thePlayer.sendCommandFeedback()) {
                triggerBot.mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, new BlockPos(0, 0, 0), EnumFacing.DOWN));
                TriggerBot triggerBot2 = a2;
                triggerBot2.mc.thePlayer.closeScreenAndDropStack();
                triggerBot2.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(a2.mc.objectMouseOver.entityHit, C02PacketUseEntity$Action.INTERACT));
                triggerBot2.class1528.method1330();
                return;
            }
            triggerBot.mc.thePlayer.closeScreenAndDropStack();
            TriggerBot triggerBot3 = a2;
            triggerBot3.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(a2.mc.objectMouseOver.entityHit, C02PacketUseEntity$Action.INTERACT));
            triggerBot3.class1528.method1330();
        }
    }

    public TriggerBot() {
        super("TriggerBot", Category.category, false, new SubModule[0]);
        TriggerBot a;
        TriggerBot triggerBot = a;
        triggerBot.class1528 = new Class1528();
    }
}


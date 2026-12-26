/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Ghost;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer$C05PacketPlayerLook;
import net.minecraft.network.play.client.C03PacketPlayer$C06PacketPlayerPosLook;
import today.flux.event.PacketSendEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.utility.ChatUtils;

public class DEBUG
extends Module {
    @EventTarget
    private void onEvent2317(PacketSendEvent a) {
        if (a.getPacket().getClass() == C03PacketPlayer.class || a.getPacket().getClass() == C03PacketPlayer$C04PacketPlayerPosition.class || a.getPacket().getClass() == C03PacketPlayer$C05PacketPlayerLook.class || a.getPacket().getClass() == C03PacketPlayer$C06PacketPlayerPosLook.class || a.getPacket().getClass() == C00PacketKeepAlive.class) {
            return;
        }
        if (a.getPacket().getClass() == C02PacketUseEntity.class) {
            C02PacketUseEntity a2 = (C02PacketUseEntity)a.getPacket();
            ChatUtils.method1048(new StringBuilder().insert(0, a.getPacket().getClass().getSimpleName()).append("[").append((Object)a2.getAction()).append(", ").append(a2.getHitVec()).append("]").toString());
            return;
        }
        ChatUtils.method1048(a.getPacket().getClass().getSimpleName());
    }

    public DEBUG() {
        super("DEBUG", Category.category, null);
        DEBUG a;
    }
}


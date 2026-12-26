/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.network.Packet;
import today.flux.event.PacketSendEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Blink
extends Module {
    private EntityOtherPlayerMP entityOtherPlayerMP;
    private ArrayList list;

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2317(PacketSendEvent packetSendEvent) {
        void a;
        a.setCancelled(true);
        this.list.add(a.getPacket());
    }

    public void method297() {
        Blink a;
        super.onEnable();
        Blink blink = this;
        a.entityOtherPlayerMP = new EntityOtherPlayerMP(a.mc.theWorld, a.mc.thePlayer.getGameProfile());
        a.entityOtherPlayerMP.clonePlayer(a.mc.thePlayer, true);
        Blink blink2 = a;
        blink2.entityOtherPlayerMP.setPosition((double)a.mc.thePlayer.statWriter, a.mc.thePlayer.renderOffsetY, a.mc.thePlayer.limbSwingAmount);
        blink2.entityOtherPlayerMP.hasReducedDebug = (float)a.mc.thePlayer.clientBrand;
        a.entityOtherPlayerMP.isJumping = a.mc.thePlayer.isJumping;
        blink2.entityOtherPlayerMP.setSilent(a.mc.thePlayer.isUser());
        blink2.mc.theWorld.addEntityToWorld(-1337, a.entityOtherPlayerMP);
    }

    public void method298() {
        Iterator iterator;
        Blink a;
        Blink blink = a;
        super.onDisable();
        if (blink.mc.theWorld == null) {
            return;
        }
        Blink blink2 = a;
        blink2.mc.theWorld.onEntityRemoved(a.entityOtherPlayerMP);
        Iterator iterator2 = iterator = blink2.list.iterator();
        while (iterator2.hasNext()) {
            Packet a2 = (Packet)iterator.next();
            iterator2 = iterator;
            a.mc.getNetHandler().getNetworkManager().sendPacket(a2);
        }
    }

    public Blink() {
        super("Blink", Category.category3, false, new SubModule[0]);
        Blink a;
        Blink blink = a;
        blink.list = new ArrayList();
    }
}


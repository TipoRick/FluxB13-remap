/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import org.yaml.snakeyaml.nodes.AnchorNode;
import today.flux.Flux;
import today.flux.event.MoveEvent;
import today.flux.event.PacketSendEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.module.value.FloatValue;

public class Freecam
extends Module {
    private EntityOtherPlayerMP entityOtherPlayerMP;
    private float floatValue;
    private double doubleValue;
    private double doubleValue2;
    public static FloatValue speed = new FloatValue("Freecam", "Speed", 1.0f, 0.1f, 3.0f, 0.1f);
    private float floatValue2;
    private double doubleValue3;

    @EventTarget
    public void onEvent2317(PacketSendEvent a) {
        if (a.getPacket() instanceof C03PacketPlayer || a.getPacket() instanceof C0BPacketEntityAction || a.getPacket() instanceof C0APacketAnimation || a.getPacket() instanceof C02PacketUseEntity || a.getPacket() instanceof C09PacketHeldItemChange || a.getPacket() instanceof C07PacketPlayerDigging) {
            a.setCancelled(true);
        }
    }

    @EventTarget
    public void method1570(AnchorNode a) {
        a.axisAlignedBB = null;
    }

    public Freecam() {
        super("Freecam", Category.category5, false, new SubModule[0]);
        Freecam a;
    }

    public void method1571() {
        Freecam a;
        if (a.mc.theWorld == null) {
            a.setEnabled(false);
            return;
        }
        Freecam freecam = a;
        freecam.mc.thePlayer.renderOffsetZ = true;
        freecam.doubleValue3 = (double)freecam.mc.thePlayer.statWriter;
        freecam.doubleValue = freecam.mc.thePlayer.renderOffsetY;
        freecam.doubleValue2 = freecam.mc.thePlayer.limbSwingAmount;
        freecam.floatValue = (float)freecam.mc.thePlayer.clientBrand;
        freecam.floatValue2 = freecam.mc.thePlayer.isJumping;
        Freecam freecam2 = a;
        freecam.entityOtherPlayerMP = new EntityOtherPlayerMP(a.mc.theWorld, a.mc.thePlayer.getGameProfile());
        freecam.entityOtherPlayerMP.clonePlayer(a.mc.thePlayer, true);
        Freecam freecam3 = a;
        freecam3.entityOtherPlayerMP.setPosition((double)a.mc.thePlayer.statWriter, a.mc.thePlayer.renderOffsetY, a.mc.thePlayer.limbSwingAmount);
        freecam3.entityOtherPlayerMP.hasReducedDebug = (float)a.mc.thePlayer.clientBrand;
        a.entityOtherPlayerMP.isJumping = a.mc.thePlayer.isJumping;
        freecam3.entityOtherPlayerMP.setSilent(a.mc.thePlayer.isUser());
        freecam3.mc.theWorld.addEntityToWorld(-1337, a.entityOtherPlayerMP);
        Flux.fluxClient.getClass1452().method1090(a.entityOtherPlayerMP.getName());
        super.onEnable();
    }

    public void method1572() {
        Freecam a;
        Freecam freecam = a;
        freecam.mc.thePlayer.renderOffsetZ = false;
        freecam.mc.thePlayer.prevRenderArmPitch.disableDamage = false;
        Freecam freecam2 = a;
        freecam.mc.thePlayer.setPositionAndRotation(a.doubleValue3, a.doubleValue, a.doubleValue2, freecam2.floatValue, freecam2.floatValue2);
        freecam.mc.theWorld.onEntityRemoved(a.entityOtherPlayerMP);
        Flux.fluxClient.getClass1452().method1088(a.entityOtherPlayerMP.getName());
        super.onDisable();
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        void v1;
        void a;
        Freecam a2;
        MoveEvent moveEvent2 = moveEvent;
        a2.mc.thePlayer.renderOffsetZ = true;
        a.doubleValue = 0.0;
        moveEvent2.doubleValue3 = 0.0;
        moveEvent2.doubleValue2 = 0.0;
        if (a2.mc.gameSettings.keyBindChat.pressed) {
            v1 = a;
            a.doubleValue3 = -1.0;
        } else {
            if (a2.mc.gameSettings.keyBindLeft.pressed) {
                a.doubleValue3 = 1.0;
            }
            v1 = a;
        }
        Speed.method1011((MoveEvent)v1, speed.getFloatValue().floatValue());
    }
}


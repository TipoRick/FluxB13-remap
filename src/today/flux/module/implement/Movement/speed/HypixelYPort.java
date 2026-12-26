/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import today.flux.event.MoveEvent;
import today.flux.event.PacketSendEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.Speed;
import today.flux.utility.Wrapper;

public class HypixelYPort
extends SubModule {
    private int intValue;
    private double doubleValue;
    private double doubleValue2;

    public HypixelYPort() {
        super("HypixelYPort", "Speed");
        HypixelYPort a;
    }

    public void method164() {
        HypixelYPort a;
        HypixelYPort hypixelYPort = a;
        super.register();
        if (hypixelYPort.doubleValue.thePlayer != null) {
            a.doubleValue2 = Speed.method1010();
        }
        a.intValue = 0;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        HypixelYPort a2;
        if (a2.doubleValue.thePlayer.canBeCollidedWith() || a2.doubleValue.thePlayer.canBePushed() || Class1393.method876()) {
            Wrapper.timer.renderPartialTicks = 1.0f;
            HypixelYPort hypixelYPort = a2;
            hypixelYPort.doubleValue = 0.0;
            hypixelYPort.intValue = 0;
            return;
        }
        HypixelYPort hypixelYPort = a2;
        reference var2_2 = a2.doubleValue.thePlayer.statWriter - hypixelYPort.doubleValue.thePlayer.inventoryContainer;
        double a4 = hypixelYPort.doubleValue.thePlayer.limbSwingAmount - a2.doubleValue.thePlayer.landMovementFactor;
        reference v2 = var2_2;
        double d = a4;
        a2.doubleValue = Math.sqrt((double)(v2 * v2 + d * d));
    }

    @EventTarget(\ue680=4)
    public void onEvent2317(PacketSendEvent a) {
        HypixelYPort a2;
        if (a.getPacket() instanceof C02PacketUseEntity && ((C02PacketUseEntity)a.getPacket()).getAction() == C02PacketUseEntity$Action.INTERACT && a2.doubleValue.thePlayer.mc < -0.1 && !a2.doubleValue.thePlayer.xpCooldown && (a2.doubleValue.thePlayer.landMovementFactor != 0.0f || a2.doubleValue.thePlayer.chasingPosX != 0.0f)) {
            a.setCancelled(true);
        }
    }

    public void method167() {
        HypixelYPort a;
        super.unregister();
        Wrapper.timer.renderPartialTicks = 1.0f;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent a) {
        MoveEvent moveEvent;
        HypixelYPort a2;
        if (a2.doubleValue.thePlayer.landMovementFactor == 0.0f && a2.doubleValue.thePlayer.chasingPosX == 0.0f) {
            a2.intValue = 0;
            return;
        }
        if ((a2.doubleValue.thePlayer.sprintingTicksLeft & a2.doubleValue.thePlayer.xpCooldown) != 0 && a2.intValue == 0) {
            MoveEvent moveEvent2 = a;
            moveEvent = moveEvent2;
            moveEvent2.setDoubleValue3(0.4);
            a2.doubleValue.thePlayer.mc = (Minecraft)((double)-0.08f);
            a2.doubleValue2 *= (double)1.48f;
            a2.intValue = 1;
        } else if (a2.intValue == 1) {
            void a3;
            double d = 0.66 * (a2.doubleValue - Speed.method1010());
            moveEvent = a;
            a2.doubleValue2 = a2.doubleValue - a3;
            a2.intValue = 2;
        } else {
            if (a2.intValue == 2) {
                if (a2.doubleValue.theWorld.getEntitiesWithinAABBExcludingEntity(a2.doubleValue.thePlayer, a2.doubleValue.thePlayer.getEntityBoundingBox().expand(0.0, (double)a2.doubleValue.thePlayer.mc, 0.0)).size() > 0 || a2.doubleValue.thePlayer.xpCooldown) {
                    a2.intValue = 0;
                }
                a2.doubleValue2 = a2.doubleValue - a2.doubleValue / 160.0;
                Wrapper.timer.renderPartialTicks = 1.08f;
            }
            moveEvent = a;
        }
        Speed.method1011(moveEvent, Math.max(Speed.method1010(), a2.doubleValue2));
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import today.flux.event.Event365;
import today.flux.event.PacketReceiveEvent;
import today.flux.event.PacketSendEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.FloatValue;
import today.flux.module.value.ModeValue;
import today.flux.utility.ChatUtils;

public class Velocity
extends Module {
    public static ModeValue mode;
    public static FloatValue amount;

    @EventTarget
    public void onEvent2317(PacketSendEvent a) {
        Velocity a2;
        if (!mode.getValue().equals("AAC")) {
            return;
        }
        if (a.getPacket() instanceof C02PacketUseEntity && a2.mc.thePlayer.movementInput.moveStrafe == 1.0f && ((C02PacketUseEntity)a.getPacket()).getAction() == C02PacketUseEntity$Action.INTERACT && a2.mc.thePlayer.xpCooldown) {
            a2.mc.thePlayer.setSprinting(true);
            ChatUtils.method1048("WTapped");
        }
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "AAC";
        mode = new ModeValue("Velocity", "Mode", "Normal", stringArray);
        amount = new FloatValue("Velocity", "Amount", 0.0f, 0.0f, 150.0f, 10.0f, "%");
    }

    /*
     * Unable to fully structure code
     */
    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        block4: {
            if (!Velocity.mode.getValue().equals("Normal")) break block4;
            if (!(a.getPacket() instanceof S12PacketEntityVelocity) || (a = (S12PacketEntityVelocity)a.getPacket()).getMotionZ() != a.mc.thePlayer.getPortalCooldown()) ** GOTO lbl14
            if (Velocity.amount.getFloatValue().floatValue() == 0.0f) {
                v0 = a;
                v1 = v0;
                v0.setCancelled(true);
            } else {
                v2 = a;
                v2.setEntityID(v2.getMotionX() * (int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0));
                v2.setMotionZ(v2.getEntityID() * (int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0));
                v2.setMotionX(v2.getMotionY() * (int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0));
lbl14:
                // 2 sources

                v1 = a;
            }
            if (v1.getPacket() instanceof S27PacketExplosion) {
                a = (S27PacketExplosion)a.getPacket();
                if (Velocity.amount.getFloatValue().floatValue() == 0.0f) {
                    a.setCancelled(true);
                    return;
                }
                v3 = a;
                v3.setField_149159_h(v3.func_149144_d() * (float)((int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0)));
                v3.setField_149152_f(v3.func_149147_e() * (float)((int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0)));
                v3.setStrength(v3.getStrength2() * (float)((int)((double)Velocity.amount.getFloatValue().floatValue() / 100.0)));
            }
        }
    }

    @EventTarget
    public void onEvent365(Event365 event365) {
        Velocity a;
        Velocity velocity = this;
        Velocity velocity2 = a;
        velocity2.setDisplayName(velocity2.getName() + " \u00a7f" + mode.getValue());
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Velocity a2;
        if (mode.getValue().equals("AAC") && a2.mc.thePlayer.playerInfo > 0 && a2.mc.thePlayer.experienceLevel < 3.0f) {
            if (a2.mc.thePlayer.landMovementFactor == 0.0f && a2.mc.thePlayer.chasingPosX == 0.0f) {
                Velocity velocity = a2;
                velocity.mc.thePlayer.mc -= 1.001;
                velocity.mc.thePlayer.flyToggleTimer *= 0.2;
                velocity.mc.thePlayer.prevPosX *= 0.2;
                velocity.mc.thePlayer.mc += 1.0;
            } else {
                Velocity velocity = a2;
                velocity.mc.thePlayer.flyToggleTimer *= 0.5;
                velocity.mc.thePlayer.prevPosX *= 0.5;
            }
            ChatUtils.method1048("Velocity!");
        }
    }

    public Velocity() {
        super("Velocity", Category.category4, mode);
        Velocity a;
    }
}


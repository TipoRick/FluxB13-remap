/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.potion.Potion;
import today.flux.event.Event365;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.FloatValue;
import today.flux.module.value.ModeValue;

public class Regen
extends Module {
    public static FloatValue packets;
    public static ModeValue mode;

    @EventTarget
    private void onEvent1669(UpdateEvent a) {
        int a2;
        Regen a3;
        if (mode.getValue().equals("Potion") && a3.mc.thePlayer.getActivePotionEffect(Potion.regeneration) != null && (a3.mc.thePlayer.xpCooldown || Class1393.method870() || Class1393.method869() || Class1393.method872()) && a3.mc.thePlayer.getSoundPitch() < a3.mc.thePlayer.getAIMoveSpeed()) {
            int n = a2 = 0;
            while ((float)n < a3.mc.thePlayer.getAIMoveSpeed() - a3.mc.thePlayer.getSoundPitch() && a3.mc.thePlayer.getActivePotionEffect(Potion.regeneration) != null) {
                C03PacketPlayer c03PacketPlayer;
                NetHandlerPlayClient netHandlerPlayClient = a3.mc.getNetHandler();
                c03PacketPlayer.setMoving(true);
                netHandlerPlayClient.addToSendQueue(c03PacketPlayer);
                n = ++a2;
            }
        }
        if (mode.getValue().equals("Old") && a3.mc.thePlayer.getSoundPitch() < a3.mc.thePlayer.getAIMoveSpeed() && a3.mc.thePlayer.getFoodStats().getPrevFoodLevel() > 0) {
            int n = a2 = 0;
            while ((float)n < packets.getFloatValue().floatValue()) {
                C03PacketPlayer c03PacketPlayer;
                NetHandlerPlayClient netHandlerPlayClient = a3.mc.thePlayer.sendQueue;
                c03PacketPlayer.setMoving(true);
                netHandlerPlayClient.addToSendQueue(c03PacketPlayer);
                n = ++a2;
            }
        }
    }

    public Regen() {
        super("Regen", Category.category4, mode);
        Regen a;
    }

    @EventTarget
    public void onEvent365(Event365 event365) {
        Regen a;
        Regen regen = this;
        Regen regen2 = a;
        regen2.setDisplayName(regen2.getName() + " \u00a7f" + mode.getValue());
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "Old";
        stringArray[1] = "Potion";
        mode = new ModeValue("Regen", "Mode", "Old", stringArray);
        packets = new FloatValue("Regen", "Packets", 30.0f, 10.0f, 100.0f, 10.0f);
    }
}


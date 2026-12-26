/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.item.ItemBow;
import net.minecraft.network.play.client.C03PacketPlayer;
import today.flux.event.Event365;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;

public class Fastbow
extends Module {
    public static ModeValue mode;

    public Fastbow() {
        super("Fastbow", Category.category4, mode);
        Fastbow a;
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        Fastbow a2;
        if ((a2.mc.thePlayer.xpBarCap() >= 14 || mode.getValue().equals("Vanilla")) && a2.mc.thePlayer.xpCooldown && a2.mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow) {
            int a3;
            int n = a3 = 0;
            while (true) {
                C03PacketPlayer c03PacketPlayer;
                if (n >= (mode.getValue().equals("Vanilla") ? 20 : 8)) break;
                NetHandlerPlayClient netHandlerPlayClient = a2.mc.getNetHandler();
                c03PacketPlayer.setMoving(a2.mc.thePlayer.xpCooldown);
                netHandlerPlayClient.addToSendQueue(c03PacketPlayer);
                n = ++a3;
            }
            a2.mc.playerController.onStoppedUsingItem(a2.mc.thePlayer);
        }
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "NCP";
        stringArray[1] = "Vanilla";
        mode = new ModeValue("Fastbow", "Mode", "NCP", stringArray);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import today.flux.event.UpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;

public class Stressor
extends Module {
    public static ModeValue mode;

    public Stressor() {
        super("Stressor", Category.category2, mode);
        Stressor a;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Stressor a2;
        if (a2.mc.thePlayer.xpCooldown) {
            if (mode.getValue().equals("Old")) {
                int a3;
                int n = a3 = 0;
                while (true) {
                    if (n < 1500) {
                        Stressor stressor = a2;
                        stressor.mc.getNetHandler().addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY + 1.0E-9, a2.mc.thePlayer.limbSwingAmount, false));
                        stressor.mc.getNetHandler().addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount, false));
                        n = ++a3;
                        continue;
                    }
                    break;
                }
            } else {
                int a4;
                int n = a4 = 0;
                while (true) {
                    C03PacketPlayer c03PacketPlayer;
                    if (n >= 4000) break;
                    NetworkManager networkManager = a2.mc.thePlayer.sendQueue.getNetworkManager();
                    c03PacketPlayer.setMoving(false);
                    networkManager.sendPacket(c03PacketPlayer);
                    n = ++a4;
                }
            }
        }
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "Old";
        stringArray[1] = "Silent";
        mode = new ModeValue("Stressor", "Mode", "Old", stringArray);
    }
}


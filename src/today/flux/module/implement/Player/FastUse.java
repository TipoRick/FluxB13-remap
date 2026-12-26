/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.item.ItemBow;
import net.minecraft.network.play.client.C03PacketPlayer;
import today.flux.event.Event365;
import today.flux.misc.Class1393;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.ModeValue;

public class FastUse
extends Module {
    public static BooleanValue inAir;
    private boolean flag = false;
    public static ModeValue mode;

    static {
        String[] stringArray = new String[3];
        stringArray[0] = "NCP";
        stringArray[1] = "Vanilla";
        stringArray[2] = "Timer";
        mode = new ModeValue("FastUse", "Mode", "NCP", stringArray);
        inAir = new BooleanValue("FastUse", "In Air", false);
    }

    public FastUse() {
        super("FastUse", Category.category7, mode);
        FastUse a;
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        FastUse a2;
        if (mode.getValue().equals("NCP")) {
            if (a2.mc.thePlayer.xpBarCap() == 17) {
                a2.flag = true;
            }
            if ((inAir.getValue().booleanValue() || a2.mc.thePlayer.xpCooldown) && a2.method2297() && a2.flag && !(a2.mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow)) {
                int a3;
                a2.flag = 0;
                int n = a3 = 0;
                while (true) {
                    if (n < 20) {
                        C03PacketPlayer c03PacketPlayer;
                        NetHandlerPlayClient netHandlerPlayClient = a2.mc.getNetHandler();
                        c03PacketPlayer.setMoving(a2.mc.thePlayer.xpCooldown);
                        netHandlerPlayClient.addToSendQueue(c03PacketPlayer);
                        n = ++a3;
                        continue;
                    }
                    break;
                }
            }
        } else if (mode.getValue().equals("Vanilla")) {
            if (a2.mc.thePlayer.isEntityAlive() && (inAir.getValue().booleanValue() || a2.mc.thePlayer.xpCooldown) && !(a2.mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow)) {
                int a4;
                int n = a4 = 0;
                while (true) {
                    if (n < 30) {
                        C03PacketPlayer c03PacketPlayer;
                        NetHandlerPlayClient netHandlerPlayClient = a2.mc.getNetHandler();
                        c03PacketPlayer.setMoving(a2.mc.thePlayer.xpCooldown);
                        netHandlerPlayClient.addToSendQueue(c03PacketPlayer);
                        n = ++a4;
                        continue;
                    }
                    break;
                }
            }
        } else if (mode.getValue().equals("Timer")) {
            if (a2.mc.thePlayer.isEntityAlive() && !(a2.mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow)) {
                a2.mc.getTimer().renderPartialTicks = 1.5f;
                return;
            }
            if (a2.mc.getTimer().renderPartialTicks == 1.5f) {
                a2.mc.getTimer().renderPartialTicks = 1.0f;
            }
        }
    }

    private boolean method2297() {
        FastUse a;
        if (a.mc.thePlayer.canBeCollidedWith() || !Class1393.method869()) {
            return true;
        }
        return false;
    }
}


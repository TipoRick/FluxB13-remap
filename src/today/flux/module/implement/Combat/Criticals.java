/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.Entity;
import net.minecraft.item.EnumAction;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import today.flux.event.Event365;
import today.flux.event.PacketSendEvent;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;
import today.flux.utility.Wrapper;

public class Criticals
extends Module {
    private int intValue;
    public static ModeValue mode;

    private boolean method2252(Entity a) {
        if (a != null) {
            if (a.hurtResistantTime <= 15) {
                return true;
            }
        }
        return false;
    }

    @EventTarget
    public void onEvent2317(PacketSendEvent a) {
        Criticals a2;
        if (!(a.getPacket() instanceof C02PacketUseEntity)) {
            return;
        }
        if (Criticals.method2254() || Class2798.longJump.isEnabled() || Class2798.speed.isEnabled()) {
            return;
        }
        C02PacketUseEntity a3 = (C02PacketUseEntity)a.getPacket();
        if (a3.getAction() == C02PacketUseEntity$Action.INTERACT && a2.mc.thePlayer.sprintingTicksLeft != 0) {
            Criticals criticals = a2;
            if (criticals.method2252(a3.getEntityFromWorld(criticals.mc.theWorld)) && !mode.getValue().equals("Hypixel")) {
                Criticals.method2257();
            }
        }
    }

    public Criticals() {
        super("Criticals", Category.category4, mode);
        Criticals a;
    }

    public static boolean method2254() {
        if (Wrapper.mc.thePlayer.isPlayerFullyAsleep() && Wrapper.mc.thePlayer.getCurrentEquippedItem().getItem().getItemUseAction(Wrapper.mc.thePlayer.getCurrentEquippedItem()) == EnumAction.NONE) {
            return true;
        }
        return false;
    }

    public static void method2255() {
    }

    static {
        String[] stringArray = new String[3];
        stringArray[0] = "Packet";
        stringArray[1] = "Minijump";
        stringArray[2] = "Hypixel";
        mode = new ModeValue("Criticals", "Mode", "Packet", stringArray);
    }

    @EventTarget
    public void onEvent365(Event365 event365) {
        Criticals a;
        Criticals criticals = this;
        Criticals criticals2 = a;
        criticals2.setDisplayName(criticals2.getName() + " \u00a7f" + mode.getValue());
    }

    public static void method2257() {
        int a;
        double[] dArray = new double[4];
        dArray[0] = 0.06;
        dArray[1] = 0.0;
        dArray[2] = 0.03;
        dArray[3] = 0.0;
        double[] a2 = dArray;
        int n = a = 0;
        while (n < a2.length) {
            double d = Wrapper.mc.thePlayer.renderOffsetY + a2[a];
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, d, Wrapper.mc.thePlayer.limbSwingAmount, false));
            n = ++a;
        }
    }
}


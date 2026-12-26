/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer$C06PacketPlayerPosLook;
import today.flux.event.PacketSendEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.StepEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.World.Scaffold;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Wrapper;

public class Step
extends Module {
    public static BooleanValue expand;
    public static BooleanValue smooth;
    public boolean flag;

    @EventTarget
    public void onEvent2317(PacketSendEvent a) {
        Step a2;
        if (a2.flag) {
            if (a.getPacket() instanceof C02PacketUseEntity) {
                a.setCancelled(true);
            }
            if (a.getPacket() instanceof C03PacketPlayer$C06PacketPlayerPosLook || a.getPacket() instanceof C03PacketPlayer$C04PacketPlayerPosition) {
                a.setCancelled(true);
            }
        }
    }

    public Step() {
        super("Step", Category.category3, false, new SubModule[0]);
        Step a;
    }

    private void method2462() {
        try {
            Thread.sleep(120L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.flag = false;
    }

    public void method2463() {
        Step a;
        super.onDisable();
        a.flag = false;
    }

    @EventTarget
    public void onEvent444(StepEvent a) {
        Step a2;
        if (!a2.method2466()) {
            a2.flag = false;
            return;
        }
        if (a.getDoubleValue() > 0.5) {
            if (a.getDoubleValue() <= 1.0) {
                StepEvent stepEvent = a;
                double a3 = stepEvent.getDoubleValue() * 0.42;
                double a4 = stepEvent.getDoubleValue() * 0.75;
                a2.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + a3, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                a2.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + a4, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                if (smooth.getValue().booleanValue()) {
                    a2.flag = true;
                    Wrapper.timer.renderPartialTicks = 0.4f;
                    new Thread(a2::method2462).start();
                    return;
                }
            } else {
                if (a.getDoubleValue() == 1.5) {
                    Step step = a2;
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.42, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.75, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.0, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.16, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.23, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    a2.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.2, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    a2.mc.getTimer().renderPartialTicks = 0.2f;
                    a2.flag = true;
                    new Thread(a2::method2465).start();
                    return;
                }
                if (a.getDoubleValue() == 2.0) {
                    Step step = a2;
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.42, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.78, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.63, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.51, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 0.9, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.21, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    step.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.45, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    a2.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C03PacketPlayer$C04PacketPlayerPosition((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY + 1.43, Wrapper.mc.thePlayer.limbSwingAmount, a2.mc.thePlayer.xpCooldown));
                    a2.mc.getTimer().renderPartialTicks = 0.15f;
                    a2.flag = true;
                    new Thread(a2::method2468).start();
                }
            }
        }
    }

    private void method2465() {
        try {
            Thread.sleep(240L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.flag = false;
    }

    private boolean method2466() {
        if (Class2798.phase.isEnabled() || Class2798.scaffold.isEnabled() && Scaffold.safewalk.getValue().booleanValue() || Class2798.speed.isEnabled() || Class2798.fly.isEnabled()) {
            return false;
        }
        return true;
    }

    static {
        smooth = new BooleanValue("Step", "Smooth", false);
        expand = new BooleanValue("Step", "Expand", false);
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Step a2;
        if (a2.method2466() && a2.mc.thePlayer.movementInput != null && !a2.mc.thePlayer.movementInput.jump && a2.mc.thePlayer.randomYawVelocity && a2.mc.thePlayer.xpCooldown && !Class1393.method869()) {
            a2.mc.thePlayer.theInventoryEnderChest = expand.getValue() != false ? 2.0f : 1.0f;
            return;
        }
        a2.mc.thePlayer.theInventoryEnderChest = 0.5f;
    }

    private void method2468() {
        try {
            Thread.sleep(280L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        Wrapper.timer.renderPartialTicks = 1.0f;
        a.flag = false;
    }

    public void method2469() {
        Step a;
        super.onEnable();
        a.flag = false;
    }
}


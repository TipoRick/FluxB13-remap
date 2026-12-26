/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.phase;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import org.yaml.snakeyaml.nodes.AnchorNode;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;

public class Glitch
extends SubModule {
    private Class1528 class1528;

    public void method1777() {
        Glitch a;
        Glitch glitch = a;
        super.register();
        glitch.class1528.method1330();
    }

    public Glitch() {
        super("Glitch", "Phase");
        Glitch a;
        Glitch glitch = a;
        glitch.class1528 = new Class1528();
    }

    @EventTarget
    public void method1778(AnchorNode a) {
        Glitch a2;
        if (Class1393.method865() && a.getAxisAlignedBB() != null && a.getAxisAlignedBB().minY > a2.mc.thePlayer.getEntityBoundingBox().minZ) {
            a.setAxisAlignedBB(null);
        }
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Glitch a2;
        if (a2.mc.thePlayer.randomYawVelocity && !a2.mc.thePlayer.isEntityAlive()) {
            int a3;
            double a4 = 0.3;
            Glitch glitch = a2;
            double a5 = Math.cos(Math.toRadians((double)(glitch.mc.thePlayer.clientBrand + 90.0f)));
            double a6 = Math.sin(Math.toRadians((double)(glitch.mc.thePlayer.clientBrand + 90.0f)));
            double a7 = (double)glitch.mc.thePlayer.movementInput.moveStrafe * 0.3 * a5 + (double)a2.mc.thePlayer.movementInput.moveForward * 0.3 * a6;
            double a8 = (double)glitch.mc.thePlayer.movementInput.moveStrafe * 0.3 * a6 - (double)a2.mc.thePlayer.movementInput.moveForward * 0.3 * a5;
            glitch.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)(a2.mc.thePlayer.statWriter + a7), a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount + a8, false));
            int n = a3 = 1;
            while (true) {
                if (n >= 10) break;
                a2.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a2.mc.thePlayer.statWriter, 8.988465674311579E307, a2.mc.thePlayer.limbSwingAmount, false));
                n = ++a3;
            }
            a2.mc.thePlayer.setPosition((double)(a2.mc.thePlayer.statWriter + a7), a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount + a8);
        }
    }
}


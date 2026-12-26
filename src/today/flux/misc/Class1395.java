/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.MovementInput;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.SubModule;
import today.flux.utility.Wrapper;

public class Class1395
extends SubModule {
    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Class1395 a2;
        double a3 = 0.3;
        Class1395 class1395 = a2;
        double a4 = Math.cos(Math.toRadians((double)(class1395.mc.thePlayer.clientBrand + 90.0f)));
        double a5 = Math.sin(Math.toRadians((double)(class1395.mc.thePlayer.clientBrand + 90.0f)));
        double a6 = (double)class1395.mc.thePlayer.movementInput.moveStrafe * a3 * a4 + (double)a2.mc.thePlayer.movementInput.moveForward * a3 * a5;
        double a7 = (double)class1395.mc.thePlayer.movementInput.moveStrafe * a3 * a5 - (double)a2.mc.thePlayer.movementInput.moveForward * a3 * a4;
        if (class1395.mc.thePlayer.randomYawVelocity && !a2.mc.thePlayer.isEntityAlive() && a2.mc.thePlayer.isUser()) {
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)(a2.mc.thePlayer.statWriter + a6), a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount + a7, false));
            Class1395 class13952 = a2;
            StatFileWriter a8 = class13952.mc.thePlayer.statWriter;
            double a9 = class13952.mc.thePlayer.renderOffsetY;
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a8, a9 - (Class1393.method872() ? 9000.0 : 0.09), a2.mc.thePlayer.limbSwingAmount, false));
            a2.mc.thePlayer.setPosition((double)(a2.mc.thePlayer.statWriter + a6), a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount + a7);
        }
    }

    public Class1395() {
        super("Old", MovementInput.method163("V\tg\u0012c"));
        Class1395 a;
    }
}


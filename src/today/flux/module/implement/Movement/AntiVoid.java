/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import today.flux.event.MoveEvent;
import today.flux.misc.Class1419;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.Wrapper;

public class AntiVoid
extends Module {
    private Class1528 class1528;

    public AntiVoid() {
        super("AntiVoid", Category.category3, false, new SubModule[0]);
        AntiVoid a;
        AntiVoid antiVoid = a;
        antiVoid.class1528 = new Class1528();
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        AntiVoid a2;
        if (a2.mc.thePlayer.experienceLevel > 7.0f && Class1419.method934() == Wrapper.mc.thePlayer.renderOffsetY - 1.0 && a2.class1528.method1328(500.0)) {
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY + 0.3, a2.mc.thePlayer.limbSwingAmount, false));
            a2.class1528.method1330();
        }
    }
}


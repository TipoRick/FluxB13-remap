/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Wrapper;

public class Derp
extends Module {
    public int intValue = 0;
    private boolean flag;
    public static BooleanValue dance;
    private Class1528 class1528;
    public static BooleanValue rotate;

    public void method2854() {
        Derp a;
        super.onDisable();
        Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(a.mc.thePlayer, C0BPacketEntityAction$Action.START_SNEAKING));
    }

    @EventTarget(\ue680=4)
    private void onEvent2047(PreUpdateEvent a) {
        Derp a2;
        if (rotate.getValue().booleanValue() && !a.isFlag2()) {
            Derp derp = a2;
            ++derp.intValue;
            if (derp.intValue > 360) {
                a2.intValue = 0;
            }
            a.method1852(a2.intValue);
            a.method1850(10.0f);
        }
        if (dance.getValue().booleanValue() && a2.flag) {
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(a2.mc.thePlayer, C0BPacketEntityAction$Action.START_SNEAKING));
        }
    }

    public Derp() {
        super("Derp", Category.category7, false, new SubModule[0]);
        Derp a;
        Derp derp = a;
        derp.class1528 = new Class1528();
    }

    @EventTarget(\ue680=4)
    private void onEvent1669(UpdateEvent a) {
        if (dance.getValue().booleanValue()) {
            Derp a2;
            if (a2.class1528.method1328(100.0)) {
                a2.flag = !a2.flag;
                a2.class1528.method1330();
            }
            if (a2.flag) {
                Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(a2.mc.thePlayer, C0BPacketEntityAction$Action.STOP_SNEAKING));
            }
        }
    }

    static {
        rotate = new BooleanValue("Derp", "Rotate", true);
        dance = new BooleanValue("Derp", "Dance", true);
    }
}


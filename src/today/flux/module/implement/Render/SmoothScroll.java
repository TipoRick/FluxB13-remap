/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.play.server.S02PacketChat;
import today.flux.event.LoopEvent;
import today.flux.event.PacketReceiveEvent;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class SmoothScroll
extends Module {
    private List list;
    private Class1528 class1528;

    public SmoothScroll() {
        super("SmoothScroll", Category.category5, false, new SubModule[0]);
        SmoothScroll a;
        SmoothScroll smoothScroll = a;
        smoothScroll.class1528 = new Class1528();
        SmoothScroll smoothScroll2 = a;
        smoothScroll.list = new ArrayList();
    }

    @EventTarget
    public void onEvent787(LoopEvent a) {
        SmoothScroll a2;
        if (!a2.class1528.method1328(50.0)) {
            return;
        }
        if (a2.list.size() <= 0) {
            return;
        }
        ((S02PacketChat)a2.list.get(0)).processPacket(a2.mc.getNetHandler());
        a2.list.remove(0);
        a2.class1528.method1330();
    }

    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        SmoothScroll a2;
        if (!(a.packet instanceof S02PacketChat)) {
            return;
        }
        S02PacketChat a3 = (S02PacketChat)a.packet;
        a2.list.add(a3);
        a.setCancelled(true);
    }
}


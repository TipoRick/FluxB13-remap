/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import today.flux.event.PacketReceiveEvent;
import today.flux.event.RespawnEvent;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.ChatUtils;

public class NoRotate
extends Module {
    private Class1528 class1528;

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        NoRotate a2;
        if (!a2.class1528.method1328(5000.0)) {
            return;
        }
        if (a.packet instanceof S08PacketPlayerPosLook) {
            void a3;
            S08PacketPlayerPosLook s08PacketPlayerPosLook = (S08PacketPlayerPosLook)a.packet;
            void v0 = a3;
            v0.setPitch((float)a2.mc.thePlayer.clientBrand);
            v0.setYaw(a2.mc.thePlayer.isJumping);
            a.packet = v0;
            ChatUtils.method1048("NoRotated");
        }
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        NoRotate a2;
        a2.class1528.method1330();
    }

    public NoRotate() {
        super("NoRotate", Category.category7, false, new SubModule[0]);
        NoRotate a;
        NoRotate noRotate = a;
        noRotate.class1528 = new Class1528();
    }
}


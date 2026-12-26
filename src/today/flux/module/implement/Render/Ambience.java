/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import today.flux.event.PacketReceiveEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;

public class Ambience
extends Module {
    public static ModeValue mode;

    @EventTarget
    public void onEvent2897(WorldRenderEvent a) {
        Ambience a2;
        if (mode.getValue().equals("Darkness")) {
            a2.mc.theWorld.setWorldTime(-18000L);
            return;
        }
        if (mode.getValue().equals("Sunset")) {
            a2.mc.theWorld.setWorldTime(-12700L);
        }
    }

    public Ambience() {
        super("Ambience", Category.category5, mode);
        Ambience a;
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "Sunset";
        mode = new ModeValue("Ambience", "Mode", "Darkness", stringArray);
    }

    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        if (a.packet instanceof S03PacketTimeUpdate) {
            a.setCancelled(true);
        }
    }
}


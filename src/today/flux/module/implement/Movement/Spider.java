/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.PreUpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;

public class Spider
extends Module {
    public static ModeValue mode = new ModeValue("Spider", "Mode", "Vanilla", new String[0]);
    private double doubleValue;

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Spider a2;
        if (a2.mc.thePlayer.randomYawVelocity && mode.getValue().equals("Vanilla")) {
            a2.mc.thePlayer.mc = (Minecraft)((double)0.3f);
        }
        if (a2.mc.thePlayer.xpCooldown) {
            a2.doubleValue = a2.mc.thePlayer.renderOffsetY;
        }
    }

    public Spider() {
        super("Spider", Category.category3, mode);
        Spider a;
    }
}


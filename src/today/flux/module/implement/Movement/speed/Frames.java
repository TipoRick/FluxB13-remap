/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;

public class Frames
extends SubModule {
    private boolean flag;
    private Class1528 class1528;
    private boolean flag2;

    public void method3013() {
        Frames a;
        super.unregister();
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Frames a2;
        if (!((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown) {
            if (a2.flag) {
                if (!a2.flag2) {
                    Frames frames = a2;
                    Frames frames2 = a2;
                    ((Minecraft)((Object)frames2.class1528)).thePlayer.flyToggleTimer *= 4.6805;
                    ((Minecraft)((Object)frames2.class1528)).thePlayer.prevPosX *= 4.6805;
                    frames.flag2 = true;
                    frames.flag = false;
                    return;
                }
                Frames frames = a2;
                ((Minecraft)((Object)frames.class1528)).thePlayer.flyToggleTimer = 0.0;
                ((Minecraft)((Object)frames.class1528)).thePlayer.prevPosX = 0.0;
                frames.flag2 = false;
                a2.flag = false;
                return;
            }
        } else if (!(((Minecraft)((Object)a2.class1528)).thePlayer.landMovementFactor == 0.0f && ((Minecraft)((Object)a2.class1528)).thePlayer.chasingPosX == 0.0f || ((Minecraft)((Object)a2.class1528)).thePlayer.randomYawVelocity)) {
            ((Minecraft)((Object)a2.class1528)).thePlayer.preparePlayerToSpawn();
            a2.flag = true;
        }
    }

    public void method3015() {
        Frames a;
        Frames frames = a;
        super.register();
        Frames frames2 = a;
        frames2.class1528 = new Class1528();
        frames.flag2 = true;
        frames.flag = false;
    }

    public Frames() {
        super("Frames", "Speed");
        Frames a;
    }
}


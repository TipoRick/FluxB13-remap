/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.projectile.EntityFishHook;
import today.flux.event.PreUpdateEvent;
import today.flux.misc.Class621;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class AutoFish
extends Module {
    private boolean flag;

    public AutoFish() {
        super("AutoFish", Category.category7, false, new SubModule[0]);
        AutoFish a;
    }

    private boolean method2081(EntityFishHook a) {
        if (a.posY == 0.0 && a.prevPosX == 0.0 && a.inTile != 0.0) {
            return true;
        }
        return false;
    }

    public static boolean method2082(AutoFish a, boolean a2) {
        a.flag = a2;
        return a.flag;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        AutoFish a2;
        if (a2.mc.thePlayer.prevRenderArmYaw != null && a2.method2081((EntityFishHook)Minecraft.getMinecraft().thePlayer.prevRenderArmYaw) && !a2.flag) {
            a2.flag = true;
            new Class621(a2, "AutoFish").start();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.fly;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import today.flux.event.UpdateEvent;
import today.flux.module.SubModule;

public class Glide
extends SubModule {
    private boolean flag;
    private boolean flag2;
    public double doubleValue;

    public Glide() {
        super("Glide", "Fly");
        Glide a;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Glide a2;
        if (a2.flag2.thePlayer.xpCooldown) {
            Glide glide = a2;
            a2.flag = false;
            glide.flag2 = false;
            glide.doubleValue = a2.flag2.thePlayer.renderOffsetY;
            return;
        }
        if (a2.flag2.thePlayer.experienceLevel > 3.0f && !a2.flag) {
            a2.flag = true;
        }
        if (a2.flag2.thePlayer.movementInput.jump && a2.flag && a2.flag2.thePlayer.experienceLevel > 1.12f && a2.flag2.thePlayer.renderOffsetY < a2.doubleValue - 1.0) {
            if (!a2.flag2) {
                Glide glide = a2;
                glide.flag2 = true;
                glide.flag2.thePlayer.mc = (Minecraft)0.0;
                glide.flag2.thePlayer.flyToggleTimer = 0.0;
                glide.flag2.thePlayer.prevPosX = 0.0;
                return;
            }
            Glide glide = a2;
            glide.flag2.thePlayer.mc = (Minecraft)((double)0.42f);
            reference var2_2 = glide.flag2.thePlayer.clientBrand * ((float)Math.PI / 180);
            glide.flag2.thePlayer.flyToggleTimer -= (double)(MathHelper.cos((float)var2_2) * 0.07f);
            glide.flag2.thePlayer.prevPosX += (double)(MathHelper.sqrt_float((float)var2_2) * 0.07f);
            glide.flag2.thePlayer.experienceLevel = 0.0f;
        }
    }
}


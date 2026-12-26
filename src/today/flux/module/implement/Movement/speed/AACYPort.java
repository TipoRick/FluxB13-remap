/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.speed;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import today.flux.event.PreUpdateEvent;
import today.flux.module.SubModule;

public class AACYPort
extends SubModule {
    public AACYPort() {
        super("AACYPort", "Speed");
        AACYPort a;
    }

    public void method1920() {
        AACYPort a;
        super.unregister();
        a.mc.getTimer().renderPartialTicks = 1.0f;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        AACYPort a2;
        if (!a2.mc.gameSettings.keyBindSneak.pressed || a2.mc.thePlayer.canBeCollidedWith()) {
            a2.mc.getTimer().renderPartialTicks = 1.0f;
            return;
        }
        if (a2.mc.thePlayer.xpCooldown) {
            if (!a2.mc.thePlayer.isUser()) {
                a2.mc.thePlayer.mc = (Minecraft)((double)0.388f);
                a2.method1922(0.204f);
                a2.mc.getTimer().renderPartialTicks = 1.35f;
                return;
            }
        } else {
            if (a2.mc.thePlayer.mc > 0.0) {
                a2.mc.thePlayer.mc = (Minecraft)-0.2;
            }
            a2.mc.getTimer().renderPartialTicks = 0.89f;
        }
    }

    private void method1922(float a) {
        AACYPort a2;
        AACYPort aACYPort = a2;
        reference var2_2 = aACYPort.mc.thePlayer.clientBrand * ((float)Math.PI / 180);
        aACYPort.mc.thePlayer.flyToggleTimer -= (double)(MathHelper.cos((float)var2_2) * a);
        aACYPort.mc.thePlayer.prevPosX += (double)(MathHelper.sqrt_float((float)var2_2) * a);
    }
}


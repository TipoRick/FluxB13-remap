/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import today.flux.event.Event365;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.FloatValue;

public class FastBreak
extends Module {
    public static FloatValue speed = new FloatValue("FastBreak", "Speed", 1.0f, 1.0f, 5.0f, 1.0f);

    public void method1702() {
        FastBreak a;
        FastBreak fastBreak = a;
        super.onDisable();
        fastBreak.mc.thePlayer.method1995(Potion.healthBoost.id);
    }

    private static boolean method1703(int a) {
        if (a == Potion.healthBoost.id) {
            return true;
        }
        return false;
    }

    public FastBreak() {
        super("FastBreak", Category.category6, false, new SubModule[0]);
        FastBreak a;
    }

    private void method1704() {
        FastBreak a;
        PotionEffect a2 = new PotionEffect(Potion.healthBoost.id, 2, speed.getFloatValue().intValue());
        a.mc.thePlayer.onFinishedPotionEffect(a2);
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        FastBreak a2;
        if (a2.mc.theWorld == null || a2.mc.thePlayer == null) {
            return;
        }
        if (a2.mc.thePlayer.getActivePotionEffects().stream().mapToInt(PotionEffect::getDuration).filter(FastBreak::method1703).count() > 0L) {
            return;
        }
        a2.method1704();
    }
}


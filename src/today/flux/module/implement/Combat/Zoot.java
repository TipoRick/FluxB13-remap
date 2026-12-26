/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.potion.Potion;
import today.flux.event.UpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Zoot
extends Module {
    public Zoot() {
        super("Zoot", Category.category4, false, new SubModule[0]);
        Zoot a;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        Zoot a2;
        if (a2.mc.thePlayer.isPotionActive(Potion.blindness.getLiquidColor())) {
            a2.mc.thePlayer.method1995(Potion.blindness.getLiquidColor());
        }
        if (a2.mc.thePlayer.isPotionActive(Potion.field_180148_B.getLiquidColor())) {
            a2.mc.thePlayer.method1995(Potion.field_180148_B.getLiquidColor());
        }
        if (a2.mc.thePlayer.isPotionActive(Potion.poison.getLiquidColor())) {
            a2.mc.thePlayer.method1995(Potion.poison.getLiquidColor());
        }
    }
}


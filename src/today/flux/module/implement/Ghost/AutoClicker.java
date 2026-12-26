/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Ghost;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Random;
import today.flux.event.Event365;
import today.flux.misc.Class1528;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.value.FloatValue;

public class AutoClicker
extends Module {
    private Class1528 class1528;
    private int intValue;
    public static FloatValue delayRandom;
    public static FloatValue delayBase;

    @EventTarget
    public void onEvent365(Event365 a) {
        AutoClicker a2;
        if (Class2798.killAura.isEnabled()) {
            if (KillAura.method920(KillAura.entityLivingBase)) {
                return;
            }
        }
        AutoClicker autoClicker = a2;
        if (autoClicker.class1528.method1328(autoClicker.intValue) && a2.mc.gameSettings.keyBindAttack.pressed) {
            AutoClicker autoClicker2 = a2;
            autoClicker2.mc.gameSettings.keyBindAttack.pressed = false;
            autoClicker2.mc.updateDebugProfilerName(0);
            autoClicker2.mc.setIngameNotInFocus();
            autoClicker2.mc.gameSettings.keyBindAttack.pressed = true;
            autoClicker2.method1815();
            autoClicker2.class1528.method1330();
        }
    }

    private void method1815() {
        a.intValue = (int)(delayBase.getFloatValue().floatValue() - delayRandom.getFloatValue().floatValue() + (float)new Random().nextInt((int)(delayRandom.getFloatValue().floatValue() * 2.0f)));
    }

    public AutoClicker() {
        super("AutoClicker", Category.category, false, new SubModule[0]);
        AutoClicker a;
        AutoClicker autoClicker = a;
        autoClicker.class1528 = new Class1528();
    }

    public void method1816() {
        AutoClicker a;
        AutoClicker autoClicker = a;
        super.onEnable();
        autoClicker.method1815();
    }

    static {
        delayBase = new FloatValue("AutoClicker", "Delay (Base)", 100.0f, 1.0f, 500.0f, 10.0f);
        delayRandom = new FloatValue("AutoClicker", "Delay (Random)", 30.0f, 1.0f, 300.0f, 10.0f);
    }
}


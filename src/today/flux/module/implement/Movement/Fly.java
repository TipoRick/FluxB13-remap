/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.fly.Float;
import today.flux.module.implement.Movement.fly.Glide;
import today.flux.module.implement.Movement.fly.HyperThonk;
import today.flux.module.implement.Movement.fly.Hypixel;
import today.flux.module.implement.Movement.fly.OldFloat;
import today.flux.module.implement.Movement.fly.Vanilla;
import today.flux.module.implement.Movement.fly.Watchdoge;
import today.flux.module.value.FloatValue;

public class Fly
extends Module {
    public static FloatValue speedVanilla = new FloatValue("Fly", "Speed (Vanilla)", 1.0f, 1.0f, 10.0f, 1.0f);

    public Fly() {
        Fly a;
        SubModule[] subModuleArray = new SubModule[7];
        subModuleArray[0] = new Vanilla();
        subModuleArray[1] = new Float();
        subModuleArray[2] = new Hypixel();
        subModuleArray[3] = new OldFloat();
        subModuleArray[4] = new Glide();
        subModuleArray[5] = new HyperThonk();
        subModuleArray[6] = new Watchdoge();
        super("Fly", Category.category3, true, subModuleArray);
    }
}


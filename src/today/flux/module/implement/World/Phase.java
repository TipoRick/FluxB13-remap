/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import today.flux.misc.Class1395;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.World.phase.Glitch;
import today.flux.module.implement.World.phase.HalfSkip;
import today.flux.module.implement.World.phase.Skip;

public class Phase
extends Module {
    public Phase() {
        Phase a;
        SubModule[] subModuleArray = new SubModule[4];
        subModuleArray[0] = new Skip();
        subModuleArray[1] = new HalfSkip();
        subModuleArray[2] = new Class1395();
        subModuleArray[3] = new Glitch();
        super("Phase", Category.category6, true, subModuleArray);
    }
}


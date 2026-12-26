/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import today.flux.event.Event365;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.longjump.Damage;
import today.flux.module.implement.Movement.longjump.Dev;
import today.flux.module.implement.Movement.longjump.Glide;
import today.flux.module.implement.Movement.longjump.Normal;
import today.flux.module.implement.Movement.longjump.Old;
import today.flux.module.implement.Movement.longjump.Test01;
import today.flux.module.value.BooleanValue;

public class LongJump
extends Module {
    public static BooleanValue autoToggle = new BooleanValue("LongJump", "Auto Toggle", false);

    @EventTarget
    public void onEvent365(Event365 event365) {
        LongJump a;
        LongJump longJump = this;
        LongJump longJump2 = a;
        longJump2.setDisplayName(this.getName() + " \u00a7f" + longJump2.getModeSetting().getValue());
    }

    public LongJump() {
        LongJump a;
        SubModule[] subModuleArray = new SubModule[6];
        subModuleArray[0] = new Normal();
        subModuleArray[1] = new Old();
        subModuleArray[2] = new Glide();
        subModuleArray[3] = new Damage();
        subModuleArray[4] = new Dev();
        subModuleArray[5] = new Test01();
        super("LongJump", Category.category3, true, subModuleArray);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class StorageESP
extends Module {
    public static BooleanValue chest = new BooleanValue("StorageESP", "Chest", true);
    public static BooleanValue enderchest = new BooleanValue("StorageESP", "EnderChest", true);

    public StorageESP() {
        super("StorageESP", Category.category5, false, new SubModule[0]);
        StorageESP a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.FloatValue;

public class EnchantEffect
extends Module {
    public static FloatValue green;
    public static FloatValue blue;
    public static FloatValue red;

    static {
        red = new FloatValue("EnchantEffect", "Red", 170.0f, 0.0f, 255.0f, 1.0f);
        green = new FloatValue("EnchantEffect", "Green", 0.0f, 0.0f, 255.0f, 1.0f);
        blue = new FloatValue("EnchantEffect", "Blue", 0.0f, 0.0f, 255.0f, 1.0f);
    }

    public EnchantEffect() {
        super("EnchantEffect", Category.category5, false, new SubModule[0]);
        EnchantEffect a;
    }
}


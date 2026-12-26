/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import net.minecraft.enchantment.EnchantmentHelper$1;

public class WorldRenderEvent
implements EnchantmentHelper$1 {
    private float floatValue;

    public WorldRenderEvent(float f) {
        WorldRenderEvent a;
        a.floatValue = f;
    }

    public float getFloatValue() {
        WorldRenderEvent a;
        return a.floatValue;
    }
}


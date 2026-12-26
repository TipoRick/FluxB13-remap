/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import net.minecraft.enchantment.EnchantmentHelper$1;

public class DrawTextEvent
implements EnchantmentHelper$1 {
    public String text;

    public DrawTextEvent(String string) {
        DrawTextEvent a;
        a.text = string;
    }
}


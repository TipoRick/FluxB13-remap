/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.client.particle.EntityFirework;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper$IModifier;
import net.minecraft.util.DamageSource;

public final class EnchantmentHelper$ModifierDamage
implements EnchantmentHelper$IModifier {
    public int damageModifier;
    public DamageSource source;

    private EnchantmentHelper$ModifierDamage() {
        EnchantmentHelper$ModifierDamage a;
    }

    @Override
    public void calculateModifier(Enchantment a, int a2) {
        EnchantmentHelper$ModifierDamage a3;
        a3.damageModifier += a.calcModifierDamage(a2, a3.source);
    }

    public EnchantmentHelper$ModifierDamage(EntityFirework a) {
        a2();
        EnchantmentHelper$ModifierDamage a2;
    }
}


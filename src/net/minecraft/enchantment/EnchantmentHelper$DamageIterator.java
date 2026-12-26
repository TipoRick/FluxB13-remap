/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.client.particle.EntityFirework;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper$IModifier;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public final class EnchantmentHelper$DamageIterator
implements EnchantmentHelper$IModifier {
    public EntityLivingBase user;
    public Entity target;

    public EnchantmentHelper$DamageIterator(EntityFirework a) {
        a2();
        EnchantmentHelper$DamageIterator a2;
    }

    private EnchantmentHelper$DamageIterator() {
        EnchantmentHelper$DamageIterator a;
    }

    @Override
    public void calculateModifier(Enchantment a, int a2) {
        EnchantmentHelper$DamageIterator a3;
        EnchantmentHelper$DamageIterator enchantmentHelper$DamageIterator = a3;
        a.onEntityDamaged(enchantmentHelper$DamageIterator.user, enchantmentHelper$DamageIterator.target, a2);
    }
}


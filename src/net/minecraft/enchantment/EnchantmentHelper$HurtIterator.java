/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.client.particle.EntityFirework;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper$IModifier;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public final class EnchantmentHelper$HurtIterator
implements EnchantmentHelper$IModifier {
    public Entity attacker;
    public EntityLivingBase user;

    private EnchantmentHelper$HurtIterator() {
        EnchantmentHelper$HurtIterator a;
    }

    public EnchantmentHelper$HurtIterator(EntityFirework a) {
        a2();
        EnchantmentHelper$HurtIterator a2;
    }

    @Override
    public void calculateModifier(Enchantment a, int a2) {
        EnchantmentHelper$HurtIterator a3;
        EnchantmentHelper$HurtIterator enchantmentHelper$HurtIterator = a3;
        a.onUserHurt(enchantmentHelper$HurtIterator.user, enchantmentHelper$HurtIterator.attacker, a2);
    }
}


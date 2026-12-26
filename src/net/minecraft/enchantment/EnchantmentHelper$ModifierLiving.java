/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.client.particle.EntityFirework;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper$IModifier;
import net.minecraft.entity.EnumCreatureAttribute;

public final class EnchantmentHelper$ModifierLiving
implements EnchantmentHelper$IModifier {
    public float livingModifier;
    public EnumCreatureAttribute entityLiving;

    @Override
    public void calculateModifier(Enchantment a, int a2) {
        EnchantmentHelper$ModifierLiving a3;
        a3.livingModifier += a.calcDamageByCreature(a2, a3.entityLiving);
    }

    public EnchantmentHelper$ModifierLiving(EntityFirework a) {
        a2();
        EnchantmentHelper$ModifierLiving a2;
    }

    private EnchantmentHelper$ModifierLiving() {
        EnchantmentHelper$ModifierLiving a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import net.minecraft.enchantment.EnchantmentHelper$1;
import net.minecraft.entity.EntityLivingBase;

public class Yaml$NodeIterable
implements EnchantmentHelper$1 {
    private EntityLivingBase entityLivingBase;

    public Yaml$NodeIterable(EntityLivingBase entityLivingBase) {
        Yaml$NodeIterable a;
        a.entityLivingBase = entityLivingBase;
    }

    public EntityLivingBase getEntityLivingBase() {
        Yaml$NodeIterable a;
        return a.entityLivingBase;
    }
}


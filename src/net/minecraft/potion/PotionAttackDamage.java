/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.potion;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class PotionAttackDamage
extends Potion {
    @Override
    public double getAttributeModifierAmount(int a, AttributeModifier a2) {
        PotionAttackDamage a3;
        if (a3.id == Potion.wither.id) {
            return -0.5f * (float)(a + 1);
        }
        return 1.3 * (double)(a + 1);
    }

    public PotionAttackDamage(int a, ResourceLocation a2, boolean a3, int a4) {
        super(a, a2, a3, a4);
        PotionAttackDamage a5;
    }
}


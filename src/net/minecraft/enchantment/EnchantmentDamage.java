/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

public class EnchantmentDamage
extends Enchantment {
    private static final int[] baseEnchantability;
    private static final int[] levelEnchantability;
    public final int damageType;
    private static final int[] thresholdEnchantability;
    private static final String[] protectionName;

    static {
        String[] stringArray = new String[3];
        stringArray[0] = "all";
        stringArray[1] = "undead";
        stringArray[2] = "arthropods";
        protectionName = stringArray;
        int[] nArray = new int[3];
        nArray[0] = 1;
        nArray[1] = 5;
        nArray[2] = 5;
        baseEnchantability = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 11;
        nArray2[1] = 8;
        nArray2[2] = 8;
        thresholdEnchantability = nArray2;
        int[] nArray3 = new int[3];
        nArray3[0] = 20;
        nArray3[1] = 20;
        nArray3[2] = 20;
        levelEnchantability = nArray3;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public float calcDamageByCreature(int a, EnumCreatureAttribute a2) {
        EnchantmentDamage a3;
        if (a3.damageType == 0) {
            return (float)a * 1.25f;
        }
        if (a3.damageType == 1 && a2 == EnumCreatureAttribute.ARTHROPOD) {
            return (float)a * 2.5f;
        }
        if (a3.damageType == 2 && a2 == EnumCreatureAttribute.UNDEAD) {
            return (float)a * 2.5f;
        }
        return 0.0f;
    }

    @Override
    public int getMinEnchantability(int a) {
        EnchantmentDamage a2;
        return baseEnchantability[a2.damageType] + (a - 1) * thresholdEnchantability[a2.damageType];
    }

    @Override
    public boolean canApplyTogether(Enchantment a) {
        if (!(a instanceof EnchantmentDamage)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EnchantmentDamage(int n, ResourceLocation resourceLocation, int n2, int n3) {
        super((int)a3, (ResourceLocation)a2, (int)a, EnumEnchantmentType.BOW);
        void a;
        void a2;
        void a3;
        EnchantmentDamage a4;
        a4.damageType = n3;
    }

    @Override
    public int getMaxEnchantability(int a) {
        EnchantmentDamage a2;
        return a2.getMinEnchantability(a) + levelEnchantability[a2.damageType];
    }

    @Override
    public String getName() {
        EnchantmentDamage a;
        return new StringBuilder().insert(0, "enchantment.damage.").append(protectionName[a.damageType]).toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEntityDamaged(EntityLivingBase a, Entity a2, int a3) {
        if (a2 instanceof EntityLivingBase) {
            EnchantmentDamage a4;
            EntityLivingBase a5 = (EntityLivingBase)a2;
            if (a4.damageType == 2 && a5.getCreatureAttribute() == EnumCreatureAttribute.UNDEAD) {
                void a6;
                int n = 20 + a.getRNG().nextInt(10 * a3);
                a5.onFinishedPotionEffect(new PotionEffect(Potion.field_180145_F.id, (int)a6, 3));
            }
        }
    }

    @Override
    public boolean canApply(ItemStack a) {
        EnchantmentDamage a2;
        if (a.getItem() instanceof ItemAxe) {
            return true;
        }
        return super.canApply(a);
    }
}


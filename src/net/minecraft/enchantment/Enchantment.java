/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import net.minecraft.enchantment.EnchantmentArrowDamage;
import net.minecraft.enchantment.EnchantmentArrowFire;
import net.minecraft.enchantment.EnchantmentArrowInfinite;
import net.minecraft.enchantment.EnchantmentArrowKnockback;
import net.minecraft.enchantment.EnchantmentDamage;
import net.minecraft.enchantment.EnchantmentDigging;
import net.minecraft.enchantment.EnchantmentDurability;
import net.minecraft.enchantment.EnchantmentFireAspect;
import net.minecraft.enchantment.EnchantmentFishingSpeed;
import net.minecraft.enchantment.EnchantmentKnockback;
import net.minecraft.enchantment.EnchantmentLootBonus;
import net.minecraft.enchantment.EnchantmentOxygen;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.enchantment.EnchantmentThorns;
import net.minecraft.enchantment.EnchantmentUntouching;
import net.minecraft.enchantment.EnchantmentWaterWalker;
import net.minecraft.enchantment.EnchantmentWaterWorker;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public abstract class Enchantment {
    public final int effectId;
    public static final Enchantment protection;
    public static final Enchantment fireProtection;
    public static final Enchantment featherFalling;
    private static final Map locationEnchantments;
    public static final Enchantment blastProtection;
    public static final Enchantment projectileProtection;
    public static final Enchantment respiration;
    public static final Enchantment aquaAffinity;
    public String name;
    public static final Enchantment thorns;
    public static final Enchantment depthStrider;
    public static final Enchantment sharpness;
    public static final Enchantment smite;
    public static final Enchantment baneOfArthropods;
    public static final Enchantment knockback;
    public static final Enchantment fireAspect;
    public static final Enchantment looting;
    private final int weight;
    public static final Enchantment efficiency;
    public static final Enchantment silkTouch;
    public static final Enchantment unbreaking;
    private static final Enchantment[] enchantmentsList;
    public static final Enchantment fortune;
    public static final Enchantment[] enchantmentsBookList;
    public EnumEnchantmentType type;
    public static final Enchantment power;
    public static final Enchantment punch;
    public static final Enchantment flame;
    public static final Enchantment infinity;
    public static final Enchantment luckOfTheSea;
    public static final Enchantment lure;

    public int getWeight() {
        return 1;
    }

    public float calcDamageByCreature(int a, EnumCreatureAttribute a2) {
        return 0.0f;
    }

    public void onEntityDamaged(EntityLivingBase a, Entity a2, int a3) {
    }

    public static Enchantment getEnchantmentByLocation(String a) {
        return (Enchantment)locationEnchantments.get(new ResourceLocation(a));
    }

    public String getName() {
        Enchantment a;
        return new StringBuilder().insert(0, "enchantment.").append(a.name).toString();
    }

    public void onUserHurt(EntityLivingBase a, Entity a2, int a3) {
    }

    public static Set func_181077_c() {
        return locationEnchantments.keySet();
    }

    public int getMinLevel() {
        Enchantment a;
        return a.weight;
    }

    static {
        int n;
        enchantmentsList = new Enchantment[256];
        locationEnchantments = Maps.newHashMap();
        lure = new EnchantmentProtection(0, new ResourceLocation("protection"), 10, 0);
        aquaAffinity = new EnchantmentProtection(1, new ResourceLocation("fire_protection"), 5, 1);
        power = new EnchantmentProtection(2, new ResourceLocation("feather_falling"), 5, 2);
        luckOfTheSea = new EnchantmentProtection(3, new ResourceLocation("blast_protection"), 2, 3);
        looting = new EnchantmentProtection(4, new ResourceLocation("projectile_protection"), 5, 4);
        protection = new EnchantmentOxygen(5, new ResourceLocation("respiration"), 2);
        silkTouch = new EnchantmentWaterWorker(6, new ResourceLocation("aqua_affinity"), 2);
        depthStrider = new EnchantmentThorns(7, new ResourceLocation("thorns"), 1);
        punch = new EnchantmentWaterWalker(8, new ResourceLocation("depth_strider"), 2);
        blastProtection = new EnchantmentDamage(16, new ResourceLocation("sharpness"), 10, 0);
        unbreaking = new EnchantmentDamage(17, new ResourceLocation("smite"), 5, 1);
        thorns = new EnchantmentDamage(18, new ResourceLocation("bane_of_arthropods"), 5, 2);
        infinity = new EnchantmentKnockback(19, new ResourceLocation("knockback"), 5);
        efficiency = new EnchantmentFireAspect(20, new ResourceLocation("fire_aspect"), 2);
        knockback = new EnchantmentLootBonus(21, new ResourceLocation("looting"), 2, EnumEnchantmentType.BOW);
        flame = new EnchantmentDigging(32, new ResourceLocation("efficiency"), 10);
        projectileProtection = new EnchantmentUntouching(33, new ResourceLocation("silk_touch"), 1);
        respiration = new EnchantmentDurability(34, new ResourceLocation("unbreaking"), 5);
        fireProtection = new EnchantmentLootBonus(35, new ResourceLocation("fortune"), 2, EnumEnchantmentType.BREAKABLE);
        fortune = new EnchantmentArrowDamage(48, new ResourceLocation("power"), 10);
        sharpness = new EnchantmentArrowKnockback(49, new ResourceLocation("punch"), 2);
        featherFalling = new EnchantmentArrowFire(50, new ResourceLocation("flame"), 2);
        smite = new EnchantmentArrowInfinite(51, new ResourceLocation("infinity"), 1);
        fireAspect = new EnchantmentLootBonus(61, new ResourceLocation("luck_of_the_sea"), 2, EnumEnchantmentType.ALL);
        baneOfArthropods = new EnchantmentFishingSpeed(62, new ResourceLocation("lure"), 2, EnumEnchantmentType.ALL);
        ArrayList a = Lists.newArrayList();
        Enchantment[] enchantmentArray = enchantmentsList;
        int n2 = enchantmentsList.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Enchantment a2 = enchantmentArray[n];
            if (a2 != null) {
                a.add(a2);
            }
            n3 = ++n;
        }
        ArrayList arrayList = a;
        enchantmentsBookList = arrayList.toArray(new Enchantment[arrayList.size()]);
    }

    public Enchantment setName(String a) {
        Enchantment a2;
        a2.name = a;
        return a2;
    }

    public int getMinEnchantability(int n) {
        return 1 + n * 10;
    }

    public static Enchantment getEnchantmentById(int a) {
        if (a >= 0 && a < enchantmentsList.length) {
            return enchantmentsList[a];
        }
        return null;
    }

    public int calcModifierDamage(int a, DamageSource a2) {
        return 0;
    }

    public int getMaxLevel() {
        return 1;
    }

    public boolean canApply(ItemStack a) {
        Enchantment a2;
        return a2.type.canEnchantItem(a.getItem());
    }

    public boolean canApplyTogether(Enchantment a) {
        Enchantment a2;
        if (a2 != a) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Enchantment(int n, ResourceLocation resourceLocation, int n2, EnumEnchantmentType enumEnchantmentType) {
        void a;
        void a2;
        void a3;
        Enchantment a4;
        Enchantment enchantment = a4;
        a4.effectId = a3;
        enchantment.weight = a2;
        enchantment.type = enumEnchantmentType;
        if (enchantmentsList[a3] != null) {
            throw new IllegalArgumentException("Duplicate enchantment id!");
        }
        Enchantment.enchantmentsList[a3] = a4;
        locationEnchantments.put(a, a4);
    }

    public int getMaxEnchantability(int a) {
        Enchantment a2;
        return a2.getMinEnchantability(a) + 5;
    }

    public String getTranslatedName(int a) {
        Enchantment a2;
        String a3 = StatCollector.translateToLocal(a2.getName());
        return new StringBuilder().insert(0, a3).append(" ").append(StatCollector.translateToLocal(new StringBuilder().insert(0, "enchantment.level.").append(a).toString())).toString();
    }
}


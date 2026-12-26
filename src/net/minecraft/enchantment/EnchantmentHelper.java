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
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper$DamageIterator;
import net.minecraft.enchantment.EnchantmentHelper$HurtIterator;
import net.minecraft.enchantment.EnchantmentHelper$IModifier;
import net.minecraft.enchantment.EnchantmentHelper$ModifierDamage;
import net.minecraft.enchantment.EnchantmentHelper$ModifierLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.WeightedRandom;

public class EnchantmentHelper {
    private static final EnchantmentHelper$ModifierLiving enchantmentModifierLiving;
    private static final Random enchantmentRand;
    private static final EnchantmentHelper$DamageIterator ENCHANTMENT_ITERATOR_DAMAGE;
    private static final EnchantmentHelper$ModifierDamage enchantmentModifierDamage;
    private static final EnchantmentHelper$HurtIterator ENCHANTMENT_ITERATOR_HURT;

    public static float func_152377_a(ItemStack a, EnumCreatureAttribute a2) {
        EnchantmentHelper.enchantmentModifierLiving.livingModifier = 0.0f;
        EnchantmentHelper.enchantmentModifierLiving.entityLiving = a2;
        EnchantmentHelper.applyEnchantmentModifier(enchantmentModifierLiving, a);
        return EnchantmentHelper.enchantmentModifierLiving.livingModifier;
    }

    public static ItemStack addRandomEnchantment(Random a, ItemStack a2, int a3) {
        List a4 = EnchantmentHelper.buildEnchantmentList(a, a2, a3);
        boolean a5 = a2.getItem() == Items.iron_axe;
        if (a5) {
            a2(Items.enchanted_book);
        }
        if (a4 != null) {
            for (EnchantmentData a6 : a4) {
                if (a5) {
                    Items.enchanted_book.addEnchantment(a2, a6);
                    continue;
                }
                EnchantmentData enchantmentData = a6;
                a2.addEnchantment(enchantmentData.enchantmentobj, enchantmentData.enchantmentLevel);
            }
        }
        return a2;
    }

    public static int getEnchantmentLevel(int a, ItemStack a2) {
        int a3;
        if (a2 == null) {
            return 0;
        }
        NBTTagList a4 = a2.getEnchantmentTagList();
        if (a4 == null) {
            return 0;
        }
        int n = a3 = 0;
        while (n < a4.getTagType()) {
            NBTTagList nBTTagList = a4;
            short a5 = nBTTagList.getCompoundTagAt(a3).getShort("id");
            short a6 = nBTTagList.getCompoundTagAt(a3).getShort("lvl");
            if (a5 == a) {
                return a6;
            }
            n = ++a3;
        }
        return 0;
    }

    public static int getKnockbackModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, a.getHeldItem());
    }

    public static List buildEnchantmentList(Random a, ItemStack a2, int a3) {
        EnchantmentData a4;
        int a5 = a2.getItem().getItemEnchantability();
        if (a5 <= 0) {
            return null;
        }
        a5 /= 2;
        a5 = 1 + a.nextInt((a5 >> 1) + 1) + a.nextInt((a5 >> 1) + 1);
        int a6 = a5 + a3;
        float a7 = (a.nextFloat() + a.nextFloat() - 1.0f) * 0.15f;
        int a8 = (int)((float)a6 * (1.0f + a7) + 0.5f);
        if (a8 < 1) {
            a8 = 1;
        }
        ArrayList a9 = null;
        Map a10 = EnchantmentHelper.mapEnchantmentData(a8, a2);
        if (a10 != null && !a10.isEmpty() && (a4 = (EnchantmentData)WeightedRandom.getRandomItem(a, a10.values())) != null) {
            a9 = Lists.newArrayList();
            Random random = a;
            a9.add(a4);
            int a11 = a8;
            while (true) {
                Object a12;
                if (random.nextInt(50) > a11) break;
                Iterator a13 = a10.keySet().iterator();
                while (a13.hasNext()) {
                    boolean bl;
                    block7: {
                        a12 = (Integer)a13.next();
                        boolean a14 = true;
                        Iterator iterator = a9.iterator();
                        while (iterator.hasNext()) {
                            if (((EnchantmentData)iterator.next()).enchantmentobj.canApplyTogether(Enchantment.getEnchantmentById((Integer)a12))) continue;
                            bl = a14 = false;
                            break block7;
                        }
                        bl = a14;
                    }
                    if (bl) continue;
                    a13.remove();
                }
                if (!a10.isEmpty()) {
                    a12 = (EnchantmentData)WeightedRandom.getRandomItem(a, a10.values());
                    a9.add(a12);
                }
                a11 >>= 1;
                random = a;
            }
        }
        return a9;
    }

    public static boolean getSilkTouchModifier(EntityLivingBase a) {
        if (EnchantmentHelper.getEnchantmentLevel(Enchantment.projectileProtection.effectId, a.getHeldItem()) > 0) {
            return true;
        }
        return false;
    }

    public static int calcItemStackEnchantability(Random a, int a2, int a3, ItemStack a4) {
        if (a4.getItem().getItemEnchantability() <= 0) {
            return 0;
        }
        if (a3 > 15) {
            a3 = 15;
        }
        int a5 = a.nextInt(8) + 1 + (a3 >> 1) + a.nextInt(a3 + 1);
        if (a2 == 0) {
            return Math.max(a5 / 3, 1);
        }
        if (a2 == 1) {
            return a5 * 2 / 3 + 1;
        }
        return Math.max(a5, a3 * 2);
    }

    public static int getEnchantmentModifierDamage(ItemStack[] a, DamageSource a2) {
        EnchantmentHelper.enchantmentModifierDamage.damageModifier = 0;
        EnchantmentHelper.enchantmentModifierDamage.source = a2;
        EnchantmentHelper.applyEnchantmentModifierArray(enchantmentModifierDamage, a);
        if (EnchantmentHelper.enchantmentModifierDamage.damageModifier > 25) {
            EnchantmentHelper.enchantmentModifierDamage.damageModifier = 25;
        } else if (EnchantmentHelper.enchantmentModifierDamage.damageModifier < 0) {
            EnchantmentHelper.enchantmentModifierDamage.damageModifier = 0;
        }
        return (EnchantmentHelper.enchantmentModifierDamage.damageModifier + 1 >> 1) + enchantmentRand.nextInt((EnchantmentHelper.enchantmentModifierDamage.damageModifier >> 1) + 1);
    }

    public static int getRespiration(Entity a) {
        return EnchantmentHelper.getMaxEnchantmentLevel(Enchantment.punch.effectId, a.getInventory());
    }

    public static Map mapEnchantmentData(int a, ItemStack a2) {
        int n;
        ItemStack itemStack = a2;
        Item a3 = itemStack.getItem();
        HashMap a4 = null;
        boolean a5 = itemStack.getItem() == Items.iron_axe;
        Enchantment[] enchantmentArray = Enchantment.enchantmentsBookList;
        int n2 = Enchantment.enchantmentsBookList.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Enchantment a6 = enchantmentArray[n];
            if (a6 != null && (a6.type.canEnchantItem(a3) || a5)) {
                int n4 = a6.getMaxLevel();
                while (n4 <= a6.getWeight()) {
                    int a7;
                    if (a >= a6.getMinEnchantability(a7) && a <= a6.getMaxEnchantability(a7)) {
                        if (a4 == null) {
                            a4 = Maps.newHashMap();
                        }
                        a4.put(a6.effectId, new EnchantmentData(a6, a7));
                    }
                    n4 = ++a7;
                }
            }
            n3 = ++n;
        }
        return a4;
    }

    public static int getMaxEnchantmentLevel(int a, ItemStack[] a2) {
        int n;
        if (a2 == null) {
            return 0;
        }
        int a3 = 0;
        ItemStack[] itemStackArray = a2;
        int n2 = a2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemStack a4 = itemStackArray[n];
            int a5 = EnchantmentHelper.getEnchantmentLevel(a, a4);
            if (a5 > a3) {
                a3 = a5;
            }
            n3 = ++n;
        }
        return a3;
    }

    public static int getFireAspectModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, a.getHeldItem());
    }

    private static void applyEnchantmentModifier(EnchantmentHelper$IModifier a, ItemStack a2) {
        NBTTagList a3;
        if (a2 != null && (a3 = a2.getEnchantmentTagList()) != null) {
            int a4;
            int n = a4 = 0;
            while (n < a3.getTagType()) {
                NBTTagList nBTTagList = a3;
                short a5 = nBTTagList.getCompoundTagAt(a4).getShort("id");
                short a6 = nBTTagList.getCompoundTagAt(a4).getShort("lvl");
                if (Enchantment.getEnchantmentById(a5) != null) {
                    a.calculateModifier(Enchantment.getEnchantmentById(a5), a6);
                }
                n = ++a4;
            }
        }
    }

    public static int getEfficiencyModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.knockback.effectId, a.getHeldItem());
    }

    public static int getFortuneModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.fireProtection.effectId, a.getHeldItem());
    }

    public static int getDepthStriderModifier(Entity a) {
        return EnchantmentHelper.getMaxEnchantmentLevel(Enchantment.protection.effectId, a.getInventory());
    }

    public static int getLuckOfSeaModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.fireAspect.effectId, a.getHeldItem());
    }

    public static void applyThornEnchantments(EntityLivingBase a, Entity a2) {
        EnchantmentHelper.ENCHANTMENT_ITERATOR_HURT.attacker = a2;
        EnchantmentHelper.ENCHANTMENT_ITERATOR_HURT.user = a;
        if (a != null) {
            EnchantmentHelper.applyEnchantmentModifierArray(ENCHANTMENT_ITERATOR_HURT, a.getInventory());
        }
        if (a2 instanceof EntityPlayer) {
            EnchantmentHelper.applyEnchantmentModifier(ENCHANTMENT_ITERATOR_HURT, a.getHeldItem());
        }
    }

    public static Map getEnchantments(ItemStack a) {
        NBTTagList a2;
        LinkedHashMap a3 = Maps.newLinkedHashMap();
        NBTTagList nBTTagList = a2 = a.getItem() == Items.enchanted_book ? Items.enchanted_book.getEnchantments(a) : a.getEnchantmentTagList();
        if (a2 != null) {
            int a4;
            int n = a4 = 0;
            while (n < a2.getTagType()) {
                NBTTagList nBTTagList2 = a2;
                short a5 = nBTTagList2.getCompoundTagAt(a4).getShort("id");
                short a6 = nBTTagList2.getCompoundTagAt(a4).getShort("lvl");
                a3.put(Integer.valueOf(a5), Integer.valueOf(a6));
                n = ++a4;
            }
        }
        return a3;
    }

    public static boolean getAquaAffinityModifier(EntityLivingBase a) {
        if (EnchantmentHelper.getMaxEnchantmentLevel(Enchantment.silkTouch.effectId, a.getInventory()) > 0) {
            return true;
        }
        return false;
    }

    public static ItemStack getEnchantedItem(Enchantment a, EntityLivingBase a2) {
        int n;
        ItemStack[] itemStackArray = a2.getInventory();
        int n2 = itemStackArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemStack a3 = itemStackArray[n];
            if (a3 != null && EnchantmentHelper.getEnchantmentLevel(a.effectId, a3) > 0) {
                return a3;
            }
            n3 = ++n;
        }
        return null;
    }

    static {
        enchantmentRand = new Random();
        enchantmentModifierDamage = new EnchantmentHelper$ModifierDamage(null);
        enchantmentModifierLiving = new EnchantmentHelper$ModifierLiving(null);
        ENCHANTMENT_ITERATOR_HURT = new EnchantmentHelper$HurtIterator(null);
        ENCHANTMENT_ITERATOR_DAMAGE = new EnchantmentHelper$DamageIterator(null);
    }

    public EnchantmentHelper() {
        EnchantmentHelper a;
    }

    /*
     * WARNING - void declaration
     */
    private static void applyEnchantmentModifierArray(EnchantmentHelper$IModifier a, ItemStack[] a2) {
        int n;
        ItemStack[] itemStackArray = a2;
        int n2 = a2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a3;
            ItemStack itemStack = itemStackArray[n];
            EnchantmentHelper.applyEnchantmentModifier(a, (ItemStack)a3);
            n3 = ++n;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void setEnchantments(Map a, ItemStack a2) {
        NBTTagList a3 = new NBTTagList();
        Iterator a4 = a.keySet().iterator();
        while (a4.hasNext()) {
            void a5;
            int a6 = (Integer)a4.next();
            Enchantment a7 = Enchantment.getEnchantmentById(a6);
            if (a7 == null) continue;
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            void v0 = a5;
            v0.setShort("id", (short)a6);
            v0.setShort("lvl", (short)((Integer)a.get(a6)).intValue());
            a3.appendTag((NBTBase)a5);
            if (a2.getItem() != Items.enchanted_book) continue;
            Items.enchanted_book.addEnchantment(a2, new EnchantmentData(a7, (Integer)a.get(a6)));
        }
        if (a3.getTagType() > 0) {
            if (a2.getItem() != Items.enchanted_book) {
                a2.setTagInfo("ench", a3);
                return;
            }
        } else if (a2.isItemEnchantable()) {
            a2.getTagCompound().removeTag("ench");
        }
    }

    public static int getLureModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.baneOfArthropods.effectId, a.getHeldItem());
    }

    public static int getLootingModifier(EntityLivingBase a) {
        return EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, a.getHeldItem());
    }

    public static void applyArthropodEnchantments(EntityLivingBase a, Entity a2) {
        EnchantmentHelper.ENCHANTMENT_ITERATOR_DAMAGE.user = a;
        EnchantmentHelper.ENCHANTMENT_ITERATOR_DAMAGE.target = a2;
        if (a != null) {
            EnchantmentHelper.applyEnchantmentModifierArray(ENCHANTMENT_ITERATOR_DAMAGE, a.getInventory());
        }
        if (a instanceof EntityPlayer) {
            EnchantmentHelper.applyEnchantmentModifier(ENCHANTMENT_ITERATOR_DAMAGE, a.getHeldItem());
        }
    }
}


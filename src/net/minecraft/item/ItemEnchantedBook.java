/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.WeightedRandomChestContent;

public class ItemEnchantedBook
extends Item {
    @Override
    public boolean hasEffect(ItemStack a) {
        return true;
    }

    public WeightedRandomChestContent getRandom(Random a, int a2, int a3, int a4) {
        ItemStack a5 = new ItemStack(Items.iron_axe, 1, 0);
        EnchantmentHelper.addRandomEnchantment(a, a5, 30);
        return new WeightedRandomChestContent(a5, a2, a3, a4);
    }

    public void getAll(Enchantment a, List a2) {
        int a3;
        int n = a3 = a.getMaxLevel();
        while (n <= a.getWeight()) {
            ItemEnchantedBook a4;
            a2.add(a4.getEnchantedItemStack(new EnchantmentData(a, a3++)));
            n = a3;
        }
    }

    public void addEnchantment(ItemStack a, EnchantmentData a2) {
        boolean bl;
        NBTTagList a3;
        block5: {
            int a4;
            ItemEnchantedBook a5;
            a3 = a5.getEnchantments(a);
            boolean a6 = true;
            int n = a4 = 0;
            while (n < a3.getTagType()) {
                NBTTagCompound a7 = a3.getCompoundTagAt(a4);
                if (a7.getShort("id") == a2.enchantmentobj.effectId) {
                    if (a7.getShort("lvl") < a2.enchantmentLevel) {
                        a7.setShort("lvl", (short)a2.enchantmentLevel);
                    }
                    bl = a6 = false;
                    break block5;
                }
                n = ++a4;
            }
            bl = a6;
        }
        if (bl) {
            NBTTagCompound a4;
            NBTTagCompound nBTTagCompound = a4 = new NBTTagCompound();
            nBTTagCompound.setShort("id", (short)a2.enchantmentobj.effectId);
            nBTTagCompound.setShort("lvl", (short)a2.enchantmentLevel);
            a3.appendTag(nBTTagCompound);
        }
        if (!a.isItemEnchantable()) {
            a.readFromNBT(new NBTTagCompound());
        }
        a.getTagCompound().setTag("StoredEnchantments", a3);
    }

    public ItemEnchantedBook() {
        ItemEnchantedBook a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addInformation(ItemStack itemStack, EntityPlayer entityPlayer, List list, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        ItemEnchantedBook a5;
        ItemEnchantedBook itemEnchantedBook = a5;
        super.addInformation((ItemStack)a4, (EntityPlayer)a3, (List)a2, (boolean)a);
        NBTTagList a6 = itemEnchantedBook.getEnchantments(itemStack);
        if (a6 != null) {
            int a7;
            int n = a7 = 0;
            while (n < a6.getTagType()) {
                NBTTagList nBTTagList = a6;
                short a8 = nBTTagList.getCompoundTagAt(a7).getShort("id");
                short a9 = nBTTagList.getCompoundTagAt(a7).getShort("lvl");
                if (Enchantment.getEnchantmentById(a8) != null) {
                    a2.add(Enchantment.getEnchantmentById(a8).getTranslatedName(a9));
                }
                n = ++a7;
            }
        }
    }

    @Override
    public EnumRarity getRarity(ItemStack a) {
        ItemEnchantedBook a2;
        if (a2.getEnchantments(a).getTagType() > 0) {
            return EnumRarity.COMMON;
        }
        return super.getRarity(a);
    }

    public NBTTagList getEnchantments(ItemStack a) {
        NBTTagCompound a2 = a.getTagCompound();
        if (a2 != null) {
            if (a2.hasKey("StoredEnchantments", 9)) {
                return (NBTTagList)a2.getTag("StoredEnchantments");
            }
        }
        return new NBTTagList();
    }

    @Override
    public boolean isItemTool(ItemStack a) {
        return false;
    }

    public WeightedRandomChestContent getRandom(Random a) {
        ItemEnchantedBook a2;
        return a2.getRandom(a, 1, 1, 1);
    }

    public ItemStack getEnchantedItemStack(EnchantmentData a) {
        ItemStack a2;
        ItemEnchantedBook a3;
        ItemStack itemStack;
        itemStack.setItem(a3);
        ItemStack itemStack2 = a2 = itemStack;
        a3.addEnchantment(itemStack2, a);
        return itemStack2;
    }
}


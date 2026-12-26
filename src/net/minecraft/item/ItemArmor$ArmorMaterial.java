/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;

public final class ItemArmor$ArmorMaterial
extends Enum {
    private final int maxDamageFactor;
    private final String name;
    public static final /* enum */ ItemArmor$ArmorMaterial LEATHER;
    public static final /* enum */ ItemArmor$ArmorMaterial CHAIN;
    private final int enchantability;
    public static final /* enum */ ItemArmor$ArmorMaterial IRON;
    public static final /* enum */ ItemArmor$ArmorMaterial GOLD;
    public static final /* enum */ ItemArmor$ArmorMaterial DIAMOND;
    private static final ItemArmor$ArmorMaterial[] $VALUES;
    private final int[] damageReductionAmountArray;

    public int getDurability(int a) {
        ItemArmor$ArmorMaterial a2;
        return ItemArmor.access$000()[a] * a2.enchantability;
    }

    public int getEnchantability() {
        ItemArmor$ArmorMaterial a;
        return a.maxDamageFactor;
    }

    public static ItemArmor$ArmorMaterial valueOf(String a) {
        return Enum.valueOf(ItemArmor$ArmorMaterial.class, a);
    }

    public Item getRepairItem() {
        ItemArmor$ArmorMaterial a;
        if (a == IRON) {
            return Items.nether_star;
        }
        if (a == DIAMOND) {
            return Items.magma_cream;
        }
        if (a == CHAIN) {
            return Items.record_13;
        }
        if (a == GOLD) {
            return Items.magma_cream;
        }
        if (a == LEATHER) {
            return Items.blaze_powder;
        }
        return null;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ItemArmor$ArmorMaterial(int[] nArray, int n) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        ItemArmor$ArmorMaterial a4;
        ItemArmor$ArmorMaterial itemArmor$ArmorMaterial = a4;
        ItemArmor$ArmorMaterial itemArmor$ArmorMaterial2 = a4;
        itemArmor$ArmorMaterial2.name = a3;
        itemArmor$ArmorMaterial2.enchantability = a2;
        itemArmor$ArmorMaterial.damageReductionAmountArray = a;
        itemArmor$ArmorMaterial.maxDamageFactor = var6_4;
    }

    public String getName() {
        ItemArmor$ArmorMaterial a;
        return a.name;
    }

    public static ItemArmor$ArmorMaterial[] values() {
        return (ItemArmor$ArmorMaterial[])$VALUES.clone();
    }

    public int getDamageReductionAmount(int a) {
        ItemArmor$ArmorMaterial a2;
        return a2.damageReductionAmountArray[a];
    }

    static {
        int[] nArray = new int[4];
        nArray[0] = 1;
        nArray[1] = 3;
        nArray[2] = 2;
        nArray[3] = 1;
        IRON = new ItemArmor$ArmorMaterial("LEATHER", 0, "leather", 5, nArray, 15);
        int[] nArray2 = new int[4];
        nArray2[0] = 2;
        nArray2[1] = 5;
        nArray2[2] = 4;
        nArray2[3] = 1;
        DIAMOND = new ItemArmor$ArmorMaterial("CHAIN", 1, "chainmail", 15, nArray2, 12);
        int[] nArray3 = new int[4];
        nArray3[0] = 2;
        nArray3[1] = 6;
        nArray3[2] = 5;
        nArray3[3] = 2;
        GOLD = new ItemArmor$ArmorMaterial("IRON", 2, "iron", 15, nArray3, 9);
        int[] nArray4 = new int[4];
        nArray4[0] = 2;
        nArray4[1] = 5;
        nArray4[2] = 3;
        nArray4[3] = 1;
        CHAIN = new ItemArmor$ArmorMaterial("GOLD", 3, "gold", 7, nArray4, 25);
        int[] nArray5 = new int[4];
        nArray5[0] = 3;
        nArray5[1] = 8;
        nArray5[2] = 6;
        nArray5[3] = 3;
        LEATHER = new ItemArmor$ArmorMaterial("DIAMOND", 4, "diamond", 33, nArray5, 10);
        ItemArmor$ArmorMaterial[] itemArmor$ArmorMaterialArray = new ItemArmor$ArmorMaterial[5];
        itemArmor$ArmorMaterialArray[0] = IRON;
        itemArmor$ArmorMaterialArray[1] = DIAMOND;
        itemArmor$ArmorMaterialArray[2] = GOLD;
        itemArmor$ArmorMaterialArray[3] = CHAIN;
        itemArmor$ArmorMaterialArray[4] = LEATHER;
        $VALUES = itemArmor$ArmorMaterialArray;
    }
}


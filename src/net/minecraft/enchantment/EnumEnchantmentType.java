/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.enchantment;

import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;

public final class EnumEnchantmentType
extends Enum {
    public static final /* enum */ EnumEnchantmentType ALL;
    public static final /* enum */ EnumEnchantmentType ARMOR;
    public static final /* enum */ EnumEnchantmentType ARMOR_FEET;
    public static final /* enum */ EnumEnchantmentType ARMOR_LEGS;
    public static final /* enum */ EnumEnchantmentType ARMOR_TORSO;
    public static final /* enum */ EnumEnchantmentType ARMOR_HEAD;
    public static final /* enum */ EnumEnchantmentType WEAPON;
    public static final /* enum */ EnumEnchantmentType DIGGER;
    public static final /* enum */ EnumEnchantmentType FISHING_ROD;
    public static final /* enum */ EnumEnchantmentType BREAKABLE;
    public static final /* enum */ EnumEnchantmentType BOW;
    private static final EnumEnchantmentType[] $VALUES;

    static {
        ARMOR_FEET = new EnumEnchantmentType("ALL", 0);
        FISHING_ROD = new EnumEnchantmentType("ARMOR", 1);
        ARMOR_TORSO = new EnumEnchantmentType("ARMOR_FEET", 2);
        ARMOR = new EnumEnchantmentType("ARMOR_LEGS", 3);
        ARMOR_LEGS = new EnumEnchantmentType("ARMOR_TORSO", 4);
        DIGGER = new EnumEnchantmentType("ARMOR_HEAD", 5);
        BOW = new EnumEnchantmentType("WEAPON", 6);
        BREAKABLE = new EnumEnchantmentType("DIGGER", 7);
        ALL = new EnumEnchantmentType("FISHING_ROD", 8);
        ARMOR_HEAD = new EnumEnchantmentType("BREAKABLE", 9);
        WEAPON = new EnumEnchantmentType("BOW", 10);
        EnumEnchantmentType[] enumEnchantmentTypeArray = new EnumEnchantmentType[11];
        enumEnchantmentTypeArray[0] = ARMOR_FEET;
        enumEnchantmentTypeArray[1] = FISHING_ROD;
        enumEnchantmentTypeArray[2] = ARMOR_TORSO;
        enumEnchantmentTypeArray[3] = ARMOR;
        enumEnchantmentTypeArray[4] = ARMOR_LEGS;
        enumEnchantmentTypeArray[5] = DIGGER;
        enumEnchantmentTypeArray[6] = BOW;
        enumEnchantmentTypeArray[7] = BREAKABLE;
        enumEnchantmentTypeArray[8] = ALL;
        enumEnchantmentTypeArray[9] = ARMOR_HEAD;
        enumEnchantmentTypeArray[10] = WEAPON;
        $VALUES = enumEnchantmentTypeArray;
    }

    public static EnumEnchantmentType valueOf(String a) {
        return Enum.valueOf(EnumEnchantmentType.class, a);
    }

    public static EnumEnchantmentType[] values() {
        return (EnumEnchantmentType[])$VALUES.clone();
    }

    public boolean canEnchantItem(Item a) {
        EnumEnchantmentType a2;
        if (a2 == ARMOR_FEET) {
            return true;
        }
        if (a2 == ARMOR_HEAD && a.isFull3D()) {
            return true;
        }
        if (a instanceof ItemArmor) {
            if (a2 == FISHING_ROD) {
                return true;
            }
            ItemArmor a3 = (ItemArmor)a;
            if (a3.renderIndex == 0) {
                if (a2 == DIGGER) {
                    return true;
                }
                return false;
            }
            if (a3.renderIndex == 2) {
                if (a2 == ARMOR) {
                    return true;
                }
                return false;
            }
            if (a3.renderIndex == 1) {
                if (a2 == ARMOR_LEGS) {
                    return true;
                }
                return false;
            }
            if (a3.renderIndex == 3) {
                if (a2 == ARMOR_TORSO) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (a instanceof ItemSword) {
            if (a2 == BOW) {
                return true;
            }
            return false;
        }
        if (a instanceof ItemTool) {
            if (a2 == BREAKABLE) {
                return true;
            }
            return false;
        }
        if (a instanceof ItemBow) {
            if (a2 == WEAPON) {
                return true;
            }
            return false;
        }
        if (a instanceof ItemFishingRod) {
            if (a2 == ALL) {
                return true;
            }
            return false;
        }
        return false;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumEnchantmentType() {
        void var2_-1;
        void var1_-1;
        EnumEnchantmentType a;
    }
}


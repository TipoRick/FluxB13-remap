/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor$1;
import net.minecraft.item.ItemArmor$ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemArmor
extends Item {
    private static final int[] maxDamageArray;
    public final int armorType;
    public final int damageReduceAmount;
    public static final String[] EMPTY_SLOT_NAMES;
    private static final IBehaviorDispenseItem dispenserBehavior;
    private final ItemArmor$ArmorMaterial material;
    public final int renderIndex;

    @Override
    public int getItemEnchantability() {
        ItemArmor a;
        return a.material.getEnchantability();
    }

    @Override
    public boolean getIsRepairable(ItemStack a, ItemStack a2) {
        ItemArmor a3;
        if (a3.material.getRepairItem() == a2.getItem()) {
            return true;
        }
        return super.getIsRepairable(a, a2);
    }

    public void setColor(ItemStack a, int a2) {
        ItemArmor a3;
        if (a3.material != ItemArmor$ArmorMaterial.IRON) {
            throw new UnsupportedOperationException("Can't dye non-leather!");
        }
        NBTTagCompound a4 = a.getTagCompound();
        if (a4 == null) {
            a4 = new NBTTagCompound();
            a.readFromNBT(a4);
        }
        NBTTagCompound nBTTagCompound = a4;
        NBTTagCompound a5 = nBTTagCompound.getCompoundTag("display");
        if (!nBTTagCompound.hasKey("display", 10)) {
            a4.setTag("display", a5);
        }
        a5.setInteger("color", a2);
    }

    public int getColor(ItemStack a) {
        NBTTagCompound a2;
        ItemArmor a3;
        if (a3.material != ItemArmor$ArmorMaterial.IRON) {
            return -1;
        }
        NBTTagCompound a4 = a.getTagCompound();
        if (a4 != null && (a2 = a4.getCompoundTag("display")) != null) {
            if (a2.hasKey("color", 3)) {
                return a2.getInteger("color");
            }
        }
        return 10511680;
    }

    static {
        int[] nArray = new int[4];
        nArray[0] = 11;
        nArray[1] = 16;
        nArray[2] = 15;
        nArray[3] = 13;
        maxDamageArray = nArray;
        String[] stringArray = new String[4];
        stringArray[0] = "minecraft:items/empty_armor_slot_helmet";
        stringArray[1] = "minecraft:items/empty_armor_slot_chestplate";
        stringArray[2] = "minecraft:items/empty_armor_slot_leggings";
        stringArray[3] = "minecraft:items/empty_armor_slot_boots";
        EMPTY_SLOT_NAMES = stringArray;
        dispenserBehavior = new ItemArmor$1();
    }

    public void removeColor(ItemStack a) {
        NBTTagCompound a2;
        NBTTagCompound a3;
        ItemArmor a4;
        if (a4.material == ItemArmor$ArmorMaterial.IRON && (a3 = a.getTagCompound()) != null && (a2 = a3.getCompoundTag("display")).hasKey("color")) {
            a2.removeTag("color");
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer entityPlayer) {
        void a;
        int a2 = EntityLiving.getArmorPosition((ItemStack)a) - 1;
        if (entityPlayer.getEquipmentInSlot(a2) == null) {
            void a3;
            a3.setCurrentItemOrArmor(a2, a.copy());
            a.itemDamage = 0;
        }
        return a;
    }

    public boolean hasColor(ItemStack a) {
        ItemArmor a2;
        if (a2.material != ItemArmor$ArmorMaterial.IRON) {
            return false;
        }
        if (!a.isItemEnchantable()) {
            return false;
        }
        if (!a.getTagCompound().hasKey("display", 10)) {
            return false;
        }
        return a.getTagCompound().getCompoundTag("display").hasKey("color", 3);
    }

    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        ItemArmor a3;
        if (a2 > 0) {
            return 0xFFFFFF;
        }
        int a4 = a3.getColor(a);
        if (a4 < 0) {
            a4 = 0xFFFFFF;
        }
        return a4;
    }

    public static int[] access$000() {
        return maxDamageArray;
    }

    public ItemArmor$ArmorMaterial getArmorMaterial() {
        ItemArmor a;
        return a.material;
    }

    /*
     * WARNING - void declaration
     */
    public ItemArmor(ItemArmor$ArmorMaterial itemArmor$ArmorMaterial, int n, int n2) {
        void a;
        void a2;
        void a3;
        ItemArmor a4;
        ItemArmor itemArmor = a4;
        a4.material = a3;
        itemArmor.renderIndex = a2;
        itemArmor.armorType = a;
        a4.damageReduceAmount = a3.getDamageReductionAmount((int)a2);
        a4.setMaxDamage(itemArmor$ArmorMaterial.getDurability((int)a2));
        a4.maxStackSize = 1;
        a4.setCreativeTab(CreativeTabs.tabTransport);
        BlockDispenser.dispenseBehaviorRegistry.putObject(a4, dispenserBehavior);
    }
}


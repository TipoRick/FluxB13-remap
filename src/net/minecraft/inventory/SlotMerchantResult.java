/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.village.MerchantRecipe;

public class SlotMerchantResult
extends Slot {
    private final IMerchant theMerchant;
    private int field_75231_g;
    private EntityPlayer thePlayer;
    private final InventoryMerchant theMerchantInventory;

    @Override
    public ItemStack decrStackSize(int a) {
        SlotMerchantResult a2;
        if (a2.getHasStack()) {
            a2.field_75231_g += Math.min(a, a2.getStack().itemDamage);
        }
        return super.decrStackSize(a);
    }

    /*
     * WARNING - void declaration
     */
    public SlotMerchantResult(EntityPlayer entityPlayer, IMerchant iMerchant, InventoryMerchant inventoryMerchant, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        SlotMerchantResult a7;
        SlotMerchantResult slotMerchantResult = a7;
        super((IInventory)a6, (int)a5, (int)a4, (int)a3);
        a7.thePlayer = a2;
        slotMerchantResult.theMerchant = a;
        slotMerchantResult.theMerchantInventory = inventoryMerchant;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onCrafting(ItemStack itemStack, int n) {
        void a;
        SlotMerchantResult a2;
        SlotMerchantResult slotMerchantResult = a2;
        slotMerchantResult.field_75231_g += a;
        slotMerchantResult.onCrafting(itemStack);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onCrafting(ItemStack itemStack) {
        void a;
        SlotMerchantResult a2;
        SlotMerchantResult slotMerchantResult = a2;
        a.onPlayerStoppedUsing(a2.thePlayer.worldObj, slotMerchantResult.thePlayer, slotMerchantResult.field_75231_g);
        a2.field_75231_g = 0;
    }

    @Override
    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        SlotMerchantResult a3;
        SlotMerchantResult slotMerchantResult = a3;
        slotMerchantResult.onCrafting(a2);
        MerchantRecipe a4 = slotMerchantResult.theMerchantInventory.getCurrentRecipe();
        if (a4 != null) {
            SlotMerchantResult slotMerchantResult2 = a3;
            ItemStack a5 = slotMerchantResult2.theMerchantInventory.removeStackFromSlot(0);
            ItemStack a6 = slotMerchantResult2.theMerchantInventory.removeStackFromSlot(1);
            if (slotMerchantResult2.doTrade(a4, a5, a6) || a3.doTrade(a4, a6, a5)) {
                a3.theMerchant.useRecipe(a4);
                a.triggerAchievement(StatList.distanceByHorseStat);
                if (a5 != null && a5.itemDamage <= 0) {
                    a5 = null;
                }
                if (a6 != null && a6.itemDamage <= 0) {
                    a6 = null;
                }
                SlotMerchantResult slotMerchantResult3 = a3;
                slotMerchantResult3.theMerchantInventory.setInventorySlotContents(0, a5);
                slotMerchantResult3.theMerchantInventory.setInventorySlotContents(1, a6);
            }
        }
    }

    private boolean doTrade(MerchantRecipe a, ItemStack a2, ItemStack a3) {
        MerchantRecipe merchantRecipe = a;
        ItemStack a4 = merchantRecipe.getItemToSell();
        ItemStack a5 = merchantRecipe.getSecondItemToBuy();
        if (a2 != null && a2.getItem() == a4.getItem()) {
            if (a5 != null && a3 != null && a5.getItem() == a3.getItem()) {
                a2.itemDamage -= a4.itemDamage;
                a3.itemDamage -= a5.itemDamage;
                return true;
            }
            if (a5 == null && a3 == null) {
                a2.itemDamage -= a4.itemDamage;
                return true;
            }
        }
        return false;
    }
}


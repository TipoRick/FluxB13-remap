/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Item$ToolMaterial;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.stats.AchievementList;

public class SlotCrafting
extends Slot {
    private final InventoryCrafting craftMatrix;
    private int amountCrafted;
    private final EntityPlayer thePlayer;

    /*
     * WARNING - void declaration
     */
    @Override
    public void onCrafting(ItemStack itemStack, int n) {
        void a;
        SlotCrafting a2;
        SlotCrafting slotCrafting = a2;
        slotCrafting.amountCrafted += a;
        slotCrafting.onCrafting(itemStack);
    }

    @Override
    public ItemStack decrStackSize(int a) {
        SlotCrafting a2;
        if (a2.getHasStack()) {
            a2.amountCrafted += Math.min(a, a2.getStack().itemDamage);
        }
        return super.decrStackSize(a);
    }

    /*
     * WARNING - void declaration
     */
    public SlotCrafting(EntityPlayer entityPlayer, InventoryCrafting inventoryCrafting, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        SlotCrafting a6;
        SlotCrafting slotCrafting = a6;
        super((IInventory)a5, (int)a4, (int)a3, (int)a2);
        slotCrafting.thePlayer = a;
        slotCrafting.craftMatrix = inventoryCrafting;
    }

    @Override
    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        int a3;
        SlotCrafting a4;
        a4.onCrafting(a2);
        ItemStack[] a5 = CraftingManager.getInstance().func_180303_b(a4.craftMatrix, a.worldObj);
        int n = a3 = 0;
        while (n < a5.length) {
            ItemStack a6 = a4.craftMatrix.getStackInSlot(a3);
            ItemStack a7 = a5[a3];
            if (a6 != null) {
                a4.craftMatrix.decrStackSize(a3, 1);
            }
            if (a7 != null) {
                if (a4.craftMatrix.getStackInSlot(a3) == null) {
                    a4.craftMatrix.setInventorySlotContents(a3, a7);
                } else if (!a4.thePlayer.inventory.addItemStackToInventory(a7)) {
                    a4.thePlayer.dropPlayerItemWithRandomChoice(a7, false);
                }
            }
            n = ++a3;
        }
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        return false;
    }

    @Override
    public void onCrafting(ItemStack a) {
        SlotCrafting a2;
        if (a2.amountCrafted > 0) {
            SlotCrafting slotCrafting = a2;
            a.onPlayerStoppedUsing(a2.thePlayer.worldObj, slotCrafting.thePlayer, slotCrafting.amountCrafted);
        }
        a2.amountCrafted = 0;
        if (a.getItem() == Item.getItemFromBlock(Blocks.acacia_fence_gate)) {
            a2.thePlayer.triggerAchievement(AchievementList.spawnWither);
        }
        if (a.getItem() instanceof ItemPickaxe) {
            a2.thePlayer.triggerAchievement(AchievementList.killEnemy);
        }
        if (a.getItem() == Item.getItemFromBlock(Blocks.standing_sign)) {
            a2.thePlayer.triggerAchievement(AchievementList.buildHoe);
        }
        if (a.getItem() instanceof ItemHoe) {
            a2.thePlayer.triggerAchievement(AchievementList.killCow);
        }
        if (a.getItem() == Items.record_chirp) {
            a2.thePlayer.triggerAchievement(AchievementList.buildPickaxe);
        }
        if (a.getItem() == Items.ghast_tear) {
            a2.thePlayer.triggerAchievement(AchievementList.overkill);
        }
        if (a.getItem() instanceof ItemPickaxe && ((ItemPickaxe)a.getItem()).getToolMaterial() != Item$ToolMaterial.WOOD) {
            a2.thePlayer.triggerAchievement(AchievementList.cookFish);
        }
        if (a.getItem() instanceof ItemSword) {
            a2.thePlayer.triggerAchievement(AchievementList.makeBread);
        }
        if (a.getItem() == Item.getItemFromBlock(Blocks.stone_stairs)) {
            a2.thePlayer.triggerAchievement(AchievementList.buildFurnace);
        }
        if (a.getItem() == Item.getItemFromBlock(Blocks.wall_banner)) {
            a2.thePlayer.triggerAchievement(AchievementList.theEnd2);
        }
        if (a.getItem() == Items.rabbit) {
            if (a.getMetadata() == 1) {
                a2.thePlayer.triggerAchievement(AchievementList.breedCow);
            }
        }
    }
}


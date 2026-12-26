/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.AchievementList;

public class ContainerBrewingStand$Potion
extends Slot {
    private EntityPlayer player;

    public static boolean isItemValid(ItemStack a) {
        if (a != null && (a.getItem() == Items.potionitem || a.getItem() == Items.reeds)) {
            return true;
        }
        return false;
    }

    public boolean canHoldPotion(ItemStack a) {
        return ContainerBrewingStand$Potion.isItemValid(a);
    }

    @Override
    public int getSlotStackLimit() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerBrewingStand$Potion(EntityPlayer entityPlayer, IInventory iInventory, int n, int n2, int n3) {
        super((IInventory)a4, (int)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        ContainerBrewingStand$Potion a5;
        a5.player = entityPlayer;
    }

    @Override
    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        ContainerBrewingStand$Potion a3;
        if (a2.getItem() == Items.potionitem && a2.getMetadata() > 0) {
            a3.player.triggerAchievement(AchievementList.exploreAllBiomes);
        }
        super.onPickupFromSlot(a, a2);
    }
}


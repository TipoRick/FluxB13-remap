/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemFishingRod
extends Item {
    @Override
    public boolean isFull3D() {
        return true;
    }

    @Override
    public boolean shouldRotateAroundWhenRendering() {
        return true;
    }

    public ItemFishingRod() {
        ItemFishingRod a;
        ItemFishingRod itemFishingRod = a;
        itemFishingRod.setMaxDamage(64);
        a.setMaxStackSize(1);
        a.setCreativeTab(CreativeTabs.tabAllSearch);
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemFishingRod a4;
        if (a3.fishEntity != null) {
            ItemStack itemStack = a;
            itemStack.damageItem(a3.fishEntity.handleHookRetraction(), a3);
            a3.setBeenAttacked();
            return itemStack;
        }
        World world = a2;
        world.playSoundAtEntity(a3, "random.bow", 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
        if (!world.scheduledUpdatesAreImmediate) {
            World world2 = a2;
            World world3 = a2;
            world3.spawnEntityInWorld(new EntityFishHook(world3, a3));
        }
        EntityPlayer entityPlayer = a3;
        entityPlayer.setBeenAttacked();
        entityPlayer.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return a;
    }

    @Override
    public boolean isItemTool(ItemStack a) {
        ItemFishingRod a2;
        return super.isItemTool(a);
    }
}


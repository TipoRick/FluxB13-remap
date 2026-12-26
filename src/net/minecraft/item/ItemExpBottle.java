/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemExpBottle
extends Item {
    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemExpBottle a4;
        if (!a3.capabilities.isCreativeMode) {
            --a.itemDamage;
        }
        World world = a2;
        world.playSoundAtEntity(a3, "random.bow", 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
        if (!world.scheduledUpdatesAreImmediate) {
            World world2 = a2;
            World world3 = a2;
            world3.spawnEntityInWorld(new EntityExpBottle(world3, a3));
        }
        a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return a;
    }

    public ItemExpBottle() {
        ItemExpBottle a;
        ItemExpBottle itemExpBottle = a;
        itemExpBottle.setCreativeTab(CreativeTabs.tabMaterials);
    }

    @Override
    public boolean hasEffect(ItemStack a) {
        return true;
    }
}


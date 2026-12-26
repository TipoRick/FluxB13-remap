/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemCarrotOnAStick
extends Item {
    public ItemCarrotOnAStick() {
        ItemCarrotOnAStick a;
        ItemCarrotOnAStick itemCarrotOnAStick = a;
        itemCarrotOnAStick.setCreativeTab(CreativeTabs.tabMisc);
        a.setMaxStackSize(1);
        a.setMaxDamage(25);
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemCarrotOnAStick a4;
        EntityPig a5;
        if (a3.isPushedByWater() && a3.arrowHitTimer instanceof EntityPig && (a5 = (EntityPig)a3.arrowHitTimer).getAIControlledByPlayer().isControlledByPlayer()) {
            if (a.getItemDamage() - a.getMetadata() >= 7) {
                ItemStack itemStack = a;
                a5.getAIControlledByPlayer().boostSpeed();
                itemStack.damageItem(7, a3);
                if (itemStack.itemDamage == 0) {
                    ItemStack itemStack2;
                    itemStack2.setItem(Items.fishing_rod);
                    itemStack2.readFromNBT(a.getTagCompound());
                    return itemStack2;
                }
            }
        }
        a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return a;
    }

    @Override
    public boolean shouldRotateAroundWhenRendering() {
        return true;
    }
}


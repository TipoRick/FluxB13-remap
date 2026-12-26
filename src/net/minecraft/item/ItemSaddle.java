/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemSaddle
extends Item {
    @Override
    public boolean hitEntity(ItemStack a, EntityLivingBase a2, EntityLivingBase a3) {
        ItemSaddle a4;
        a4.itemInteractionForEntity(a, null, a2);
        return true;
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack a, EntityPlayer a2, EntityLivingBase a3) {
        if (a3 instanceof EntityPig) {
            EntityPig a4 = (EntityPig)a3;
            if (!a4.canBeSteered() && !a4.isChild()) {
                EntityPig entityPig = a4;
                entityPig.setSaddled(true);
                entityPig.worldObj.playSoundAtEntity(a4, "mob.horse.leather", 0.5f, 1.0f);
                --a.itemDamage;
            }
            return true;
        }
        return false;
    }

    public ItemSaddle() {
        ItemSaddle a;
        ItemSaddle itemSaddle = a;
        itemSaddle.maxStackSize = 1;
        itemSaddle.setCreativeTab(CreativeTabs.tabMisc);
    }
}


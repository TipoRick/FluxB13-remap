/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemAppleGold
extends ItemFood {
    /*
     * WARNING - void declaration
     */
    public ItemAppleGold(int n, float f, boolean bl) {
        void a;
        void a2;
        void a3;
        ItemAppleGold a4;
        ItemAppleGold itemAppleGold = a4;
        super((int)a3, (float)a2, (boolean)a);
        itemAppleGold.setHasSubtypes(true);
    }

    @Override
    public void onFoodEaten(ItemStack a, World a2, EntityPlayer a3) {
        if (!a2.scheduledUpdatesAreImmediate) {
            a3.onFinishedPotionEffect(new PotionEffect(Potion.field_180147_A.id, 2400, 0));
        }
        if (a.getMetadata() > 0) {
            if (!a2.scheduledUpdatesAreImmediate) {
                EntityPlayer entityPlayer = a3;
                entityPlayer.onFinishedPotionEffect(new PotionEffect(Potion.regeneration.id, 600, 4));
                entityPlayer.onFinishedPotionEffect(new PotionEffect(Potion.moveSpeed.id, 6000, 0));
                EntityPlayer entityPlayer2 = a3;
                a3.onFinishedPotionEffect(new PotionEffect(Potion.weakness.id, 6000, 0));
                return;
            }
        } else {
            ItemAppleGold a4;
            super.onFoodEaten(a, a2, a3);
        }
    }

    @Override
    public EnumRarity getRarity(ItemStack a) {
        if (a.getMetadata() == 0) {
            return EnumRarity.UNCOMMON;
        }
        return EnumRarity.RARE;
    }

    @Override
    public boolean hasEffect(ItemStack a) {
        if (a.getMetadata() > 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubItems(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, 0));
        a2.add(new ItemStack((Item)a, 1, 1));
    }
}


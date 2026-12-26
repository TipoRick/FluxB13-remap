/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood$FishType;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemFishFood
extends ItemFood {
    private final boolean cooked;

    @Override
    public void getSubItems(Item a, CreativeTabs a2, List a3) {
        int n;
        ItemFishFood$FishType[] itemFishFood$FishTypeArray = ItemFishFood$FishType.values();
        int n2 = itemFishFood$FishTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemFishFood a4;
            ItemFishFood$FishType a5 = itemFishFood$FishTypeArray[n];
            if (!a4.cooked || a5.canCook()) {
                a3.add(new ItemStack(a4, 1, a5.getUncookedHealAmount()));
            }
            n3 = ++n;
        }
    }

    @Override
    public String getPotionEffect(ItemStack a) {
        ItemFishFood a2;
        ItemFishFood$FishType a3 = ItemFishFood$FishType.byItemStack(a);
        return new StringBuilder().insert(0, a2.getUnlocalizedName()).append(".").append(a3.getUnlocalizedName()).append(".").append(a2.cooked && a3.canCook() ? "cooked" : "raw").toString();
    }

    @Override
    public float getSaturationModifier(ItemStack a) {
        ItemFishFood a2;
        ItemFishFood$FishType a3 = ItemFishFood$FishType.byItemStack(a);
        if (a2.cooked && a3.canCook()) {
            return a3.getUncookedSaturationModifier();
        }
        return a3.getCookedSaturationModifier();
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        if (ItemFishFood$FishType.byItemStack(a) == ItemFishFood$FishType.PUFFERFISH) {
            return "+0-1+2+3+13&4-4";
        }
        return null;
    }

    public ItemFishFood(boolean bl) {
        super(0, 0.0f, false);
        ItemFishFood a;
        a.cooked = bl;
    }

    @Override
    public void onFoodEaten(ItemStack a, World a2, EntityPlayer a3) {
        ItemFishFood a4;
        if (ItemFishFood$FishType.byItemStack(a) == ItemFishFood$FishType.PUFFERFISH) {
            EntityPlayer entityPlayer = a3;
            entityPlayer.onFinishedPotionEffect(new PotionEffect(Potion.field_180146_G.id, 1200, 3));
            entityPlayer.onFinishedPotionEffect(new PotionEffect(Potion.confusion.id, 300, 2));
            EntityPlayer entityPlayer2 = a3;
            a3.onFinishedPotionEffect(new PotionEffect(Potion.field_180148_B.id, 300, 1));
        }
        super.onFoodEaten(a, a2, a3);
    }

    @Override
    public int getHealAmount(ItemStack a) {
        ItemFishFood a2;
        ItemFishFood$FishType a3 = ItemFishFood$FishType.byItemStack(a);
        if (a2.cooked && a3.canCook()) {
            return a3.getCookedHealAmount();
        }
        return a3.getMetadata();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public interface IMerchant {
    public void setRecipes(MerchantRecipeList var1);

    public void setCustomer(EntityPlayer var1);

    public void verifySellingItem(ItemStack var1);

    public IChatComponent getDisplayName();

    public EntityPlayer getCustomer();

    public void useRecipe(MerchantRecipe var1);

    public MerchantRecipeList getRecipes(EntityPlayer var1);
}


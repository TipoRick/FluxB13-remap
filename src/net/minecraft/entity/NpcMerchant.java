/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;

public class NpcMerchant
implements IMerchant {
    private EntityPlayer customer;
    private MerchantRecipeList recipeList;
    private IChatComponent field_175548_d;
    private InventoryMerchant theMerchantInventory;

    @Override
    public IChatComponent getDisplayName() {
        NpcMerchant a;
        if (a.field_175548_d != null) {
            return a.field_175548_d;
        }
        return new ChatComponentTranslation("entity.Villager.name", new Object[0]);
    }

    @Override
    public void setRecipes(MerchantRecipeList a) {
        a.recipeList = a;
    }

    @Override
    public EntityPlayer getCustomer() {
        NpcMerchant a;
        return a.customer;
    }

    /*
     * WARNING - void declaration
     */
    public NpcMerchant(EntityPlayer entityPlayer, IChatComponent iChatComponent) {
        void a;
        NpcMerchant a2;
        NpcMerchant npcMerchant = a2;
        npcMerchant.customer = a;
        npcMerchant.field_175548_d = iChatComponent;
        NpcMerchant npcMerchant2 = a2;
        npcMerchant.theMerchantInventory = new InventoryMerchant((EntityPlayer)a, a2);
    }

    @Override
    public void verifySellingItem(ItemStack a) {
    }

    @Override
    public void useRecipe(MerchantRecipe a) {
        a.compensateToolUses();
    }

    @Override
    public void setCustomer(EntityPlayer a) {
    }

    @Override
    public MerchantRecipeList getRecipes(EntityPlayer a) {
        NpcMerchant a2;
        return a2.recipeList;
    }
}


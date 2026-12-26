/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.village;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class MerchantRecipe {
    private int toolUses;
    private ItemStack itemToBuy;
    private boolean rewardsExp;
    private int maxTradeUses;
    private ItemStack secondItemToBuy;
    private ItemStack itemToSell;

    public int getToolUses() {
        MerchantRecipe a;
        return a.maxTradeUses;
    }

    public ItemStack getItemToBuy() {
        MerchantRecipe a;
        return a.secondItemToBuy;
    }

    public void incrementToolUses() {
        MerchantRecipe a;
        a.maxTradeUses = a.toolUses;
    }

    /*
     * WARNING - void declaration
     */
    public MerchantRecipe(NBTTagCompound a) {
        NBTTagCompound nBTTagCompound;
        void a2;
        void a3;
        NBTTagCompound nBTTagCompound2 = a;
        NBTTagCompound nBTTagCompound3 = nBTTagCompound2.getCompoundTag("buy");
        a.itemToSell = ItemStack.loadItemStackFromNBT((NBTTagCompound)a3);
        NBTTagCompound nBTTagCompound4 = nBTTagCompound2.getCompoundTag("sell");
        a.secondItemToBuy = ItemStack.loadItemStackFromNBT((NBTTagCompound)a2);
        if (nBTTagCompound2.hasKey("buyB", 10)) {
            a.itemToBuy = ItemStack.loadItemStackFromNBT(a.getCompoundTag("buyB"));
        }
        if (a.hasKey("uses", 99)) {
            a.maxTradeUses = a.getInteger("uses");
        }
        if (a.hasKey("maxUses", 99)) {
            NBTTagCompound nBTTagCompound5 = a;
            nBTTagCompound = nBTTagCompound5;
            a.toolUses = nBTTagCompound5.getInteger("maxUses");
        } else {
            a.toolUses = 7;
            nBTTagCompound = a;
        }
        if (nBTTagCompound.hasKey("rewardExp", 1)) {
            a.rewardsExp = a.getBoolean("rewardExp");
            return;
        }
        a.rewardsExp = true;
    }

    /*
     * WARNING - void declaration
     */
    public MerchantRecipe(ItemStack itemStack, ItemStack itemStack2, ItemStack itemStack3, int n, int n2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        MerchantRecipe a6;
        MerchantRecipe merchantRecipe = a6;
        MerchantRecipe merchantRecipe2 = a6;
        MerchantRecipe merchantRecipe3 = a6;
        merchantRecipe3.itemToSell = a5;
        merchantRecipe3.itemToBuy = a4;
        merchantRecipe2.secondItemToBuy = a3;
        merchantRecipe2.maxTradeUses = a2;
        merchantRecipe.toolUses = a;
        merchantRecipe.rewardsExp = true;
    }

    public ItemStack getSecondItemToBuy() {
        MerchantRecipe a;
        return a.itemToBuy;
    }

    public boolean hasSecondItemToBuy() {
        MerchantRecipe a;
        MerchantRecipe merchantRecipe = a;
        if (merchantRecipe.maxTradeUses >= merchantRecipe.toolUses) {
            return true;
        }
        return false;
    }

    public void increaseMaxTradeUses(int a) {
        a.toolUses += a;
    }

    public void readFromTags(NBTTagCompound nBTTagCompound) {
        MerchantRecipe a;
        MerchantRecipe merchantRecipe = a;
        merchantRecipe();
        merchantRecipe(nBTTagCompound);
    }

    public ItemStack getItemToSell() {
        MerchantRecipe a;
        return a.itemToSell;
    }

    public MerchantRecipe(ItemStack a, ItemStack a2) {
        a3(a, null, a2);
        MerchantRecipe a3;
    }

    public boolean isRecipeDisabled() {
        MerchantRecipe a;
        if (a.itemToBuy != null) {
            return true;
        }
        return false;
    }

    public int getMaxTradeUses() {
        MerchantRecipe a;
        return a.toolUses;
    }

    public MerchantRecipe(ItemStack a, ItemStack a2, ItemStack a3) {
        a4(a, a2, a3, 0, 7);
        MerchantRecipe a4;
    }

    public MerchantRecipe(ItemStack a, Item a2) {
        MerchantRecipe a3;
        ItemStack itemStack;
        itemStack.setItem(a2);
        a3(a, itemStack);
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound writeToTags() {
        MerchantRecipe a;
        void a2;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a2;
        v0.setTag("buy", a.itemToSell.writeToNBT(new NBTTagCompound()));
        MerchantRecipe merchantRecipe = a;
        v0.setTag("sell", merchantRecipe.secondItemToBuy.writeToNBT(new NBTTagCompound()));
        if (merchantRecipe.itemToBuy != null) {
            a2.setTag("buyB", a.itemToBuy.writeToNBT(new NBTTagCompound()));
        }
        void v2 = a2;
        a2.setInteger("uses", a.maxTradeUses);
        v2.setInteger("maxUses", a.toolUses);
        v2.setBoolean("rewardExp", a.rewardsExp);
        return a2;
    }

    public void compensateToolUses() {
        MerchantRecipe a;
        ++a.maxTradeUses;
    }

    public boolean getRewardsExp() {
        MerchantRecipe a;
        return a.rewardsExp;
    }

    public static String method1817(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 3 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ 4 << 1;
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}


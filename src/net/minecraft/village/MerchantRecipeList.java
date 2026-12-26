/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.village;

import java.io.IOException;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.PacketBuffer;
import net.minecraft.village.MerchantRecipe;

public class MerchantRecipeList
extends ArrayList {
    public MerchantRecipeList(NBTTagCompound nBTTagCompound) {
        MerchantRecipeList a;
        MerchantRecipeList merchantRecipeList = a;
        merchantRecipeList.readRecipiesFromTags(nBTTagCompound);
    }

    public static MerchantRecipeList readFromBuf(PacketBuffer a) throws IOException {
        int a2;
        MerchantRecipeList a3 = new MerchantRecipeList();
        int a4 = a.readByte() & 0xFF;
        int n = a2 = 0;
        while (n < a4) {
            PacketBuffer packetBuffer = a;
            ItemStack a5 = packetBuffer.readItemStackFromBuffer();
            ItemStack a6 = packetBuffer.readItemStackFromBuffer();
            ItemStack a7 = null;
            if (packetBuffer.readBoolean()) {
                a7 = a.readItemStackFromBuffer();
            }
            PacketBuffer packetBuffer2 = a;
            boolean a8 = packetBuffer2.readBoolean();
            int a9 = packetBuffer2.readInt();
            int a10 = packetBuffer2.readInt();
            MerchantRecipe a11 = new MerchantRecipe(a5, a7, a6, a9, a10);
            if (a8) {
                a11.incrementToolUses();
            }
            a3.add(a11);
            n = ++a2;
        }
        return a3;
    }

    private boolean func_181078_a(ItemStack a, ItemStack a2) {
        block2: {
            block3: {
                if (!ItemStack.areItemStackTagsEqual(a, a2)) break block2;
                if (!a2.isItemEnchantable()) break block3;
                if (!a.isItemEnchantable()) break block2;
                if (!NBTUtil.func_181123_a(a2.getTagCompound(), a.getTagCompound(), false)) break block2;
            }
            return true;
        }
        return false;
    }

    public void writeToBuf(PacketBuffer a) {
        MerchantRecipeList a2;
        a.writeByte((byte)(a2.size() & 0xFF));
        int a3 = 0;
        int n = a3;
        while (n < a2.size()) {
            MerchantRecipe a4 = (MerchantRecipe)a2.get(a3);
            PacketBuffer packetBuffer = a;
            MerchantRecipe merchantRecipe = a4;
            a.writeItemStackToBuffer(merchantRecipe.getItemToSell());
            packetBuffer.writeItemStackToBuffer(merchantRecipe.getItemToBuy());
            ItemStack a5 = a4.getSecondItemToBuy();
            packetBuffer.writeBoolean(a5 != null);
            if (a5 != null) {
                a.writeItemStackToBuffer(a5);
            }
            a.writeBoolean(a4.hasSecondItemToBuy());
            a.writeInt(a4.getToolUses());
            a.writeInt(a4.getMaxTradeUses());
            n = ++a3;
        }
    }

    public MerchantRecipe canRecipeBeUsed(ItemStack a, ItemStack a2, int a3) {
        int a4;
        MerchantRecipeList a5;
        if (a3 > 0 && a3 < a5.size()) {
            MerchantRecipe a6 = (MerchantRecipe)a5.get(a3);
            if (!a5.func_181078_a(a, a6.getItemToSell()) || (a2 != null || a6.isRecipeDisabled()) && (!a6.isRecipeDisabled() || !a5.func_181078_a(a2, a6.getSecondItemToBuy())) || a.itemDamage < a6.getItemToSell().itemDamage || a6.isRecipeDisabled() && a2.itemDamage < a6.getSecondItemToBuy().itemDamage) {
                return null;
            }
            return a6;
        }
        int n = a4 = 0;
        while (n < a5.size()) {
            MerchantRecipe a7 = (MerchantRecipe)a5.get(a4);
            if (a5.func_181078_a(a, a7.getItemToSell()) && a.itemDamage >= a7.getItemToSell().itemDamage && (!a7.isRecipeDisabled() && a2 == null || a7.isRecipeDisabled() && a5.func_181078_a(a2, a7.getSecondItemToBuy()) && a2.itemDamage >= a7.getSecondItemToBuy().itemDamage)) {
                return a7;
            }
            n = ++a4;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public void readRecipiesFromTags(NBTTagCompound a) {
        int a2;
        NBTTagList a3 = a.getTagList("Recipes", 10);
        int n = a2 = 0;
        while (n < a3.getTagType()) {
            MerchantRecipeList a4;
            void a5;
            MerchantRecipe merchantRecipe;
            NBTTagCompound nBTTagCompound = a3.getCompoundTagAt(a2);
            merchantRecipe.readFromTags((NBTTagCompound)a5);
            a4.add(merchantRecipe);
            n = ++a2;
        }
    }

    public NBTTagCompound getRecipiesAsTags() {
        MerchantRecipeList a;
        int a2;
        NBTTagCompound a3 = new NBTTagCompound();
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a.size()) {
            MerchantRecipe a5 = (MerchantRecipe)a.get(a2);
            a4.appendTag(a5.writeToTags());
            n = ++a2;
        }
        NBTTagCompound nBTTagCompound = a3;
        nBTTagCompound.setTag("Recipes", a4);
        return nBTTagCompound;
    }

    public static String method119(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ 2;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public MerchantRecipeList() {
        MerchantRecipeList a;
    }
}


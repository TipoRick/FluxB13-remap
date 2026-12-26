/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandom$Item;

public class WeightedRandomChestContent
extends WeightedRandom$Item {
    private int minStackSize;
    private ItemStack theItemId;
    private int maxStackSize;

    /*
     * WARNING - void declaration
     */
    public WeightedRandomChestContent(ItemStack itemStack, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        WeightedRandomChestContent a4;
        WeightedRandomChestContent weightedRandomChestContent = a4;
        super((int)a3);
        a4.theItemId = a2;
        weightedRandomChestContent.maxStackSize = a;
        weightedRandomChestContent.minStackSize = n2;
    }

    /*
     * WARNING - void declaration
     */
    public static void generateChestContents(Random a, List a2, IInventory a3, int a4) {
        int a5;
        int n = a5 = 0;
        while (n < a4) {
            void a6;
            WeightedRandomChestContent weightedRandomChestContent = (WeightedRandomChestContent)WeightedRandom.getRandomItem(a, a2);
            void v1 = a6;
            int a7 = weightedRandomChestContent.maxStackSize + a.nextInt(v1.minStackSize - a6.maxStackSize + 1);
            if (v1.theItemId.getMaxDamage() >= a7) {
                void a8;
                ItemStack itemStack = a6.theItemId.copy();
                a8.itemDamage = a7;
                IInventory iInventory = a3;
                iInventory.setInventorySlotContents(a.nextInt(iInventory.getInventoryStackLimit()), (ItemStack)a8);
            } else {
                int a9;
                int n2 = a9 = 0;
                while (n2 < a7) {
                    void a10;
                    ItemStack itemStack = a6.theItemId.copy();
                    a10.itemDamage = 1;
                    IInventory iInventory = a3;
                    iInventory.setInventorySlotContents(a.nextInt(iInventory.getInventoryStackLimit()), (ItemStack)a10);
                    n2 = ++a9;
                }
            }
            n = ++a5;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void generateDispenserContents(Random a, List a2, TileEntityDispenser a3, int a4) {
        int a5;
        int n = a5 = 0;
        while (n < a4) {
            void a6;
            WeightedRandomChestContent weightedRandomChestContent = (WeightedRandomChestContent)WeightedRandom.getRandomItem(a, a2);
            void v1 = a6;
            int a7 = weightedRandomChestContent.maxStackSize + a.nextInt(v1.minStackSize - a6.maxStackSize + 1);
            if (v1.theItemId.getMaxDamage() >= a7) {
                void a8;
                ItemStack itemStack = a6.theItemId.copy();
                a8.itemDamage = a7;
                TileEntityDispenser tileEntityDispenser = a3;
                tileEntityDispenser.setInventorySlotContents(a.nextInt(tileEntityDispenser.getDispenseSlot()), (ItemStack)a8);
            } else {
                int a9;
                int n2 = a9 = 0;
                while (n2 < a7) {
                    void a10;
                    ItemStack itemStack = a6.theItemId.copy();
                    a10.itemDamage = 1;
                    TileEntityDispenser tileEntityDispenser = a3;
                    tileEntityDispenser.setInventorySlotContents(a.nextInt(tileEntityDispenser.getDispenseSlot()), (ItemStack)a10);
                    n2 = ++a9;
                }
            }
            n = ++a5;
        }
    }

    public static List func_177629_a(List a, WeightedRandomChestContent ... a2) {
        ArrayList arrayList = Lists.newArrayList((Iterable)a);
        Collections.addAll(arrayList, a2);
        return arrayList;
    }

    /*
     * WARNING - void declaration
     */
    public WeightedRandomChestContent(Item item, int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        WeightedRandomChestContent a5;
        WeightedRandomChestContent weightedRandomChestContent = a5;
        super((int)a4);
        WeightedRandomChestContent weightedRandomChestContent2 = a5;
        weightedRandomChestContent2.theItemId = new ItemStack((Item)a3, 1, (int)a2);
        weightedRandomChestContent.maxStackSize = a;
        weightedRandomChestContent.minStackSize = n3;
    }
}


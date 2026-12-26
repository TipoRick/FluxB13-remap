/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBrewingStand$Ingredient
extends Slot {
    public final ContainerBrewingStand field_75226_a;

    @Override
    public int getSlotStackLimit() {
        return 64;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerBrewingStand$Ingredient(ContainerBrewingStand containerBrewingStand, IInventory iInventory, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        ContainerBrewingStand$Ingredient a4;
        void a5;
        a4.field_75226_a = a5;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        if (a != null) {
            return a.getItem().hasEffect(a);
        }
        return false;
    }
}


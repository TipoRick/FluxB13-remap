/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBrewingStand$Ingredient;
import net.minecraft.inventory.ContainerBrewingStand$Potion;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBrewingStand
extends Container {
    private final Slot theSlot;
    private int brewTime;
    private IInventory tileBrewingStand;

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerBrewingStand a2;
        return a2.tileBrewingStand.isUseableByPlayer(a);
    }

    @Override
    public void updateProgressBar(int a, int a2) {
        ContainerBrewingStand a3;
        a3.tileBrewingStand.setField(a, a2);
    }

    @Override
    public void detectAndSendChanges() {
        int a;
        ContainerBrewingStand a2;
        super.resetDrag();
        int n = a = 0;
        while (n < a2.inventoryItemStacks.size()) {
            ICrafting a3 = (ICrafting)a2.inventoryItemStacks.get(a);
            ContainerBrewingStand containerBrewingStand = a2;
            if (containerBrewingStand.brewTime != containerBrewingStand.tileBrewingStand.getField(0)) {
                ContainerBrewingStand containerBrewingStand2 = a2;
                a3.sendProgressBarUpdate(containerBrewingStand2, 0, containerBrewingStand2.tileBrewingStand.getField(0));
            }
            n = ++a;
        }
        a2.brewTime = a2.tileBrewingStand.getField(0);
    }

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerBrewingStand a2;
        ContainerBrewingStand containerBrewingStand = a2;
        ICrafting iCrafting = a;
        super.onCraftGuiOpened(iCrafting);
        iCrafting.sendAllWindowProperties(containerBrewingStand, a2.tileBrewingStand);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block11: {
            block15: {
                block13: {
                    block17: {
                        block16: {
                            block14: {
                                block12: {
                                    a = null;
                                    a = (Slot)a.tileBrewingStand.get(a);
                                    if (a == null || !a.getHasStack()) break block11;
                                    a = a.getStack();
                                    a = a.copy();
                                    if (a < 0) break block12;
                                    if (a <= 2) break block13;
                                }
                                if (a == 3) break block13;
                                if (a.theSlot.getHasStack() || !a.theSlot.isItemValid(a)) break block14;
                                if (!a.mergeItemStack(a, 3, 4, false)) {
                                    return null;
                                }
                                break block15;
                            }
                            if (!ContainerBrewingStand$Potion.isItemValid(a)) break block16;
                            if (!a.mergeItemStack(a, (int)false, 3, false)) {
                                return null;
                            }
                            break block15;
                        }
                        if (a < 4) break block17;
                        if (a >= 31) break block17;
                        if (!a.mergeItemStack(a, 31, 40, false)) {
                            return null;
                        }
                        break block15;
                    }
                    if (a < 31) ** GOTO lbl-1000
                    if (a < 40) {
                        if (!a.mergeItemStack(a, 4, 31, false)) {
                            return null;
                        }
                    } else if (!a.mergeItemStack(a, 4, 40, false)) {
                        return null;
                    }
                    break block15;
                }
                if (!a.mergeItemStack(a, 4, 40, true)) {
                    return null;
                }
                a.onSlotChange(a, a);
            }
            v0 = a;
            if (a.itemDamage == 0) {
                v0.putStack(null);
                v1 = a;
            } else {
                v0.onSlotChanged();
                v1 = a;
            }
            if (v1.itemDamage == a.itemDamage) {
                return null;
            }
            a.onPickupFromSlot(a, a);
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerBrewingStand(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        int a;
        void a2;
        void a3;
        ContainerBrewingStand a4;
        ContainerBrewingStand containerBrewingStand = a4;
        containerBrewingStand.tileBrewingStand = iInventory;
        ContainerBrewingStand containerBrewingStand2 = a4;
        containerBrewingStand.addSlotToContainer(new ContainerBrewingStand$Potion(a3.player, (IInventory)a2, 0, 56, 46));
        a4.addSlotToContainer(new ContainerBrewingStand$Potion(a3.player, (IInventory)a2, 1, 79, 53));
        a4.addSlotToContainer(new ContainerBrewingStand$Potion(a3.player, (IInventory)a2, 2, 102, 46));
        a4.theSlot = a4.addSlotToContainer(new ContainerBrewingStand$Ingredient(a4, (IInventory)a2, 3, 79, 17));
        boolean bl = false;
        int n = a;
        while (true) {
            int a5;
            if (n >= 3) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 >= 9) break;
                int n3 = a5 + a * 9 + 9;
                int n4 = 8 + a5 * 18;
                a4.addSlotToContainer(new Slot((IInventory)a3, n3, n4, 84 + a * 18));
                n2 = ++a5;
            }
            n = ++a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a++;
            a4.addSlotToContainer(new Slot((IInventory)a3, n6, 8 + n6 * 18, 142));
            n5 = a;
        }
    }
}


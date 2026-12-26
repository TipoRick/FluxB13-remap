/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotMerchantResult;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerMerchant
extends Container {
    private final World theWorld;
    private InventoryMerchant merchantInventory;
    private IMerchant theMerchant;

    @Override
    public void updateProgressBar(int a, int a2) {
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerMerchant a2;
        if (a2.theMerchant.getCustomer() == a) {
            return true;
        }
        return false;
    }

    @Override
    public void detectAndSendChanges() {
        ContainerMerchant a;
        super.resetDrag();
    }

    @Override
    public void onCraftMatrixChanged(IInventory iInventory) {
        ContainerMerchant a;
        ContainerMerchant containerMerchant = a;
        containerMerchant.merchantInventory.clear();
        super.onCraftMatrixChanged(iInventory);
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerMerchant a2;
        ContainerMerchant containerMerchant = a2;
        super.onContainerClosed(a);
        containerMerchant.theMerchant.setCustomer(null);
        ContainerMerchant containerMerchant2 = a2;
        super.onContainerClosed(a);
        if (!containerMerchant2.theWorld.scheduledUpdatesAreImmediate) {
            ItemStack a3 = a2.merchantInventory.getStackInSlot(0);
            if (a3 != null) {
                a.dropPlayerItemWithRandomChoice(a3, false);
            }
            if ((a3 = a2.merchantInventory.getStackInSlot(1)) != null) {
                a.dropPlayerItemWithRandomChoice(a3, false);
            }
        }
    }

    public void setCurrentRecipeIndex(int a) {
        ContainerMerchant a2;
        a2.merchantInventory.setCurrentRecipeIndex(a);
    }

    public InventoryMerchant getMerchantInventory() {
        ContainerMerchant a;
        return a.merchantInventory;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerMerchant(InventoryPlayer inventoryPlayer, IMerchant iMerchant, World world) {
        int a;
        ContainerMerchant a2;
        void a3;
        void a4;
        ContainerMerchant containerMerchant = this;
        containerMerchant.theMerchant = iMerchant;
        containerMerchant.theWorld = world;
        containerMerchant.merchantInventory = new InventoryMerchant(a4.player, (IMerchant)a3);
        ContainerMerchant containerMerchant2 = a2;
        a2.addSlotToContainer(new Slot(a2.merchantInventory, 0, 36, 53));
        ContainerMerchant containerMerchant3 = a2;
        ContainerMerchant containerMerchant4 = a2;
        containerMerchant4.addSlotToContainer(new Slot(containerMerchant4.merchantInventory, 1, 62, 53));
        a2.addSlotToContainer(new SlotMerchantResult(a4.player, (IMerchant)a3, a2.merchantInventory, 2, 120, 53));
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
                a2.addSlotToContainer(new Slot((IInventory)a4, n3, n4, 84 + a * 18));
                n2 = ++a5;
            }
            n = ++a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a++;
            a2.addSlotToContainer(new Slot((IInventory)a4, n6, 8 + n6 * 18, 142));
            n5 = a;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ItemStack a3;
        block9: {
            ItemStack itemStack;
            ItemStack itemStack2;
            ItemStack a4;
            Slot a5;
            block11: {
                block14: {
                    ContainerMerchant a6;
                    block12: {
                        block13: {
                            block10: {
                                a3 = null;
                                a5 = (Slot)a6.theMerchant.get(a2);
                                if (a5 == null || !a5.getHasStack()) break block9;
                                a4 = a5.getStack();
                                a3 = a4.copy();
                                if (a2 != 2) break block10;
                                if (!a6.mergeItemStack(a4, 3, 39, true)) {
                                    return null;
                                }
                                a5.onSlotChange(a4, a3);
                                itemStack2 = a4;
                                break block11;
                            }
                            if (a2 == 0) break block12;
                            if (a2 == 1) break block12;
                            if (a2 < 3) break block13;
                            if (a2 >= 30) break block13;
                            if (!a6.mergeItemStack(a4, 30, 39, false)) {
                                return null;
                            }
                            break block14;
                        }
                        if (a2 >= 30) {
                            if (a2 < 39) {
                                if (!a6.mergeItemStack(a4, 3, 30, false)) {
                                    return null;
                                }
                            }
                        }
                        break block14;
                    }
                    if (!a6.mergeItemStack(a4, 3, 39, false)) {
                        return null;
                    }
                }
                itemStack2 = a4;
            }
            Slot slot = a5;
            if (itemStack2.itemDamage == 0) {
                slot.putStack(null);
                itemStack = a4;
            } else {
                slot.onSlotChanged();
                itemStack = a4;
            }
            if (itemStack.itemDamage == a3.itemDamage) {
                return null;
            }
            a5.onPickupFromSlot(a, a4);
        }
        return a3;
    }

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerMerchant a2;
        super.onCraftGuiOpened(a);
    }
}


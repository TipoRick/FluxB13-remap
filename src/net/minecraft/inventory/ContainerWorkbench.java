/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ContainerWorkbench
extends Container {
    public IInventory craftResult;
    public InventoryCrafting craftMatrix;
    private BlockPos pos;
    private World worldObj;

    @Override
    public void onCraftMatrixChanged(IInventory a) {
        ContainerWorkbench a2;
        ContainerWorkbench containerWorkbench = a2;
        a2.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingRecipe(containerWorkbench.craftMatrix, containerWorkbench.worldObj));
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerWorkbench a2;
        ContainerWorkbench containerWorkbench = a2;
        super.onContainerClosed(a);
        if (!containerWorkbench.worldObj.scheduledUpdatesAreImmediate) {
            int a3;
            int n = a3 = 0;
            while (true) {
                if (n >= 9) break;
                ItemStack a4 = a2.craftMatrix.removeStackFromSlot(a3);
                if (a4 != null) {
                    a.dropPlayerItemWithRandomChoice(a4, false);
                }
                n = ++a3;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public ContainerWorkbench(InventoryPlayer inventoryPlayer, World world, BlockPos blockPos) {
        int a;
        int a2;
        void a3;
        void a4;
        InventoryCraftResult inventoryCraftResult;
        ContainerWorkbench a5;
        ContainerWorkbench containerWorkbench = a5;
        a5.craftMatrix = new InventoryCrafting(a5, 3, 3);
        ContainerWorkbench containerWorkbench2 = a5;
        inventoryCraftResult.clear();
        containerWorkbench.craftResult = inventoryCraftResult;
        a5.worldObj = a4;
        a5.pos = blockPos;
        ContainerWorkbench containerWorkbench3 = a5;
        ContainerWorkbench containerWorkbench4 = a5;
        a5.addSlotToContainer(new SlotCrafting(a3.player, containerWorkbench4.craftMatrix, containerWorkbench4.craftResult, 0, 124, 35));
        boolean bl = false;
        int n = a2;
        while (true) {
            if (n >= 3) break;
            int n2 = a = 0;
            while (true) {
                if (n2 >= 3) break;
                ContainerWorkbench containerWorkbench5 = a5;
                ContainerWorkbench containerWorkbench6 = a5;
                int n3 = a + a2 * 3;
                int n4 = 30 + a * 18;
                containerWorkbench6.addSlotToContainer(new Slot(containerWorkbench6.craftMatrix, n3, n4, 17 + a2 * 18));
                n2 = ++a;
            }
            n = ++a2;
        }
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= 3) break;
            int n6 = a = 0;
            while (true) {
                if (n6 >= 9) break;
                int n7 = a + a2 * 9 + 9;
                int n8 = 8 + a * 18;
                a5.addSlotToContainer(new Slot((IInventory)a3, n7, n8, 84 + a2 * 18));
                n6 = ++a;
            }
            n5 = ++a2;
        }
        int n9 = a2 = 0;
        while (true) {
            if (n9 >= 9) break;
            int n10 = a2++;
            a5.addSlotToContainer(new Slot((IInventory)a3, n10, 8 + n10 * 18, 142));
            n9 = a2;
        }
        ContainerWorkbench containerWorkbench7 = a5;
        containerWorkbench7.onCraftMatrixChanged(containerWorkbench7.craftMatrix);
    }

    @Override
    public boolean canMergeSlot(ItemStack a, Slot a2) {
        ContainerWorkbench a3;
        if (a2.inventory != a3.craftResult && super.canMergeSlot(a, a2)) {
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block9: {
            block11: {
                block13: {
                    block12: {
                        block10: {
                            a = null;
                            a = (Slot)a.worldObj.get(a);
                            if (a == null || !a.getHasStack()) break block9;
                            a = a.getStack();
                            a = a.copy();
                            if (a != 0) break block10;
                            if (!a.mergeItemStack(a, 10, 46, true)) {
                                return null;
                            }
                            a.onSlotChange(a, a);
                            v0 = a;
                            break block11;
                        }
                        if (a < 10) break block12;
                        if (a >= 37) break block12;
                        if (!a.mergeItemStack(a, 37, 46, false)) {
                            return null;
                        }
                        break block13;
                    }
                    if (a < 37) ** GOTO lbl-1000
                    if (a < 46) {
                        if (!a.mergeItemStack(a, 10, 37, false)) {
                            return null;
                        }
                    } else if (!a.mergeItemStack(a, 10, 46, false)) {
                        return null;
                    }
                }
                v0 = a;
            }
            v1 = a;
            if (v0.itemDamage == 0) {
                v1.putStack(null);
                v2 = a;
            } else {
                v1.onSlotChanged();
                v2 = a;
            }
            if (v2.itemDamage == a.itemDamage) {
                return null;
            }
            a.onPickupFromSlot(a, a);
        }
        return a;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerWorkbench a2;
        ContainerWorkbench containerWorkbench = a2;
        if (containerWorkbench.worldObj.getBlockState(containerWorkbench.pos).getBlock() != Blocks.acacia_fence_gate) {
            return false;
        }
        if (a.getDistanceSq((double)a2.pos.getY() + 0.5, (double)a2.pos.getX() + 0.5, (double)a2.pos.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }
}


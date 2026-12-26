/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer$1;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class ContainerPlayer
extends Container {
    private final EntityPlayer thePlayer;
    public IInventory craftResult;
    public InventoryCrafting craftMatrix;
    public boolean isLocalWorld;

    /*
     * WARNING - void declaration
     */
    @Override
    public void onContainerClosed(EntityPlayer entityPlayer) {
        int a;
        void a2;
        ContainerPlayer a3;
        super.onContainerClosed((EntityPlayer)a2);
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            ItemStack a4 = a3.craftMatrix.removeStackFromSlot(a);
            if (a4 != null) {
                a2.dropPlayerItemWithRandomChoice(a4, false);
            }
            n = ++a;
        }
        a3.craftResult.setInventorySlotContents(0, null);
    }

    /*
     * WARNING - void declaration
     */
    public ContainerPlayer(InventoryPlayer inventoryPlayer, boolean bl, EntityPlayer entityPlayer) {
        int a;
        int a2;
        void a3;
        void a4;
        InventoryCraftResult inventoryCraftResult;
        ContainerPlayer a5;
        ContainerPlayer containerPlayer = a5;
        a5.craftMatrix = new InventoryCrafting(a5, 2, 2);
        ContainerPlayer containerPlayer2 = a5;
        inventoryCraftResult.clear();
        containerPlayer.craftResult = inventoryCraftResult;
        a5.isLocalWorld = a4;
        a5.thePlayer = entityPlayer;
        ContainerPlayer containerPlayer3 = a5;
        ContainerPlayer containerPlayer4 = a5;
        a5.addSlotToContainer(new SlotCrafting(a3.player, containerPlayer4.craftMatrix, containerPlayer4.craftResult, 0, 144, 36));
        boolean bl2 = false;
        int n = a2;
        while (true) {
            if (n >= 2) break;
            int n2 = a = 0;
            while (true) {
                if (n2 >= 2) break;
                ContainerPlayer containerPlayer5 = a5;
                ContainerPlayer containerPlayer6 = a5;
                int n3 = a + a2 * 2;
                int n4 = 88 + a * 18;
                containerPlayer6.addSlotToContainer(new Slot(containerPlayer6.craftMatrix, n3, n4, 26 + a2 * 18));
                n2 = ++a;
            }
            n = ++a2;
        }
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= 4) break;
            a = a2;
            ContainerPlayer containerPlayer7 = a5;
            ContainerPlayer containerPlayer8 = a5;
            void v14 = a3;
            int n6 = v14.getHotbarSize() - 1 - a2;
            int n7 = 8 + a2 * 18;
            containerPlayer8.addSlotToContainer(new ContainerPlayer$1(containerPlayer8, (IInventory)v14, n6, 8, n7, a));
            n5 = ++a2;
        }
        int n8 = a2 = 0;
        while (true) {
            if (n8 >= 3) break;
            int n9 = a = 0;
            while (true) {
                if (n9 >= 9) break;
                int n10 = a + (a2 + 1) * 9;
                int n11 = 8 + a * 18;
                a5.addSlotToContainer(new Slot((IInventory)a3, n10, n11, 84 + a2 * 18));
                n9 = ++a;
            }
            n8 = ++a2;
        }
        int n12 = a2 = 0;
        while (true) {
            if (n12 >= 9) break;
            int n13 = a2++;
            a5.addSlotToContainer(new Slot((IInventory)a3, n13, 8 + n13 * 18, 142));
            n12 = a2;
        }
        ContainerPlayer containerPlayer9 = a5;
        containerPlayer9.onCraftMatrixChanged(containerPlayer9.craftMatrix);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block12: {
            block14: {
                block16: {
                    block19: {
                        block18: {
                            block17: {
                                block15: {
                                    block13: {
                                        a = null;
                                        a = (Slot)a.isLocalWorld.get(a);
                                        if (a == null || !a.getHasStack()) break block12;
                                        a = a.getStack();
                                        a = a.copy();
                                        if (a != 0) break block13;
                                        if (!a.mergeItemStack(a, 9, 45, true)) {
                                            return null;
                                        }
                                        a.onSlotChange(a, a);
                                        v0 = a;
                                        break block14;
                                    }
                                    if (a < 1) break block15;
                                    if (a >= 5) break block15;
                                    if (!a.mergeItemStack(a, 9, 45, false)) {
                                        return null;
                                    }
                                    break block16;
                                }
                                if (a < 5) break block17;
                                if (a >= 9) break block17;
                                if (!a.mergeItemStack(a, 9, 45, false)) {
                                    return null;
                                }
                                break block16;
                            }
                            if (!(a.getItem() instanceof ItemArmor)) break block18;
                            if (((Slot)a.isLocalWorld.get(5 + ((ItemArmor)a.getItem()).renderIndex)).getHasStack()) break block18;
                            v1 = a = 5 + ((ItemArmor)a.getItem()).renderIndex;
                            if (!a.mergeItemStack(a, v1, v1 + 1, false)) {
                                return null;
                            }
                            break block16;
                        }
                        if (a < 9) break block19;
                        if (a >= 36) break block19;
                        if (!a.mergeItemStack(a, 36, 45, false)) {
                            return null;
                        }
                        break block16;
                    }
                    if (a < 36) ** GOTO lbl-1000
                    if (a < 45) {
                        if (!a.mergeItemStack(a, 9, 36, false)) {
                            return null;
                        }
                    } else if (!a.mergeItemStack(a, 9, 45, false)) {
                        return null;
                    }
                }
                v0 = a;
            }
            v2 = a;
            if (v0.itemDamage == 0) {
                v2.putStack(null);
                v3 = a;
            } else {
                v2.onSlotChanged();
                v3 = a;
            }
            if (v3.itemDamage == a.itemDamage) {
                return null;
            }
            a.onPickupFromSlot(a, a);
        }
        return a;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        return true;
    }

    @Override
    public void onCraftMatrixChanged(IInventory a) {
        ContainerPlayer a2;
        ContainerPlayer containerPlayer = a2;
        a2.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingRecipe(containerPlayer.craftMatrix, containerPlayer.thePlayer.worldObj));
    }

    @Override
    public boolean canMergeSlot(ItemStack a, Slot a2) {
        ContainerPlayer a3;
        if (a2.inventory != a3.craftResult && super.canMergeSlot(a, a2)) {
            return true;
        }
        return false;
    }
}


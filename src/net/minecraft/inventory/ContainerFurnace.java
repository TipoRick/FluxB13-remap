/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.inventory.SlotFurnaceOutput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;

public class ContainerFurnace
extends Container {
    private final IInventory tileFurnace;
    private int field_178152_f;
    private int field_178153_g;
    private int field_178154_h;
    private int field_178155_i;

    /*
     * WARNING - void declaration
     */
    public ContainerFurnace(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        int a;
        void a2;
        void a3;
        ContainerFurnace a4;
        ContainerFurnace containerFurnace = a4;
        containerFurnace.tileFurnace = iInventory;
        ContainerFurnace containerFurnace2 = a4;
        containerFurnace.addSlotToContainer(new Slot((IInventory)a3, 0, 56, 17));
        a4.addSlotToContainer(new SlotFurnaceFuel((IInventory)a3, 1, 56, 53));
        a4.addSlotToContainer(new SlotFurnaceOutput(a2.player, (IInventory)a3, 2, 116, 35));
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
                a4.addSlotToContainer(new Slot((IInventory)a2, n3, n4, 84 + a * 18));
                n2 = ++a5;
            }
            n = ++a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a++;
            a4.addSlotToContainer(new Slot((IInventory)a2, n6, 8 + n6 * 18, 142));
            n5 = a;
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerFurnace a2;
        return a2.tileFurnace.isUseableByPlayer(a);
    }

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerFurnace a2;
        ContainerFurnace containerFurnace = a2;
        ICrafting iCrafting = a;
        super.onCraftGuiOpened(iCrafting);
        iCrafting.sendAllWindowProperties(containerFurnace, a2.tileFurnace);
    }

    @Override
    public void detectAndSendChanges() {
        int a;
        ContainerFurnace a2;
        super.resetDrag();
        int n = a = 0;
        while (n < a2.inventoryItemStacks.size()) {
            ICrafting a3 = (ICrafting)a2.inventoryItemStacks.get(a);
            ContainerFurnace containerFurnace = a2;
            if (containerFurnace.field_178155_i != containerFurnace.tileFurnace.getField(2)) {
                ContainerFurnace containerFurnace2 = a2;
                a3.sendProgressBarUpdate(containerFurnace2, 2, containerFurnace2.tileFurnace.getField(2));
            }
            ContainerFurnace containerFurnace3 = a2;
            if (containerFurnace3.field_178153_g != containerFurnace3.tileFurnace.getField(0)) {
                ContainerFurnace containerFurnace4 = a2;
                a3.sendProgressBarUpdate(containerFurnace4, 0, containerFurnace4.tileFurnace.getField(0));
            }
            ContainerFurnace containerFurnace5 = a2;
            if (containerFurnace5.field_178152_f != containerFurnace5.tileFurnace.getField(1)) {
                ContainerFurnace containerFurnace6 = a2;
                a3.sendProgressBarUpdate(containerFurnace6, 1, containerFurnace6.tileFurnace.getField(1));
            }
            ContainerFurnace containerFurnace7 = a2;
            if (containerFurnace7.field_178154_h != containerFurnace7.tileFurnace.getField(3)) {
                ContainerFurnace containerFurnace8 = a2;
                a3.sendProgressBarUpdate(containerFurnace8, 3, containerFurnace8.tileFurnace.getField(3));
            }
            n = ++a;
        }
        ContainerFurnace containerFurnace = a2;
        containerFurnace.field_178155_i = containerFurnace.tileFurnace.getField(2);
        containerFurnace.field_178153_g = containerFurnace.tileFurnace.getField(0);
        containerFurnace.field_178152_f = containerFurnace.tileFurnace.getField(1);
        containerFurnace.field_178154_h = containerFurnace.tileFurnace.getField(3);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        ItemStack a3;
        block11: {
            ItemStack itemStack;
            ItemStack itemStack2;
            ItemStack a4;
            Slot a5;
            block13: {
                block16: {
                    ContainerFurnace a6;
                    block14: {
                        block18: {
                            block17: {
                                block15: {
                                    block12: {
                                        a3 = null;
                                        a5 = (Slot)a6.field_178155_i.get(a2);
                                        if (a5 == null || !a5.getHasStack()) break block11;
                                        a4 = a5.getStack();
                                        a3 = a4.copy();
                                        if (a2 != 2) break block12;
                                        if (!a6.mergeItemStack(a4, 3, 39, true)) {
                                            return null;
                                        }
                                        a5.onSlotChange(a4, a3);
                                        itemStack2 = a4;
                                        break block13;
                                    }
                                    if (a2 == 1 || a2 == 0) break block14;
                                    if (FurnaceRecipes.instance().getSmeltingResult(a4) == null) break block15;
                                    if (!a6.mergeItemStack(a4, 0, 1, false)) {
                                        return null;
                                    }
                                    break block16;
                                }
                                if (!TileEntityFurnace.isItemFuel(a4)) break block17;
                                if (!a6.mergeItemStack(a4, 1, 2, false)) {
                                    return null;
                                }
                                break block16;
                            }
                            if (a2 < 3) break block18;
                            if (a2 >= 30) break block18;
                            if (!a6.mergeItemStack(a4, 30, 39, false)) {
                                return null;
                            }
                            break block16;
                        }
                        if (a2 >= 30) {
                            if (a2 < 39) {
                                if (!a6.mergeItemStack(a4, 3, 30, false)) {
                                    return null;
                                }
                            }
                        }
                        break block16;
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
    public void updateProgressBar(int a, int a2) {
        ContainerFurnace a3;
        a3.tileFurnace.setField(a, a2);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon$BeaconSlot;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBeacon
extends Container {
    private IInventory tileBeacon;
    private final ContainerBeacon$BeaconSlot beaconSlot;

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block10: {
            block12: {
                block14: {
                    block15: {
                        block13: {
                            block11: {
                                a = null;
                                a = (Slot)a.beaconSlot.get(a);
                                if (a == null || !a.getHasStack()) break block10;
                                a = a.getStack();
                                a = a.copy();
                                if (a != 0) break block11;
                                if (!a.mergeItemStack(a, (int)true, 37, true)) {
                                    return null;
                                }
                                a.onSlotChange(a, a);
                                v0 = a;
                                break block12;
                            }
                            if (a.beaconSlot.getHasStack() || !a.beaconSlot.isItemValid(a)) break block13;
                            if (a.itemDamage != 1) break block13;
                            if (!a.mergeItemStack(a, (int)false, 1, false)) {
                                return null;
                            }
                            break block14;
                        }
                        if (a < 1) break block15;
                        if (a >= 28) break block15;
                        if (!a.mergeItemStack(a, 28, 37, false)) {
                            return null;
                        }
                        break block14;
                    }
                    if (a < 28) ** GOTO lbl-1000
                    if (a < 37) {
                        if (!a.mergeItemStack(a, 1, 28, false)) {
                            return null;
                        }
                    } else if (!a.mergeItemStack(a, 1, 37, false)) {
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
        ContainerBeacon a2;
        return a2.tileBeacon.isUseableByPlayer(a);
    }

    public IInventory func_180611_e() {
        ContainerBeacon a;
        return a.tileBeacon;
    }

    @Override
    public void updateProgressBar(int a, int a2) {
        ContainerBeacon a3;
        a3.tileBeacon.setField(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public ContainerBeacon(IInventory iInventory, IInventory iInventory2) {
        void a;
        int a2;
        void a3;
        ContainerBeacon a4;
        this.tileBeacon = iInventory2;
        this.beaconSlot = new ContainerBeacon$BeaconSlot(a4, (IInventory)a3, 0, 136, 110);
        a4.addSlotToContainer(this.beaconSlot);
        int a5 = 36;
        int a6 = 137;
        boolean bl = false;
        int n = a2;
        while (true) {
            int a7;
            if (n >= 3) break;
            int n2 = a7 = 0;
            while (true) {
                if (n2 >= 9) break;
                int n3 = a7 + a2 * 9 + 9;
                int n4 = a5 + a7 * 18;
                a4.addSlotToContainer(new Slot((IInventory)a, n3, n4, a6 + a2 * 18));
                n2 = ++a7;
            }
            n = ++a2;
        }
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a2++;
            a4.addSlotToContainer(new Slot((IInventory)a, n6, a5 + n6 * 18, 58 + a6));
            n5 = a2;
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerBeacon a2;
        ContainerBeacon containerBeacon = a2;
        ICrafting iCrafting = a;
        super.onCraftGuiOpened(iCrafting);
        iCrafting.sendAllWindowProperties(containerBeacon, a2.tileBeacon);
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerBeacon a2;
        EntityPlayer entityPlayer = a;
        super.onContainerClosed(entityPlayer);
        if (entityPlayer != null && !a.worldObj.scheduledUpdatesAreImmediate) {
            ContainerBeacon containerBeacon = a2;
            ItemStack a3 = containerBeacon.beaconSlot.decrStackSize(containerBeacon.beaconSlot.getSlotStackLimit());
            if (a3 != null) {
                a.dropPlayerItemWithRandomChoice(a3, false);
            }
        }
    }
}


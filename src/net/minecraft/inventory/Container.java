/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.inventory;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;

public abstract class Container {
    public List inventoryItemStacks;
    private short transactionID;
    private Set dragSlots;
    private int windowId = 0;
    private final Set playerList;
    public int dragMode;
    public List inventorySlots;
    private int dragEvent;
    public List crafters;

    /*
     * Unable to fully structure code
     */
    public boolean mergeItemStack(ItemStack a, int a, int a, boolean a) {
        block10: {
            block11: {
                block9: {
                    a = false;
                    a = a;
                    if (a) {
                        a = a - 1;
                    }
                    if (!a.isItemEnchanted()) break block9;
                    while (a.itemDamage > 0 && (!a && a < a || a && a >= a)) {
                        a = (Slot)a.crafters.get(a);
                        a = a.getStack();
                        if (a == null || a.getItem() != a.getItem() || a.isStackable() && a.getMetadata() != a.getMetadata() || !ItemStack.areItemStacksEqual(a, a)) ** GOTO lbl34
                        a = a.itemDamage + a.itemDamage;
                        if (a <= a.getMaxDamage()) {
                            a.itemDamage = 0;
                            a.itemDamage = a;
                            a.onSlotChanged();
                            a = true;
                            v0 = a;
                        } else {
                            if (a.itemDamage < a.getMaxDamage()) {
                                v1 = a;
                                a.itemDamage -= v1.getMaxDamage() - a.itemDamage;
                                a.itemDamage = v1.getMaxDamage();
                                a.onSlotChanged();
                                a = true;
                            }
lbl34:
                            // 4 sources

                            v0 = a;
                        }
                        if (v0) {
                            --a;
                            continue;
                        }
                        ++a;
                    }
                }
                if (a.itemDamage <= 0) break block10;
                if (!a) break block11;
                a = a - 1;
                v2 = a;
                ** GOTO lbl52
            }
            a = a;
            while (true) {
                v2 = a;
lbl52:
                // 2 sources

                if ((v2 || a >= a) && (!a || a < a)) break;
                a = (Slot)a.crafters.get(a);
                a = a.getStack();
                if (a == null) {
                    v3 = a;
                    v3.putStack(a.copy());
                    v3.onSlotChanged();
                    a.itemDamage = 0;
                    a = true;
                    return true;
                }
                if (a) {
                    --a;
                    continue;
                }
                ++a;
            }
        }
        return a;
    }

    public void putStackInSlot(int a, ItemStack a2) {
        Container a3;
        a3.getSlot(a).putStack(a2);
    }

    public static int func_94534_d(int a, int a2) {
        return a & 3 | (a2 & 3) << 2;
    }

    public List getInventory() {
        Container a;
        int a2;
        ArrayList a3 = Lists.newArrayList();
        int n = a2 = 0;
        while (n < a.crafters.size()) {
            Object e = a.crafters.get(a2);
            a3.add(((Slot)e).getStack());
            n = ++a2;
        }
        return a3;
    }

    public Slot getSlot(int a) {
        Container a2;
        return (Slot)a2.crafters.get(a);
    }

    public abstract boolean getCanCraft(EntityPlayer var1);

    /*
     * Enabled aggressive block sorting
     */
    public ItemStack slotClick(int a, int a2, int a3, EntityPlayer a4) {
        Container a5;
        ItemStack a6;
        block60: {
            int n;
            int a7;
            int a8;
            int a9;
            ItemStack a10;
            block61: {
                block49: {
                    Iterator iterator;
                    int a11;
                    ItemStack a12;
                    InventoryPlayer a13;
                    block50: {
                        block52: {
                            Slot slot;
                            block57: {
                                Slot a14;
                                block55: {
                                    ItemStack a15;
                                    ItemStack a16;
                                    block58: {
                                        block59: {
                                            block56: {
                                                block54: {
                                                    block53: {
                                                        block51: {
                                                            block46: {
                                                                block48: {
                                                                    int a17;
                                                                    block47: {
                                                                        a6 = null;
                                                                        a13 = a4.inventory;
                                                                        if (a3 != 5) break block46;
                                                                        a17 = a5.windowId;
                                                                        a5.windowId = Container.extractDragMode(a2);
                                                                        if (a17 != 1) break block47;
                                                                        if (a5.windowId == 2) break block48;
                                                                    }
                                                                    if (a17 != a5.windowId) {
                                                                        a5();
                                                                        return a6;
                                                                    }
                                                                }
                                                                if (a13.getCurrentItem() == null) {
                                                                    a5();
                                                                    return a6;
                                                                }
                                                                if (a5.windowId == 0) {
                                                                    a5.dragEvent = Container.getDragEvent(a2);
                                                                    if (Container.isValidDragMode(a5.dragEvent, a4)) {
                                                                        a5.windowId = 1;
                                                                        a5.playerList.clear();
                                                                        return a6;
                                                                    }
                                                                    a5();
                                                                    return a6;
                                                                }
                                                                if (a5.windowId == 1) {
                                                                    Slot a18 = (Slot)a5.crafters.get(a);
                                                                    if (a18 == null) return a6;
                                                                    if (!Container.canAddItemToSlot(a18, a13.getCurrentItem(), true)) return a6;
                                                                    if (!a18.isItemValid(a13.getCurrentItem())) return a6;
                                                                    if (a13.getCurrentItem().itemDamage <= a5.playerList.size()) return a6;
                                                                    if (!a5.canDragIntoSlot(a18)) return a6;
                                                                    a5.playerList.add(a18);
                                                                    return a6;
                                                                }
                                                                if (a5.windowId != 2) {
                                                                    a5();
                                                                    return a6;
                                                                }
                                                                if (a5.playerList.isEmpty()) break block49;
                                                                InventoryPlayer inventoryPlayer = a13;
                                                                a12 = inventoryPlayer.getCurrentItem().copy();
                                                                a11 = inventoryPlayer.getCurrentItem().itemDamage;
                                                                iterator = a5.playerList.iterator();
                                                                break block50;
                                                            }
                                                            if (a5.windowId != 0) {
                                                                a5();
                                                                return a6;
                                                            }
                                                            if (a3 == 0) break block51;
                                                            if (a3 != 1) break block52;
                                                        }
                                                        if (a2 == 0) break block53;
                                                        if (a2 != 1) break block52;
                                                    }
                                                    if (a == -999) {
                                                        if (a13.getCurrentItem() == null) return a6;
                                                        if (a2 == 0) {
                                                            InventoryPlayer inventoryPlayer = a13;
                                                            a4.dropPlayerItemWithRandomChoice(inventoryPlayer.getCurrentItem(), true);
                                                            inventoryPlayer.setItemStack(null);
                                                        }
                                                        if (a2 != 1) return a6;
                                                        InventoryPlayer inventoryPlayer = a13;
                                                        a4.dropPlayerItemWithRandomChoice(inventoryPlayer.getCurrentItem().splitStack(1), true);
                                                        if (inventoryPlayer.getCurrentItem().itemDamage != 0) return a6;
                                                        a13.setItemStack(null);
                                                        return a6;
                                                    }
                                                    if (a3 == 1) {
                                                        if (a < 0) {
                                                            return null;
                                                        }
                                                        Slot a19 = (Slot)a5.crafters.get(a);
                                                        if (a19 == null) return a6;
                                                        if (!a19.canTakeStack(a4)) return a6;
                                                        ItemStack a20 = a5.transferStackInSlot(a4, a);
                                                        if (a20 == null) return a6;
                                                        ItemStack itemStack = a20;
                                                        Item a21 = itemStack.getItem();
                                                        a6 = itemStack.copy();
                                                        if (a19.getStack() == null) return a6;
                                                        if (a19.getStack().getItem() != a21) return a6;
                                                        a5.retrySlotClick(a, a2, true, a4);
                                                        return a6;
                                                    }
                                                    if (a < 0) {
                                                        return null;
                                                    }
                                                    a14 = (Slot)a5.crafters.get(a);
                                                    if (a14 == null) return a6;
                                                    a16 = a14.getStack();
                                                    a15 = a13.getCurrentItem();
                                                    if (a16 != null) {
                                                        a6 = a16.copy();
                                                    }
                                                    if (a16 != null) break block54;
                                                    if (a15 != null && a14.isItemValid(a15)) {
                                                        int a22 = a2 == 0 ? a15.itemDamage : 1;
                                                        if (a22 > a14.getItemStackLimit(a15)) {
                                                            a22 = a14.getItemStackLimit(a15);
                                                        }
                                                        if (a15.itemDamage >= a22) {
                                                            a14.putStack(a15.splitStack(a22));
                                                        }
                                                        if (a15.itemDamage == 0) {
                                                            a13.setItemStack(null);
                                                        }
                                                    }
                                                    break block55;
                                                }
                                                if (!a14.canTakeStack(a4)) break block55;
                                                if (a15 != null) break block56;
                                                ItemStack itemStack = a16;
                                                int a23 = a2 == 0 ? itemStack.itemDamage : (itemStack.itemDamage + 1) / 2;
                                                ItemStack a24 = a14.decrStackSize(a23);
                                                a13.setItemStack(a24);
                                                if (a16.itemDamage == 0) {
                                                    a14.putStack(null);
                                                }
                                                Slot slot2 = a14;
                                                slot = slot2;
                                                slot2.onPickupFromSlot(a4, a13.getCurrentItem());
                                                break block57;
                                            }
                                            if (!a14.isItemValid(a15)) break block58;
                                            if (a16.getItem() != a15.getItem() || a16.getMetadata() != a15.getMetadata() || !ItemStack.areItemStacksEqual(a16, a15)) break block59;
                                            int a25 = a2 == 0 ? a15.itemDamage : 1;
                                            if (a25 > a14.getItemStackLimit(a15) - a16.itemDamage) {
                                                a25 = a14.getItemStackLimit(a15) - a16.itemDamage;
                                            }
                                            if (a25 > a15.getMaxDamage() - a16.itemDamage) {
                                                a25 = a15.getMaxDamage() - a16.itemDamage;
                                            }
                                            ItemStack itemStack = a15;
                                            itemStack.splitStack(a25);
                                            if (itemStack.itemDamage == 0) {
                                                a13.setItemStack(null);
                                            }
                                            a16.itemDamage += a25;
                                            slot = a14;
                                            break block57;
                                        }
                                        if (a15.itemDamage > a14.getItemStackLimit(a15)) break block55;
                                        Slot slot3 = a14;
                                        slot = slot3;
                                        slot3.putStack(a15);
                                        a13.setItemStack(a16);
                                        break block57;
                                    }
                                    if (a16.getItem() == a15.getItem()) {
                                        int a26;
                                        if (a15.getMaxDamage() > 1 && (!a16.isStackable() || a16.getMetadata() == a15.getMetadata()) && ItemStack.areItemStacksEqual(a16, a15) && (a26 = a16.itemDamage) > 0 && a26 + a15.itemDamage <= a15.getMaxDamage()) {
                                            int n2 = a26;
                                            a15.itemDamage += n2;
                                            a16 = a14.decrStackSize(n2);
                                            if (a16.itemDamage == 0) {
                                                a14.putStack(null);
                                            }
                                            a14.onPickupFromSlot(a4, a13.getCurrentItem());
                                        }
                                    }
                                }
                                slot = a14;
                            }
                            slot.onSlotChanged();
                            return a6;
                        }
                        if (a3 == 2 && a2 >= 0) {
                            if (a2 < 9) {
                                Slot a27 = (Slot)a5.crafters.get(a);
                                if (!a27.canTakeStack(a4)) return a6;
                                ItemStack a28 = a13.removeStackFromSlot(a2);
                                boolean a29 = a28 == null || a27.inventory == a13 && a27.isItemValid(a28);
                                int a30 = -1;
                                if (!a29) {
                                    a30 = a13.getInventoryStackLimit();
                                    a29 |= a30 > -1;
                                }
                                if (a27.getHasStack() && a29) {
                                    Slot slot = a27;
                                    ItemStack a31 = slot.getStack();
                                    a13.setInventorySlotContents(a2, a31.copy());
                                    if (!(slot.inventory == a13 && a27.isItemValid(a28) || a28 == null)) {
                                        if (a30 <= -1) return a6;
                                        Slot slot4 = a27;
                                        a13.addItemStackToInventory(a28);
                                        slot4.decrStackSize(a31.itemDamage);
                                        slot4.putStack(null);
                                        a27.onPickupFromSlot(a4, a31);
                                        return a6;
                                    }
                                    a27.decrStackSize(a31.itemDamage);
                                    Slot slot5 = a27;
                                    slot5.putStack(a28);
                                    slot5.onPickupFromSlot(a4, a31);
                                    return a6;
                                }
                                if (a27.getHasStack()) return a6;
                                if (a28 == null) return a6;
                                if (!a27.isItemValid(a28)) return a6;
                                a13.setInventorySlotContents(a2, null);
                                a27.putStack(a28);
                                return a6;
                            }
                        }
                        if (a3 == 3 && a4.capabilities.isCreativeMode && a13.getCurrentItem() == null && a >= 0) {
                            ItemStack a28;
                            Slot a32 = (Slot)a5.crafters.get(a);
                            if (a32 == null) return a6;
                            if (!a32.getHasStack()) return a6;
                            ItemStack itemStack = a28 = a32.getStack().copy();
                            itemStack.itemDamage = itemStack.getMaxDamage();
                            a13.setItemStack(itemStack);
                            return a6;
                        }
                        if (a3 == 4 && a13.getCurrentItem() == null && a >= 0) {
                            Slot a33 = (Slot)a5.crafters.get(a);
                            if (a33 == null) return a6;
                            if (!a33.getHasStack()) return a6;
                            if (!a33.canTakeStack(a4)) return a6;
                            ItemStack a34 = a33.decrStackSize(a2 == 0 ? 1 : a33.getStack().itemDamage);
                            EntityPlayer entityPlayer = a4;
                            a33.onPickupFromSlot(entityPlayer, a34);
                            entityPlayer.dropPlayerItemWithRandomChoice(a34, true);
                            return a6;
                        }
                        if (a3 != 6) return a6;
                        if (a < 0) return a6;
                        Slot a35 = (Slot)a5.crafters.get(a);
                        a10 = a13.getCurrentItem();
                        if (a10 == null || a35 != null && a35.getHasStack() && a35.canTakeStack(a4)) break block60;
                        int n3 = a2 == 0 ? 0 : (a9 = a5.crafters.size() - 1);
                        a8 = a2 == 0 ? 1 : -1;
                        n = a7 = 0;
                        break block61;
                    }
                    while (iterator.hasNext()) {
                        Slot a24 = (Slot)iterator.next();
                        if (a24 == null) continue;
                        if (!Container.canAddItemToSlot(a24, a13.getCurrentItem(), true) || !a24.isItemValid(a13.getCurrentItem()) || a13.getCurrentItem().itemDamage < a5.playerList.size() || !a5.canDragIntoSlot(a24)) continue;
                        ItemStack a36 = a12.copy();
                        int a37 = a24.getHasStack() ? a24.getStack().itemDamage : 0;
                        Container container = a5;
                        ItemStack itemStack = a36;
                        Container.computeStackSize(container.playerList, container.dragEvent, itemStack, a37);
                        if (itemStack.itemDamage > a36.getMaxDamage()) {
                            a36.itemDamage = a36.getMaxDamage();
                        }
                        if (a36.itemDamage > a24.getItemStackLimit(a36)) {
                            a36.itemDamage = a24.getItemStackLimit(a36);
                        }
                        a11 -= a36.itemDamage - a37;
                        a24.putStack(a36);
                    }
                    a12.itemDamage = a11;
                    if (a12.itemDamage <= 0) {
                        a12 = null;
                    }
                    a13.setItemStack(a12);
                }
                a5();
                return a6;
            }
            while (n < 2) {
                int a38;
                int n4 = a9;
                while (n4 >= 0 && a38 < a5.crafters.size() && a10.itemDamage < a10.getMaxDamage()) {
                    Slot a39 = (Slot)a5.crafters.get(a38);
                    if (a39.getHasStack()) {
                        if (Container.canAddItemToSlot(a39, a10, true) && a39.canTakeStack(a4) && a5.canMergeSlot(a10, a39) && (a7 != 0 || a39.getStack().itemDamage != a39.getStack().getMaxDamage())) {
                            ItemStack itemStack = a10;
                            Slot slot = a39;
                            int a40 = Math.min(itemStack.getMaxDamage() - a10.itemDamage, slot.getStack().itemDamage);
                            ItemStack a41 = slot.decrStackSize(a40);
                            itemStack.itemDamage += a40;
                            if (a41.itemDamage <= 0) {
                                a39.putStack(null);
                            }
                            a39.onPickupFromSlot(a4, a41);
                        }
                    }
                    n4 = a38 + a8;
                }
                n = ++a7;
            }
        }
        a5.resetDrag();
        return a6;
    }

    public void putStacksInSlots(ItemStack[] a) {
        int a2;
        int n = a2 = 0;
        while (n < a.length) {
            Container a3;
            a3.getSlot(a2).putStack(a[a2++]);
            n = a2;
        }
    }

    public static String method2392(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5;
        int cfr_ignored_0 = 4 << 4 ^ (2 ^ 5) << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4;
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

    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        Container a3;
        Slot a4 = (Slot)a3.crafters.get(a2);
        if (a4 != null) {
            return a4.getStack();
        }
        return null;
    }

    public void onCraftGuiOpened(ICrafting a) {
        Container a2;
        if (a2.inventoryItemStacks.contains(a)) {
            throw new IllegalArgumentException("Listener already listening");
        }
        a2.inventoryItemStacks.add(a);
        Container container = a2;
        a.updateCraftingInventory(container, container.getInventory());
        container.resetDrag();
    }

    public short getNextTransactionID(InventoryPlayer a) {
        Container a2;
        Container container = a2;
        container.transactionID = (short)(container.transactionID + 1);
        return container.transactionID;
    }

    public Container() {
        Container a;
        a.playerList.clear();
    }

    public void detectAndSendChanges() {
        Container a;
        Container container = a;
        Container container2 = a;
        a();
        a.inventorySlots = Lists.newArrayList();
        container2.crafters = Lists.newArrayList();
        container.dragEvent = -1;
        container2.playerList = Sets.newHashSet();
        container.inventoryItemStacks = Lists.newArrayList();
        container.dragSlots = Sets.newHashSet();
    }

    public static int extractDragMode(int a) {
        return a & 3;
    }

    public Slot getSlotFromInventory(IInventory a, int a2) {
        Container a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.crafters.size()) {
            Slot a5 = (Slot)a3.crafters.get(a4);
            if (a5.isHere(a, a2)) {
                return a5;
            }
            n = ++a4;
        }
        return null;
    }

    public void updateProgressBar(int a, int a2) {
    }

    public void setCanCraft(EntityPlayer a, boolean a2) {
        Container a3;
        if (a2) {
            a3.dragSlots.remove(a);
            return;
        }
        a3.dragSlots.add(a);
    }

    public static void computeStackSize(Set a, int a2, ItemStack a3, int a4) {
        switch (a2) {
            case 0: {
                ItemStack itemStack = a3;
                while (false) {
                }
                ItemStack itemStack2 = itemStack;
                itemStack.itemDamage = MathHelper.floor_float((float)itemStack.itemDamage / (float)a.size());
                break;
            }
            case 1: {
                ItemStack itemStack2 = a3;
                a3.itemDamage = 1;
                break;
            }
            case 2: {
                a3.itemDamage = a3.getItem().getMaxDamage();
            }
            default: {
                ItemStack itemStack2 = a3;
            }
        }
        itemStack2.itemDamage += a4;
    }

    public static boolean canAddItemToSlot(Slot a, ItemStack a2, boolean a3) {
        boolean a4 = a == null || !a.getHasStack();
        if (a != null && a.getHasStack() && a2 != null && a2.isItemStackEqual(a.getStack()) && ItemStack.areItemStacksEqual(a.getStack(), a2)) {
            a4 |= a.getStack().itemDamage + (a3 ? 0 : a2.itemDamage) <= a2.getMaxDamage();
        }
        return a4;
    }

    public void onCraftMatrixChanged(IInventory a) {
        Container a2;
        a2.resetDrag();
    }

    /*
     * WARNING - void declaration
     */
    public void resetDrag() {
        Container a;
        int a2;
        int n = a2 = 0;
        while (n < a.crafters.size()) {
            ItemStack a3 = ((Slot)a.crafters.get(a2)).getStack();
            ItemStack a4 = (ItemStack)a.inventorySlots.get(a2);
            if (!ItemStack.areItemsEqual(a4, a3)) {
                void a5;
                a4 = a3 == null ? null : a3.copy();
                a.inventorySlots.set(a2, a4);
                boolean bl = false;
                void v1 = a5;
                while (v1 < a.inventoryItemStacks.size()) {
                    ((ICrafting)a.inventoryItemStacks.get((int)(++a5))).sendSlotContents(a, a2, a4);
                    v1 = a5;
                }
            }
            n = ++a2;
        }
    }

    public boolean canInteractWith(EntityPlayer a) {
        Container a2;
        if (!a2.dragSlots.contains(a)) {
            return true;
        }
        return false;
    }

    public boolean canDragIntoSlot(Slot a) {
        return true;
    }

    public static int calcRedstoneFromInventory(IInventory a) {
        int a2;
        if (a == null) {
            return 0;
        }
        int a3 = 0;
        float a4 = 0.0f;
        int n = a2 = 0;
        while (n < a.getInventoryStackLimit()) {
            ItemStack a5 = a.getStackInSlot(a2);
            if (a5 != null) {
                ++a3;
                a4 += (float)a5.itemDamage / (float)Math.min(a.getFieldCount(), a5.getMaxDamage());
            }
            n = ++a2;
        }
        return MathHelper.floor_float((a4 /= (float)a.getInventoryStackLimit()) * 14.0f) + (a3 > 0 ? 1 : 0);
    }

    public boolean enchantItem(EntityPlayer a, int a2) {
        return false;
    }

    public void retrySlotClick(int a, int a2, boolean a3, EntityPlayer a4) {
        Container a5;
        a5.slotClick(a, a2, 1, a4);
    }

    public static int calcRedstone(TileEntity a) {
        if (a instanceof IInventory) {
            return Container.calcRedstoneFromInventory((IInventory)((Object)a));
        }
        return 0;
    }

    public static int getDragEvent(int a) {
        return a >> 2 & 3;
    }

    public static boolean isValidDragMode(int a, EntityPlayer a2) {
        if (a == 0) {
            return true;
        }
        if (a == 1) {
            return true;
        }
        if (a == 2 && a2.capabilities.isCreativeMode) {
            return true;
        }
        return false;
    }

    public void removeCraftingFromCrafters(ICrafting a) {
        Container a2;
        a2.inventoryItemStacks.remove(a);
    }

    public Slot addSlotToContainer(Slot a) {
        Container a2;
        Container container = a2;
        a.slotNumber = container.crafters.size();
        container.crafters.add(a);
        container.inventorySlots.add(null);
        return a;
    }

    public void onContainerClosed(EntityPlayer a) {
        InventoryPlayer a2 = a.inventory;
        if (a2.getCurrentItem() != null) {
            InventoryPlayer inventoryPlayer = a2;
            a.dropPlayerItemWithRandomChoice(inventoryPlayer.getCurrentItem(), false);
            inventoryPlayer.setItemStack(null);
        }
    }

    public boolean canMergeSlot(ItemStack a, Slot a2) {
        return true;
    }
}


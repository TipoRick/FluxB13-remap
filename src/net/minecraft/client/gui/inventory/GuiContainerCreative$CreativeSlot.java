/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class GuiContainerCreative$CreativeSlot
extends Slot {
    private final Slot slot;
    public final GuiContainerCreative field_148333_a;

    @Override
    public ItemStack getStack() {
        GuiContainerCreative$CreativeSlot a;
        return a.slot.getStack();
    }

    /*
     * WARNING - void declaration
     */
    public GuiContainerCreative$CreativeSlot(GuiContainerCreative guiContainerCreative, Slot slot, int n) {
        void a;
        void a2;
        GuiContainerCreative$CreativeSlot a3;
        void a4;
        a3.field_148333_a = a4;
        super(a2.inventory, (int)a, 0, 0);
        a3.slot = slot;
    }

    @Override
    public void putStack(ItemStack a) {
        GuiContainerCreative$CreativeSlot a2;
        a2.slot.putStack(a);
    }

    @Override
    public void onSlotChanged() {
        GuiContainerCreative$CreativeSlot a;
        a.slot.onSlotChanged();
    }

    @Override
    public String getSlotTexture() {
        GuiContainerCreative$CreativeSlot a;
        return a.slot.getSlotTexture();
    }

    @Override
    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        GuiContainerCreative$CreativeSlot a3;
        a3.slot.onPickupFromSlot(a, a2);
    }

    public static Slot access$100(GuiContainerCreative$CreativeSlot a) {
        return a.slot;
    }

    @Override
    public boolean getHasStack() {
        GuiContainerCreative$CreativeSlot a;
        return a.slot.getHasStack();
    }

    @Override
    public int getSlotStackLimit() {
        GuiContainerCreative$CreativeSlot a;
        return a.slot.getSlotStackLimit();
    }

    @Override
    public int getItemStackLimit(ItemStack a) {
        GuiContainerCreative$CreativeSlot a2;
        return a2.slot.getItemStackLimit(a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        GuiContainerCreative$CreativeSlot a2;
        return a2.slot.isItemValid(a);
    }

    @Override
    public ItemStack decrStackSize(int a) {
        GuiContainerCreative$CreativeSlot a2;
        return a2.slot.decrStackSize(a);
    }

    @Override
    public boolean isHere(IInventory a, int a2) {
        GuiContainerCreative$CreativeSlot a3;
        return a3.slot.isHere(a, a2);
    }
}


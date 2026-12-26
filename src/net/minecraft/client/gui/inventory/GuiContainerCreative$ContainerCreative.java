/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.inventory;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class GuiContainerCreative$ContainerCreative
extends Container {
    public List itemList = Lists.newArrayList();

    public void scrollTo(float a) {
        int a2;
        GuiContainerCreative$ContainerCreative a3;
        int a4 = (a3.itemList.size() + 9 - 1) / 9 - 5;
        int a5 = (int)((double)(a * (float)a4) + 0.5);
        if (a5 < 0) {
            a5 = 0;
        }
        int n = a2 = 0;
        while (true) {
            int a6;
            if (n >= 5) break;
            int n2 = a6 = 0;
            while (true) {
                if (n2 >= 9) break;
                int a7 = a6 + (a2 + a5) * 9;
                if (a7 >= 0 && a7 < a3.itemList.size()) {
                    GuiContainerCreative.access$000().setInventorySlotContents(a6 + a2 * 9, (ItemStack)a3.itemList.get(a7));
                } else {
                    GuiContainerCreative.access$000().setInventorySlotContents(a6 + a2 * 9, null);
                }
                n2 = ++a6;
            }
            n = ++a2;
        }
    }

    @Override
    public boolean canDragIntoSlot(Slot a) {
        block3: {
            block2: {
                if (a.inventory instanceof InventoryPlayer) break block2;
                if (a.yDisplayPosition <= 90) break block3;
                if (a.slotIndex > 162) break block3;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean canMergeSlot(ItemStack a, Slot a2) {
        if (a2.yDisplayPosition > 90) {
            return true;
        }
        return false;
    }

    @Override
    public void retrySlotClick(int a, int a2, boolean a3, EntityPlayer a4) {
    }

    public boolean func_148328_e() {
        GuiContainerCreative$ContainerCreative a;
        if (a.itemList.size() > 45) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a2) {
        Slot a3;
        GuiContainerCreative$ContainerCreative a4;
        if (a2 >= a4.crafters.size() - 9 && a2 < a4.crafters.size() && (a3 = (Slot)a4.crafters.get(a2)) != null && a3.getHasStack()) {
            a3.putStack(null);
        }
        return null;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        return true;
    }

    public GuiContainerCreative$ContainerCreative(EntityPlayer entityPlayer) {
        int a;
        GuiContainerCreative$ContainerCreative a2;
        InventoryPlayer a3 = entityPlayer.inventory;
        int n = a = 0;
        while (true) {
            int a4;
            if (n >= 5) break;
            int n2 = a4 = 0;
            while (true) {
                if (n2 >= 9) break;
                int n3 = a * 9 + a4;
                int n4 = 9 + a4 * 18;
                a2.addSlotToContainer(new Slot(GuiContainerCreative.access$000(), n3, n4, 18 + a * 18));
                n2 = ++a4;
            }
            n = ++a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a++;
            a2.addSlotToContainer(new Slot(a3, n6, 9 + n6 * 18, 112));
            n5 = a;
        }
        a2.scrollTo(0.0f);
    }
}


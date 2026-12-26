/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public class CreativeCrafting
implements ICrafting {
    private final Minecraft mc;

    @Override
    public void updateCraftingInventory(Container a, List a2) {
    }

    @Override
    public void sendAllWindowProperties(Container a, IInventory a2) {
    }

    public CreativeCrafting(Minecraft minecraft) {
        CreativeCrafting a;
        a.mc = minecraft;
    }

    @Override
    public void sendSlotContents(Container a, int a2, ItemStack a3) {
        CreativeCrafting a4;
        a4.mc.playerController.sendSlotPacket(a3, a2);
    }

    @Override
    public void sendProgressBarUpdate(Container a, int a2, int a3) {
    }
}


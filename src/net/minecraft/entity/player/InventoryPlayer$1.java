/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

import java.util.concurrent.Callable;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;

public class InventoryPlayer$1
implements Callable {
    public final InventoryPlayer field_96633_b;
    public final ItemStack field_96634_a;

    /*
     * WARNING - void declaration
     */
    public InventoryPlayer$1(InventoryPlayer inventoryPlayer, ItemStack itemStack) {
        InventoryPlayer$1 a;
        void a2;
        a.field_96633_b = a2;
        a.field_96634_a = itemStack;
    }

    public String call() throws Exception {
        InventoryPlayer$1 a;
        return a.field_96634_a.getDisplayName();
    }
}


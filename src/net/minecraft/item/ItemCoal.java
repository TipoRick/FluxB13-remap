/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemCoal
extends Item {
    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubItems(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, 0));
        a2.add(new ItemStack((Item)a, 1, 1));
    }

    public ItemCoal() {
        ItemCoal a;
        ItemCoal itemCoal = a;
        itemCoal.setHasSubtypes(true);
        a.setMaxDamage(0);
        a.setCreativeTab(CreativeTabs.tabBrewing);
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        if (a.getMetadata() == 1) {
            return "item.charcoal";
        }
        return "item.coal";
    }
}


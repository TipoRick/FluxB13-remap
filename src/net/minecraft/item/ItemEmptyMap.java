/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMapBase;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.storage.MapData;

public class ItemEmptyMap
extends ItemMapBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemEmptyMap a4;
        void a5;
        ItemStack a6 = new ItemStack(Items.filled_map, 1, a2.getUniqueDataId("map"));
        String a7 = new StringBuilder().insert(0, "map_").append(a6.getMetadata()).toString();
        MapData mapData = new MapData(a7);
        ItemStack itemStack = a;
        a2.setItemData(a7, (WorldSavedData)a5);
        void v1 = a5;
        a5.scale = 0;
        v1.calculateMapCenter(a3.movedDistance, a3.limbSwingAmount, a5.scale);
        a5.dimension = (byte)a2.provider.getAverageGroundLevel();
        v1.markDirty();
        --itemStack.itemDamage;
        if (itemStack.itemDamage <= 0) {
            return a6;
        }
        if (!a3.inventory.addItemStackToInventory(a6.copy())) {
            a3.dropPlayerItemWithRandomChoice(a6, false);
        }
        a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return a;
    }

    public ItemEmptyMap() {
        ItemEmptyMap a;
        ItemEmptyMap itemEmptyMap = a;
        itemEmptyMap.setCreativeTab(CreativeTabs.tabMaterials);
    }
}


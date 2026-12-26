/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemLeaves
extends ItemBlock {
    private final BlockLeaves leaves;

    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        ItemLeaves a3;
        ItemLeaves itemLeaves = a3;
        return itemLeaves.leaves.getSaplingDropChance(itemLeaves.leaves.getStateById(a.getMetadata()));
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemLeaves a2;
        return new StringBuilder().insert(0, super.getUnlocalizedName()).append(".").append(a2.leaves.getWoodType(a.getMetadata()).getName()).toString();
    }

    /*
     * WARNING - void declaration
     */
    public ItemLeaves(BlockLeaves blockLeaves) {
        ItemLeaves a;
        void a2;
        void v0 = a2;
        super((Block)v0);
        a.leaves = v0;
        a.setMaxDamage(0);
        a.setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int a) {
        return a | 4;
    }
}


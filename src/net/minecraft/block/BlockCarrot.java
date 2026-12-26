/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockCrops;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockCarrot
extends BlockCrops {
    @Override
    public Item getSeed() {
        return Items.flower_pot;
    }

    @Override
    public Item getCrop() {
        return Items.flower_pot;
    }

    public BlockCarrot() {
        BlockCarrot a;
    }
}


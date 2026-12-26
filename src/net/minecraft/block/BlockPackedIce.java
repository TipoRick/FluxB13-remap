/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class BlockPackedIce
extends Block {
    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    public BlockPackedIce() {
        BlockPackedIce a;
        BlockPackedIce blockPackedIce = a;
        super(Material.lava);
        blockPackedIce.blockParticleGravity = 0.98f;
        blockPackedIce.setCreativeTab(CreativeTabs.tabDecorations);
    }
}


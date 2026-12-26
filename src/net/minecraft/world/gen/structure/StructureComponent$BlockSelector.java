/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public abstract class StructureComponent$BlockSelector {
    public IBlockState blockstate = Blocks.obsidian.getDefaultState();

    public abstract void selectBlocks(Random var1, int var2, int var3, int var4, boolean var5);

    public IBlockState getBlockState() {
        StructureComponent$BlockSelector a;
        return a.blockstate;
    }

    public StructureComponent$BlockSelector() {
        StructureComponent$BlockSelector a;
    }
}


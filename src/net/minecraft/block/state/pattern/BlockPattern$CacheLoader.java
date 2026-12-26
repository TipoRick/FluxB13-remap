/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheLoader
 */
package net.minecraft.block.state.pattern;

import com.google.common.cache.CacheLoader;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockPattern$CacheLoader
extends CacheLoader {
    private final World world;
    private final boolean field_181626_b;

    public BlockWorldState load(BlockPos a) throws Exception {
        BlockPattern$CacheLoader a2;
        return new BlockWorldState(a2.world, a, a2.field_181626_b);
    }

    /*
     * WARNING - void declaration
     */
    public BlockPattern$CacheLoader(World world, boolean bl) {
        void a;
        BlockPattern$CacheLoader a2;
        BlockPattern$CacheLoader blockPattern$CacheLoader = a2;
        blockPattern$CacheLoader.world = a;
        blockPattern$CacheLoader.field_181626_b = bl;
    }
}


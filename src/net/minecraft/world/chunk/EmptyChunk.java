/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.Chunk$EnumCreateEntityType;

public class EmptyChunk
extends Chunk {
    @Override
    public Block getBlock(BlockPos a) {
        return Blocks.obsidian;
    }

    @Override
    public void getEntitiesOfTypeWithinAAAB(Class a, AxisAlignedBB a2, List a3, Predicate a4) {
    }

    @Override
    public int getLightSubtracted(BlockPos a, int a2) {
        return 0;
    }

    @Override
    public boolean canSeeSky(BlockPos a) {
        return false;
    }

    @Override
    public boolean isAtLocation(int a, int a2) {
        return true;
    }

    @Override
    public int getHeightValue(int a, int a2) {
        return 0;
    }

    public EmptyChunk(World a, int a2, int a3) {
        super(a, a2, a3);
        EmptyChunk a4;
    }

    @Override
    public boolean needsSaving(boolean a) {
        return false;
    }

    @Override
    public int getBlockLightOpacity(BlockPos a) {
        return 0;
    }

    @Override
    public void getEntitiesWithinAABBForEntity(Entity a, AxisAlignedBB a2, List a3, Predicate a4) {
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public void setLightFor(EnumSkyBlock a, BlockPos a2, int a3) {
    }

    public void generateHeightMap() {
    }

    @Override
    public void removeTileEntity(BlockPos a) {
    }

    @Override
    public void addTileEntity(TileEntity a) {
    }

    @Override
    public void generateSkylightMap() {
    }

    @Override
    public void addEntity(Entity a) {
    }

    @Override
    public TileEntity getTileEntity(BlockPos a, Chunk$EnumCreateEntityType a2) {
        return null;
    }

    @Override
    public void onChunkLoad() {
    }

    @Override
    public void removeEntity(Entity a) {
    }

    @Override
    public void onChunkUnload() {
    }

    @Override
    public Random getRandomWithSeed(long a) {
        EmptyChunk a2;
        EmptyChunk emptyChunk = a2;
        EmptyChunk emptyChunk2 = a2;
        return new Random(a2.getWorld().getSeed() + (long)(emptyChunk.zPosition * emptyChunk.zPosition * 4987142) + (long)(a2.zPosition * 5947611) + (long)(emptyChunk2.queuedLightChecks * emptyChunk2.queuedLightChecks) * 4392871L + (long)(a2.queuedLightChecks * 389711) ^ a);
    }

    @Override
    public int getLightFor(EnumSkyBlock a, BlockPos a2) {
        return a.defaultLightValue;
    }

    @Override
    public void removeEntityAtIndex(Entity a, int a2) {
    }

    @Override
    public void setChunkModified() {
    }

    @Override
    public int getBlockMetadata(BlockPos a) {
        return 255;
    }

    @Override
    public boolean getAreLevelsEmpty(int a, int a2) {
        EmptyChunk a3;
        if (a == a3.zPosition && a2 == a3.queuedLightChecks) {
            return true;
        }
        return false;
    }

    @Override
    public void addTileEntity(BlockPos a, TileEntity a2) {
    }
}


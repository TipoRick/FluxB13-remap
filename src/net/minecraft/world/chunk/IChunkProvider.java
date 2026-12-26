/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public interface IChunkProvider {
    public void saveExtraData();

    public boolean saveChunks(boolean var1, IProgressUpdate var2);

    public boolean unloadQueuedChunks();

    public void recreateStructures(Chunk var1, int var2, int var3);

    public int getLoadedChunkCount();

    public List getPossibleCreatures(EnumCreatureType var1, BlockPos var2);

    public BlockPos getStrongholdGen(World var1, String var2, BlockPos var3);

    public Chunk provideChunk(BlockPos var1);

    public void populate(IChunkProvider var1, int var2, int var3);

    public boolean func_177460_a(IChunkProvider var1, Chunk var2, int var3, int var4);

    public String makeString();

    public Chunk provideChunk(int var1, int var2);

    public boolean chunkExists(int var1, int var2);

    public boolean canSave();
}


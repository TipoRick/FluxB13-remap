/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import net.minecraft.world.chunk.storage.RegionFile;

public class RegionFile$ChunkBuffer
extends ByteArrayOutputStream {
    private int chunkX;
    private int chunkZ;
    public final RegionFile field_76724_a;

    /*
     * WARNING - void declaration
     */
    public RegionFile$ChunkBuffer(RegionFile regionFile, int n, int n2) {
        void a;
        void a2;
        RegionFile$ChunkBuffer a3;
        RegionFile$ChunkBuffer regionFile$ChunkBuffer = a3;
        a3.field_76724_a = a2;
        super(8096);
        regionFile$ChunkBuffer.chunkX = a;
        regionFile$ChunkBuffer.chunkZ = n2;
    }

    @Override
    public void close() throws IOException {
        RegionFile$ChunkBuffer a;
        RegionFile$ChunkBuffer regionFile$ChunkBuffer = a;
        RegionFile$ChunkBuffer regionFile$ChunkBuffer2 = a;
        regionFile$ChunkBuffer.field_76724_a.write(regionFile$ChunkBuffer.chunkX, regionFile$ChunkBuffer2.chunkZ, regionFile$ChunkBuffer2.buf, a.count);
    }
}


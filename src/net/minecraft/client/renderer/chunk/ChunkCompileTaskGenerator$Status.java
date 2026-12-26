/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

public final class ChunkCompileTaskGenerator$Status
extends Enum {
    public static final /* enum */ ChunkCompileTaskGenerator$Status PENDING;
    public static final /* enum */ ChunkCompileTaskGenerator$Status COMPILING;
    private static final ChunkCompileTaskGenerator$Status[] $VALUES;
    public static final /* enum */ ChunkCompileTaskGenerator$Status UPLOADING;
    public static final /* enum */ ChunkCompileTaskGenerator$Status DONE;

    static {
        UPLOADING = new ChunkCompileTaskGenerator$Status("PENDING", 0);
        COMPILING = new ChunkCompileTaskGenerator$Status("COMPILING", 1);
        DONE = new ChunkCompileTaskGenerator$Status("UPLOADING", 2);
        PENDING = new ChunkCompileTaskGenerator$Status("DONE", 3);
        ChunkCompileTaskGenerator$Status[] chunkCompileTaskGenerator$StatusArray = new ChunkCompileTaskGenerator$Status[4];
        chunkCompileTaskGenerator$StatusArray[0] = UPLOADING;
        chunkCompileTaskGenerator$StatusArray[1] = COMPILING;
        chunkCompileTaskGenerator$StatusArray[2] = DONE;
        chunkCompileTaskGenerator$StatusArray[3] = PENDING;
        $VALUES = chunkCompileTaskGenerator$StatusArray;
    }

    public static ChunkCompileTaskGenerator$Status[] values() {
        return (ChunkCompileTaskGenerator$Status[])$VALUES.clone();
    }

    public static ChunkCompileTaskGenerator$Status valueOf(String a) {
        return Enum.valueOf(ChunkCompileTaskGenerator$Status.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChunkCompileTaskGenerator$Status() {
        void var2_-1;
        void var1_-1;
        ChunkCompileTaskGenerator$Status a;
    }
}


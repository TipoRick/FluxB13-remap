/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

public final class ChunkCompileTaskGenerator$Type
extends Enum {
    public static final /* enum */ ChunkCompileTaskGenerator$Type REBUILD_CHUNK;
    public static final /* enum */ ChunkCompileTaskGenerator$Type RESORT_TRANSPARENCY;
    private static final ChunkCompileTaskGenerator$Type[] $VALUES;

    public static ChunkCompileTaskGenerator$Type[] values() {
        return (ChunkCompileTaskGenerator$Type[])$VALUES.clone();
    }

    static {
        RESORT_TRANSPARENCY = new ChunkCompileTaskGenerator$Type("REBUILD_CHUNK", 0);
        REBUILD_CHUNK = new ChunkCompileTaskGenerator$Type("RESORT_TRANSPARENCY", 1);
        ChunkCompileTaskGenerator$Type[] chunkCompileTaskGenerator$TypeArray = new ChunkCompileTaskGenerator$Type[2];
        chunkCompileTaskGenerator$TypeArray[0] = RESORT_TRANSPARENCY;
        chunkCompileTaskGenerator$TypeArray[1] = REBUILD_CHUNK;
        $VALUES = chunkCompileTaskGenerator$TypeArray;
    }

    public static ChunkCompileTaskGenerator$Type valueOf(String a) {
        return Enum.valueOf(ChunkCompileTaskGenerator$Type.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChunkCompileTaskGenerator$Type() {
        void var2_-1;
        void var1_-1;
        ChunkCompileTaskGenerator$Type a;
    }
}


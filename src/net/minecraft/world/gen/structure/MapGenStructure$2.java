/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.gen.structure.MapGenStructure;

public class MapGenStructure$2
implements Callable {
    public final MapGenStructure field_85164_c;
    public final int field_85165_a;
    public final int field_85163_b;

    /*
     * WARNING - void declaration
     */
    public MapGenStructure$2(MapGenStructure mapGenStructure, int n, int n2) {
        MapGenStructure$2 a;
        void a2;
        a.field_85164_c = a2;
        a.field_85163_b = n;
        a.field_85165_a = n2;
    }

    public String call() throws Exception {
        MapGenStructure$2 a;
        MapGenStructure$2 mapGenStructure$2 = a;
        return String.valueOf(ChunkCoordIntPair.chunkXZ2Int(mapGenStructure$2.field_85163_b, mapGenStructure$2.field_85165_a));
    }
}


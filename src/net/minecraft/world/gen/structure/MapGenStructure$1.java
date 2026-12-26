/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;
import net.minecraft.world.gen.structure.MapGenStructure;

public class MapGenStructure$1
implements Callable {
    public final int field_85169_a;
    public final int field_85167_b;
    public final MapGenStructure field_85168_c;

    /*
     * WARNING - void declaration
     */
    public MapGenStructure$1(MapGenStructure mapGenStructure, int n, int n2) {
        MapGenStructure$1 a;
        void a2;
        a.field_85168_c = a2;
        a.field_85167_b = n;
        a.field_85169_a = n2;
    }

    public String call() throws Exception {
        MapGenStructure$1 a;
        MapGenStructure$1 mapGenStructure$1 = a;
        if (mapGenStructure$1.field_85168_c.canSpawnStructureAtCoords(mapGenStructure$1.field_85167_b, a.field_85169_a)) {
            return "True";
        }
        return "False";
    }
}


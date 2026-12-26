/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;
import net.minecraft.world.gen.structure.MapGenStructure;

public class MapGenStructure$3
implements Callable {
    public final MapGenStructure field_85161_a;

    public MapGenStructure$3(MapGenStructure a) {
        MapGenStructure$3 a2;
        a2.field_85161_a = a;
    }

    public String call() throws Exception {
        MapGenStructure$3 a;
        return a.field_85161_a.getClass().getCanonicalName();
    }
}


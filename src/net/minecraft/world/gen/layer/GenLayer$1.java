/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import java.util.concurrent.Callable;
import net.minecraft.world.biome.BiomeGenBase;

public final class GenLayer$1
implements Callable {
    public final BiomeGenBase field_176191_a;

    public GenLayer$1(BiomeGenBase biomeGenBase) {
        GenLayer$1 a;
        a.field_176191_a = biomeGenBase;
    }

    public String call() throws Exception {
        GenLayer$1 a;
        return String.valueOf(a.field_176191_a);
    }
}


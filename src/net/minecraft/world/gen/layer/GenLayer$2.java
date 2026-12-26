/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import java.util.concurrent.Callable;
import net.minecraft.world.biome.BiomeGenBase;

public final class GenLayer$2
implements Callable {
    public final BiomeGenBase field_176192_a;

    public GenLayer$2(BiomeGenBase biomeGenBase) {
        GenLayer$2 a;
        a.field_176192_a = biomeGenBase;
    }

    public String call() throws Exception {
        GenLayer$2 a;
        return String.valueOf(a.field_176192_a);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import java.util.concurrent.Callable;
import net.minecraft.world.World;

public class World$4
implements Callable {
    public final World field_151308_a;

    public World$4(World a) {
        World$4 a2;
        a2.field_151308_a = a;
    }

    public String call() {
        World$4 a;
        return a.field_151308_a.chunkProvider.makeString();
    }
}


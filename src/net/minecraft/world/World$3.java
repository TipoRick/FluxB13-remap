/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import java.util.concurrent.Callable;
import net.minecraft.world.World;

public class World$3
implements Callable {
    public final World field_77440_a;

    public String call() {
        World$3 a;
        return a.field_77440_a.unloadedEntityList.size() + " total; " + a.field_77440_a.unloadedEntityList.toString();
    }

    public World$3(World a) {
        World$3 a2;
        a2.field_77440_a = a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$3
implements Callable {
    public final WorldInfo field_85141_a;

    public WorldInfo$3(WorldInfo a) {
        WorldInfo$3 a2;
        a2.field_85141_a = a;
    }

    public String call() throws Exception {
        WorldInfo$3 a;
        return WorldInfo.access$200(a.field_85141_a);
    }
}


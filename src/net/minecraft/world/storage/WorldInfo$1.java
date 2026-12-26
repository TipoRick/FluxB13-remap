/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$1
implements Callable {
    public final WorldInfo field_85143_a;

    public WorldInfo$1(WorldInfo a) {
        WorldInfo$1 a2;
        a2.field_85143_a = a;
    }

    public String call() throws Exception {
        WorldInfo$1 a;
        return String.valueOf(a.field_85143_a.getSizeOnDisk());
    }
}


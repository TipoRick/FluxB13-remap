/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$6
implements Callable {
    public final WorldInfo field_85115_a;

    public String call() throws Exception {
        WorldInfo$6 a;
        return String.valueOf(WorldInfo.access$500(a.field_85115_a));
    }

    public WorldInfo$6(WorldInfo a) {
        WorldInfo$6 a2;
        a2.field_85115_a = a;
    }
}


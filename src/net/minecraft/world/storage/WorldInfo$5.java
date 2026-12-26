/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$5
implements Callable {
    public final WorldInfo field_85137_a;

    public String call() throws Exception {
        WorldInfo$5 a;
        Object[] objectArray = new Object[2];
        objectArray[0] = WorldInfo.access$600(a.field_85137_a);
        objectArray[1] = WorldInfo.access$700(a.field_85137_a);
        return String.format("%d game time, %d day time", objectArray);
    }

    public WorldInfo$5(WorldInfo a) {
        WorldInfo$5 a2;
        a2.field_85137_a = a;
    }
}


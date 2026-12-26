/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$8
implements Callable {
    public final WorldInfo field_85111_a;

    public String call() throws Exception {
        WorldInfo$8 a;
        Object[] objectArray = new Object[4];
        objectArray[0] = WorldInfo.access$300(a.field_85111_a);
        objectArray[1] = WorldInfo.access$100(a.field_85111_a);
        objectArray[2] = WorldInfo.access$1200(a.field_85111_a);
        objectArray[3] = WorldInfo.access$1100(a.field_85111_a);
        return String.format("Rain time: %d (now: %b), thunder time: %d (now: %b)", objectArray);
    }

    public WorldInfo$8(WorldInfo a) {
        WorldInfo$8 a2;
        a2.field_85111_a = a;
    }
}


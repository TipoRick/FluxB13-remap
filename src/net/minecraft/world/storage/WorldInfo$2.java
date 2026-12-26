/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$2
implements Callable {
    public final WorldInfo field_85139_a;

    public WorldInfo$2(WorldInfo a) {
        WorldInfo$2 a2;
        a2.field_85139_a = a;
    }

    public String call() throws Exception {
        WorldInfo$2 a;
        Object[] objectArray = new Object[4];
        objectArray[0] = WorldInfo.access$000(a.field_85139_a).getWorldTypeID();
        objectArray[1] = WorldInfo.access$000(a.field_85139_a).getWorldTypeName();
        objectArray[2] = WorldInfo.access$000(a.field_85139_a).getGeneratorVersion();
        objectArray[3] = WorldInfo.access$1600(a.field_85139_a);
        return String.format("ID %02d - %s, ver %d. Features enabled: %b", objectArray);
    }
}


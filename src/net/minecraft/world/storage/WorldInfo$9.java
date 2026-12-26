/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$9
implements Callable {
    public final WorldInfo field_85109_a;

    public String call() throws Exception {
        WorldInfo$9 a;
        Object[] objectArray = new Object[4];
        objectArray[0] = WorldInfo.access$1400(a.field_85109_a).getName();
        objectArray[1] = WorldInfo.access$1400(a.field_85109_a).getID();
        objectArray[2] = WorldInfo.access$1500(a.field_85109_a);
        objectArray[3] = WorldInfo.access$1300(a.field_85109_a);
        return String.format("Game mode: %s (ID %d). Hardcore: %b. Cheats: %b", objectArray);
    }

    public WorldInfo$9(WorldInfo a) {
        WorldInfo$9 a2;
        a2.field_85109_a = a;
    }
}


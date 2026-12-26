/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.world.storage.WorldInfo;

public class WorldInfo$7
implements Callable {
    public final WorldInfo field_85113_a;

    public WorldInfo$7(WorldInfo a) {
        WorldInfo$7 a2;
        a2.field_85113_a = a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String call() throws Exception {
        WorldInfo$7 a;
        String a2 = "Unknown?";
        try {
            switch (WorldInfo.access$400(a.field_85113_a)) {
                case 19132: {
                    a2 = "McRegion";
                    break;
                }
                case 19133: {
                    a2 = "Anvil";
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = WorldInfo.access$400(a.field_85113_a);
        objectArray[1] = a2;
        return String.format("0x%05X - %s", objectArray);
    }
}


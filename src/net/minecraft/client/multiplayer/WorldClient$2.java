/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;
import net.minecraft.client.multiplayer.WorldClient;

public class WorldClient$2
implements Callable {
    public final WorldClient field_78835_a;

    public WorldClient$2(WorldClient a) {
        WorldClient$2 a2;
        a2.field_78835_a = a;
    }

    public String call() {
        WorldClient$2 a;
        return WorldClient.access$100(a.field_78835_a).size() + " total; " + WorldClient.access$100(a.field_78835_a).toString();
    }
}


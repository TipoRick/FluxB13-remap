/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;
import net.minecraft.client.multiplayer.WorldClient;

public class WorldClient$1
implements Callable {
    public final WorldClient field_78833_a;

    public WorldClient$1(WorldClient a) {
        WorldClient$1 a2;
        a2.field_78833_a = a;
    }

    public String call() {
        WorldClient$1 a;
        return WorldClient.access$000(a.field_78833_a).size() + " total; " + WorldClient.access$000(a.field_78833_a).toString();
    }
}


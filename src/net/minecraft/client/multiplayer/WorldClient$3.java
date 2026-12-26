/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;
import net.minecraft.client.multiplayer.WorldClient;

public class WorldClient$3
implements Callable {
    public final WorldClient field_142027_a;

    public String call() throws Exception {
        WorldClient$3 a;
        return WorldClient.access$200((WorldClient)a.field_142027_a).thePlayer.getClientBrand();
    }

    public WorldClient$3(WorldClient a) {
        WorldClient$3 a2;
        a2.field_142027_a = a;
    }
}


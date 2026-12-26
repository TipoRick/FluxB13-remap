/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;
import net.minecraft.client.multiplayer.WorldClient;

public class WorldClient$4
implements Callable {
    public final WorldClient field_142029_a;

    public String call() throws Exception {
        WorldClient$4 a;
        if (WorldClient.access$200(a.field_142029_a).getIntegratedServer() == null) {
            return "Non-integrated multiplayer server";
        }
        return "Integrated singleplayer server";
    }

    public WorldClient$4(WorldClient a) {
        WorldClient$4 a2;
        a2.field_142029_a = a;
    }
}


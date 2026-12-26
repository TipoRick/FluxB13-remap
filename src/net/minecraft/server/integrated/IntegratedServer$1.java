/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.integrated;

import java.util.concurrent.Callable;
import net.minecraft.server.integrated.IntegratedServer;

public class IntegratedServer$1
implements Callable {
    public final IntegratedServer field_76974_a;

    public String call() throws Exception {
        return "Integrated Server (map_client.txt)";
    }

    public IntegratedServer$1(IntegratedServer a) {
        IntegratedServer$1 a2;
        a2.field_76974_a = a;
    }
}


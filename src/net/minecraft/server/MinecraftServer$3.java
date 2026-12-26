/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server;

import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public class MinecraftServer$3
implements Callable {
    public final MinecraftServer a;

    public String a() throws Exception {
        MinecraftServer$3 a;
        if (a.a.c.profilingEnabled) {
            return a.a.c.getNameOfLastSection();
        }
        return "N/A (disabled)";
    }

    public MinecraftServer$3(MinecraftServer a) {
        MinecraftServer$3 a2;
        a2.a = a;
    }
}


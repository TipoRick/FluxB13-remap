/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server;

import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public class MinecraftServer$4
implements Callable {
    public final MinecraftServer a;

    public MinecraftServer$4(MinecraftServer a) {
        MinecraftServer$4 a2;
        a2.a = a;
    }

    public String a() {
        MinecraftServer$4 a;
        return MinecraftServer.a(a.a).getEntityViewDistance() + " / " + MinecraftServer.a(a.a).getViewDistance() + "; " + MinecraftServer.a(a.a).getPlayerList();
    }
}


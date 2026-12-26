/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server;

import net.minecraft.server.MinecraftServer;
import net.minecraft.util.IProgressUpdate;

public class MinecraftServer$1
implements IProgressUpdate {
    private long b;
    public final MinecraftServer a;

    public void a(String a) {
    }

    public void b(String a) {
    }

    public void c(String a) {
    }

    public void a(int a) {
        MinecraftServer$1 a2;
        if (System.currentTimeMillis() - a2.b >= 1000L) {
            a2.b = System.currentTimeMillis();
            MinecraftServer.aN().info(new StringBuilder().insert(0, "Converting... ").append(a).append("%").toString());
        }
    }

    public MinecraftServer$1(MinecraftServer a) {
        MinecraftServer$1 a2;
        a2.a = a;
        a2.b = System.currentTimeMillis();
    }

    public void a() {
    }
}


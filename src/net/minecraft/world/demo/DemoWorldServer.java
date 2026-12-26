/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.demo;

import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;

public class DemoWorldServer
extends WorldServer {
    public static final WorldSettings demoWorldSettings;
    private static final long demoWorldSeed;

    static {
        demoWorldSeed = "North Carolina".hashCode();
        demoWorldSettings = new WorldSettings(demoWorldSeed, WorldSettings$GameType.NOT_SET, true, false, WorldType.DEFAULT).enableBonusChest();
    }

    public DemoWorldServer(MinecraftServer a, ISaveHandler a2, WorldInfo a3, int a4, Profiler a5) {
        DemoWorldServer a6;
        DemoWorldServer demoWorldServer = a6;
        super(a, a2, a3, a4, a5);
        demoWorldServer.worldInfo.populateFromWorldSettings(demoWorldSettings);
    }
}


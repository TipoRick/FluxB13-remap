/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.client.AnvilConverterException;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.village.VillageCollection;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti$1;
import net.minecraft.world.storage.DerivedWorldInfo;
import net.minecraft.world.storage.ISaveHandler;

public class WorldServerMulti
extends WorldServer {
    private WorldServer delegate;

    @Override
    public World init() {
        WorldServerMulti a;
        WorldServerMulti worldServerMulti = a;
        worldServerMulti.mapStorage = worldServerMulti.delegate.getMapStorage();
        worldServerMulti.worldScoreboard = worldServerMulti.delegate.getScoreboard();
        String a2 = VillageCollection.fileNameForProvider(worldServerMulti.provider);
        VillageCollection a3 = (VillageCollection)worldServerMulti.mapStorage.loadData(VillageCollection.class, a2);
        if (a3 == null) {
            VillageCollection villageCollection;
            WorldServerMulti worldServerMulti2 = a;
            WorldServerMulti worldServerMulti3 = a;
            villageCollection.setWorldsForAll(worldServerMulti3);
            worldServerMulti3.villageCollectionObj = villageCollection;
            WorldServerMulti worldServerMulti4 = a;
            worldServerMulti3.mapStorage.setData(a2, worldServerMulti4.villageCollectionObj);
            return worldServerMulti4;
        }
        WorldServerMulti worldServerMulti5 = a;
        worldServerMulti5.villageCollectionObj = a3;
        worldServerMulti5.villageCollectionObj(a);
        return worldServerMulti5;
    }

    public WorldServerMulti(MinecraftServer a, ISaveHandler a2, int a3, WorldServer a4, Profiler a5) {
        super(a, a2, new DerivedWorldInfo(a4.getWorldInfo()), a3, a5);
        WorldServerMulti a6;
        a6.delegate = a4;
        a6.delegate.getWorldBorder().addListener(new WorldServerMulti$1(a6));
    }

    public void saveLevel() throws AnvilConverterException {
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.gen.structure.MapGenNetherBridge$Start;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenNetherBridge
extends MapGenStructure {
    private List spawnList;

    public MapGenNetherBridge() {
        MapGenNetherBridge a;
        MapGenNetherBridge mapGenNetherBridge = a;
        mapGenNetherBridge.spawnList = Lists.newArrayList();
        mapGenNetherBridge.spawnList.add(new BiomeGenBase$SpawnListEntry(EntityBlaze.class, 10, 2, 3));
        a.spawnList.add(new BiomeGenBase$SpawnListEntry(EntityPigZombie.class, 5, 4, 4));
        a.spawnList.add(new BiomeGenBase$SpawnListEntry(EntitySkeleton.class, 10, 4, 4));
        a.spawnList.add(new BiomeGenBase$SpawnListEntry(EntityMagmaCube.class, 3, 4, 4));
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        MapGenNetherBridge a3;
        MapGenNetherBridge mapGenNetherBridge = a3;
        return new MapGenNetherBridge$Start(mapGenNetherBridge.structureMap, (Random)((Object)mapGenNetherBridge.spawnList), a, a2);
    }

    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        MapGenNetherBridge a3;
        int a4 = a >> 4;
        int a5 = a2 >> 4;
        MapGenNetherBridge mapGenNetherBridge = a3;
        ((Random)((Object)mapGenNetherBridge.spawnList)).setSeed((long)(a4 ^ a5 << 4) ^ a3.structureMap.getSeed());
        ((Random)((Object)mapGenNetherBridge.spawnList)).nextInt();
        if (((Random)((Object)mapGenNetherBridge.spawnList)).nextInt(3) != 0) {
            return false;
        }
        if (a != (a4 << 4) + 4 + ((Random)((Object)a3.spawnList)).nextInt(8)) {
            return false;
        }
        if (a2 == (a5 << 4) + 4 + ((Random)((Object)a3.spawnList)).nextInt(8)) {
            return true;
        }
        return false;
    }

    @Override
    public String getStructureName() {
        return "Fortress";
    }

    public List getSpawnList() {
        MapGenNetherBridge a;
        return a.spawnList;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$SwampHut;
import net.minecraft.world.gen.structure.MapGenScatteredFeature$Start;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenScatteredFeature
extends MapGenStructure {
    private List biomelist = Lists.newArrayList();
    private int maxDistanceBetweenScatteredFeatures = 32;
    private int minDistanceBetweenScatteredFeatures = 8;
    private static final List scatteredFeatureSpawnList;

    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        MapGenScatteredFeature a3;
        int a4 = a;
        int a5 = a2;
        if (a < 0) {
            a -= a3.maxDistanceBetweenScatteredFeatures - 1;
        }
        if (a2 < 0) {
            a2 -= a3.maxDistanceBetweenScatteredFeatures - 1;
        }
        int a6 = a / a3.maxDistanceBetweenScatteredFeatures;
        int a7 = a2 / a3.maxDistanceBetweenScatteredFeatures;
        Random a8 = a3.minDistanceBetweenScatteredFeatures.setRandomSeed(a6, a7, 14357617);
        a6 *= a3.maxDistanceBetweenScatteredFeatures;
        a7 *= a3.maxDistanceBetweenScatteredFeatures;
        MapGenScatteredFeature mapGenScatteredFeature = a3;
        MapGenScatteredFeature mapGenScatteredFeature2 = a3;
        if (a4 == (a6 += a8.nextInt(mapGenScatteredFeature.maxDistanceBetweenScatteredFeatures - mapGenScatteredFeature.minDistanceBetweenScatteredFeatures)) && a5 == (a7 += a8.nextInt(mapGenScatteredFeature2.maxDistanceBetweenScatteredFeatures - mapGenScatteredFeature2.minDistanceBetweenScatteredFeatures))) {
            BiomeGenBase a9 = a3.minDistanceBetweenScatteredFeatures.getWorldChunkManager().getBiomeGenerator(new BlockPos(a4 * 16 + 8, 0, a5 * 16 + 8));
            if (a9 == null) {
                return false;
            }
            for (BiomeGenBase a10 : scatteredFeatureSpawnList) {
                if (a9 != a10) continue;
                return true;
            }
        }
        return false;
    }

    public MapGenScatteredFeature(Map map) {
        a();
        MapGenScatteredFeature a;
        for (Map.Entry a2 : map.entrySet()) {
            if (!((String)a2.getKey()).equals("distance")) continue;
            MapGenScatteredFeature mapGenScatteredFeature = a;
            a.maxDistanceBetweenScatteredFeatures = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), mapGenScatteredFeature.maxDistanceBetweenScatteredFeatures, mapGenScatteredFeature.minDistanceBetweenScatteredFeatures + 1);
        }
    }

    public boolean func_175798_a(BlockPos a) {
        MapGenScatteredFeature a2;
        StructureStart a3 = a2.func_175797_c(a);
        if (a3 != null && a3 instanceof MapGenScatteredFeature$Start && !a3.components.isEmpty()) {
            return (StructureComponent)a3.components.getFirst() instanceof ComponentScatteredFeaturePieces$SwampHut;
        }
        return false;
    }

    public MapGenScatteredFeature() {
        MapGenScatteredFeature a;
        a.biomelist.add(new BiomeGenBase$SpawnListEntry(EntityWitch.class, 1, 1, 1));
    }

    static {
        BiomeGenBase[] biomeGenBaseArray = new BiomeGenBase[5];
        biomeGenBaseArray[0] = BiomeGenBase.deepOcean;
        biomeGenBaseArray[1] = BiomeGenBase.stoneBeach;
        biomeGenBaseArray[2] = BiomeGenBase.mesa;
        biomeGenBaseArray[3] = BiomeGenBase.hell;
        biomeGenBaseArray[4] = BiomeGenBase.ocean;
        scatteredFeatureSpawnList = Arrays.asList(biomeGenBaseArray);
    }

    @Override
    public String getStructureName() {
        return "Temple";
    }

    public List getScatteredFeatureSpawnList() {
        MapGenScatteredFeature a;
        return a.biomelist;
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        MapGenScatteredFeature a3;
        MapGenScatteredFeature mapGenScatteredFeature = a3;
        return new MapGenScatteredFeature$Start((World)mapGenScatteredFeature.minDistanceBetweenScatteredFeatures, (Random)((Object)mapGenScatteredFeature.scatteredFeatureSpawnList), a, a2);
    }
}


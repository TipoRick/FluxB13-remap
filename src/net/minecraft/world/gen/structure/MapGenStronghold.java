/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenStronghold$Start;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;

public class MapGenStronghold
extends MapGenStructure {
    private int field_82672_i;
    private boolean ranBiomeCheck;
    private ChunkCoordIntPair[] structureCoords = new ChunkCoordIntPair[3];
    private double field_82671_h;
    private List field_151546_e;

    public MapGenStronghold() {
        int n;
        MapGenStronghold a;
        MapGenStronghold mapGenStronghold = a;
        mapGenStronghold.field_82671_h = 32.0;
        mapGenStronghold.field_82672_i = 3;
        mapGenStronghold.field_151546_e = Lists.newArrayList();
        BiomeGenBase[] biomeGenBaseArray = BiomeGenBase.getBiomeGenArray();
        int n2 = biomeGenBaseArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BiomeGenBase a2 = biomeGenBaseArray[n];
            if (a2 != null && a2.minHeight > 0.0f) {
                a.field_151546_e.add(a2);
            }
            n3 = ++n;
        }
    }

    @Override
    public List getCoordList() {
        int n;
        MapGenStronghold a;
        ArrayList a2 = Lists.newArrayList();
        ChunkCoordIntPair[] chunkCoordIntPairArray = a.structureCoords;
        int n2 = a.structureCoords.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ChunkCoordIntPair a3 = chunkCoordIntPairArray[n];
            if (a3 != null) {
                a2.add(a3.getCenterBlock(64));
            }
            n3 = ++n;
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        void var4_5;
        int n;
        Object a3;
        MapGenStronghold a4;
        if (!a4.ranBiomeCheck) {
            int a5;
            a3 = new Random();
            ((Random)a3).setSeed(a4.field_82671_h.getSeed());
            double a6 = ((Random)a3).nextDouble() * Math.PI * 2.0;
            int a7 = 1;
            int n2 = a5 = 0;
            while (n2 < a4.structureCoords.length) {
                double a8 = (1.25 * (double)a7 + ((Random)a3).nextDouble()) * a4.field_82671_h * (double)a7;
                int a9 = (int)Math.round(Math.cos(a6) * a8);
                int a10 = (int)Math.round(Math.sin(a6) * a8);
                BlockPos a11 = a4.field_82671_h.getWorldChunkManager().findBiomePosition((a9 << 4) + 8, (a10 << 4) + 8, 112, a4.field_151546_e, (Random)a3);
                if (a11 != null) {
                    BlockPos blockPos = a11;
                    a9 = blockPos.getY() >> 4;
                    a10 = blockPos.getZ() >> 4;
                }
                a4.structureCoords[a5] = new ChunkCoordIntPair(a9, a10);
                a6 += Math.PI * 2 * (double)a7 / (double)a4.field_82672_i;
                if (a5 == a4.field_82672_i) {
                    a7 += 2 + ((Random)a3).nextInt(5);
                    a4.field_82672_i += 1 + ((Random)a3).nextInt(2);
                }
                n2 = ++a5;
            }
            a4.ranBiomeCheck = true;
        }
        a3 = a4.structureCoords;
        int a6 = a4.structureCoords.length;
        int n3 = n = 0;
        while (n3 < var4_5) {
            void var3_3;
            void a12 = var3_3[n];
            if (a == a12.chunkXPos && a2 == a12.chunkZPos) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    public MapGenStronghold(Map map) {
        a();
        MapGenStronghold a;
        for (Map.Entry a2 : map.entrySet()) {
            if (((String)a2.getKey()).equals("distance")) {
                a.field_82671_h = MathHelper.parseDoubleWithDefaultAndMax((String)a2.getValue(), a.field_82671_h, 1.0);
                continue;
            }
            if (((String)a2.getKey()).equals("count")) {
                a.structureCoords = new ChunkCoordIntPair[MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), a.structureCoords.length, 1)];
                continue;
            }
            if (!((String)a2.getKey()).equals("spread")) continue;
            a.field_82672_i = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), a.field_82672_i, 1);
        }
    }

    @Override
    public String getStructureName() {
        return "Stronghold";
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        MapGenStronghold$Start a3;
        MapGenStronghold a4;
        MapGenStronghold mapGenStronghold = a4;
        MapGenStronghold$Start mapGenStronghold$Start = a3 = new MapGenStronghold$Start((World)mapGenStronghold.field_82671_h, (Random)((Object)mapGenStronghold.field_151546_e), a, a2);
        while (true) {
            if (!mapGenStronghold$Start.getComponents().isEmpty()) {
                if (((StructureStrongholdPieces$Stairs2)a3.getComponents().get((int)0)).strongholdPortalRoom != null) break;
            }
            MapGenStronghold mapGenStronghold2 = a4;
            mapGenStronghold$Start = new MapGenStronghold$Start((World)mapGenStronghold2.field_82671_h, (Random)((Object)mapGenStronghold2.field_151546_e), a, a2);
        }
        return a3;
    }
}


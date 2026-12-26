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
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$PieceWeight;
import net.minecraft.world.gen.structure.StructureVillagePieces$Well;

public class StructureVillagePieces$Start
extends StructureVillagePieces$Well {
    public StructureStrongholdPieces$PieceWeight structureStrongholdPieces$PieceWeight;
    public List structureVillageWeightedPieceList;
    public WorldChunkManager worldChunkMngr;
    public List field_74932_i;
    public List field_74930_j;
    public int terrainType;
    public boolean inDesert;

    public StructureVillagePieces$Start(WorldChunkManager a, int a2, Random a3, int a4, int a5, List a6, int a7) {
        super(null, 0, a3, a4, a5);
        StructureVillagePieces$Start a8;
        StructureVillagePieces$Start structureVillagePieces$Start = a8;
        StructureVillagePieces$Start structureVillagePieces$Start2 = a8;
        StructureVillagePieces$Start structureVillagePieces$Start3 = a8;
        structureVillagePieces$Start3.structureVillageWeightedPieceList = Lists.newArrayList();
        structureVillagePieces$Start3.field_74932_i = Lists.newArrayList();
        structureVillagePieces$Start2.worldChunkMngr = a;
        structureVillagePieces$Start2.field_74930_j = a6;
        structureVillagePieces$Start.terrainType = a7;
        WorldChunkManager worldChunkManager = a;
        BiomeGenBase a9 = a.getBiomeGenerator(new BlockPos(a4, 0, a5), BiomeGenBase.extremeHills);
        structureVillagePieces$Start.inDesert = a9 == BiomeGenBase.deepOcean || a9 == BiomeGenBase.stoneBeach;
        StructureVillagePieces$Start structureVillagePieces$Start4 = a8;
        structureVillagePieces$Start4.func_175846_a(structureVillagePieces$Start4.inDesert);
    }

    public StructureVillagePieces$Start() {
        StructureVillagePieces$Start a;
        a.structureVillageWeightedPieceList = Lists.newArrayList();
        a.field_74932_i = Lists.newArrayList();
    }

    public WorldChunkManager getWorldChunkManager() {
        StructureVillagePieces$Start a;
        return a.worldChunkMngr;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$DesertPyramid;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$JunglePyramid;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$SwampHut;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenScatteredFeature$Start
extends StructureStart {
    public MapGenScatteredFeature$Start() {
        MapGenScatteredFeature$Start a;
    }

    public MapGenScatteredFeature$Start(World a, Random a2, int a3, int a4) {
        MapGenScatteredFeature$Start mapGenScatteredFeature$Start;
        block2: {
            MapGenScatteredFeature$Start a5;
            block3: {
                block0: {
                    BiomeGenBase a6;
                    block1: {
                        super(a3, a4);
                        a6 = a.getBiomeGenForCoords(new BlockPos(a3 * 16 + 8, 0, a4 * 16 + 8));
                        if (a6 == BiomeGenBase.mesa || a6 == BiomeGenBase.hell) break block0;
                        if (a6 != BiomeGenBase.ocean) break block1;
                        ComponentScatteredFeaturePieces$SwampHut a7 = new ComponentScatteredFeaturePieces$SwampHut(a2, a3 * 16, a4 * 16);
                        MapGenScatteredFeature$Start mapGenScatteredFeature$Start2 = a5;
                        mapGenScatteredFeature$Start = mapGenScatteredFeature$Start2;
                        mapGenScatteredFeature$Start2.components.add(a7);
                        break block2;
                    }
                    if (a6 != BiomeGenBase.deepOcean && a6 != BiomeGenBase.stoneBeach) break block3;
                    ComponentScatteredFeaturePieces$DesertPyramid a8 = new ComponentScatteredFeaturePieces$DesertPyramid(a2, a3 * 16, a4 * 16);
                    MapGenScatteredFeature$Start mapGenScatteredFeature$Start3 = a5;
                    mapGenScatteredFeature$Start = mapGenScatteredFeature$Start3;
                    mapGenScatteredFeature$Start3.components.add(a8);
                    break block2;
                }
                ComponentScatteredFeaturePieces$JunglePyramid a9 = new ComponentScatteredFeaturePieces$JunglePyramid(a2, a3 * 16, a4 * 16);
                a5.components.add(a9);
            }
            mapGenScatteredFeature$Start = a5;
        }
        mapGenScatteredFeature$Start();
    }
}


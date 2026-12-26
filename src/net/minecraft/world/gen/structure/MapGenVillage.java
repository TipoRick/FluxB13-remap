/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenVillage$Start;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenVillage
extends MapGenStructure {
    private int terrainType;
    private int field_82665_g;
    public static final List villageSpawnBiomes;
    private int field_82666_h;

    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        MapGenVillage a3;
        int a4 = a;
        int a5 = a2;
        if (a < 0) {
            a -= a3.field_82666_h - 1;
        }
        if (a2 < 0) {
            a2 -= a3.field_82666_h - 1;
        }
        int a6 = a / a3.field_82666_h;
        int a7 = a2 / a3.field_82666_h;
        Random a8 = ((World)((Object)a3.villageSpawnBiomes)).setRandomSeed(a6, a7, 10387312);
        a6 *= a3.field_82666_h;
        a7 *= a3.field_82666_h;
        MapGenVillage mapGenVillage = a3;
        MapGenVillage mapGenVillage2 = a3;
        if (a4 == (a6 += a8.nextInt(mapGenVillage.field_82666_h - mapGenVillage.field_82665_g)) && a5 == (a7 += a8.nextInt(mapGenVillage2.field_82666_h - mapGenVillage2.field_82665_g))) {
            if (((World)((Object)a3.villageSpawnBiomes)).getWorldChunkManager().areBiomesViable(a4 * 16 + 8, a5 * 16 + 8, 0, villageSpawnBiomes)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getStructureName() {
        return "Village";
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        MapGenVillage a3;
        MapGenVillage mapGenVillage = a3;
        return new MapGenVillage$Start((World)((Object)mapGenVillage.villageSpawnBiomes), (Random)mapGenVillage.field_82666_h, a, a2, a3.terrainType);
    }

    public static MapGenVillage() {
        BiomeGenBase[] biomeGenBaseArray = new BiomeGenBase[3];
        biomeGenBaseArray[0] = BiomeGenBase.mushroomIsland;
        biomeGenBaseArray[1] = BiomeGenBase.deepOcean;
        biomeGenBaseArray[2] = BiomeGenBase.megaTaigaHills;
        villageSpawnBiomes = Arrays.asList(biomeGenBaseArray);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public MapGenVillage(Map map) {
        MapGenVillage a;
        a.<clinit>();
        for (Map.Entry a2 : map.entrySet()) {
            if (((String)a2.getKey()).equals("size")) {
                a.terrainType = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), a.terrainType, 0);
                continue;
            }
            if (!((String)a2.getKey()).equals("distance")) continue;
            MapGenVillage mapGenVillage = a;
            a.field_82666_h = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), mapGenVillage.field_82666_h, mapGenVillage.field_82665_g + 1);
        }
    }
}


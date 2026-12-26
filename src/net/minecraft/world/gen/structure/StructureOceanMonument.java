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
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureOceanMonument$StartMonument;
import net.minecraft.world.gen.structure.StructureStart;

public class StructureOceanMonument
extends MapGenStructure {
    private int field_175800_f;
    private int field_175801_g;
    private static final List field_175802_d;
    public static final List field_175803_h;

    public static StructureOceanMonument() {
        BiomeGenBase[] biomeGenBaseArray = new BiomeGenBase[5];
        biomeGenBaseArray[0] = BiomeGenBase.taigaHills;
        biomeGenBaseArray[1] = BiomeGenBase.coldTaigaHills;
        biomeGenBaseArray[2] = BiomeGenBase.mesaPlateau_F;
        biomeGenBaseArray[3] = BiomeGenBase.birchForestHills;
        biomeGenBaseArray[4] = BiomeGenBase.jungleHills;
        field_175803_h = Arrays.asList(biomeGenBaseArray);
        field_175802_d = Lists.newArrayList();
        field_175802_d.add(new BiomeGenBase$SpawnListEntry(EntityGuardian.class, 1, 2, 4));
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        StructureOceanMonument$StartMonument structureOceanMonument$StartMonument;
        StructureOceanMonument a3;
        StructureOceanMonument structureOceanMonument = a3;
        structureOceanMonument$StartMonument.func_175789_b((World)((Object)structureOceanMonument.field_175802_d), (Random)((Object)structureOceanMonument.field_175803_h), a, a2);
        return structureOceanMonument$StartMonument;
    }

    public List func_175799_b() {
        return field_175802_d;
    }

    @Override
    public String getStructureName() {
        return "Monument";
    }

    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        StructureOceanMonument a3;
        int a4 = a;
        int a5 = a2;
        if (a < 0) {
            a -= a3.field_175800_f - 1;
        }
        if (a2 < 0) {
            a2 -= a3.field_175800_f - 1;
        }
        int a6 = a / a3.field_175800_f;
        int a7 = a2 / a3.field_175800_f;
        Random a8 = ((World)((Object)a3.field_175802_d)).setRandomSeed(a6, a7, 10387313);
        a6 *= a3.field_175800_f;
        a7 *= a3.field_175800_f;
        StructureOceanMonument structureOceanMonument = a3;
        StructureOceanMonument structureOceanMonument2 = a3;
        StructureOceanMonument structureOceanMonument3 = a3;
        StructureOceanMonument structureOceanMonument4 = a3;
        if (a4 == (a6 += (a8.nextInt(structureOceanMonument.field_175800_f - structureOceanMonument.field_175801_g) + a8.nextInt(structureOceanMonument2.field_175800_f - structureOceanMonument2.field_175801_g)) / 2) && a5 == (a7 += (a8.nextInt(structureOceanMonument3.field_175800_f - structureOceanMonument3.field_175801_g) + a8.nextInt(structureOceanMonument4.field_175800_f - structureOceanMonument4.field_175801_g)) / 2)) {
            if (((World)((Object)a3.field_175802_d)).getWorldChunkManager().getBiomeGenerator(new BlockPos(a4 * 16 + 8, 64, a5 * 16 + 8), null) != BiomeGenBase.coldTaigaHills) {
                return false;
            }
            if (((World)((Object)a3.field_175802_d)).getWorldChunkManager().areBiomesViable(a4 * 16 + 8, a5 * 16 + 8, 29, field_175803_h)) {
                return true;
            }
        }
        return false;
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

    public StructureOceanMonument(Map map) {
        StructureOceanMonument a;
        a.<clinit>();
        for (Map.Entry a2 : map.entrySet()) {
            if (((String)a2.getKey()).equals("spacing")) {
                a.field_175800_f = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), a.field_175800_f, 1);
                continue;
            }
            if (!((String)a2.getKey()).equals("separation")) continue;
            a.field_175801_g = MathHelper.parseIntWithDefaultAndMax((String)a2.getValue(), a.field_175801_g, 1);
        }
    }
}


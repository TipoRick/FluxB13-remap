/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3i;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenStructure$1;
import net.minecraft.world.gen.structure.MapGenStructure$2;
import net.minecraft.world.gen.structure.MapGenStructure$3;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.storage.MapStorage;
import today.flux.utility.ReflectionUtil;

public abstract class MapGenStructure
extends MapGenBase {
    private MapGenStructureData structureData;
    public Map structureMap = Maps.newHashMap();
    private LongHashMap longHashMap;

    /*
     * WARNING - void declaration
     */
    public boolean generateStructure(World world, Random random, ChunkCoordIntPair chunkCoordIntPair) {
        void a;
        MapGenStructure a2;
        ChunkCoordIntPair chunkCoordIntPair2 = chunkCoordIntPair;
        MapGenStructure mapGenStructure = a2;
        mapGenStructure.func_143027_a((World)a);
        int a3 = (chunkCoordIntPair2.chunkXPos << 4) + 8;
        int a4 = (chunkCoordIntPair2.chunkZPos << 4) + 8;
        boolean a5 = false;
        for (StructureStart a6 : mapGenStructure.structureMap.values()) {
            void a7;
            void a8;
            if (!a6.isSizeableStructure() || !a6.func_175788_a((ChunkCoordIntPair)a8)) continue;
            int n = a3;
            if (!a6.getBoundingBox().intersectsWith(n, a4, n + 15, a4 + 15)) continue;
            StructureStart structureStart = a6;
            int n2 = a3;
            structureStart.generateStructure((World)a, (Random)a7, new StructureBoundingBox(n2, a4, n2 + 15, a4 + 15));
            structureStart.func_175787_b((ChunkCoordIntPair)a8);
            a5 = true;
            a2.func_143026_a(a6.getChunkPosX(), a6.getChunkPosZ(), a6);
        }
        return a5;
    }

    public abstract String getStructureName();

    /*
     * Exception decompiling
     */
    public StructureStart func_175797_c(BlockPos a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[DOLOOP]], but top level block is 2[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private void func_143026_a(int a, int a2, StructureStart a3) {
        MapGenStructure a4;
        MapGenStructure mapGenStructure = a4;
        mapGenStructure.structureData.writeInstance(a3.writeStructureComponentsToNBT(a, a2), a, a2);
        mapGenStructure.structureData.markDirty();
    }

    public abstract boolean canSpawnStructureAtCoords(int var1, int var2);

    public abstract StructureStart getStructureStart(int var1, int var2);

    /*
     * WARNING - void declaration
     */
    @Override
    public final void recursiveGenerate(World a, int a2, int a3, int a4, int a5, ChunkPrimer a6) {
        MapGenStructure a7;
        MapGenStructure mapGenStructure = a7;
        mapGenStructure.func_143027_a(a);
        if (!mapGenStructure.longHashMap.containsItem(ChunkCoordIntPair.chunkXZ2Int(a2, a3))) {
            ((Random)((Object)a7.longHashMap)).nextInt();
            try {
                if (a7.canSpawnStructureAtCoords(a2, a3)) {
                    MapGenStructure mapGenStructure2 = a7;
                    StructureStart a8 = mapGenStructure2.getStructureStart(a2, a3);
                    MapGenStructure mapGenStructure3 = a7;
                    mapGenStructure2.structureMap.put(ChunkCoordIntPair.chunkXZ2Int(a2, a3), a8);
                    mapGenStructure3.longHashMap.add(ChunkCoordIntPair.chunkXZ2Int(a2, a3), a8);
                    mapGenStructure3.func_143026_a(a2, a3, a8);
                    return;
                }
            }
            catch (Throwable a9) {
                void a10;
                CrashReport a11 = CrashReport.makeCrashReport(a9, "Exception preparing structure feature");
                CrashReportCategory crashReportCategory = a11.makeCategory("Feature being prepared");
                void v3 = a10;
                v3.addCrashSectionCallable("Is feature chunk", new MapGenStructure$1(a7, a2, a3));
                Object[] objectArray = new Object[2];
                objectArray[0] = a2;
                objectArray[1] = a3;
                v3.addCrashSection("Chunk location", String.format("%d,%d", objectArray));
                void v5 = a10;
                v5.addCrashSectionCallable("Chunk pos hash", new MapGenStructure$2(a7, a2, a3));
                v5.addCrashSectionCallable("Structure type", new MapGenStructure$3(a7));
                throw new ReportedException(a11);
            }
        }
    }

    public boolean func_175796_a(World a, BlockPos a2) {
        MapGenStructure a3;
        MapGenStructure mapGenStructure = a3;
        mapGenStructure.func_143027_a(a);
        for (StructureStart a4 : mapGenStructure.structureMap.values()) {
            if (!a4.isSizeableStructure() || !a4.getBoundingBox().isVecInside(a2)) continue;
            return true;
        }
        return false;
    }

    public boolean func_175795_b(BlockPos blockPos) {
        MapGenStructure a;
        MapGenStructure mapGenStructure = a;
        mapGenStructure.func_143027_a((World)((Object)mapGenStructure.structureMap));
        if (mapGenStructure.func_175797_c(blockPos) != null) {
            return true;
        }
        return false;
    }

    public MapGenStructure() {
        MapGenStructure a;
        MapGenStructure mapGenStructure = a;
        mapGenStructure.longHashMap = new LongHashMap();
    }

    private void func_143027_a(World a) {
        MapGenStructure a2;
        if (a2.structureData == null) {
            Object a3;
            MapGenStructure mapGenStructure;
            if (ReflectionUtil.class70840.method311()) {
                MapStorage mapStorage = (MapStorage)ReflectionUtil.method2673(a, ReflectionUtil.class70840, new Object[0]);
                a2.structureData = (MapGenStructureData)mapStorage.loadData(MapGenStructureData.class, a2.getStructureName());
                mapGenStructure = a2;
            } else {
                a2.structureData = (MapGenStructureData)a.loadItemData(MapGenStructureData.class, a2.getStructureName());
                mapGenStructure = a2;
            }
            if (mapGenStructure.structureData == null) {
                MapGenStructure mapGenStructure2 = a2;
                a2.structureData = new MapGenStructureData(a2.getStructureName());
                if (ReflectionUtil.class70840.method311()) {
                    a3 = (MapStorage)ReflectionUtil.method2673(a, ReflectionUtil.class70840, new Object[0]);
                    ((MapStorage)a3).setData(a2.getStructureName(), a2.structureData);
                    return;
                }
                a.setItemData(a2.getStructureName(), a2.structureData);
                return;
            }
            a3 = a2.structureData.getTagCompound();
            for (String a4 : ((NBTTagCompound)a3).getKeySet()) {
                NBTTagCompound a5;
                NBTBase a6 = ((NBTTagCompound)a3).getTag(a4);
                if (a6.getId() != 10 || !(a5 = (NBTTagCompound)a6).hasKey("ChunkX") || !a5.hasKey("ChunkZ")) continue;
                NBTTagCompound nBTTagCompound = a5;
                int a7 = nBTTagCompound.getInteger("ChunkX");
                int a8 = nBTTagCompound.getInteger("ChunkZ");
                StructureStart a9 = MapGenStructureIO.getStructureStart(nBTTagCompound, a);
                if (a9 == null) continue;
                a2.structureMap.put(ChunkCoordIntPair.chunkXZ2Int(a7, a8), a9);
                a2.longHashMap.add(ChunkCoordIntPair.chunkXZ2Int(a7, a8), a9);
            }
        }
    }

    public List getCoordList() {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos getClosestStrongholdPos(World world, BlockPos blockPos) {
        void a;
        void a2;
        MapGenStructure a3;
        MapGenStructure mapGenStructure = a3;
        MapGenStructure mapGenStructure2 = a3;
        a3.structureMap = a2;
        mapGenStructure2.func_143027_a((World)a2);
        ((Random)((Object)a3.longHashMap)).setSeed(a2.getSeed());
        long a4 = ((Random)((Object)mapGenStructure2.longHashMap)).nextLong();
        long a5 = ((Random)((Object)mapGenStructure2.longHashMap)).nextLong();
        long a6 = (long)(a.getY() >> 4) * a4;
        long a7 = (long)(a.getZ() >> 4) * a5;
        ((Random)((Object)mapGenStructure.longHashMap)).setSeed(a6 ^ a7 ^ a2.getSeed());
        mapGenStructure.recursiveGenerate(world, a.getY() >> 4, a.getZ() >> 4, 0, 0, null);
        double a8 = Double.MAX_VALUE;
        BlockPos a9 = null;
        for (Object a10 : a3.structureMap.values()) {
            double d;
            StructureStart a11 = (StructureStart)a10;
            if (!a11.isSizeableStructure()) continue;
            StructureComponent a12 = (StructureComponent)a11.getComponents().get(0);
            BlockPos a13 = a12.getBoundingBoxCenter();
            double a14 = a13.distanceSq((Vec3i)a);
            if (!(d < a8)) continue;
            a8 = a14;
            a9 = a13;
        }
        if (a9 != null) {
            return a9;
        }
        List a15 = a3.getCoordList();
        if (a15 != null) {
            Object a10;
            a10 = null;
            for (StructureComponent a12 : a15) {
                double d;
                double a16 = ((BlockPos)((Object)a12)).distanceSq((Vec3i)a);
                if (!(d < a8)) continue;
                a8 = a16;
                a10 = (BlockPos)((Object)a12);
            }
            return a10;
        }
        return null;
    }
}


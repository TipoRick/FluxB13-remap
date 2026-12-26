/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.storage.AnvilSaveConverter$1;
import net.minecraft.world.chunk.storage.AnvilSaveHandler;
import net.minecraft.world.chunk.storage.ChunkLoader;
import net.minecraft.world.chunk.storage.ChunkLoader$AnvilConverterData;
import net.minecraft.world.chunk.storage.RegionFile;
import net.minecraft.world.chunk.storage.RegionFileCache;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.SaveFormatOld;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AnvilSaveConverter
extends SaveFormatOld {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public boolean func_154334_a(String a) {
        AnvilSaveConverter a2;
        WorldInfo a3 = a2.getWorldInfo(a);
        if (a3 != null && a3.getSpawnY() != a2.getSaveVersion()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public List getSaveList() throws NBTException {
        AnvilSaveConverter a;
        if (a.savesDirectory != null && a.savesDirectory.exists() && a.savesDirectory.isDirectory()) {
            int n;
            ArrayList a2 = Lists.newArrayList();
            File[] fileArray = a.savesDirectory.listFiles();
            int n2 = fileArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                block6: {
                    String a3;
                    WorldInfo a4;
                    File a5 = fileArray[n];
                    if (a5.isDirectory() && (a4 = a.getWorldInfo(a3 = a5.getName())) != null) {
                        void a6;
                        if (a4.getSpawnY() != 19132) {
                            if (a4.getSpawnY() != 19133) break block6;
                        }
                        boolean a7 = a4.getSpawnY() != a.getSaveVersion();
                        String a8 = a4.getGeneratorOptions();
                        if (StringUtils.isEmpty((CharSequence)a8)) {
                            a8 = a3;
                        }
                        long l = 0L;
                        a2.add(new SaveFormatComparator(a3, a8, a4.getWorldTime(), (long)a6, a4.getGameType(), a7, a4.areCommandsAllowed(), a4.isInitialized()));
                    }
                }
                n3 = ++n;
            }
            return a2;
        }
        throw new NBTException("Unable to read or access folder where game worlds are saved!");
    }

    @Override
    public boolean convertMapFormat(String a, IProgressUpdate a2) {
        AnvilSaveConverter anvilSaveConverter;
        AnvilSaveConverter a3;
        a2.setLoadingProgress(0);
        ArrayList a4 = Lists.newArrayList();
        ArrayList a5 = Lists.newArrayList();
        ArrayList a6 = Lists.newArrayList();
        File a7 = new File(a3.savesDirectory, a);
        File a8 = new File(a7, "DIM-1");
        File a9 = new File(a7, "DIM1");
        logger.info("Scanning folders...");
        a3.addRegionFilesToCollection(a7, a4);
        if (a8.exists()) {
            a3.addRegionFilesToCollection(a8, a5);
        }
        if (a9.exists()) {
            a3.addRegionFilesToCollection(a9, a6);
        }
        int a10 = a4.size() + a5.size() + a6.size();
        logger.info(new StringBuilder().insert(0, "Total conversion count is ").append(a10).toString());
        WorldInfo a11 = a3.getWorldInfo(a);
        WorldChunkManager a12 = null;
        if (a11.getTerrainType() == WorldType.CUSTOMIZED) {
            a12 = new WorldChunkManagerHell(BiomeGenBase.mushroomIsland, 0.5f);
            anvilSaveConverter = a3;
        } else {
            a12 = new WorldChunkManager(a11.getSizeOnDisk(), a11.getTerrainType(), a11.getWorldName());
            anvilSaveConverter = a3;
        }
        anvilSaveConverter.convertFile(new File(a7, "region"), a4, a12, 0, a10, a2);
        WorldInfo worldInfo = a11;
        AnvilSaveConverter anvilSaveConverter2 = a3;
        anvilSaveConverter2.convertFile(new File(a8, "region"), a5, new WorldChunkManagerHell(BiomeGenBase.mesaPlateau, 0.0f), a4.size(), a10, a2);
        AnvilSaveConverter anvilSaveConverter3 = a3;
        anvilSaveConverter2.convertFile(new File(a9, "region"), a6, new WorldChunkManagerHell(BiomeGenBase.forestHills, 0.0f), a4.size() + a5.size(), a10, a2);
        worldInfo.setSaveVersion(19133);
        if (worldInfo.getTerrainType() == WorldType.FLAT) {
            a11.setTerrainType(WorldType.DEFAULT);
        }
        String string = a;
        a3.createFile(string);
        a3.getSaveLoader(string, false).saveWorldInfo(a11);
        return true;
    }

    @Override
    public ISaveHandler getSaveLoader(String a, boolean a2) {
        AnvilSaveConverter a3;
        return new AnvilSaveHandler(a3.savesDirectory, a, a2);
    }

    @Override
    public boolean isOldMapFormat(String a) {
        AnvilSaveConverter a2;
        WorldInfo a3 = a2.getWorldInfo(a);
        if (a3 != null) {
            if (a3.getSpawnY() == 19132) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void flushCache() {
        RegionFileCache.method3212();
    }

    /*
     * WARNING - void declaration
     */
    private void addRegionFilesToCollection(File a, Collection a2) {
        AnvilSaveConverter a3;
        void a4;
        File file = new File(a, "region");
        File[] a5 = a4.listFiles(new AnvilSaveConverter$1(a3));
        if (a5 != null) {
            Collections.addAll(a2, a5);
        }
    }

    public AnvilSaveConverter(File a) {
        super(a);
        AnvilSaveConverter a2;
    }

    /*
     * WARNING - void declaration
     */
    private void convertFile(File a, Iterable a2, WorldChunkManager a3, int a4, int a5, IProgressUpdate a6) {
        Iterator iterator;
        Iterator iterator2 = iterator = a2.iterator();
        while (iterator2.hasNext()) {
            void a7;
            AnvilSaveConverter a8;
            File file = (File)iterator.next();
            iterator2 = iterator;
            a8.convertChunks(a, (File)a7, a3, a4++, a5, a6);
            a6.setLoadingProgress((int)Math.round(100.0 * (double)a4 / (double)a5));
        }
    }

    @Override
    public String getName() {
        return "Anvil";
    }

    public int getSaveVersion() {
        return 19133;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void convertChunks(File a, File a2, WorldChunkManager a3, int a4, int a5, IProgressUpdate a6) {
        try {
            int a7;
            String a8 = a2.getName();
            RegionFile a9 = new RegionFile(a2);
            String string = a8;
            RegionFile a10 = new RegionFile(new File(a, string.substring(0, string.length() - ".mcr".length()) + ".mca"));
            int n = a7 = 0;
            while (true) {
                int n2;
                int a11;
                if (n < 32) {
                    n2 = a11 = 0;
                } else {
                    a9.<clinit>();
                    a10.<clinit>();
                    return;
                }
                while (n2 < 32) {
                    if (a9.outOfBounds(a7, a11) && !a10.outOfBounds(a7, a11)) {
                        DataInputStream a12 = a9.getChunkDataInputStream(a7, a11);
                        if (a12 == null) {
                            logger.warn("Failed to fetch input stream");
                        } else {
                            NBTTagCompound a13;
                            DataInputStream dataInputStream = a12;
                            NBTTagCompound a14 = CompressedStreamTools.read(dataInputStream);
                            dataInputStream.close();
                            ChunkLoader$AnvilConverterData a15 = ChunkLoader.load(a14.getCompoundTag("Level"));
                            NBTTagCompound a16 = new NBTTagCompound();
                            NBTTagCompound nBTTagCompound = a13 = new NBTTagCompound();
                            a16.setTag("Level", nBTTagCompound);
                            ChunkLoader.convertToAnvilFormat(a15, nBTTagCompound, a3);
                            DataOutputStream a17 = a10.getChunkDataOutputStream(a7, a11);
                            CompressedStreamTools.write(a16, a17);
                            a17.close();
                        }
                    }
                    n2 = ++a11;
                }
                a11 = (int)Math.round(100.0 * (double)(a4 * 1024) / (double)(a5 * 1024));
                int a18 = (int)Math.round(100.0 * (double)((a7 + 1) * 32 + a4 * 1024) / (double)(a5 * 1024));
                if (a18 > a11) {
                    a6.setLoadingProgress(a18);
                }
                n = ++a7;
            }
        }
        catch (IOException a19) {
            a19.printStackTrace();
            return;
        }
    }

    private void createFile(String a) {
        AnvilSaveConverter a2;
        File a3 = new File(a2.savesDirectory, a);
        if (!a3.exists()) {
            logger.warn("Unable to create level.dat_mcr backup");
            return;
        }
        File a4 = new File(a3, "level.dat");
        if (!a4.exists()) {
            logger.warn("Unable to create level.dat_mcr backup");
            return;
        }
        File a5 = new File(a3, "level.dat_mcr");
        if (!a4.renameTo(a5)) {
            logger.warn("Unable to create level.dat_mcr backup");
        }
    }
}


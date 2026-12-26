/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.storage;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SaveHandler
implements ISaveHandler,
IPlayerFileData {
    private final File worldDirectory;
    private final long initializationTime;
    private final File playersDirectory;
    private final String saveDirectoryName;
    private final File mapDataDir;
    private static final Logger logger;

    @Override
    public WorldInfo loadWorldInfo() {
        SaveHandler a;
        File a2 = new File(a.playersDirectory, "level.dat");
        if (a2.exists()) {
            try {
                NBTTagCompound a3 = CompressedStreamTools.readCompressed(new FileInputStream(a2));
                NBTTagCompound a4 = a3.getCompoundTag("Data");
                return new WorldInfo(a4);
            }
            catch (Exception a5) {
                a5.printStackTrace();
            }
        }
        if ((a2 = new File(a.playersDirectory, "level.dat_old")).exists()) {
            try {
                NBTTagCompound a6 = CompressedStreamTools.readCompressed(new FileInputStream(a2));
                NBTTagCompound a7 = a6.getCompoundTag("Data");
                return new WorldInfo(a7);
            }
            catch (Exception a8) {
                a8.printStackTrace();
            }
        }
        return null;
    }

    public void setSessionLock() throws AnvilConverterException {
        DataInputStream a;
        block5: {
            SaveHandler a2;
            File a3 = new File(a2.playersDirectory, "session.lock");
            a = new DataInputStream(new FileInputStream(a3));
            try {
                if (a.readLong() == a2.initializationTime) break block5;
                throw new AnvilConverterException("The save is being accessed from another location, aborting");
            }
            catch (Throwable throwable) {
                try {
                    a.close();
                    throw throwable;
                }
                catch (IOException a4) {
                    throw new AnvilConverterException("Failed to check session lock, aborting");
                }
            }
        }
        a.close();
    }

    @Override
    public IPlayerFileData getPlayerNBTManager() {
        SaveHandler a;
        return a;
    }

    public static void checkSessionLock() {
        logger = LogManager.getLogger();
    }

    @Override
    public String getWorldDirectoryName() {
        SaveHandler a;
        return a.saveDirectoryName;
    }

    @Override
    public File getWorldDirectory() {
        SaveHandler a;
        return a.playersDirectory;
    }

    @Override
    public String[] getAvailablePlayerDat() {
        int a;
        SaveHandler a2;
        String[] a3 = a2.worldDirectory.list();
        if (a3 == null) {
            a3 = new String[]{};
        }
        int n = a = 0;
        while (n < a3.length) {
            if (a3[a].endsWith(".dat")) {
                a3[a] = a3[a].substring(0, a3[a].length() - 4);
            }
            n = ++a;
        }
        return a3;
    }

    @Override
    public NBTTagCompound readPlayerData(EntityPlayer a) {
        NBTTagCompound a2 = null;
        try {
            SaveHandler a3;
            File a4 = new File(a3.worldDirectory, new StringBuilder().insert(0, a.getUniqueID().toString()).append(".dat").toString());
            if (a4.exists() && a4.isFile()) {
                a2 = CompressedStreamTools.readCompressed(new FileInputStream(a4));
            }
        }
        catch (Exception a5) {
            logger.warn(new StringBuilder().insert(0, "Failed to load player data for ").append(a.getName()).toString());
        }
        if (a2 != null) {
            a.writeEntityToNBT(a2);
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveWorldInfo(WorldInfo a) {
        NBTTagCompound a2 = a.getPlayerNBTTagCompound();
        NBTTagCompound a3 = new NBTTagCompound();
        a3.setTag("Data", a2);
        try {
            void a4;
            SaveHandler a5;
            File a6 = new File(a5.playersDirectory, "level.dat_new");
            File a7 = new File(a5.playersDirectory, "level.dat_old");
            File file = new File(a5.playersDirectory, "level.dat");
            CompressedStreamTools.writeCompressed(a3, new FileOutputStream(a6));
            if (a7.exists()) {
                a7.delete();
            }
            void v0 = a4;
            v0.renameTo(a7);
            if (v0.exists()) {
                a4.delete();
            }
            File file2 = a6;
            file2.renameTo((File)a4);
            if (file2.exists()) {
                a6.delete();
                return;
            }
        }
        catch (Exception a8) {
            a8.printStackTrace();
        }
    }

    @Override
    public File getMapFileFromName(String a) {
        SaveHandler a2;
        return new File(a2.mapDataDir, new StringBuilder().insert(0, a).append(".dat").toString());
    }

    @Override
    public IChunkLoader getChunkLoader(WorldProvider a) {
        throw new RuntimeException("Old Chunk Storage is no longer supported.");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveWorldInfoWithPlayer(WorldInfo a, NBTTagCompound a2) {
        NBTTagCompound a3 = a.cloneNBTCompound(a2);
        NBTTagCompound a4 = new NBTTagCompound();
        a4.setTag("Data", a3);
        try {
            void a5;
            SaveHandler a6;
            File a7 = new File(a6.playersDirectory, "level.dat_new");
            File a8 = new File(a6.playersDirectory, "level.dat_old");
            File file = new File(a6.playersDirectory, "level.dat");
            CompressedStreamTools.writeCompressed(a4, new FileOutputStream(a7));
            if (a8.exists()) {
                a8.delete();
            }
            void v0 = a5;
            v0.renameTo(a8);
            if (v0.exists()) {
                a5.delete();
            }
            File file2 = a7;
            file2.renameTo((File)a5);
            if (file2.exists()) {
                a7.delete();
                return;
            }
        }
        catch (Exception a9) {
            a9.printStackTrace();
        }
    }

    @Override
    public void flush() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePlayerData(EntityPlayer a) {
        try {
            void a2;
            SaveHandler a3;
            NBTTagCompound a4 = new NBTTagCompound();
            a.writeToNBT(a4);
            File a5 = new File(a3.worldDirectory, new StringBuilder().insert(0, a.getUniqueID().toString()).append(".dat.tmp").toString());
            File file = new File(a3.worldDirectory, new StringBuilder().insert(0, a.getUniqueID().toString()).append(".dat").toString());
            CompressedStreamTools.writeCompressed(a4, new FileOutputStream(a5));
            if (file.exists()) {
                a2.delete();
            }
            a5.renameTo((File)a2);
            return;
        }
        catch (Exception a6) {
            logger.warn(new StringBuilder().insert(0, "Failed to save player data for ").append(a.getName()).toString());
            return;
        }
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

    /*
     * WARNING - void declaration
     */
    public SaveHandler(File file, String string, boolean bl) {
        void a;
        void a2;
        SaveHandler a3;
        SaveHandler saveHandler = a3;
        saveHandler.initializationTime = MinecraftServer.az();
        SaveHandler saveHandler2 = a3;
        saveHandler2.playersDirectory = new File((File)a2, (String)a);
        saveHandler.playersDirectory.mkdirs();
        SaveHandler saveHandler3 = a3;
        a3.worldDirectory = new File(a3.playersDirectory, "playerdata");
        a3.mapDataDir = new File(a3.playersDirectory, "data");
        a3.mapDataDir.mkdirs();
        a3.saveDirectoryName = a;
        if (bl) {
            a3.worldDirectory.mkdirs();
        }
        a3.<clinit>();
    }
}


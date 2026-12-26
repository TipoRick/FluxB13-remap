/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.SaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SaveFormatOld
implements ISaveFormat {
    public final File savesDirectory;
    private static final Logger logger;

    @Override
    public boolean func_154335_d(String a) {
        boolean bl;
        SaveFormatOld a2;
        File a3 = new File(a2.savesDirectory, a);
        if (a3.exists()) {
            return false;
        }
        try {
            a3.mkdir();
            a3.delete();
            bl = true;
        }
        catch (Throwable a4) {
            logger.warn("Couldn't make new level", a4);
            return false;
        }
        return bl;
    }

    @Override
    public List getSaveList() throws NBTException {
        int a;
        ArrayList a2 = Lists.newArrayList();
        int n = a = 0;
        while (true) {
            SaveFormatOld a3;
            if (n >= 5) break;
            String a4 = new StringBuilder().insert(0, "World").append(a + 1).toString();
            WorldInfo a5 = a3.getWorldInfo(a4);
            if (a5 != null) {
                a2.add(new SaveFormatComparator(a4, "", a5.getWorldTime(), a5.getBorderLerpTime(), a5.getGameType(), false, a5.areCommandsAllowed(), a5.isInitialized()));
            }
            n = ++a;
        }
        return a2;
    }

    @Override
    public String getName() {
        return "Old Format";
    }

    public static boolean deleteFiles(File[] a) {
        int a2;
        int n = a2 = 0;
        while (n < a.length) {
            File a3 = a[a2];
            logger.debug(new StringBuilder().insert(0, "Deleting ").append(a3).toString());
            if (a3.isDirectory() && !SaveFormatOld.deleteFiles(a3.listFiles())) {
                logger.warn(new StringBuilder().insert(0, "Couldn't delete directory ").append(a3).toString());
                return false;
            }
            if (!a3.delete()) {
                logger.warn(new StringBuilder().insert(0, "Couldn't delete file ").append(a3).toString());
                return false;
            }
            n = ++a2;
        }
        return true;
    }

    public static void flushCache() {
        logger = LogManager.getLogger();
    }

    @Override
    public boolean convertMapFormat(String a, IProgressUpdate a2) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void renameWorld(String a, String a2) {
        File a3;
        SaveFormatOld a4;
        File a5 = new File(a4.savesDirectory, a);
        if (a5.exists() && (a3 = new File(a5, "level.dat")).exists()) {
            try {
                void a6;
                NBTTagCompound nBTTagCompound = CompressedStreamTools.readCompressed(new FileInputStream(a3));
                nBTTagCompound.getCompoundTag("Data").setString("LevelName", a2);
                CompressedStreamTools.writeCompressed((NBTTagCompound)a6, new FileOutputStream(a3));
                return;
            }
            catch (Exception a7) {
                a7.printStackTrace();
            }
        }
    }

    @Override
    public boolean deleteWorldDirectory(String a) {
        File file;
        block6: {
            int a2;
            SaveFormatOld a3;
            File a4 = new File(a3.savesDirectory, a);
            if (!a4.exists()) {
                return true;
            }
            logger.info(new StringBuilder().insert(0, "Deleting level ").append(a).toString());
            int n = a2 = 1;
            while (true) {
                if (n > 5) break;
                logger.info(new StringBuilder().insert(0, "Attempt ").append(a2).append("...").toString());
                if (SaveFormatOld.deleteFiles(a4.listFiles())) {
                    file = a4;
                    break block6;
                }
                logger.warn("Unsuccessful in deleting contents.");
                if (a2 < 5) {
                    try {
                        Thread.sleep(500L);
                    }
                    catch (InterruptedException interruptedException) {
                        // empty catch block
                    }
                }
                n = ++a2;
            }
            file = a4;
        }
        return file.delete();
    }

    /*
     * WARNING - void declaration
     */
    public SaveFormatOld(File file) {
        void a;
        SaveFormatOld a2;
        if (!file.exists()) {
            a.mkdirs();
        }
        a2.savesDirectory = a;
    }

    @Override
    public boolean func_154334_a(String a) {
        return false;
    }

    @Override
    public ISaveHandler getSaveLoader(String a, boolean a2) {
        SaveFormatOld a3;
        return new SaveHandler(a3.savesDirectory, a, a2);
    }

    @Override
    public boolean isOldMapFormat(String a) {
        return false;
    }

    @Override
    public boolean canLoadWorld(String a) {
        SaveFormatOld a2;
        return new File(a2.savesDirectory, a).isDirectory();
    }

    @Override
    public WorldInfo getWorldInfo(String a) {
        SaveFormatOld a2;
        File a3 = new File(a2.savesDirectory, a);
        if (!a3.exists()) {
            return null;
        }
        File a4 = new File(a3, "level.dat");
        if (a4.exists()) {
            try {
                NBTTagCompound a5 = CompressedStreamTools.readCompressed(new FileInputStream(a4));
                NBTTagCompound a6 = a5.getCompoundTag("Data");
                return new WorldInfo(a6);
            }
            catch (Exception a7) {
                logger.error(new StringBuilder().insert(0, "Exception reading ").append(a4).toString(), (Throwable)a7);
            }
        }
        if ((a4 = new File(a3, "level.dat_old")).exists()) {
            try {
                NBTTagCompound a8 = CompressedStreamTools.readCompressed(new FileInputStream(a4));
                NBTTagCompound a9 = a8.getCompoundTag("Data");
                return new WorldInfo(a9);
            }
            catch (Exception a10) {
                logger.error(new StringBuilder().insert(0, "Exception reading ").append(a4).toString(), (Throwable)a10);
            }
        }
        return null;
    }
}


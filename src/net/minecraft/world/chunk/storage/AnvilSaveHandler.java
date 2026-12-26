/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import java.io.File;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.chunk.storage.RegionFileCache;
import net.minecraft.world.storage.SaveHandler;
import net.minecraft.world.storage.ThreadedFileIOBase;
import net.minecraft.world.storage.WorldInfo;

public class AnvilSaveHandler
extends SaveHandler {
    @Override
    public IChunkLoader getChunkLoader(WorldProvider a) {
        AnvilSaveHandler a2;
        File a3 = a2.getWorldDirectory();
        if (a instanceof WorldProviderHell) {
            File a4 = new File(a3, "DIM-1");
            a4.mkdirs();
            return new AnvilChunkLoader(a4);
        }
        if (a instanceof WorldProviderEnd) {
            File a5 = new File(a3, "DIM1");
            a5.mkdirs();
            return new AnvilChunkLoader(a5);
        }
        return new AnvilChunkLoader(a3);
    }

    public AnvilSaveHandler(File a, String a2, boolean a3) {
        super(a, a2, a3);
        AnvilSaveHandler a4;
    }

    @Override
    public void flush() {
        try {
            ThreadedFileIOBase.getThreadedIOInstance().processQueue();
        }
        catch (InterruptedException a) {
            a.printStackTrace();
        }
        RegionFileCache.method3212();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveWorldInfoWithPlayer(WorldInfo worldInfo, NBTTagCompound nBTTagCompound) {
        void a;
        void a2;
        void v0 = a2;
        v0.setSaveVersion(19133);
        super.saveWorldInfoWithPlayer((WorldInfo)v0, (NBTTagCompound)a);
    }
}


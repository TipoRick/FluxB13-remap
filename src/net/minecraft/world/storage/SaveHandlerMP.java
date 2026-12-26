/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.io.File;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;

public class SaveHandlerMP
implements ISaveHandler {
    @Override
    public IChunkLoader getChunkLoader(WorldProvider a) {
        return null;
    }

    @Override
    public File getWorldDirectory() {
        return null;
    }

    @Override
    public void saveWorldInfoWithPlayer(WorldInfo a, NBTTagCompound a2) {
    }

    @Override
    public void saveWorldInfo(WorldInfo a) {
    }

    public SaveHandlerMP() {
        SaveHandlerMP a;
    }

    @Override
    public File getMapFileFromName(String a) {
        return null;
    }

    @Override
    public WorldInfo loadWorldInfo() {
        return null;
    }

    @Override
    public void checkSessionLock() throws AnvilConverterException {
    }

    @Override
    public void flush() {
    }

    @Override
    public IPlayerFileData getPlayerNBTManager() {
        return null;
    }

    @Override
    public String getWorldDirectoryName() {
        return "none";
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import java.util.List;
import net.minecraft.nbt.NBTException;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;

public interface ISaveFormat {
    public List getSaveList() throws NBTException;

    public boolean func_154335_d(String var1);

    public void renameWorld(String var1, String var2);

    public boolean deleteWorldDirectory(String var1);

    public boolean convertMapFormat(String var1, IProgressUpdate var2);

    public boolean func_154334_a(String var1);

    public String getName();

    public boolean isOldMapFormat(String var1);

    public void flushCache();

    public WorldInfo getWorldInfo(String var1);

    public ISaveHandler getSaveLoader(String var1, boolean var2);

    public boolean canLoadWorld(String var1);
}


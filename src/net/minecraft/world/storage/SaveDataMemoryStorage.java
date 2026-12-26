/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import net.minecraft.world.WorldSavedData;
import net.minecraft.world.storage.MapStorage;

public class SaveDataMemoryStorage
extends MapStorage {
    @Override
    public WorldSavedData loadData(Class a, String a2) {
        SaveDataMemoryStorage a3;
        return (WorldSavedData)a3.loadedDataMap.get(a2);
    }

    public SaveDataMemoryStorage() {
        super(null);
        SaveDataMemoryStorage a;
    }

    @Override
    public void setData(String a, WorldSavedData a2) {
        SaveDataMemoryStorage a3;
        a3.loadedDataMap.put(a, a2);
    }

    @Override
    public int getUniqueDataId(String a) {
        return 0;
    }

    public void saveAllData() {
    }
}


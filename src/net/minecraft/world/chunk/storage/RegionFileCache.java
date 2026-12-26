/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.world.chunk.storage;

import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import net.minecraft.world.chunk.storage.RegionFile;

public class RegionFileCache {
    private static final Map regionsByFilename = Maps.newHashMap();

    public static DataOutputStream getChunkOutputStream(File a, int a2, int a3) {
        return RegionFileCache.createOrLoadRegionFile(a, a2, a3).getChunkDataOutputStream(a2 & 0x1F, a3 & 0x1F);
    }

    public void clearRegionFileReferences() {
        RegionFileCache a;
        a();
    }

    public static synchronized void method3212() {
        for (RegionFile a : regionsByFilename.values()) {
            try {
                if (a == null) continue;
                a.<clinit>();
            }
            catch (IOException a2) {
                a2.printStackTrace();
            }
        }
        regionsByFilename.clear();
    }

    public static DataInputStream getChunkInputStream(File a, int a2, int a3) {
        return RegionFileCache.createOrLoadRegionFile(a, a2, a3).getChunkDataInputStream(a2 & 0x1F, a3 & 0x1F);
    }

    public static synchronized RegionFile createOrLoadRegionFile(File a, int a2, int a3) {
        File a4 = new File(a, "region");
        File a5 = new File(a4, "r." + (a2 >> 5) + "." + (a3 >> 5) + ".mca");
        RegionFile a6 = (RegionFile)regionsByFilename.get(a5);
        if (a6 != null) {
            return a6;
        }
        if (!a4.exists()) {
            a4.mkdirs();
        }
        if (regionsByFilename.size() >= 256) {
            RegionFileCache.method3212();
        }
        RegionFile a7 = new RegionFile(a5);
        regionsByFilename.put(a5, a7);
        return a7;
    }
}


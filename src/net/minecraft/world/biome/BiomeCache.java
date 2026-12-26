/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.LongHashMap;
import net.minecraft.world.biome.BiomeCache$Block;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;

public class BiomeCache {
    private long lastCleanupTime;
    private List cache;
    private LongHashMap cacheMap;
    private final WorldChunkManager chunkManager;

    public static String method1511(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 3);
        int n5 = (2 ^ 5) << 4 ^ 1 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public static WorldChunkManager access$000(BiomeCache a) {
        return a.chunkManager;
    }

    public BiomeGenBase[] getCachedBiomes(int a, int a2) {
        BiomeCache a3;
        return a3.getBiomeCacheBlock((int)a, (int)a2).biomes;
    }

    public void cleanupCache() {
        BiomeCache a;
        long a2 = MinecraftServer.az();
        long a3 = a2 - a.lastCleanupTime;
        if (a3 > 7500L || a3 < 0L) {
            int a4;
            a.lastCleanupTime = a2;
            int n = a4 = 0;
            while (n < a.cache.size()) {
                BiomeCache$Block a5 = (BiomeCache$Block)a.cache.get(a4);
                long a6 = a2 - a5.lastAccessTime;
                if (a6 > 30000L || a6 < 0L) {
                    a.cache.remove(a4);
                    --a4;
                    long a7 = (long)a5.xPosition & 0xFFFFFFFFL | ((long)a5.zPosition & 0xFFFFFFFFL) << 32;
                    a.cacheMap.getValueByKey(a7);
                }
                n = ++a4;
            }
        }
    }

    public BiomeGenBase func_180284_a(int a, int a2, BiomeGenBase a3) {
        BiomeCache a4;
        BiomeGenBase a5 = a4.getBiomeCacheBlock(a, a2).getBiomeGenAt(a, a2);
        if (a5 == null) {
            return a3;
        }
        return a5;
    }

    public BiomeCache$Block getBiomeCacheBlock(int a, int a2) {
        BiomeCache a3;
        long a4 = (long)(a >>= 4) & 0xFFFFFFFFL | ((long)(a2 >>= 4) & 0xFFFFFFFFL) << 32;
        BiomeCache$Block a5 = (BiomeCache$Block)a3.cacheMap.remove(a4);
        if (a5 == null) {
            a5 = new BiomeCache$Block(a3, a, a2);
            BiomeCache biomeCache = a3;
            biomeCache.cacheMap.add(a4, a5);
            biomeCache.cache.add(a5);
        }
        a5.lastAccessTime = MinecraftServer.az();
        return a5;
    }

    public BiomeCache(WorldChunkManager worldChunkManager) {
        BiomeCache a;
        BiomeCache biomeCache = a;
        BiomeCache biomeCache2 = a;
        biomeCache.cacheMap = new LongHashMap();
        biomeCache.cache = Lists.newArrayList();
        biomeCache.chunkManager = worldChunkManager;
    }
}


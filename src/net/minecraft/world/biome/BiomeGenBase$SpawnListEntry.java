/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.util.WeightedRandom$Item;

public class BiomeGenBase$SpawnListEntry
extends WeightedRandom$Item {
    public int minGroupCount;
    public Class entityClass;
    public int maxGroupCount;

    public String toString() {
        BiomeGenBase$SpawnListEntry a;
        return new StringBuilder().insert(0, a.entityClass.getSimpleName()).append("*(").append(a.maxGroupCount).append("-").append(a.minGroupCount).append("):").append(a.itemWeight).toString();
    }

    /*
     * WARNING - void declaration
     */
    public BiomeGenBase$SpawnListEntry(Class clazz, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        BiomeGenBase$SpawnListEntry a4;
        BiomeGenBase$SpawnListEntry biomeGenBase$SpawnListEntry = a4;
        super((int)a3);
        a4.entityClass = a2;
        biomeGenBase$SpawnListEntry.maxGroupCount = a;
        biomeGenBase$SpawnListEntry.minGroupCount = n3;
    }
}


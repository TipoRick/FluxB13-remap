/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$SpawnListEntry;

public class BiomeGenHell
extends BiomeGenBase {
    public BiomeGenHell(int a) {
        BiomeGenHell a2;
        BiomeGenHell biomeGenHell = a2;
        super(a);
        biomeGenHell.spawnableWaterCreatureList.clear();
        biomeGenHell.spawnableMonsterList.clear();
        biomeGenHell.spawnableCaveCreatureList.clear();
        biomeGenHell.spawnableCreatureList.clear();
        biomeGenHell.spawnableWaterCreatureList.add(new BiomeGenBase$SpawnListEntry(EntityGhast.class, 50, 4, 4));
        a2.spawnableWaterCreatureList.add(new BiomeGenBase$SpawnListEntry(EntityPigZombie.class, 100, 4, 4));
        a2.spawnableWaterCreatureList.add(new BiomeGenBase$SpawnListEntry(EntityMagmaCube.class, 1, 4, 4));
    }
}


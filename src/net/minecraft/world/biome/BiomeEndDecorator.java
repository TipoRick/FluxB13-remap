/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenSpikes;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeEndDecorator
extends BiomeDecorator {
    public WorldGenerator spikeGen;

    public BiomeEndDecorator() {
        BiomeEndDecorator a;
        BiomeEndDecorator biomeEndDecorator = a;
        biomeEndDecorator.spikeGen = new WorldGenSpikes(Blocks.nether_wart);
    }

    @Override
    public void genDecorations(BiomeGenBase a) {
        BiomeEndDecorator a2;
        BiomeEndDecorator biomeEndDecorator = a2;
        biomeEndDecorator.generateOres();
        if (biomeEndDecorator.randomGenerator.nextInt(5) == 0) {
            BiomeEndDecorator biomeEndDecorator2 = a2;
            int a3 = biomeEndDecorator2.randomGenerator.nextInt(16) + 8;
            int a4 = biomeEndDecorator2.randomGenerator.nextInt(16) + 8;
            BiomeEndDecorator biomeEndDecorator3 = a2;
            BiomeEndDecorator biomeEndDecorator4 = a2;
            biomeEndDecorator2.spikeGen.generate(biomeEndDecorator3.currentWorld, biomeEndDecorator3.randomGenerator, biomeEndDecorator4.currentWorld.getTopSolidOrLiquidBlock(biomeEndDecorator4.field_180294_c.add(a3, 0, a4)));
        }
        if (a2.field_180294_c.getY() == 0 && a2.field_180294_c.getZ() == 0) {
            EntityDragon a5 = new EntityDragon(a2.currentWorld);
            a5.setLocationAndAngles(0.0, 128.0, 0.0, a2.randomGenerator.nextFloat() * 360.0f, 0.0f);
            a2.currentWorld.spawnEntityInWorld(a5);
        }
    }
}


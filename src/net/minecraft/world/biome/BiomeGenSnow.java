/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenBase$Height;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenIcePath;
import net.minecraft.world.gen.feature.WorldGenIceSpike;
import net.minecraft.world.gen.feature.WorldGenTaiga2;

public class BiomeGenSnow
extends BiomeGenBase {
    private WorldGenIceSpike field_150616_aD;
    private WorldGenIcePath field_150617_aE;
    private boolean field_150615_aC;

    @Override
    public BiomeGenBase createMutatedBiome(int a) {
        BiomeGenSnow a2;
        BiomeGenBase a3 = new BiomeGenSnow(a, true).func_150557_a(0xD2FFFF, true).setBiomeName(new StringBuilder().insert(0, a2.biomeName).append(" Spikes").toString()).setEnableSnow().setTemperatureRainfall(0.0f, 0.5f).setHeight(new BiomeGenBase$Height(a2.minHeight + 0.1f, a2.temperature + 0.1f));
        a3.minHeight = a2.minHeight + 0.3f;
        a3.temperature = a2.temperature + 0.4f;
        return a3;
    }

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random a) {
        return new WorldGenTaiga2(false);
    }

    public BiomeGenSnow(int a, boolean a2) {
        super(a);
        BiomeGenSnow a3;
        BiomeGenSnow biomeGenSnow = a3;
        a3.field_150616_aD = new WorldGenIceSpike();
        BiomeGenSnow biomeGenSnow2 = a3;
        biomeGenSnow.field_150617_aE = new WorldGenIcePath(4);
        a3.field_150615_aC = a2;
        if (a3.field_150615_aC) {
            a3.topBlock = Blocks.wool.getDefaultState();
        }
        a3.spawnableMonsterList.clear();
    }

    @Override
    public void decorate(World a, Random a2, BlockPos a3) {
        BiomeGenSnow a4;
        if (a4.field_150615_aC) {
            int a5;
            int a6;
            int a7;
            int n = a7 = 0;
            while (true) {
                if (n >= 3) break;
                Random random = a2;
                a6 = random.nextInt(16) + 8;
                a5 = random.nextInt(16) + 8;
                World world = a;
                a4.field_150616_aD.generate(world, a2, world.getHeight(a3.add(a6, 0, a5)));
                n = ++a7;
            }
            int n2 = a7 = 0;
            while (true) {
                if (n2 >= 2) break;
                Random random = a2;
                a6 = random.nextInt(16) + 8;
                a5 = random.nextInt(16) + 8;
                World world = a;
                a4.field_150617_aE.generate(world, a2, world.getHeight(a3.add(a6, 0, a5)));
                n2 = ++a7;
            }
        }
        super.decorate(a, a2, a3);
    }
}


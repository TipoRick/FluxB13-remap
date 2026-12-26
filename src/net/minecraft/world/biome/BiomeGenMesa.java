/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class BiomeGenMesa
extends BiomeGenBase {
    private long field_150622_aD;
    private NoiseGeneratorPerlin field_150623_aE;
    private NoiseGeneratorPerlin field_150624_aF;
    private boolean field_150626_aH;
    private IBlockState[] field_150621_aC;
    private boolean field_150620_aI;
    private NoiseGeneratorPerlin field_150625_aG;

    @Override
    public WorldGenAbstractTree genBigTreeChance(Random a) {
        BiomeGenMesa a2;
        return a2.worldGeneratorTrees;
    }

    private void func_150619_a(long a) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        BiomeGenMesa a9;
        a9.field_150621_aC = new IBlockState[64];
        Arrays.fill(a9.field_150621_aC, Blocks.dark_oak_stairs.getDefaultState());
        Random a10 = new Random(a);
        BiomeGenMesa biomeGenMesa = a9;
        biomeGenMesa.field_150623_aE = new NoiseGeneratorPerlin(a10, 1);
        int n = a8 = 0;
        while (true) {
            if (n >= 64) break;
            if ((a8 += a10.nextInt(5) + 1) < 64) {
                a9.field_150621_aC[a8] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.GRAY));
            }
            n = ++a8;
        }
        a8 = a10.nextInt(4) + 2;
        int n2 = a7 = 0;
        while (n2 < a8) {
            Random random = a10;
            a6 = random.nextInt(3) + 1;
            a5 = random.nextInt(64);
            a4 = 0;
            int n3 = a5;
            while (true) {
                if (n3 + a4 >= 64 || a4 >= a6) break;
                int n4 = a5 + a4;
                ++a4;
                a9.field_150621_aC[n4] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.LIME));
                n3 = a5;
            }
            n2 = ++a7;
        }
        a7 = a10.nextInt(4) + 2;
        int n5 = a6 = 0;
        while (n5 < a7) {
            Random random = a10;
            a5 = random.nextInt(3) + 2;
            a4 = random.nextInt(64);
            a3 = 0;
            int n6 = a4;
            while (true) {
                if (n6 + a3 >= 64 || a3 >= a5) break;
                int n7 = a4 + a3;
                ++a3;
                a9.field_150621_aC[n7] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.WHITE));
                n6 = a4;
            }
            n5 = ++a6;
        }
        a6 = a10.nextInt(4) + 2;
        int n8 = a5 = 0;
        while (n8 < a6) {
            Random random = a10;
            a4 = random.nextInt(3) + 1;
            a3 = random.nextInt(64);
            a2 = 0;
            int n9 = a3;
            while (true) {
                if (n9 + a2 >= 64 || a2 >= a4) break;
                int n10 = a3 + a2;
                ++a2;
                a9.field_150621_aC[n10] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.PINK));
                n9 = a3;
            }
            n8 = ++a5;
        }
        a5 = a10.nextInt(3) + 3;
        a4 = 0;
        int n11 = a3 = 0;
        while (n11 < a5) {
            a2 = 1;
            int a11 = 0;
            int n12 = a4 += a10.nextInt(16) + 4;
            while (true) {
                if (n12 + a11 >= 64 || a11 >= a2) break;
                int n13 = a4;
                a9.field_150621_aC[n13 + a11] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.RED));
                if (n13 + a11 > 1 && a10.nextBoolean()) {
                    a9.field_150621_aC[a4 + a11 - 1] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.BLACK));
                }
                if (a4 + a11 < 63 && a10.nextBoolean()) {
                    a9.field_150621_aC[a4 + a11 + 1] = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)((Object)EnumDyeColor.BLACK));
                }
                ++a11;
                n12 = a4;
            }
            n11 = ++a3;
        }
    }

    @Override
    public int getFoliageColorAtPos(BlockPos a) {
        return 10387789;
    }

    @Override
    public int getGrassColorAtPos(BlockPos a) {
        return 9470285;
    }

    @Override
    public BiomeGenBase createMutatedBiome(int a) {
        BiomeGenMesa biomeGenMesa;
        BiomeGenMesa a2;
        boolean a3 = a2.fillerBlockMetadata == BiomeGenBase.coldTaiga.fillerBlockMetadata;
        BiomeGenMesa a4 = new BiomeGenMesa(a, a3, a2.field_150626_aH);
        if (!a3) {
            BiomeGenMesa biomeGenMesa2 = a4;
            a4.setHeight(height_LowPlains);
            biomeGenMesa = biomeGenMesa2;
            BiomeGenMesa biomeGenMesa3 = a4;
            biomeGenMesa2.setBiomeName(a2.biomeName + " M");
        } else {
            BiomeGenMesa biomeGenMesa4 = a4;
            biomeGenMesa = biomeGenMesa4;
            biomeGenMesa4.setBiomeName(new StringBuilder().insert(0, a2.biomeName).append(" (Bryce)").toString());
        }
        biomeGenMesa.func_150557_a(a2.biomeID, true);
        return a4;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void genTerrainBlocks(World a, Random a, ChunkPrimer a, int a, int a, double a) {
        if (a.field_150621_aC == null || a.field_150622_aD != a.getSeed()) {
            a.func_150619_a(a.getSeed());
        }
        if (a.field_150625_aG == null || a.field_150624_aF == null || a.field_150622_aD != a.getSeed()) {
            var8_7 = new Random(a.field_150622_aD);
            v0 = a;
            v0.field_150625_aG = new NoiseGeneratorPerlin((Random)a, 4);
            v1 = a;
            v0.field_150624_aF = new NoiseGeneratorPerlin((Random)a, 1);
        }
        a.field_150622_aD = a.getSeed();
        a = 0.0;
        if (a.field_150620_aI) {
            a = (a & -16) + (a & 15);
            a = (a & -16) + (a & 15);
            a = Math.min(Math.abs(a), a.field_150625_aG.func_151601_a((double)a * 0.25, (double)a * 0.25));
            if (v2 > 0.0) {
                a = 0.001953125;
                a = Math.abs(a.field_150624_aF.func_151601_a((double)a * a, (double)a * a));
                v3 = a;
                a = v3 * v3 * 2.5;
                a = Math.ceil(a * 50.0) + 14.0;
                if (a > a) {
                    a = a;
                }
                a += 64.0;
            }
        }
        a = a & 15;
        a = a & 15;
        a = a.getSkylightSubtracted();
        a = Blocks.end_portal_frame.getDefaultState();
        a = a.fillerBlock;
        a = (int)(a / 3.0 + 3.0 + a.nextDouble() * 0.25);
        a = Math.cos(a / 3.0 * 3.141592653589793) > 0.0;
        a = -1;
        a = false;
        v4 = a = 255;
        while (v4 >= 0) {
            block23: {
                block25: {
                    block28: {
                        block27: {
                            block26: {
                                block24: {
                                    block22: {
                                        if (a.getBlockState(a, a, a).getBlock().getMaterial() == Material.clay && a < (int)a) {
                                            a.setBlockState(a, a, a, Blocks.torch.getDefaultState());
                                        }
                                        if (a > a.nextInt(5)) break block22;
                                        a.setBlockState(a, a, a, Blocks.wooden_button.getDefaultState());
                                        break block23;
                                    }
                                    a = a.getBlockState(a, a, a);
                                    if (a.getBlock().getMaterial() != Material.clay) break block24;
                                    a = -1;
                                    break block23;
                                }
                                if (a.getBlock() != Blocks.torch) break block23;
                                if (a != -1) break block25;
                                a = false;
                                if (a <= 0) {
                                    a = null;
                                    a = Blocks.torch.getDefaultState();
                                    v5 = a;
                                } else {
                                    if (a >= a - 4) {
                                        if (a <= a + 1) {
                                            a = Blocks.end_portal_frame.getDefaultState();
                                            a = a.fillerBlock;
                                        }
                                    }
                                    v5 = a;
                                }
                                if (v5 < a && (a == null || a.getBlock().getMaterial() == Material.clay)) {
                                    a = Blocks.lava.getDefaultState();
                                }
                                a = a + Math.max(0, a - a);
                                if (a >= a - 1) break block26;
                                a.setBlockState(a, a, a, a);
                                if (a.getBlock() == Blocks.end_portal_frame) {
                                    a.setBlockState(a, a, a, a.getBlock().getDefaultState().withProperty(BlockColored.COLOR, (Comparable)EnumDyeColor.GRAY));
                                }
                                break block23;
                            }
                            if (!a.field_150626_aH) break block27;
                            if (a <= 86 + a * 2) break block27;
                            v6 = a;
                            if (a) {
                                v6.setBlockState(a, a, a, Blocks.hardened_clay.getDefaultState().withProperty(BlockDirt.VARIANT, (Comparable)BlockDirt$DirtType.DIRT));
                            } else {
                                v6.setBlockState(a, a, a, Blocks.grass.getDefaultState());
                            }
                            break block23;
                        }
                        if (a > a + 3 + a) break block28;
                        a.setBlockState(a, a, a, a.topBlock);
                        a = true;
                        break block23;
                    }
                    if (a < 64) ** GOTO lbl-1000
                    if (a <= 127) {
                        if (a) {
                            var21_24 = Blocks.dark_oak_stairs.getDefaultState();
                            v7 = a;
                        } else {
                            a = a.func_180629_a(a, a, a);
                            v7 = a;
                        }
                    } else lbl-1000:
                    // 2 sources

                    {
                        a = Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)EnumDyeColor.GRAY);
                        v7 = a;
                    }
                    v7.setBlockState(a, a, a, a);
                    break block23;
                }
                if (a > 0) {
                    --a;
                    if (a) {
                        a.setBlockState(a, a, a, Blocks.end_portal_frame.getDefaultState().withProperty(BlockColored.COLOR, (Comparable)EnumDyeColor.GRAY));
                    } else {
                        a = a.func_180629_a(a, a, a);
                        a.setBlockState(a, a, a, a);
                    }
                }
            }
            v4 = --a;
        }
    }

    private IBlockState func_180629_a(int a, int a2, int a3) {
        BiomeGenMesa a4;
        BiomeGenMesa biomeGenMesa = a4;
        int a5 = (int)Math.round(biomeGenMesa.field_150623_aE.func_151601_a((double)a * 1.0 / 512.0, (double)a * 1.0 / 512.0) * 2.0);
        return biomeGenMesa.field_150621_aC[(a2 + a5 + 64) % 64];
    }

    public BiomeGenMesa(int a, boolean a2, boolean a3) {
        super(a);
        BiomeGenMesa a4;
        a4.field_150620_aI = a2;
        a4.field_150626_aH = a3;
        a4.setDisableRain();
        a4.setTemperatureRainfall(2.0f, 0.0f);
        BiomeGenMesa biomeGenMesa = a4;
        biomeGenMesa.spawnableMonsterList.clear();
        biomeGenMesa.topBlock = Blocks.sand.getDefaultState().withProperty(BlockSand.VARIANT, (Comparable)((Object)BlockSand$EnumType.SAND));
        biomeGenMesa.fillerBlock = Blocks.end_portal_frame.getDefaultState();
        biomeGenMesa.theBiomeDecorator.bigMushroomsPerChunk = -999;
        biomeGenMesa.theBiomeDecorator.treesPerChunk = 20;
        biomeGenMesa.theBiomeDecorator.flowersPerChunk = 3;
        biomeGenMesa.theBiomeDecorator.cactiPerChunk = 5;
        biomeGenMesa.theBiomeDecorator.reedsPerChunk = 0;
        biomeGenMesa.spawnableMonsterList.clear();
        if (a4.field_150626_aH) {
            a4.theBiomeDecorator.bigMushroomsPerChunk = 5;
        }
    }

    @Override
    public void decorate(World a, Random a2, BlockPos a3) {
        BiomeGenMesa a4;
        super.decorate(a, a2, a3);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;
import net.minecraft.world.gen.GeneratorBushFeature;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.world.gen.feature.WorldGenBigMushroom;
import net.minecraft.world.gen.feature.WorldGenCactus;
import net.minecraft.world.gen.feature.WorldGenClay;
import net.minecraft.world.gen.feature.WorldGenDeadBush;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraft.world.gen.feature.WorldGenLiquids;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.world.gen.feature.WorldGenPumpkin;
import net.minecraft.world.gen.feature.WorldGenReed;
import net.minecraft.world.gen.feature.WorldGenSand;
import net.minecraft.world.gen.feature.WorldGenWaterlily;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeDecorator {
    public int waterlilyPerChunk;
    public ChunkProviderSettings chunkProviderSettings;
    public WorldGenerator clayGen;
    public WorldGenerator sandGen;
    public int treesPerChunk;
    public int flowersPerChunk;
    public WorldGenerator gravelAsSandGen;
    public int grassPerChunk;
    public WorldGenerator dirtGen;
    public WorldGenerator gravelGen;
    public World currentWorld;
    public int deadBushPerChunk;
    public WorldGenerator graniteGen;
    public WorldGenerator dioriteGen;
    public WorldGenerator andesiteGen;
    public BlockPos field_180294_c;
    public WorldGenerator coalGen;
    public WorldGenerator ironGen;
    public int mushroomsPerChunk;
    public Random randomGenerator;
    public WorldGenerator goldGen;
    public WorldGenerator redstoneGen;
    public WorldGenerator diamondGen;
    public int reedsPerChunk;
    public WorldGenerator lapisGen;
    public WorldGenFlowers yellowFlowerGen;
    public WorldGenerator mushroomBrownGen;
    public int cactiPerChunk;
    public WorldGenerator mushroomRedGen;
    public boolean generateLakes;
    public int sandPerChunk;
    public int sandPerChunk2;
    public WorldGenerator bigMushroomGen;
    public WorldGenerator reedGen;
    public int clayPerChunk;
    public WorldGenerator cactusGen;
    public int bigMushroomsPerChunk;
    public WorldGenerator waterlilyGen;

    public BiomeDecorator() {
        BiomeDecorator a;
        BiomeDecorator biomeDecorator = a;
        BiomeDecorator biomeDecorator2 = a;
        BiomeDecorator biomeDecorator3 = a;
        BiomeDecorator biomeDecorator4 = a;
        a.lapisGen = new WorldGenClay(4);
        BiomeDecorator biomeDecorator5 = a;
        biomeDecorator4.waterlilyGen = new WorldGenSand(Blocks.sand, 7);
        BiomeDecorator biomeDecorator6 = a;
        a.goldGen = new WorldGenSand(Blocks.carpet, 6);
        BiomeDecorator biomeDecorator7 = a;
        a.yellowFlowerGen = new WorldGenFlowers(Blocks.yellow_flower, BlockFlower$EnumFlowerType.ALLIUM);
        BiomeDecorator biomeDecorator8 = a;
        a.dirtGen = new GeneratorBushFeature(Blocks.red_mushroom);
        BiomeDecorator biomeDecorator9 = a;
        a.diamondGen = new GeneratorBushFeature(Blocks.brown_mushroom);
        BiomeDecorator biomeDecorator10 = a;
        a.sandGen = new WorldGenBigMushroom();
        BiomeDecorator biomeDecorator11 = a;
        a.gravelAsSandGen = new WorldGenReed();
        BiomeDecorator biomeDecorator12 = a;
        a.gravelGen = new WorldGenCactus();
        BiomeDecorator biomeDecorator13 = a;
        a.cactusGen = new WorldGenWaterlily();
        biomeDecorator3.reedsPerChunk = 2;
        biomeDecorator3.waterlilyPerChunk = 1;
        biomeDecorator2.mushroomsPerChunk = 1;
        biomeDecorator2.deadBushPerChunk = 3;
        biomeDecorator.sandPerChunk = 1;
        biomeDecorator.generateLakes = true;
    }

    public void genStandardOre1(int a, WorldGenerator a2, int a3, int a4) {
        int a5;
        if (a4 < a3) {
            int n = a3;
            a3 = a4;
            a4 = n;
        } else if (a4 == a3) {
            if (a3 < 255) {
                ++a4;
            } else {
                --a3;
            }
        }
        int n = a5 = 0;
        while (n < a) {
            BiomeDecorator a6;
            BiomeDecorator biomeDecorator = a6;
            BlockPos a7 = biomeDecorator.field_180294_c.add(biomeDecorator.randomGenerator.nextInt(16), a6.randomGenerator.nextInt(a4 - a3) + a3, a6.randomGenerator.nextInt(16));
            BiomeDecorator biomeDecorator2 = a6;
            a2.generate(biomeDecorator2.currentWorld, biomeDecorator2.randomGenerator, a7);
            n = ++a5;
        }
    }

    public void generateOres() {
        BiomeDecorator a;
        BiomeDecorator biomeDecorator = a;
        BiomeDecorator biomeDecorator2 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.ironMinHeight, biomeDecorator2.dioriteGen, a.chunkProviderSettings.andesiteCount, a.chunkProviderSettings.dioriteMinHeight);
        BiomeDecorator biomeDecorator3 = a;
        biomeDecorator.genStandardOre1(biomeDecorator2.chunkProviderSettings.dungeonChance, biomeDecorator3.mushroomBrownGen, biomeDecorator3.chunkProviderSettings.ironSize, a.chunkProviderSettings.coalMaxHeight);
        BiomeDecorator biomeDecorator4 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.diamondSize, biomeDecorator4.mushroomRedGen, biomeDecorator4.chunkProviderSettings.gravelMaxHeight, a.chunkProviderSettings.ironMaxHeight);
        BiomeDecorator biomeDecorator5 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.lapisSpread, biomeDecorator5.reedGen, biomeDecorator5.chunkProviderSettings.gravelCount, a.chunkProviderSettings.dioriteMaxHeight);
        BiomeDecorator biomeDecorator6 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.fixedBiome, biomeDecorator6.coalGen, biomeDecorator6.chunkProviderSettings.graniteMaxHeight, a.chunkProviderSettings.biomeSize);
        BiomeDecorator biomeDecorator7 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.redstoneMinHeight, biomeDecorator7.redstoneGen, biomeDecorator7.chunkProviderSettings.goldMaxHeight, a.chunkProviderSettings.ironCount);
        BiomeDecorator biomeDecorator8 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.riverSize, biomeDecorator8.clayGen, biomeDecorator8.chunkProviderSettings.lapisCenterHeight, a.chunkProviderSettings.dirtCount);
        BiomeDecorator biomeDecorator9 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.diamondCount, biomeDecorator9.ironGen, biomeDecorator9.chunkProviderSettings.coalSize, a.chunkProviderSettings.goldSize);
        BiomeDecorator biomeDecorator10 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.coalMinHeight, biomeDecorator10.bigMushroomGen, biomeDecorator10.chunkProviderSettings.diamondMaxHeight, a.chunkProviderSettings.lapisCount);
        BiomeDecorator biomeDecorator11 = a;
        biomeDecorator.genStandardOre1(biomeDecorator.chunkProviderSettings.gravelSize, biomeDecorator11.andesiteGen, biomeDecorator11.chunkProviderSettings.dirtMinHeight, a.chunkProviderSettings.graniteCount);
        BiomeDecorator biomeDecorator12 = a;
        biomeDecorator.genStandardOre2(biomeDecorator.chunkProviderSettings.dirtMaxHeight, biomeDecorator12.graniteGen, biomeDecorator12.chunkProviderSettings.lavaLakeChance, a.chunkProviderSettings.graniteMinHeight);
    }

    public void decorate(World a, Random a2, BiomeGenBase a3, BlockPos a4) {
        BiomeDecorator biomeDecorator;
        BiomeDecorator a5;
        if (a5.currentWorld != null) {
            throw new RuntimeException("Already decorating");
        }
        a5.currentWorld = a;
        String a6 = a.getWorldInfo().getWorldName();
        if (a6 != null) {
            biomeDecorator = a5;
            a5.chunkProviderSettings = ChunkProviderSettings$Factory.jsonToFactory(a6).func_177864_b();
        } else {
            biomeDecorator = a5;
            a5.chunkProviderSettings = ChunkProviderSettings$Factory.jsonToFactory("").func_177864_b();
        }
        biomeDecorator.randomGenerator = a2;
        BiomeDecorator biomeDecorator2 = a5;
        BiomeDecorator biomeDecorator3 = a5;
        biomeDecorator3.field_180294_c = a4;
        BiomeDecorator biomeDecorator4 = a5;
        biomeDecorator3.dioriteGen = new WorldGenMinable(Blocks.hardened_clay.getDefaultState(), a5.chunkProviderSettings.diamondMinHeight);
        BiomeDecorator biomeDecorator5 = a5;
        biomeDecorator4.mushroomBrownGen = new WorldGenMinable(Blocks.carpet.getDefaultState(), a5.chunkProviderSettings.goldCount);
        BiomeDecorator biomeDecorator6 = a5;
        biomeDecorator3.reedGen = new WorldGenMinable(Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)((Object)BlockStone$EnumType.GRANITE_SMOOTH)), a5.chunkProviderSettings.andesiteMaxHeight);
        BiomeDecorator biomeDecorator7 = a5;
        biomeDecorator3.mushroomRedGen = new WorldGenMinable(Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)((Object)BlockStone$EnumType.GRANITE)), a5.chunkProviderSettings.andesiteSize);
        BiomeDecorator biomeDecorator8 = a5;
        biomeDecorator3.coalGen = new WorldGenMinable(Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)((Object)BlockStone$EnumType.DIORITE)), a5.chunkProviderSettings.gravelMinHeight);
        BiomeDecorator biomeDecorator9 = a5;
        biomeDecorator3.redstoneGen = new WorldGenMinable(Blocks.waterlily.getDefaultState(), a5.chunkProviderSettings.redstoneSize);
        BiomeDecorator biomeDecorator10 = a5;
        biomeDecorator3.clayGen = new WorldGenMinable(Blocks.nether_brick_stairs.getDefaultState(), a5.chunkProviderSettings.seaLevel);
        BiomeDecorator biomeDecorator11 = a5;
        biomeDecorator3.ironGen = new WorldGenMinable(Blocks.slime_block.getDefaultState(), a5.chunkProviderSettings.redstoneMaxHeight);
        BiomeDecorator biomeDecorator12 = a5;
        biomeDecorator3.bigMushroomGen = new WorldGenMinable(Blocks.hay_block.getDefaultState(), a5.chunkProviderSettings.andesiteMinHeight);
        BiomeDecorator biomeDecorator13 = a5;
        a5.andesiteGen = new WorldGenMinable(Blocks.iron_bars.getDefaultState(), a5.chunkProviderSettings.dioriteSize);
        BiomeDecorator biomeDecorator14 = a5;
        a5.graniteGen = new WorldGenMinable(Blocks.cobblestone.getDefaultState(), a5.chunkProviderSettings.dioriteCount);
        a5.genDecorations(a3);
        biomeDecorator2.currentWorld = null;
        biomeDecorator2.randomGenerator = null;
    }

    public void genStandardOre2(int a, WorldGenerator a2, int a3, int a4) {
        int a5;
        int n = a5 = 0;
        while (n < a) {
            BiomeDecorator a6;
            BiomeDecorator biomeDecorator = a6;
            BlockPos a7 = biomeDecorator.field_180294_c.add(biomeDecorator.randomGenerator.nextInt(16), a6.randomGenerator.nextInt(a4) + a6.randomGenerator.nextInt(a4) + a3 - a4, a6.randomGenerator.nextInt(16));
            BiomeDecorator biomeDecorator2 = a6;
            a2.generate(biomeDecorator2.currentWorld, biomeDecorator2.randomGenerator, a7);
            n = ++a5;
        }
    }

    public static String method153(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 2;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int n5 = (3 ^ 5) << 4 ^ 5;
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

    /*
     * WARNING - void declaration
     */
    public void genDecorations(BiomeGenBase biomeGenBase) {
        Object a;
        Object a2;
        void a3;
        int a4;
        int a5;
        int a6;
        int a7;
        BiomeDecorator a8;
        a8.generateOres();
        int n = a7 = 0;
        while (n < a8.deadBushPerChunk) {
            BiomeDecorator biomeDecorator = a8;
            a6 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            BiomeDecorator biomeDecorator2 = a8;
            BiomeDecorator biomeDecorator3 = a8;
            biomeDecorator.waterlilyGen.generate(biomeDecorator2.currentWorld, biomeDecorator2.randomGenerator, biomeDecorator3.currentWorld.getTopSolidOrLiquidBlock(biomeDecorator3.field_180294_c.add(a6, 0, a5)));
            n = ++a7;
        }
        int n2 = a7 = 0;
        while (n2 < a8.sandPerChunk) {
            BiomeDecorator biomeDecorator = a8;
            a6 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            BiomeDecorator biomeDecorator4 = a8;
            BiomeDecorator biomeDecorator5 = a8;
            biomeDecorator.lapisGen.generate(biomeDecorator4.currentWorld, biomeDecorator4.randomGenerator, biomeDecorator5.currentWorld.getTopSolidOrLiquidBlock(biomeDecorator5.field_180294_c.add(a6, 0, a5)));
            n2 = ++a7;
        }
        int n3 = a7 = 0;
        while (n3 < a8.mushroomsPerChunk) {
            BiomeDecorator biomeDecorator = a8;
            a6 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator.randomGenerator.nextInt(16) + 8;
            BiomeDecorator biomeDecorator6 = a8;
            BiomeDecorator biomeDecorator7 = a8;
            biomeDecorator.goldGen.generate(biomeDecorator6.currentWorld, biomeDecorator6.randomGenerator, biomeDecorator7.currentWorld.getTopSolidOrLiquidBlock(biomeDecorator7.field_180294_c.add(a6, 0, a5)));
            n3 = ++a7;
        }
        BiomeDecorator biomeDecorator = a8;
        a7 = biomeDecorator.bigMushroomsPerChunk;
        if (biomeDecorator.randomGenerator.nextInt(10) == 0) {
            ++a7;
        }
        int n4 = a6 = 0;
        while (n4 < a7) {
            BiomeDecorator biomeDecorator8 = a8;
            a5 = biomeDecorator8.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator8.randomGenerator.nextInt(16) + 8;
            WorldGenAbstractTree a9 = a3.genBigTreeChance(a8.randomGenerator);
            a9();
            BlockPos a10 = biomeDecorator8.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4));
            BiomeDecorator biomeDecorator9 = a8;
            if (a9.generate(biomeDecorator9.currentWorld, biomeDecorator9.randomGenerator, a10)) {
                BiomeDecorator biomeDecorator10 = a8;
                a9.func_180711_a(biomeDecorator10.currentWorld, biomeDecorator10.randomGenerator, a10);
            }
            n4 = ++a6;
        }
        int n5 = a6 = 0;
        while (n5 < a8.grassPerChunk) {
            BiomeDecorator biomeDecorator11 = a8;
            a5 = biomeDecorator11.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator11.randomGenerator.nextInt(16) + 8;
            BiomeDecorator biomeDecorator12 = a8;
            BiomeDecorator biomeDecorator13 = a8;
            biomeDecorator11.sandGen.generate(biomeDecorator12.currentWorld, biomeDecorator12.randomGenerator, biomeDecorator13.currentWorld.getHeight(biomeDecorator13.field_180294_c.add(a5, 0, a4)));
            n5 = ++a6;
        }
        int n6 = a6 = 0;
        while (n6 < a8.reedsPerChunk) {
            BiomeDecorator biomeDecorator14 = a8;
            a5 = biomeDecorator14.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator14.randomGenerator.nextInt(16) + 8;
            int a11 = biomeDecorator14.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() + 32;
            if (a11 > 0) {
                BiomeDecorator biomeDecorator15 = a8;
                int a12 = biomeDecorator15.randomGenerator.nextInt(a11);
                a2 = biomeDecorator15.field_180294_c.add(a5, a12, a4);
                a = a3.pickRandomFlower(a8.randomGenerator, (BlockPos)a2);
                BlockFlower a13 = ((BlockFlower$EnumFlowerType)a).getBlockType().getBlock();
                if (a13.getMaterial() != Material.clay) {
                    BiomeDecorator biomeDecorator16 = a8;
                    biomeDecorator16.yellowFlowerGen.setGeneratedBlock(a13, (BlockFlower$EnumFlowerType)a);
                    BiomeDecorator biomeDecorator17 = a8;
                    biomeDecorator16.yellowFlowerGen.generate(biomeDecorator17.currentWorld, biomeDecorator17.randomGenerator, (BlockPos)a2);
                }
            }
            n6 = ++a6;
        }
        int n7 = a6 = 0;
        while (n7 < a8.waterlilyPerChunk) {
            BiomeDecorator biomeDecorator18 = a8;
            a5 = biomeDecorator18.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator18.randomGenerator.nextInt(16) + 8;
            int a14 = biomeDecorator18.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a14 > 0) {
                int a15 = a8.randomGenerator.nextInt(a14);
                BiomeDecorator biomeDecorator19 = a8;
                a3.getRandomWorldGenForGrass(a8.randomGenerator).generate(biomeDecorator19.currentWorld, biomeDecorator19.randomGenerator, a8.field_180294_c.add(a5, a15, a4));
            }
            n7 = ++a6;
        }
        int n8 = a6 = 0;
        while (n8 < a8.treesPerChunk) {
            BiomeDecorator biomeDecorator20 = a8;
            a5 = biomeDecorator20.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator20.randomGenerator.nextInt(16) + 8;
            int a16 = biomeDecorator20.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a16 > 0) {
                int a17 = a8.randomGenerator.nextInt(a16);
                BiomeDecorator biomeDecorator21 = a8;
                new WorldGenDeadBush().generate(biomeDecorator21.currentWorld, biomeDecorator21.randomGenerator, a8.field_180294_c.add(a5, a17, a4));
            }
            n8 = ++a6;
        }
        int n9 = a6 = 0;
        while (n9 < a8.sandPerChunk2) {
            BiomeDecorator biomeDecorator22 = a8;
            a5 = biomeDecorator22.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator22.randomGenerator.nextInt(16) + 8;
            int a18 = biomeDecorator22.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a18 > 0) {
                BiomeDecorator biomeDecorator23;
                block38: {
                    BiomeDecorator biomeDecorator24 = a8;
                    int a19 = biomeDecorator24.randomGenerator.nextInt(a18);
                    Object object = biomeDecorator24.field_180294_c.add(a5, a19, a4);
                    while (((Vec3i)object).getX() > 0) {
                        a = ((BlockPos)a2).up();
                        if (!a8.currentWorld.isBlockFullCube((BlockPos)a)) {
                            biomeDecorator23 = a8;
                            break block38;
                        }
                        object = a;
                    }
                    biomeDecorator23 = a8;
                }
                BiomeDecorator biomeDecorator25 = a8;
                biomeDecorator23.cactusGen.generate(biomeDecorator25.currentWorld, biomeDecorator25.randomGenerator, (BlockPos)a2);
            }
            n9 = ++a6;
        }
        int n10 = a6 = 0;
        while (n10 < a8.clayPerChunk) {
            if (a8.randomGenerator.nextInt(4) == 0) {
                BiomeDecorator biomeDecorator26 = a8;
                a5 = biomeDecorator26.randomGenerator.nextInt(16) + 8;
                a4 = biomeDecorator26.randomGenerator.nextInt(16) + 8;
                BlockPos a20 = biomeDecorator26.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4));
                BiomeDecorator biomeDecorator27 = a8;
                biomeDecorator26.dirtGen.generate(biomeDecorator27.currentWorld, biomeDecorator27.randomGenerator, a20);
            }
            if (a8.randomGenerator.nextInt(8) == 0) {
                BiomeDecorator biomeDecorator28 = a8;
                a5 = biomeDecorator28.randomGenerator.nextInt(16) + 8;
                a4 = biomeDecorator28.randomGenerator.nextInt(16) + 8;
                int a21 = biomeDecorator28.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
                if (a21 > 0) {
                    BiomeDecorator biomeDecorator29 = a8;
                    int a22 = biomeDecorator29.randomGenerator.nextInt(a21);
                    a2 = biomeDecorator29.field_180294_c.add(a5, a22, a4);
                    BiomeDecorator biomeDecorator30 = a8;
                    biomeDecorator29.diamondGen.generate(biomeDecorator30.currentWorld, biomeDecorator30.randomGenerator, (BlockPos)a2);
                }
            }
            n10 = ++a6;
        }
        if (a8.randomGenerator.nextInt(4) == 0) {
            BiomeDecorator biomeDecorator31 = a8;
            a6 = biomeDecorator31.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator31.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator31.currentWorld.getHeight(a8.field_180294_c.add(a6, 0, a5)).getX() * 2;
            if (a4 > 0) {
                BiomeDecorator biomeDecorator32 = a8;
                int a23 = biomeDecorator32.randomGenerator.nextInt(a4);
                BiomeDecorator biomeDecorator33 = a8;
                biomeDecorator32.dirtGen.generate(biomeDecorator33.currentWorld, biomeDecorator33.randomGenerator, a8.field_180294_c.add(a6, a23, a5));
            }
        }
        if (a8.randomGenerator.nextInt(8) == 0) {
            BiomeDecorator biomeDecorator34 = a8;
            a6 = biomeDecorator34.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator34.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator34.currentWorld.getHeight(a8.field_180294_c.add(a6, 0, a5)).getX() * 2;
            if (a4 > 0) {
                BiomeDecorator biomeDecorator35 = a8;
                int a24 = biomeDecorator35.randomGenerator.nextInt(a4);
                BiomeDecorator biomeDecorator36 = a8;
                biomeDecorator35.diamondGen.generate(biomeDecorator36.currentWorld, biomeDecorator36.randomGenerator, a8.field_180294_c.add(a6, a24, a5));
            }
        }
        int n11 = a6 = 0;
        while (n11 < a8.flowersPerChunk) {
            BiomeDecorator biomeDecorator37 = a8;
            a5 = biomeDecorator37.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator37.randomGenerator.nextInt(16) + 8;
            int a25 = biomeDecorator37.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a25 > 0) {
                BiomeDecorator biomeDecorator38 = a8;
                int a26 = biomeDecorator38.randomGenerator.nextInt(a25);
                BiomeDecorator biomeDecorator39 = a8;
                biomeDecorator38.gravelAsSandGen.generate(biomeDecorator39.currentWorld, biomeDecorator39.randomGenerator, a8.field_180294_c.add(a5, a26, a4));
            }
            n11 = ++a6;
        }
        int n12 = a6 = 0;
        while (true) {
            if (n12 >= 10) break;
            BiomeDecorator biomeDecorator40 = a8;
            a5 = biomeDecorator40.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator40.randomGenerator.nextInt(16) + 8;
            int a27 = biomeDecorator40.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a27 > 0) {
                BiomeDecorator biomeDecorator41 = a8;
                int a28 = biomeDecorator41.randomGenerator.nextInt(a27);
                BiomeDecorator biomeDecorator42 = a8;
                biomeDecorator41.gravelAsSandGen.generate(biomeDecorator42.currentWorld, biomeDecorator42.randomGenerator, a8.field_180294_c.add(a5, a28, a4));
            }
            n12 = ++a6;
        }
        if (a8.randomGenerator.nextInt(32) == 0) {
            BiomeDecorator biomeDecorator43 = a8;
            a6 = biomeDecorator43.randomGenerator.nextInt(16) + 8;
            a5 = biomeDecorator43.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator43.currentWorld.getHeight(a8.field_180294_c.add(a6, 0, a5)).getX() * 2;
            if (a4 > 0) {
                int a29 = a8.randomGenerator.nextInt(a4);
                BiomeDecorator biomeDecorator44 = a8;
                new WorldGenPumpkin().generate(biomeDecorator44.currentWorld, biomeDecorator44.randomGenerator, a8.field_180294_c.add(a6, a29, a5));
            }
        }
        int n13 = a6 = 0;
        while (n13 < a8.cactiPerChunk) {
            BiomeDecorator biomeDecorator45 = a8;
            a5 = biomeDecorator45.randomGenerator.nextInt(16) + 8;
            a4 = biomeDecorator45.randomGenerator.nextInt(16) + 8;
            int a30 = biomeDecorator45.currentWorld.getHeight(a8.field_180294_c.add(a5, 0, a4)).getX() * 2;
            if (a30 > 0) {
                BiomeDecorator biomeDecorator46 = a8;
                int a31 = biomeDecorator46.randomGenerator.nextInt(a30);
                BiomeDecorator biomeDecorator47 = a8;
                biomeDecorator46.gravelGen.generate(biomeDecorator47.currentWorld, biomeDecorator47.randomGenerator, a8.field_180294_c.add(a5, a31, a4));
            }
            n13 = ++a6;
        }
        if (a8.generateLakes) {
            int n14 = a6 = 0;
            while (true) {
                if (n14 >= 50) break;
                BiomeDecorator biomeDecorator48 = a8;
                a5 = biomeDecorator48.randomGenerator.nextInt(16) + 8;
                a4 = biomeDecorator48.randomGenerator.nextInt(16) + 8;
                int a32 = biomeDecorator48.randomGenerator.nextInt(248) + 8;
                if (a32 > 0) {
                    BiomeDecorator biomeDecorator49 = a8;
                    int a33 = biomeDecorator49.randomGenerator.nextInt(a32);
                    a2 = biomeDecorator49.field_180294_c.add(a5, a33, a4);
                    BiomeDecorator biomeDecorator50 = a8;
                    new WorldGenLiquids(Blocks.flowing_lava).generate(biomeDecorator50.currentWorld, biomeDecorator50.randomGenerator, (BlockPos)a2);
                }
                n14 = ++a6;
            }
            int n15 = a6 = 0;
            while (true) {
                if (n15 >= 20) break;
                BiomeDecorator biomeDecorator51 = a8;
                a5 = biomeDecorator51.randomGenerator.nextInt(16) + 8;
                a4 = biomeDecorator51.randomGenerator.nextInt(16) + 8;
                BiomeDecorator biomeDecorator52 = a8;
                int a34 = biomeDecorator51.randomGenerator.nextInt(biomeDecorator52.randomGenerator.nextInt(biomeDecorator52.randomGenerator.nextInt(240) + 8) + 8);
                BlockPos a35 = biomeDecorator51.field_180294_c.add(a5, a34, a4);
                BiomeDecorator biomeDecorator53 = a8;
                new WorldGenLiquids(Blocks.flowing_water).generate(biomeDecorator53.currentWorld, biomeDecorator53.randomGenerator, a35);
                n15 = ++a6;
            }
        }
    }
}


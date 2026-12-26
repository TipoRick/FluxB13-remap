/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenSand
extends WorldGenerator {
    private int radius;
    private Block block;

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        WorldGenSand a5;
        if (a.getBlockState(a3).getBlock().getMaterial() != Material.coral) {
            return false;
        }
        int a6 = a2.nextInt(a5.radius - 2) + 2;
        int a7 = 2;
        int n = a4 = a3.getY() - a6;
        while (n <= a3.getY() + a6) {
            int n2 = a3.getZ() - a6;
            while (n2 <= a3.getZ() + a6) {
                int a8;
                int a9 = a4 - a3.getY();
                int a10 = a8 - a3.getZ();
                int n3 = a9;
                int n4 = a10;
                int n5 = a6;
                if (n3 * n3 + n4 * n4 <= n5 * n5) {
                    int n6 = a3.getX() - a7;
                    while (n6 <= a3.getX() + a7) {
                        int a11;
                        BlockPos a12 = new BlockPos(a4, a11, a8);
                        Block a13 = a.getBlockState(a12).getBlock();
                        if (a13 == Blocks.hardened_clay || a13 == Blocks.grass) {
                            a.setBlockState(a12, a5.block.getDefaultState(), 2);
                        }
                        n6 = ++a11;
                    }
                }
                n2 = ++a8;
            }
            n = ++a4;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public WorldGenSand(Block block, int n) {
        void a;
        WorldGenSand a2;
        WorldGenSand worldGenSand = a2;
        worldGenSand.block = a;
        worldGenSand.radius = n;
    }
}


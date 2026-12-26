/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.world.gen.feature;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenMinable
extends WorldGenerator {
    private final IBlockState oreBlock;
    private final Predicate predicate;
    private final int numberOfBlocks;

    /*
     * WARNING - void declaration
     */
    public WorldGenMinable(IBlockState iBlockState, int n, Predicate predicate) {
        void a;
        void a2;
        WorldGenMinable a3;
        WorldGenMinable worldGenMinable = a3;
        a3.oreBlock = a2;
        worldGenMinable.numberOfBlocks = a;
        worldGenMinable.predicate = predicate;
    }

    public WorldGenMinable(IBlockState a, int a2) {
        a3(a, a2, BlockHelper.forBlock(Blocks.torch));
        WorldGenMinable a3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        WorldGenMinable a5;
        float a6 = a2.nextFloat() * (float)Math.PI;
        BlockPos blockPos = a3;
        BlockPos blockPos2 = a3;
        double a7 = (float)(blockPos2.getY() + 8) + MathHelper.cos(a6) * (float)a5.numberOfBlocks / 8.0f;
        double a8 = (float)(blockPos2.getY() + 8) - MathHelper.cos(a6) * (float)a5.numberOfBlocks / 8.0f;
        double a9 = (float)(blockPos.getZ() + 8) + MathHelper.sqrt_float(a6) * (float)a5.numberOfBlocks / 8.0f;
        double a10 = (float)(blockPos.getZ() + 8) - MathHelper.sqrt_float(a6) * (float)a5.numberOfBlocks / 8.0f;
        double a11 = blockPos.getX() + a2.nextInt(3) - 2;
        double a12 = blockPos.getX() + a2.nextInt(3) - 2;
        int n = a4 = 0;
        while (n < a5.numberOfBlocks) {
            void a13;
            void a14;
            void a15;
            float f = (float)a4 / (float)a5.numberOfBlocks;
            double d = a7;
            double d2 = d + (a8 - d) * (double)a15;
            double d3 = a11;
            double d4 = d3 + (a12 - d3) * (double)a15;
            double d5 = a9;
            double a16 = d5 + (a10 - d5) * (double)a15;
            double a17 = a2.nextDouble() * (double)a5.numberOfBlocks / 16.0;
            double a18 = (double)(MathHelper.cos((float)Math.PI * a15) + 1.0f) * a17 + 1.0;
            double a19 = (double)(MathHelper.cos((float)Math.PI * a15) + 1.0f) * a17 + 1.0;
            int a20 = MathHelper.floor_double((double)(a14 - a18 / 2.0));
            int a21 = MathHelper.floor_double((double)(a13 - a19 / 2.0));
            int a22 = MathHelper.floor_double(a16 - a18 / 2.0);
            int a23 = MathHelper.floor_double((double)(a14 + a18 / 2.0));
            int a24 = MathHelper.floor_double((double)(a13 + a19 / 2.0));
            int a25 = MathHelper.floor_double(a16 + a18 / 2.0);
            int n2 = a20;
            while (n2 <= a23) {
                double d6;
                int a26;
                double a27 = ((double)a26 + 0.5 - a14) / (a18 / 2.0);
                if (d6 * d6 < 1.0) {
                    int n3 = a21;
                    while (n3 <= a24) {
                        int a28;
                        double a29 = ((double)a28 + 0.5 - a13) / (a19 / 2.0);
                        double d7 = a27;
                        double d8 = a29;
                        if (d7 * d7 + d8 * d8 < 1.0) {
                            int n4 = a22;
                            while (n4 <= a25) {
                                BlockPos a30;
                                int a31;
                                double a32 = ((double)a31 + 0.5 - a16) / (a18 / 2.0);
                                double d9 = a27;
                                double d10 = a29;
                                double d11 = a32;
                                if (d9 * d9 + d10 * d10 + d11 * d11 < 1.0 && a5.predicate.apply((Object)a.getBlockState(a30 = new BlockPos(a26, a28, a31)))) {
                                    a.setBlockState(a30, a5.oreBlock, 2);
                                }
                                n4 = ++a31;
                            }
                        }
                        n3 = ++a28;
                    }
                }
                n2 = ++a26;
            }
            n = ++a4;
        }
        return true;
    }
}


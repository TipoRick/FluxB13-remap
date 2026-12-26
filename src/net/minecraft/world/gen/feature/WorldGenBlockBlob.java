/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenBlockBlob
extends WorldGenerator {
    private final int field_150544_b;
    private final Block field_150545_a;

    /*
     * WARNING - void declaration
     */
    public WorldGenBlockBlob(Block block, int n) {
        void a;
        WorldGenBlockBlob a2;
        WorldGenBlockBlob worldGenBlockBlob = a2;
        super(false);
        worldGenBlockBlob.field_150545_a = a;
        worldGenBlockBlob.field_150544_b = n;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean generate(World a, Random a, BlockPos a) {
        v0 = a;
        while (true) {
            if (v0.getX() <= 3) ** GOTO lbl-1000
            if (a.isBlockFullCube(a.up())) {
                v1 = a;
            } else {
                a = a.getBlockState(a.up()).getBlock();
                if (a != Blocks.grass && a != Blocks.hardened_clay && a != Blocks.torch) {
                    v1 = a;
                } else lbl-1000:
                // 2 sources

                {
                    if (a.getX() <= 3) {
                        return false;
                    }
                    a = a.field_150544_b;
                    a = 0;
                    v2 = a;
                    while (v2 >= 0) {
                        if (a >= 3) break;
                        a = a + a.nextInt(2);
                        a = a + a.nextInt(2);
                        a = a + a.nextInt(2);
                        a = (float)(a + a + a) * 0.333f + 0.5f;
                        for (BlockPos a : BlockPos.getAllInBoxMutable(a.add(-a, -a, -a), a.add(a, a, a))) {
                            v3 = a;
                            if (!(v4.distanceSq(a) <= (double)(v3 * v3))) continue;
                            a.setBlockState(a, a.field_150545_a.getDefaultState(), 4);
                        }
                        ++a;
                        a = a.add(-(a + 1) + a.nextInt(2 + a * 2), 0 - a.nextInt(2), -(a + 1) + a.nextInt(2 + a * 2));
                        v2 = a;
                    }
                    return true;
                }
            }
            v0 = v1.up();
        }
    }
}


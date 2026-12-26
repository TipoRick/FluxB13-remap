/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenReed
extends WorldGenerator {
    public WorldGenReed() {
        WorldGenReed a;
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            BlockPos a5;
            if (n >= 20) break;
            BlockPos a6 = a3.add(a2.nextInt(4) - a2.nextInt(4), 0, a2.nextInt(4) - a2.nextInt(4));
            if (a.isBlockFullCube(a6) && (a.getBlockState((a5 = a6.up()).down()).getBlock().getMaterial() == Material.coral || a.getBlockState(a5.west()).getBlock().getMaterial() == Material.coral || a.getBlockState(a5.north()).getBlock().getMaterial() == Material.coral || a.getBlockState(a5.south()).getBlock().getMaterial() == Material.coral)) {
                int a7;
                Random random = a2;
                int a8 = 2 + random.nextInt(random.nextInt(3) + 1);
                int n2 = a7 = 0;
                while (n2 < a8) {
                    if (Blocks.reeds.canBlockStay(a, a6)) {
                        a.setBlockState(a6.east(a7), Blocks.reeds.getDefaultState(), 2);
                    }
                    n2 = ++a7;
                }
            }
            n = ++a4;
        }
        return true;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenCactus
extends WorldGenerator {
    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            if (n >= 10) break;
            BlockPos a5 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
            if (a.isBlockFullCube(a5)) {
                int a6;
                Random random = a2;
                int a7 = 1 + random.nextInt(random.nextInt(3) + 1);
                int n2 = a6 = 0;
                while (n2 < a7) {
                    if (Blocks.cactus.canBlockStay(a, a5)) {
                        a.setBlockState(a5.east(a6), Blocks.cactus.getDefaultState(), 2);
                    }
                    n2 = ++a6;
                }
            }
            n = ++a4;
        }
        return true;
    }

    public WorldGenCactus() {
        WorldGenCactus a;
    }
}


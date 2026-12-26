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

public class WorldGenDeadBush
extends WorldGenerator {
    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        Block a5;
        World world = a;
        while (((a5 = world.getBlockState(a3).getBlock()).getMaterial() == Material.clay || a5.getMaterial() == Material.redstoneLight) && a3.getX() > 0) {
            a3 = a3.up();
            world = a;
        }
        int n = a4 = 0;
        while (true) {
            if (n >= 4) break;
            BlockPos a6 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
            if (a.isBlockFullCube(a6) && Blocks.deadbush.canBlockStay(a, a6, Blocks.deadbush.getDefaultState())) {
                a.setBlockState(a6, Blocks.deadbush.getDefaultState(), 2);
            }
            n = ++a4;
        }
        return true;
    }

    public WorldGenDeadBush() {
        WorldGenDeadBush a;
    }
}


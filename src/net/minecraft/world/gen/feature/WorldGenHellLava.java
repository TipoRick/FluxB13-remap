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

public class WorldGenHellLava
extends WorldGenerator {
    private final boolean field_94524_b;
    private final Block field_150553_a;

    /*
     * WARNING - void declaration
     */
    public WorldGenHellLava(Block block, boolean bl) {
        void a;
        WorldGenHellLava a2;
        WorldGenHellLava worldGenHellLava = a2;
        worldGenHellLava.field_150553_a = a;
        worldGenHellLava.field_94524_b = bl;
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        block17: {
            WorldGenHellLava a4;
            block16: {
                int a5;
                block15: {
                    if (a.getBlockState(a3.east()).getBlock() != Blocks.detector_rail) {
                        return false;
                    }
                    if (a.getBlockState(a3).getBlock().getMaterial() != Material.clay && a.getBlockState(a3).getBlock() != Blocks.detector_rail) {
                        return false;
                    }
                    a5 = 0;
                    if (a.getBlockState(a3.down()).getBlock() == Blocks.detector_rail) {
                        ++a5;
                    }
                    if (a.getBlockState(a3.west()).getBlock() == Blocks.detector_rail) {
                        ++a5;
                    }
                    if (a.getBlockState(a3.north()).getBlock() == Blocks.detector_rail) {
                        ++a5;
                    }
                    if (a.getBlockState(a3.south()).getBlock() == Blocks.detector_rail) {
                        ++a5;
                    }
                    if (a.getBlockState(a3.up()).getBlock() == Blocks.detector_rail) {
                        ++a5;
                    }
                    int a6 = 0;
                    if (a.isBlockFullCube(a3.down())) {
                        ++a6;
                    }
                    if (a.isBlockFullCube(a3.west())) {
                        ++a6;
                    }
                    if (a.isBlockFullCube(a3.north())) {
                        ++a6;
                    }
                    if (a.isBlockFullCube(a3.south())) {
                        ++a6;
                    }
                    if (a.isBlockFullCube(a3.up())) {
                        ++a6;
                    }
                    if (a4.field_94524_b) break block15;
                    if (a5 != 4) break block15;
                    if (a6 == 1) break block16;
                }
                if (a5 != 5) break block17;
            }
            a.setBlockState(a3, a4.field_150553_a.getDefaultState(), 2);
            a.forceBlockUpdateTick(a4.field_150553_a, a3, a2);
        }
        return true;
    }
}


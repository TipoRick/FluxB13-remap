/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenTallGrass
extends WorldGenerator {
    private final IBlockState tallGrassState;

    public WorldGenTallGrass(BlockTallGrass$EnumType a) {
        WorldGenTallGrass a2;
        a2.tallGrassState = Blocks.tallgrass.getDefaultState().withProperty(BlockTallGrass.TYPE, (Comparable)((Object)a));
    }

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
            WorldGenTallGrass a6;
            if (n >= 128) break;
            BlockPos a7 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
            if (a.isBlockFullCube(a7) && Blocks.tallgrass.canBlockStay(a, a7, a6.tallGrassState)) {
                a.setBlockState(a7, a6.tallGrassState, 2);
            }
            n = ++a4;
        }
        return true;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenFlowers
extends WorldGenerator {
    private BlockFlower flower;
    private IBlockState field_175915_b;

    /*
     * WARNING - void declaration
     */
    public WorldGenFlowers(BlockFlower blockFlower, BlockFlower$EnumFlowerType blockFlower$EnumFlowerType) {
        void a;
        WorldGenFlowers a2;
        WorldGenFlowers worldGenFlowers = a2;
        worldGenFlowers.setGeneratedBlock(blockFlower, (BlockFlower$EnumFlowerType)a);
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            block5: {
                WorldGenFlowers a5;
                BlockPos a6;
                block6: {
                    if (n >= 64) break;
                    a6 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
                    if (!a.isBlockFullCube(a6)) break block5;
                    if (!a.provider.doesWaterVaporize()) break block6;
                    if (a6.getX() >= 255) break block5;
                }
                if (a5.flower.canBlockStay(a, a6, a5.field_175915_b)) {
                    a.setBlockState(a6, a5.field_175915_b, 2);
                }
            }
            n = ++a4;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public void setGeneratedBlock(BlockFlower blockFlower, BlockFlower$EnumFlowerType blockFlower$EnumFlowerType) {
        void a;
        void a2;
        WorldGenFlowers a3;
        WorldGenFlowers worldGenFlowers = a3;
        worldGenFlowers.flower = a2;
        worldGenFlowers.field_175915_b = blockFlower.getDefaultState().withProperty(a2.getTypeProperty(), (Comparable)a);
    }
}


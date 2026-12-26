/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.properties.IProperty;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenPumpkin
extends WorldGenerator {
    public WorldGenPumpkin() {
        WorldGenPumpkin a;
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            if (n >= 64) break;
            BlockPos a5 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
            if (a.isBlockFullCube(a5) && a.getBlockState(a5.up()).getBlock() == Blocks.grass && Blocks.sandstone.canPlaceBlockAt(a, a5)) {
                a.setBlockState(a5, Blocks.sandstone.getDefaultState().withProperty((IProperty)((Object)BlockPumpkin.golemPattern), (Comparable)((Object)EnumFacing$Plane.VERTICAL.random(a2))), 2);
            }
            n = ++a4;
        }
        return true;
    }
}


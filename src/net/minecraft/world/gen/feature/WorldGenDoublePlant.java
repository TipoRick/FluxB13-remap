/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenDoublePlant
extends WorldGenerator {
    private BlockDoublePlant$EnumPlantType field_150549_a;

    public void setPlantType(BlockDoublePlant$EnumPlantType a) {
        a.field_150549_a = a;
    }

    public WorldGenDoublePlant() {
        WorldGenDoublePlant a;
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        boolean a5 = false;
        int n = a4 = 0;
        while (true) {
            block5: {
                BlockPos a6;
                block6: {
                    if (n >= 64) break;
                    a6 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
                    if (!a.isBlockFullCube(a6)) break block5;
                    if (!a.provider.doesWaterVaporize()) break block6;
                    if (a6.getX() >= 254) break block5;
                }
                if (Blocks.double_plant.canPlaceBlockAt(a, a6)) {
                    WorldGenDoublePlant a7;
                    Blocks.double_plant.placeAt(a, a6, a7.field_150549_a, 2);
                    a5 = true;
                }
            }
            n = ++a4;
        }
        return a5;
    }
}


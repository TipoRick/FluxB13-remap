/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.BlockBush;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class GeneratorBushFeature
extends WorldGenerator {
    private BlockBush field_175908_a;

    public GeneratorBushFeature(BlockBush blockBush) {
        GeneratorBushFeature a;
        a.field_175908_a = blockBush;
    }

    @Override
    public boolean generate(World a, Random a2, BlockPos a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            block5: {
                GeneratorBushFeature a5;
                BlockPos a6;
                block6: {
                    if (n >= 64) break;
                    a6 = a3.add(a2.nextInt(8) - a2.nextInt(8), a2.nextInt(4) - a2.nextInt(4), a2.nextInt(8) - a2.nextInt(8));
                    if (!a.isBlockFullCube(a6)) break block5;
                    if (!a.provider.doesWaterVaporize()) break block6;
                    if (a6.getX() >= 255) break block5;
                }
                if (a5.field_175908_a.canBlockStay(a, a6, a5.field_175908_a.getDefaultState())) {
                    a.setBlockState(a6, a5.field_175908_a.getDefaultState(), 2);
                }
            }
            n = ++a4;
        }
        return true;
    }
}


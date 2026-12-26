/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeColorHelper$1;
import net.minecraft.world.biome.BiomeColorHelper$2;
import net.minecraft.world.biome.BiomeColorHelper$3;
import net.minecraft.world.biome.BiomeColorHelper$ColorResolver;

public class BiomeColorHelper {
    private static final BiomeColorHelper$ColorResolver field_180291_a;
    private static final BiomeColorHelper$ColorResolver field_180289_b;
    private static final BiomeColorHelper$ColorResolver field_180290_c;

    public static int getGrassColorAtPos(IBlockAccess a, BlockPos a2) {
        return BiomeColorHelper.func_180285_a(a, a2, field_180291_a);
    }

    static {
        field_180289_b = new BiomeColorHelper$1();
        field_180291_a = new BiomeColorHelper$2();
        field_180290_c = new BiomeColorHelper$3();
    }

    public BiomeColorHelper() {
        BiomeColorHelper a;
    }

    /*
     * WARNING - void declaration
     */
    private static int func_180285_a(IBlockAccess a, BlockPos a2, BiomeColorHelper$ColorResolver a3) {
        Iterator iterator;
        int a4 = 0;
        int a5 = 0;
        int a6 = 0;
        Iterator iterator2 = iterator = BlockPos.getAllInBox(a2.add(-1, 0, -1), a2.add(1, 0, 1)).iterator();
        while (iterator2.hasNext()) {
            void a7;
            BlockPos$MutableBlockPos blockPos$MutableBlockPos = (BlockPos$MutableBlockPos)iterator.next();
            iterator2 = iterator;
            int a8 = a3.getColorAtPos(a.getBiomeGenForCoords((BlockPos)a7), (BlockPos)a7);
            a4 += (a8 & 0xFF0000) >> 16;
            a5 += (a8 & 0xFF00) >> 8;
            a6 += a8 & 0xFF;
        }
        return (a4 / 9 & 0xFF) << 16 | (a5 / 9 & 0xFF) << 8 | a6 / 9 & 0xFF;
    }

    public static int getFoliageColorAtPos(IBlockAccess a, BlockPos a2) {
        return BiomeColorHelper.func_180285_a(a, a2, field_180290_c);
    }

    public static int getWaterColorAtPos(IBlockAccess a, BlockPos a2) {
        return BiomeColorHelper.func_180285_a(a, a2, field_180289_b);
    }
}


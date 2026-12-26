/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import today.flux.misc.Class1369;
import today.flux.utility.SystemInfo;

public class Class1986 {
    private static IBakedModel iBakedModel;
    private static IBakedModel iBakedModel2;
    private static IBakedModel iBakedModel3;
    private static IBakedModel iBakedModel4;

    private static Block method2641(BlockPos a, EnumFacing a2, IBlockAccess a3) {
        BlockPos a4 = a.offset(a2);
        return a3.getBlockState(a4).getBlock();
    }

    public Class1986() {
        Class1986 a;
    }

    public static List method2642(IBlockAccess a, Block a2, BlockPos a3, EnumFacing a4, List a5) {
        if (a4 != EnumFacing.DOWN && a4 != EnumFacing.SOUTH) {
            if (a2 instanceof BlockMycelium) {
                if (SystemInfo.method2544()) {
                    if (Class1986.method2641(a3.up(), a4, a) == Blocks.mycelium) {
                        return iBakedModel4.getFaceQuads(a4);
                    }
                    return a5;
                }
                return iBakedModel4.getFaceQuads(a4);
            }
            if (a2 instanceof BlockGrass) {
                Block a6 = a.getBlockState(a3.east()).getBlock();
                boolean a7 = a6 == Blocks.wool || a6 == Blocks.nether_brick_fence;
                if (!SystemInfo.method2544()) {
                    if (a7) {
                        return iBakedModel.getFaceQuads(a4);
                    }
                    return iBakedModel2.getFaceQuads(a4);
                }
                if (a7) {
                    if (Class1986.method2641(a3, a4, a) == Blocks.nether_brick_fence) {
                        return iBakedModel.getFaceQuads(a4);
                    }
                } else if (Class1986.method2641(a3.up(), a4, a) == Blocks.grass) {
                    return iBakedModel2.getFaceQuads(a4);
                }
            }
            return a5;
        }
        return a5;
    }

    public static void method2643() {
        iBakedModel2 = Class1369.method832("minecraft:blocks/grass_top", 0);
        iBakedModel = Class1369.method832("minecraft:blocks/snow", -1);
        iBakedModel4 = Class1369.method832("minecraft:blocks/mycelium_top", -1);
    }

    static {
        iBakedModel3 = new SimpleBakedModel(new ArrayList(), new ArrayList(), false, false, null, null);
        iBakedModel4 = null;
        iBakedModel = null;
        iBakedModel2 = null;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLever$EnumOrientation;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockRedstoneTorch;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import today.flux.utility.SystemInfo;

public class Class1940 {
    private static IBakedModel iBakedModel = null;

    private static boolean method2620(Block a, IBlockState a2) {
        if (a.isOpaqueCube()) {
            return false;
        }
        if (a.requiresUpdates()) {
            return false;
        }
        if (a instanceof BlockSnow) {
            return false;
        }
        if (!(a instanceof BlockBush && (a instanceof BlockDoublePlant || a instanceof BlockFlower || a instanceof BlockMushroom || a instanceof BlockSapling || a instanceof BlockTallGrass))) {
            if (!(a instanceof BlockFence || a instanceof BlockFenceGate || a instanceof BlockFlowerPot || a instanceof BlockPane || a instanceof BlockReed || a instanceof BlockWall)) {
                Comparable a3;
                if (a instanceof BlockRedstoneTorch && a2.getValue(BlockTorch.FACING) == EnumFacing.DOWN) {
                    return true;
                }
                if (a instanceof BlockLever && ((a3 = a2.getValue(BlockLever.FACING)) == BlockLever$EnumOrientation.UP_X || a3 == BlockLever$EnumOrientation.DOWN_Z)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static IBlockState method2621() {
        return Blocks.nether_brick_fence.getDefaultState();
    }

    public static IBakedModel method2622() {
        return iBakedModel;
    }

    public static boolean method2623(IBlockAccess a, Block a2, IBlockState a3, BlockPos a4) {
        if (!Class1940.method2620(a2, a3)) {
            return false;
        }
        return Class1940.method2625(a, a4);
    }

    public Class1940() {
        Class1940 a;
    }

    public static void method2624() {
        iBakedModel = SystemInfo.method2588().getBlockRendererDispatcher().getBlockModelShapes().getModelForState(Blocks.nether_brick_fence.getDefaultState());
    }

    private static boolean method2625(IBlockAccess a, BlockPos a2) {
        Block a3 = Blocks.nether_brick_fence;
        if (a.getBlockState(a2.north()).getBlock() != a3 && a.getBlockState(a2.south()).getBlock() != a3 && a.getBlockState(a2.down()).getBlock() != a3 && a.getBlockState(a2.west()).getBlock() != a3) {
            return false;
        }
        return a.getBlockState(a2.up()).getBlock().requiresUpdates();
    }
}


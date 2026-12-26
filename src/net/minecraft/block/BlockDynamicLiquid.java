/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;

public class BlockDynamicLiquid
extends BlockLiquid {
    public int adjacentSourceBlocks;

    /*
     * Unable to fully structure code
     */
    @Override
    public void updateTick(World a, BlockPos a, IBlockState a, Random a) {
        block24: {
            block23: {
                a = (Integer)a.getValue((IProperty)BlockDynamicLiquid.adjacentSourceBlocks);
                a = 1;
                if (a.blockMaterial == Material.carpet && !a.provider.isSurfaceWorld()) {
                    a = 2;
                }
                a = a.tickRate(a);
                if (a <= 0) break block23;
                a = -100;
                a.adjacentSourceBlocks = 0;
                v0 = var9_10 = EnumFacing$Plane.VERTICAL.iterator();
                while (v0.hasNext()) {
                    a = var9_10.next();
                    var11_17 = (EnumFacing)a;
                    v0 = var9_10;
                    a = a.checkAdjacentBlock(a, a.offset((EnumFacing)a), a);
                }
                a = a + a;
                if (a >= 8 || a < 0) {
                    a = -1;
                }
                if (a.getMixedBrightnessForBlock(a, a.east()) < 0) ** GOTO lbl40
                a = a.getMixedBrightnessForBlock(a, a.east());
                if (a >= 8) {
                    a = a;
                    v1 = a;
                } else {
                    a = a + 8;
lbl40:
                    // 2 sources

                    v1 = a;
                }
                if (v1.adjacentSourceBlocks < 2 || a.blockMaterial != Material.coral) ** GOTO lbl55
                a = a.getBlockState(a.up());
                if (a.getBlock().getMaterial().getCanBurn()) {
                    a = 0;
                    v2 = a;
                } else {
                    if (a.getBlock().getMaterial() == a.blockMaterial && (Integer)a.getValue((IProperty)BlockDynamicLiquid.adjacentSourceBlocks) == 0) {
                        a = 0;
                    }
lbl55:
                    // 4 sources

                    v2 = a;
                }
                if (v2.blockMaterial == Material.carpet) {
                    if (a < 8) {
                        if (a < 8 && a > a) {
                            if (a.nextInt(4) != 0) {
                                a *= 4;
                            }
                        }
                    }
                }
                if (a == a) {
                    a.placeStaticBlock(a, a, a);
                } else {
                    a = a;
                    if (a < 0) {
                        a.canLightningStrike(a);
                    } else {
                        a = a.withProperty((IProperty)BlockDynamicLiquid.adjacentSourceBlocks, Integer.valueOf(a));
                        a.setBlockState(a, a, 2);
                        v3 = a;
                        v3.scheduleUpdate(a, a, a);
                        v3.updateComparatorOutputLevel(a, a);
                    }
                }
                break block24;
            }
            a.placeStaticBlock(a, a, a);
        }
        a = a.getBlockState(a.up());
        if (a.isBlocked(a, a.up(), a)) {
            if (a.blockMaterial == Material.carpet && a.getBlockState(a.up()).getBlock().getMaterial() == Material.coral) {
                a.setBlockState(a.up(), Blocks.torch.getDefaultState());
                a.triggerMixEffects(a, a.up());
                return;
            }
            if (a >= 8) {
                a.tryFlowInto(a, a.up(), a, a);
                return;
            }
            a.tryFlowInto(a, a.up(), a, a + 8);
            return;
        }
        if (a >= 0 && (a == 0 || a.canFlowInto(a, a.up(), a))) {
            a = a.getPossibleFlowDirections(a, a);
            a = a + a;
            if (a >= 8) {
                a = 1;
            }
            if (a >= 8) {
                return;
            }
            v4 = var11_17 = a.iterator();
            while (v4.hasNext()) {
                var12_18 = (EnumFacing)var11_17.next();
                v4 = var11_17;
                v5 = a;
                a.tryFlowInto(v5, a.offset((EnumFacing)a), v5.getBlockState(a.offset((EnumFacing)a)), a);
            }
        }
    }

    public BlockDynamicLiquid(Material a) {
        super(a);
        BlockDynamicLiquid a2;
    }

    private void placeStaticBlock(World a, BlockPos a2, IBlockState a3) {
        BlockDynamicLiquid a4;
        a.setBlockState(a2, BlockDynamicLiquid.getStaticBlock(a4.blockMaterial).getDefaultState().withProperty((IProperty)adjacentSourceBlocks, a3.getValue((IProperty)adjacentSourceBlocks)), 2);
    }

    @Override
    public void onBlockAdded(World a, BlockPos a2, IBlockState a3) {
        BlockDynamicLiquid a4;
        if (!a4.checkForMixing(a, a2, a3)) {
            BlockDynamicLiquid blockDynamicLiquid = a4;
            a.scheduleUpdate(a2, blockDynamicLiquid, blockDynamicLiquid.tickRate(a));
        }
    }

    private Set getPossibleFlowDirections(World a, BlockPos a2) {
        int a3 = 1000;
        EnumSet<EnumFacing> a4 = EnumSet.noneOf(EnumFacing.class);
        for (EnumFacing a5 : EnumFacing$Plane.VERTICAL) {
            int a6;
            IBlockState a7;
            BlockDynamicLiquid a8;
            BlockPos a9 = a2.offset(a5);
            if (a8.canFlowInto(a, a9, a7 = a.getBlockState(a9)) || a7.getBlock().getMaterial() == a8.blockMaterial && (Integer)a7.getValue((IProperty)adjacentSourceBlocks) <= 0) continue;
            World world = a;
            if ((a8.canFlowInto(world, a9.up(), world.getBlockState(a9.up())) ? a8.func_176374_a(a, a9, 1, a5.rotateX()) : (a6 = 0)) < a3) {
                a4.clear();
            }
            if (a6 > a3) continue;
            a4.add(a5);
            a3 = a6;
        }
        return a4;
    }

    private boolean isBlocked(World a, BlockPos a2, IBlockState a3) {
        BlockDynamicLiquid a4;
        Material a5 = a3.getBlock().getMaterial();
        if (a5 != a4.blockMaterial && a5 != Material.carpet && !a4.canFlowInto(a, a2, a3)) {
            return true;
        }
        return false;
    }

    public int checkAdjacentBlock(World a, BlockPos a2, int a3) {
        BlockDynamicLiquid a4;
        int a5 = a4.getMixedBrightnessForBlock(a, a2);
        if (a5 < 0) {
            return a3;
        }
        if (a5 == 0) {
            ++a4.adjacentSourceBlocks;
        }
        if (a5 >= 8) {
            a5 = 0;
        }
        if (a3 >= 0 && a5 >= a3) {
            return a3;
        }
        return a5;
    }

    private boolean canFlowInto(World a, BlockPos a2, IBlockState a3) {
        Block a4 = a.getBlockState(a2).getBlock();
        if (!(a4 instanceof BlockDoor) && a4 != Blocks.brown_mushroom_block && a4 != Blocks.dropper && a4 != Blocks.reeds) {
            if (a4.blockMaterial == Material.cake) {
                return true;
            }
            return a4.blockMaterial.isLiquid();
        }
        return true;
    }

    private int func_176374_a(World a, BlockPos a2, int a3, EnumFacing a4) {
        int a5 = 1000;
        for (EnumFacing a6 : EnumFacing$Plane.VERTICAL) {
            IBlockState a7;
            BlockPos a8;
            BlockDynamicLiquid a9;
            if (a6 == a4 || a9.canFlowInto(a, a8 = a2.offset(a6), a7 = a.getBlockState(a8)) || a7.getBlock().getMaterial() == a9.blockMaterial && (Integer)a7.getValue((IProperty)adjacentSourceBlocks) <= 0) continue;
            if (!a9.canFlowInto(a, a8.up(), a7)) {
                return a3;
            }
            if (a3 >= 4) continue;
            int a10 = a9.func_176374_a(a, a8, a3 + 1, a6.rotateX());
            if (a10 >= a5) continue;
            a5 = a10;
        }
        return a5;
    }

    /*
     * Unable to fully structure code
     */
    private void tryFlowInto(World a, BlockPos a, IBlockState a, int a) {
        block2: {
            if (!a.isBlocked(a, a, a)) break block2;
            if (a.getBlock() == Blocks.obsidian) ** GOTO lbl9
            if (a.blockMaterial == Material.carpet) {
                v0 = a;
                v1 = v0;
                a.triggerMixEffects(v0, a);
            } else {
                a.getBlock().dropBlockAsItem(a, a, a, 0);
lbl9:
                // 2 sources

                v1 = a;
            }
            v1.setBlockState(a, a.getDefaultState().withProperty((IProperty)BlockDynamicLiquid.adjacentSourceBlocks, Integer.valueOf(a)), 3);
        }
    }
}


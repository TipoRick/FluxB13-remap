/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.block.state;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockPistonStructureHelper {
    private final List toMove;
    private final EnumFacing moveDirection;
    private final BlockPos pistonPos;
    private final List toDestroy;
    private final BlockPos blockToMove;
    private final World world;

    private void func_177255_a(int a, int a2) {
        BlockPistonStructureHelper a3;
        ArrayList a4 = Lists.newArrayList();
        ArrayList a5 = Lists.newArrayList();
        ArrayList a6 = Lists.newArrayList();
        a4.addAll(a3.toMove.subList(0, a2));
        BlockPistonStructureHelper blockPistonStructureHelper = a3;
        a5.addAll(blockPistonStructureHelper.toMove.subList(blockPistonStructureHelper.toMove.size() - a, a3.toMove.size()));
        a6.addAll(a3.toMove.subList(a2, a3.toMove.size() - a));
        BlockPistonStructureHelper blockPistonStructureHelper2 = a3;
        blockPistonStructureHelper2.toMove.clear();
        blockPistonStructureHelper2.toMove.addAll(a4);
        a3.toMove.addAll(a5);
        a3.toMove.addAll(a6);
    }

    private boolean func_177251_a(BlockPos a) {
        int n;
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockPistonStructureHelper a2;
            EnumFacing a3 = enumFacingArray[n];
            if (a3.getAxis() != a2.moveDirection.getAxis() && !a2.func_177250_b(a.offset(a3))) {
                return false;
            }
            n3 = ++n;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPistonStructureHelper(World world, BlockPos blockPos, EnumFacing enumFacing, boolean bl) {
        void a;
        void a2;
        void a3;
        BlockPistonStructureHelper a4;
        BlockPistonStructureHelper blockPistonStructureHelper = a4;
        a4.toMove = Lists.newArrayList();
        a4.toDestroy = Lists.newArrayList();
        blockPistonStructureHelper.world = a3;
        blockPistonStructureHelper.blockToMove = a2;
        if (bl) {
            BlockPistonStructureHelper blockPistonStructureHelper2 = a4;
            blockPistonStructureHelper2.moveDirection = a;
            blockPistonStructureHelper2.pistonPos = a2.offset((EnumFacing)a);
            return;
        }
        void v2 = a;
        a4.moveDirection = v2.rotateX();
        a4.pistonPos = a2.offset((EnumFacing)v2, 2);
    }

    public List getBlocksToMove() {
        BlockPistonStructureHelper a;
        return a.toMove;
    }

    public static String method1915(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 2 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public List getBlocksToDestroy() {
        BlockPistonStructureHelper a;
        return a.toDestroy;
    }

    private boolean func_177250_b(BlockPos a) {
        int a2;
        BlockPos a3;
        BlockPistonStructureHelper a4;
        Block a5 = a4.world.getBlockState(a).getBlock();
        if (a5.getMaterial() == Material.clay) {
            return true;
        }
        if (!BlockPistonBase.canPush(a5, a4.world, a, a4.moveDirection, false)) {
            return true;
        }
        if (a.equals(a4.blockToMove)) {
            return true;
        }
        if (a4.toMove.contains(a)) {
            return true;
        }
        int a6 = 1;
        if (1 + a4.toMove.size() > 12) {
            return false;
        }
        while (a5 == Blocks.lit_redstone_ore && (a5 = a4.world.getBlockState(a3 = a.offset(a4.moveDirection.rotateX(), a6)).getBlock()).getMaterial() != Material.clay) {
            if (!BlockPistonBase.canPush(a5, a4.world, a3, a4.moveDirection, false) || a3.equals(a4.blockToMove)) break;
            if (++a6 + a4.toMove.size() <= 12) continue;
            return false;
        }
        int a22 = 0;
        int n = a2 = a6 - 1;
        while (n >= 0) {
            ++a22;
            a4.toMove.add(a.offset(a4.moveDirection.rotateX(), a2));
            n = --a2;
        }
        a2 = 1;
        BlockPos blockPos = a;
        while (true) {
            BlockPos a7 = blockPos.offset(a4.moveDirection, a2);
            int a8 = a4.toMove.indexOf(a7);
            if (a8 > -1) {
                int a9;
                a4.func_177255_a(a22, a8);
                int n2 = a9 = 0;
                while (n2 <= a8 + a22) {
                    BlockPos a10 = (BlockPos)a4.toMove.get(a9);
                    if (a4.world.getBlockState(a10).getBlock() == Blocks.lit_redstone_ore && !a4.func_177251_a(a10)) {
                        return false;
                    }
                    n2 = ++a9;
                }
                return true;
            }
            a5 = a4.world.getBlockState(a7).getBlock();
            if (a5.getMaterial() == Material.clay) {
                return true;
            }
            if (!BlockPistonBase.canPush(a5, a4.world, a7, a4.moveDirection, true) || a7.equals(a4.blockToMove)) {
                return false;
            }
            if (a5.getBlockColor() == 1) {
                a4.toDestroy.add(a7);
                return true;
            }
            if (a4.toMove.size() >= 12) {
                return false;
            }
            ++a22;
            a4.toMove.add(a7);
            ++a2;
            blockPos = a;
        }
    }

    public boolean canMove() {
        int a;
        BlockPistonStructureHelper a2;
        BlockPistonStructureHelper blockPistonStructureHelper = a2;
        blockPistonStructureHelper.toMove.clear();
        blockPistonStructureHelper.toDestroy.clear();
        Block a3 = blockPistonStructureHelper.world.getBlockState(a2.pistonPos).getBlock();
        BlockPistonStructureHelper blockPistonStructureHelper2 = a2;
        if (!BlockPistonBase.canPush(a3, blockPistonStructureHelper2.world, blockPistonStructureHelper2.pistonPos, a2.moveDirection, false)) {
            if (a3.getBlockColor() != 1) {
                return false;
            }
            BlockPistonStructureHelper blockPistonStructureHelper3 = a2;
            blockPistonStructureHelper3.toDestroy.add(blockPistonStructureHelper3.pistonPos);
            return true;
        }
        BlockPistonStructureHelper blockPistonStructureHelper4 = a2;
        if (!blockPistonStructureHelper4.func_177250_b(blockPistonStructureHelper4.pistonPos)) {
            return false;
        }
        int n = a = 0;
        while (n < a2.toMove.size()) {
            BlockPos a4 = (BlockPos)a2.toMove.get(a);
            if (a2.world.getBlockState(a4).getBlock() == Blocks.lit_redstone_ore && !a2.func_177251_a(a4)) {
                return false;
            }
            n = ++a;
        }
        return true;
    }
}


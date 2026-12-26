/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockMobSpawner
extends BlockContainer {
    public BlockMobSpawner() {
        super(Material.sponge);
        BlockMobSpawner a;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void dropBlockAsItemWithChance(World world, BlockPos blockPos, IBlockState iBlockState, float f, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        BlockMobSpawner a6;
        BlockMobSpawner blockMobSpawner = a6;
        super.dropBlockAsItemWithChance((World)a5, (BlockPos)a4, (IBlockState)a3, (float)a2, (int)a);
        int a7 = 15 + a5.rand.nextInt(15) + a5.rand.nextInt(15);
        blockMobSpawner.dropXpOnBlockBreak(world, (BlockPos)a4, a7);
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return null;
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        return new TileEntityMobSpawner();
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public int getRenderType() {
        return 3;
    }
}


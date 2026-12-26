/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import today.flux.misc.Class2620;

public class BlockEndPortal
extends BlockContainer {
    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        if (a3 == EnumFacing.SOUTH) {
            BlockEndPortal a4;
            return super.shouldSideBeRendered(a, a2, a3);
        }
        return false;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return null;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockEndPortal a3;
        float a4 = 0.0625f;
        a3.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, a4, 1.0f);
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        Class2620 class2620;
        class2620.validate();
        return class2620;
    }

    @Override
    public void addCollisionBoxesToList(World a, BlockPos a2, IBlockState a3, AxisAlignedBB a4, List a5, Entity a6) {
    }

    /*
     * WARNING - void declaration
     */
    public BlockEndPortal(Material material) {
        void a;
        BlockEndPortal a2;
        BlockEndPortal blockEndPortal = a2;
        super((Material)a);
        blockEndPortal.setLightLevel(1.0f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void randomDisplayTick(World world, BlockPos blockPos, IBlockState iBlockState, Random random) {
        void a;
        void a2;
        void v0 = a2;
        double a3 = (float)v0.getY() + a.nextFloat();
        double a4 = (float)v0.getX() + 0.8f;
        double a5 = (float)v0.getZ() + a.nextFloat();
        double a6 = 0.0;
        double a7 = 0.0;
        double a8 = 0.0;
        world.spawnParticle(EnumParticleTypes.SLIME, a3, a4, a5, a6, a7, a8, new int[0]);
    }

    @Override
    public void onEntityCollidedWithBlock(World a, BlockPos a2, IBlockState a3, Entity a4) {
        if (a4.riddenByEntity == null && a4.ridingEntity == null && !a.scheduledUpdatesAreImmediate) {
            a4.dealFireDamage(1);
        }
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.netherrackColor;
    }
}


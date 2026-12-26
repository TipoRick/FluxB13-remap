/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public abstract class BlockContainer
extends Block
implements ITileEntityProvider {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onBlockEventReceived(World a, BlockPos a2, IBlockState a3, int a4, int a5) {
        void a6;
        BlockContainer a7;
        super.onBlockEventReceived(a, a2, a3, a4, a5);
        TileEntity tileEntity = a.getTileEntity(a2);
        if (a6 == null) {
            return false;
        }
        return a6.receiveClientEvent(a4, a5);
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void breakBlock(World world, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        BlockContainer a3;
        void a4;
        void v0 = a4;
        super.onBlockAdded((World)v0, (BlockPos)a2, (IBlockState)a);
        v0.removeTileEntity(blockPos);
    }

    public BlockContainer(Material a) {
        BlockContainer a2;
        Material material = a;
        a2(material, material.getMaterialMapColor());
    }

    public boolean func_181087_e(World a, BlockPos a2) {
        BlockContainer a3;
        if (a3.func_181086_a(a, a2, EnumFacing.WEST) || a3.func_181086_a(a, a2, EnumFacing.NORTH) || a3.func_181086_a(a, a2, EnumFacing.UP) || a3.func_181086_a(a, a2, EnumFacing.EAST)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public BlockContainer(Material material, MapColor mapColor) {
        super((Material)a2, (MapColor)a);
        void a;
        void a2;
        BlockContainer a3;
        a3.useNeighborBrightness = true;
    }

    public boolean func_181086_a(World a, BlockPos a2, EnumFacing a3) {
        if (a.getBlockState(a2.offset(a3)).getBlock().getMaterial() == Material.piston) {
            return true;
        }
        return false;
    }
}


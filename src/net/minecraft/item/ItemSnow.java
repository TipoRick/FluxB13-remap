/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemSnow
extends ItemBlock {
    @Override
    public int getMetadata(int a) {
        return a;
    }

    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        ItemSnow a9;
        if (a.itemDamage == 0) {
            return false;
        }
        if (!a2.canPlayerEdit(a4, a5, a)) {
            return false;
        }
        IBlockState a10 = a3.getBlockState(a4);
        Block a11 = a10.getBlock();
        BlockPos a12 = a4;
        if (!(a5 == EnumFacing.DOWN && a11 == a9.block || a11.isReplaceable(a3, a4))) {
            a12 = a4.offset(a5);
            a10 = a3.getBlockState(a12);
            a11 = a10.getBlock();
        }
        if (a11 == a9.block) {
            int a13 = (Integer)a10.getValue(BlockSnow.LAYERS);
            if (a13 <= 7) {
                IBlockState a14 = a10.withProperty(BlockSnow.LAYERS, Integer.valueOf(a13 + 1));
                AxisAlignedBB a15 = a9.block.getCollisionBoundingBox(a3, a12, a14);
                if (a15 != null && a3.checkBlockCollision(a15)) {
                    if (a3.setBlockState(a12, a14, 2)) {
                        a3.playSoundEffect((float)a12.getY() + 0.5f, (float)a12.getX() + 0.5f, (float)a12.getZ() + 0.5f, a9.block.soundTypeCloth.getStepSound(), (a9.block.soundTypeCloth.getVolume() + 1.0f) / 2.0f, a9.block.soundTypeCloth.getFrequency() * 0.8f);
                        --a.itemDamage;
                        return 1 != 0;
                    }
                }
            }
        }
        return super.onItemUse(a, a2, a3, a12, a5, a6, a7, a8);
    }

    /*
     * WARNING - void declaration
     */
    public ItemSnow(Block block) {
        void a;
        ItemSnow a2;
        ItemSnow itemSnow = a2;
        super((Block)a);
        itemSnow.setMaxDamage(0);
        a2.setHasSubtypes(true);
    }
}


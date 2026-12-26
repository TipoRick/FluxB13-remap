/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockDeadBush
extends BlockBush {
    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return null;
    }

    @Override
    public void harvestBlock(World a, EntityPlayer a2, BlockPos a3, IBlockState a4, TileEntity a5) {
        BlockDeadBush a6;
        if (!a.scheduledUpdatesAreImmediate && a2.getItemInUse() != null && a2.getItemInUse().getItem() == Items.shears) {
            a2.triggerAchievement(StatList.objectCraftStats[Block.getIdFromBlock(a6)]);
            BlockDeadBush.spawnAsEntity(a, a3, new ItemStack(Blocks.deadbush, 1, 0));
            return;
        }
        super.harvestBlock(a, a2, a3, a4, a5);
    }

    public BlockDeadBush() {
        BlockDeadBush a;
        BlockDeadBush blockDeadBush = a;
        super(Material.tnt);
        float a2 = 0.4f;
        blockDeadBush.setBlockBounds(0.5f - a2, 0.0f, 0.5f - a2, 0.5f + a2, 0.8f, 0.5f + a2);
    }

    @Override
    public boolean canPlaceBlockOn(Block a) {
        if (a == Blocks.sand || a == Blocks.dark_oak_stairs || a == Blocks.end_portal_frame || a == Blocks.hardened_clay) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isReplaceable(World a, BlockPos a2) {
        return true;
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.blackColor;
    }
}


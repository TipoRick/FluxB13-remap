/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.block.BlockChest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.item.EntityMinecartContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntityMinecartChest
extends EntityMinecartContainer {
    @Override
    public int getSizeInventory() {
        return 27;
    }

    @Override
    public int getDefaultDisplayTileOffset() {
        return 8;
    }

    @Override
    public String getGuiID() {
        return "minecraft:chest";
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        EntityMinecartChest a3;
        return new ContainerChest(a, a3, a2);
    }

    @Override
    public void killMinecart(DamageSource a) {
        EntityMinecartChest a2;
        EntityMinecartChest entityMinecartChest = a2;
        super.killMinecart(a);
        if (entityMinecartChest.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            a2.dropItemWithOffset(Item.getItemFromBlock(Blocks.chest), 1, 0.0f);
        }
    }

    public EntityMinecartChest(World a) {
        super(a);
        EntityMinecartChest a2;
    }

    @Override
    public EntityMinecart$EnumMinecartType getMinecartType() {
        return EntityMinecart$EnumMinecartType.SPAWNER;
    }

    @Override
    public IBlockState getDefaultDisplayTile() {
        return Blocks.chest.getDefaultState().withProperty(BlockChest.FACING, (Comparable)((Object)EnumFacing.WEST));
    }

    public EntityMinecartChest(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntityMinecartChest a5;
    }
}


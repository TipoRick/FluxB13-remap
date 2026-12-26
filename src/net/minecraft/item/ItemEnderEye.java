/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.world.World;

public class ItemEnderEye
extends Item {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        IBlockState a9 = a3.getBlockState(a4);
        if (a2.canPlayerEdit(a4.offset(a5), a5, a) && a9.getBlock() == Blocks.brewing_stand && !((Boolean)a9.getValue(BlockEndPortalFrame.EYE)).booleanValue()) {
            boolean bl;
            Object a10;
            EnumFacing a11;
            boolean a12;
            int a13;
            int a14;
            EnumFacing a22;
            block17: {
                int a15;
                void a16;
                if (a3.scheduledUpdatesAreImmediate) {
                    return true;
                }
                a3.setBlockState(a4, a9.withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(true)), 2);
                a3.notifyNeighborsOfStateChange(a4, Blocks.brewing_stand);
                --a.itemDamage;
                boolean bl2 = false;
                void v0 = a16;
                while (true) {
                    if (v0 >= 16) break;
                    BlockPos blockPos = a4;
                    double a17 = (float)blockPos.getY() + (5.0f + itemRand.nextFloat() * 6.0f) / 16.0f;
                    double a18 = (float)blockPos.getX() + 0.8125f;
                    double a19 = (float)blockPos.getZ() + (5.0f + itemRand.nextFloat() * 6.0f) / 16.0f;
                    double a20 = 0.0;
                    double a21 = 0.0;
                    double a23 = 0.0;
                    a3.spawnParticle(EnumParticleTypes.SLIME, a17, a18, a19, a20, a21, a23, new int[0]);
                    v0 = ++a16;
                }
                a22 = (EnumFacing)((Object)a9.getValue(BlockEndPortalFrame.FACING));
                a14 = 0;
                a13 = 0;
                boolean a24 = false;
                a12 = true;
                a11 = a22.rotateYCCW();
                int n = a15 = -2;
                while (true) {
                    if (n > 2) break;
                    BlockPos a25 = a4.offset(a11, a15);
                    a10 = a3.getBlockState(a25);
                    if (a10.getBlock() == Blocks.brewing_stand) {
                        if (!((Boolean)a10.getValue(BlockEndPortalFrame.EYE)).booleanValue()) {
                            bl = a12 = false;
                            break block17;
                        }
                        a13 = a15;
                        if (!a24) {
                            a14 = a15;
                            a24 = true;
                        }
                    }
                    n = ++a15;
                }
                bl = a12;
            }
            if (bl) {
                if (a13 == a14 + 2) {
                    int n;
                    int a26;
                    BlockPos a27;
                    block18: {
                        a27 = a4.offset(a22, 4);
                        int n2 = a26 = a14;
                        while (n2 <= a13) {
                            a10 = a27.offset(a11, a26);
                            IBlockState a28 = a3.getBlockState((BlockPos)a10);
                            if (a28.getBlock() != Blocks.brewing_stand || !((Boolean)a28.getValue(BlockEndPortalFrame.EYE)).booleanValue()) {
                                a12 = false;
                                n = a14;
                                break block18;
                            }
                            n2 = ++a26;
                        }
                        n = a14;
                    }
                    int n3 = a26 = n - 1;
                    while (true) {
                        int a29;
                        if (n3 > a13 + 1) break;
                        a27 = a4.offset(a11, a26);
                        int n4 = a29 = 1;
                        while (true) {
                            if (n4 > 3) break;
                            BlockPos a30 = a27.offset(a22, a29);
                            IBlockState a31 = a3.getBlockState(a30);
                            if (a31.getBlock() != Blocks.brewing_stand || !((Boolean)a31.getValue(BlockEndPortalFrame.EYE)).booleanValue()) {
                                a12 = false;
                                break;
                            }
                            n4 = ++a29;
                        }
                        n3 = a26 += 4;
                    }
                    if (a12) {
                        int n5 = a26 = a14;
                        while (n5 <= a13) {
                            int a32;
                            a27 = a4.offset(a11, a26);
                            int n6 = a32 = 1;
                            while (true) {
                                if (n6 > 3) break;
                                BlockPos a33 = a27.offset(a22, a32);
                                a3.setBlockState(a33, Blocks.activator_rail.getDefaultState(), 2);
                                n6 = ++a32;
                            }
                            n5 = ++a26;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public ItemEnderEye() {
        ItemEnderEye a;
        ItemEnderEye itemEnderEye = a;
        itemEnderEye.setCreativeTab(CreativeTabs.tabMaterials);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        BlockPos a4;
        ItemEnderEye a5;
        MovingObjectPosition a6 = a5.getMovingObjectPositionFromPlayer(a2, a3, false);
        if (a6 != null && a6.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY && a2.getBlockState(a6.getBlockPos()).getBlock() == Blocks.brewing_stand) {
            return a;
        }
        if (!a2.scheduledUpdatesAreImmediate && (a4 = a2.getStrongholdPos("Stronghold", new BlockPos(a3))) != null) {
            void a7;
            EntityEnderEye entityEnderEye = new EntityEnderEye(a2, a3.movedDistance, a3.renderOffsetY, a3.limbSwingAmount);
            a7.moveTowards(a4);
            World world = a2;
            a2.spawnEntityInWorld((Entity)a7);
            world.playSoundAtEntity(a3, "random.bow", 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
            world.playAuxSFXAtEntity(null, 1002, new BlockPos(a3), 0);
            if (!a3.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
            a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a5)]);
        }
        return a;
    }
}


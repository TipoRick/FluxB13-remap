/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemBoat
extends Item {
    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        Entity a4;
        int a5;
        float a6 = 1.0f;
        EntityPlayer entityPlayer = a3;
        EntityPlayer entityPlayer2 = a3;
        float a7 = entityPlayer.newRotationPitch + (entityPlayer2.isJumping - a3.newRotationPitch) * a6;
        EntityPlayer entityPlayer3 = a3;
        float a8 = entityPlayer.newPosY + (entityPlayer3.experienceTotal - entityPlayer3.newPosY) * a6;
        reference var7_7 = entityPlayer2.inventoryContainer + (a3.movedDistance - a3.inventoryContainer) * (double)a6;
        double a10 = entityPlayer.moveForward + (a3.renderOffsetY - a3.moveForward) * (double)a6 + (double)a3.getAbsorptionAmount();
        double a11 = entityPlayer.landMovementFactor + (a3.limbSwingAmount - a3.landMovementFactor) * (double)a6;
        Vec3 a12 = new Vec3((double)var7_7, a10, a11);
        float a13 = MathHelper.sqrt_float(-a8 * ((float)Math.PI / 180) - (float)Math.PI);
        float a14 = MathHelper.cos(-a8 * ((float)Math.PI / 180) - (float)Math.PI);
        float a15 = -MathHelper.sqrt_float(-a7 * ((float)Math.PI / 180));
        float a16 = MathHelper.cos(-a7 * ((float)Math.PI / 180));
        float a17 = a14 * a15;
        float a18 = a13 * a15;
        double a19 = 5.0;
        Vec3 a20 = a12.subtract((double)a17 * a19, (double)a16 * a19, (double)a18 * a19);
        MovingObjectPosition a21 = a2.rayTraceBlocks(a12, a20, true);
        if (a21 == null) {
            return a;
        }
        Vec3 a22 = a3.getLook(a6);
        boolean a23 = false;
        float a24 = 1.0f;
        EntityPlayer entityPlayer4 = a3;
        List a25 = a2.getCollidingBoundingBoxes(entityPlayer4, entityPlayer4.getEntityBoundingBox().contract(a22.zCoord * a19, a22.yCoord * a19, a22.xCoord * a19).offset(a24, a24, a24));
        int n = a5 = 0;
        while (n < a25.size()) {
            a4 = (Entity)a25.get(a5);
            if (a4.isImmuneToExplosions()) {
                Entity entity = a4;
                float a26 = entity.getRotationYawHead();
                if (entity.getEntityBoundingBox().offset(a26, a26, a26).isVecInside(a12)) {
                    a23 = true;
                }
            }
            n = ++a5;
        }
        if (a23) {
            return a;
        }
        if (a21.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
            ItemBoat a27;
            void a9;
            BlockPos a28 = a21.getBlockPos();
            if (a2.getBlockState(a28).getBlock() == Blocks.nether_brick_fence) {
                a28 = a28.up();
            }
            a4 = new EntityBoat(a2, (float)a28.getY() + 0.5f, (float)a28.getX() + 1.0f, (float)a28.getZ() + 0.5f);
            a9.prevDistanceWalkedModified = ((MathHelper.floor_double((double)(a3.experienceTotal * 4.0f / 360.0f) + 0.5) & 3) - 1) * 90;
            if (!a2.getEntitiesWithinAABBExcludingEntity((Entity)a9, a9.getEntityBoundingBox().offset(-0.1, -0.1, -0.1)).isEmpty()) {
                return a;
            }
            if (!a2.scheduledUpdatesAreImmediate) {
                a2.spawnEntityInWorld((Entity)a9);
            }
            if (!a3.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
            a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a27)]);
        }
        return a;
    }

    public ItemBoat() {
        ItemBoat a;
        ItemBoat itemBoat = a;
        itemBoat.maxStackSize = 1;
        itemBoat.setCreativeTab(CreativeTabs.tabMisc);
    }
}


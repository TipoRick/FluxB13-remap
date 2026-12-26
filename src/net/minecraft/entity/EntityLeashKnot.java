/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.block.BlockFence;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntityLeashKnot
extends EntityHanging {
    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        if (a < 1024.0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean writeToNBTOptional(NBTTagCompound a) {
        return false;
    }

    @Override
    public void onBroken(Entity a) {
    }

    @Override
    public boolean interactFirst(EntityPlayer a) {
        double a2;
        EntityLeashKnot a3;
        ItemStack a4 = a.getHeldItem();
        boolean a5 = false;
        if (a4 != null && a4.getItem() == Items.dye && !a3.worldObj.scheduledUpdatesAreImmediate) {
            a2 = 7.0;
            for (EntityLiving a6 : a3.worldObj.getEntitiesWithinAABB(EntityLiving.class, new AxisAlignedBB(a3.lastTickPosX - a2, a3.motionY - a2, a3.posZ - a2, a3.lastTickPosX + a2, a3.motionY + a2, a3.posZ + a2))) {
                if (!a6.allowLeashing() || a6.getLeashedToEntity() != a) continue;
                a6.setLeashedToEntity(a3, true);
                a5 = true;
            }
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate && !a5) {
            a3.preparePlayerToSpawn();
            if (a.capabilities.isCreativeMode) {
                a2 = 7.0;
                for (EntityLiving a6 : a3.worldObj.getEntitiesWithinAABB(EntityLiving.class, new AxisAlignedBB(a3.lastTickPosX - a2, a3.motionY - a2, a3.posZ - a2, a3.lastTickPosX + a2, a3.motionY + a2, a3.posZ + a2))) {
                    if (!a6.allowLeashing() || a6.getLeashedToEntity() != a3) continue;
                    a6.clearLeashed(true, false);
                }
            }
        }
        return true;
    }

    public static EntityLeashKnot createKnot(World a, BlockPos a2) {
        EntityLeashKnot a3;
        EntityLeashKnot entityLeashKnot = a3 = new EntityLeashKnot(a, a2);
        entityLeashKnot.isImmuneToFire = true;
        a.spawnEntityInWorld(entityLeashKnot);
        return entityLeashKnot;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
    }

    @Override
    public void updateFacingWithBoundingBox(EnumFacing a) {
    }

    @Override
    public int getWidthPixels() {
        return 9;
    }

    /*
     * WARNING - void declaration
     */
    public static EntityLeashKnot getKnotForPosition(World world, BlockPos blockPos) {
        void a;
        void v0 = a;
        int a2 = v0.getY();
        int a3 = v0.getX();
        int a4 = v0.getZ();
        for (EntityLeashKnot a5 : world.getEntitiesWithinAABB(EntityLeashKnot.class, new AxisAlignedBB((double)a2 - 1.0, (double)a3 - 1.0, (double)a4 - 1.0, (double)a2 + 1.0, (double)a3 + 1.0, (double)a4 + 1.0))) {
            if (!a5.getHangingPosition().equals(a)) continue;
            return a5;
        }
        return null;
    }

    @Override
    public void entityInit() {
        EntityLeashKnot a;
        super.onUpdate();
    }

    public EntityLeashKnot(World a) {
        super(a);
        EntityLeashKnot a2;
    }

    @Override
    public int getHeightPixels() {
        return 9;
    }

    public EntityLeashKnot(World world, BlockPos blockPos) {
        EntityLeashKnot a;
        EntityLeashKnot entityLeashKnot = this;
        super(world, blockPos);
        entityLeashKnot.setPosition((double)blockPos.getY() + 0.5, (double)blockPos.getX() + 0.5, (double)blockPos.getZ() + 0.5);
        float a2 = 0.125f;
        float a3 = 0.1875f;
        float a4 = 0.25f;
        EntityLeashKnot entityLeashKnot2 = this;
        EntityLeashKnot entityLeashKnot3 = a;
        entityLeashKnot3.setEntityBoundingBox(new AxisAlignedBB(entityLeashKnot3.lastTickPosX - 0.1875, a.motionY - 0.25 + 0.125, a.posZ - 0.1875, a.lastTickPosX + 0.1875, a.motionY + 0.25 + 0.125, a.posZ + 0.1875));
    }

    @Override
    public boolean onValidSurface() {
        EntityLeashKnot a;
        EntityLeashKnot entityLeashKnot = a;
        return entityLeashKnot.worldObj.getBlockState(entityLeashKnot.hangingPosition).getBlock() instanceof BlockFence;
    }

    @Override
    public float getEyeHeight() {
        return -0.0625f;
    }
}


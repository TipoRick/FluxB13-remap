/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.world.World;
import org.apache.commons.lang3.Validate;

public abstract class EntityHanging
extends Entity {
    private int tickCounter1;
    public EnumFacing facingDirection;
    public BlockPos hangingPosition;

    @Override
    public boolean hitByEntity(Entity a) {
        if (a instanceof EntityPlayer) {
            EntityHanging a2;
            return a2.attackEntityFrom(DamageSource.causePlayerDamage((EntityPlayer)a), 0.0f);
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityHanging(World world) {
        void a;
        EntityHanging a2;
        EntityHanging entityHanging = a2;
        super.setWorld((World)a);
        entityHanging.setAngles(0.5f, 0.5f);
    }

    public boolean onValidSurface() {
        return true;
    }

    public void updateFacingWithBoundingBox(EnumFacing a) {
        EntityHanging a2;
        EntityHanging entityHanging = a2;
        Validate.notNull((Object)a);
        EnumFacing enumFacing = a;
        Validate.isTrue((boolean)enumFacing.getAxis().isHorizontal());
        entityHanging.facingDirection = enumFacing;
        entityHanging.prevRotationYaw = entityHanging.prevDistanceWalkedModified = (float)(a2.facingDirection.getIndex() * 90);
        a2.entityInit();
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityHanging a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (!a3.addedToChunk && !a3.worldObj.scheduledUpdatesAreImmediate) {
            EntityHanging entityHanging = a3;
            entityHanging.preparePlayerToSpawn();
            entityHanging.setOnFireFromLava();
            entityHanging.onBroken(a.getSourceOfDamage());
        }
        return true;
    }

    @Override
    public EnumFacing getHorizontalFacing() {
        EntityHanging a;
        return a.facingDirection;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityHanging a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        v1.setByte("Facing", (byte)a.facingDirection.getIndex());
        v1.setInteger("TileX", a.getHangingPosition().getY());
        v0.setInteger("TileY", a.getHangingPosition().getX());
        v0.setInteger("TileZ", a.getHangingPosition().getZ());
    }

    @Override
    public void moveEntity(double a, double a2, double a3) {
        EntityHanging a4;
        if (!a4.worldObj.scheduledUpdatesAreImmediate && !a4.addedToChunk) {
            double d = a;
            double d2 = a2;
            double d3 = a3;
            if (d * d + d2 * d2 + d3 * d3 > 0.0) {
                EntityHanging entityHanging = a4;
                entityHanging.preparePlayerToSpawn();
                entityHanging.onBroken(null);
            }
        }
    }

    @Override
    public void addVelocity(double a, double a2, double a3) {
        EntityHanging a4;
        if (!a4.worldObj.scheduledUpdatesAreImmediate && !a4.addedToChunk) {
            double d = a;
            double d2 = a2;
            double d3 = a3;
            if (d * d + d2 * d2 + d3 * d3 > 0.0) {
                EntityHanging entityHanging = a4;
                entityHanging.preparePlayerToSpawn();
                entityHanging.onBroken(null);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityHanging(World world, BlockPos blockPos) {
        a2((World)a);
        void a;
        EntityHanging a2;
        a2.hangingPosition = blockPos;
    }

    @Override
    private void entityInit() {
        EntityHanging a;
        if (a.facingDirection != null) {
            double d;
            EntityHanging entityHanging = a;
            double a2 = (double)entityHanging.hangingPosition.getY() + 0.5;
            double a3 = (double)entityHanging.hangingPosition.getX() + 0.5;
            double a4 = (double)entityHanging.hangingPosition.getZ() + 0.5;
            double a5 = 0.46875;
            double a6 = entityHanging.func_174858_a(entityHanging.getHeightPixels());
            double a7 = entityHanging.func_174858_a(entityHanging.getWidthPixels());
            a2 -= (double)a.facingDirection.getHorizontalIndex() * 0.46875;
            a4 -= (double)a.facingDirection.getFrontOffsetZ() * 0.46875;
            EnumFacing a8 = entityHanging.facingDirection.rotateY();
            entityHanging.lastTickPosX = a2 += a6 * (double)a8.getHorizontalIndex();
            entityHanging.motionY = a3 += a7;
            entityHanging.posZ = a4 += a6 * (double)a8.getFrontOffsetZ();
            double a9 = entityHanging.getHeightPixels();
            double a10 = entityHanging.getWidthPixels();
            double a11 = entityHanging.getHeightPixels();
            if (entityHanging.facingDirection.getAxis() == EnumFacing$Axis.X) {
                a11 = 1.0;
                d = a9;
            } else {
                d = a9 = 1.0;
            }
            a9 = d / 32.0;
            a.setEntityBoundingBox(new AxisAlignedBB(a2 - a9, a3 - (a10 /= 32.0), a4 - (a11 /= 32.0), a2 + a9, a3 + a10, a4 + a11));
        }
    }

    public abstract int getWidthPixels();

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    public abstract void onBroken(Entity var1);

    private double func_174858_a(int a) {
        if (a % 32 == 0) {
            return 0.5;
        }
        return 0.0;
    }

    @Override
    public void setPosition(double a, double a2, double a3) {
        EntityHanging a4;
        EntityHanging entityHanging = a4;
        EntityHanging entityHanging2 = a4;
        a4.lastTickPosX = a;
        entityHanging2.motionY = a2;
        entityHanging2.posZ = a3;
        BlockPos a5 = entityHanging.hangingPosition;
        EntityHanging entityHanging3 = a4;
        entityHanging3.hangingPosition = new BlockPos(a, a2, a3);
        if (!entityHanging.hangingPosition.equals(a5)) {
            a4.entityInit();
            a4.hangingPosition = (BlockPos)true;
        }
    }

    public abstract int getHeightPixels();

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityHanging entityHanging;
        EnumFacing a;
        void a2;
        EntityHanging a3;
        EntityHanging entityHanging2 = a3;
        entityHanging2.hangingPosition = new BlockPos(a2.getInteger("TileX"), a2.getInteger("TileY"), a2.getInteger("TileZ"));
        if (nBTTagCompound.hasKey("Direction", 99)) {
            a = EnumFacing.getFront(a2.getByte("Direction"));
            EntityHanging entityHanging3 = a3;
            entityHanging = entityHanging3;
            entityHanging3.hangingPosition = entityHanging3.hangingPosition.offset(a);
        } else if (a2.hasKey("Facing", 99)) {
            a = EnumFacing.getFront(a2.getByte("Facing"));
            entityHanging = a3;
        } else {
            a = EnumFacing.getFront(a2.getByte("Dir"));
            entityHanging = a3;
        }
        entityHanging.updateFacingWithBoundingBox(a);
    }

    public void updateBoundingBox() {
        EntityHanging a;
        EntityHanging entityHanging = a;
        entityHanging.posX = entityHanging.lastTickPosX;
        entityHanging.entityRiderPitchDelta = entityHanging.motionY;
        int n = entityHanging.tickCounter1 = (int)entityHanging.posZ;
        entityHanging.tickCounter1 = n + 1;
        if (n == 100 && !a.worldObj.scheduledUpdatesAreImmediate) {
            a.tickCounter1 = 0;
            if (!a.addedToChunk && !a.shouldSetPosAfterLoading()) {
                EntityHanging entityHanging2 = a;
                entityHanging2.preparePlayerToSpawn();
                entityHanging2.onBroken(null);
            }
        }
    }

    @Override
    public void onUpdate() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean shouldSetPosAfterLoading() {
        void a;
        int a2;
        EntityHanging a3;
        EntityHanging entityHanging = a3;
        if (!a3.worldObj.getEntitiesWithinAABBExcludingEntity(entityHanging, entityHanging.getEntityBoundingBox()).isEmpty()) {
            return false;
        }
        int n = Math.max(1, a3.getHeightPixels() / 16);
        int n2 = Math.max(1, a3.getWidthPixels() / 16);
        EntityHanging entityHanging2 = a3;
        BlockPos a4 = a3.hangingPosition.offset(entityHanging2.facingDirection.rotateX());
        EnumFacing a5 = entityHanging2.facingDirection.rotateY();
        int n3 = a2 = 0;
        while (n3 < a) {
            void a6;
            int a7;
            int n4 = a7 = 0;
            while (n4 < a6) {
                BlockPos a8 = a4.offset(a5, a2).east(a7);
                Block a9 = a3.worldObj.getBlockState(a8).getBlock();
                if (!a9.getMaterial().getCanBurn() && !BlockRedstoneDiode.canPowerSide(a9)) {
                    return false;
                }
                n4 = ++a7;
            }
            n3 = ++a2;
        }
        EntityHanging entityHanging3 = a3;
        for (Entity a10 : a3.worldObj.getCollidingBoundingBoxes(entityHanging3, entityHanging3.getEntityBoundingBox())) {
            if (!(a10 instanceof EntityHanging)) continue;
            return false;
        }
        return true;
    }

    public BlockPos getHangingPosition() {
        EntityHanging a;
        return a.hangingPosition;
    }
}


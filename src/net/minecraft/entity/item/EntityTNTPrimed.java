/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityTNTPrimed
extends Entity {
    private EntityLivingBase tntPlacedBy;
    public int fuse;

    public EntityLivingBase getTntPlacedBy() {
        EntityTNTPrimed a;
        return a.tntPlacedBy;
    }

    @Override
    public void entityInit() {
        EntityTNTPrimed a;
        EntityTNTPrimed entityTNTPrimed = a;
        entityTNTPrimed.posX = entityTNTPrimed.lastTickPosX;
        entityTNTPrimed.entityRiderPitchDelta = entityTNTPrimed.motionY;
        entityTNTPrimed.entityRiderYawDelta = entityTNTPrimed.posZ;
        entityTNTPrimed.motionZ -= (double)0.04f;
        entityTNTPrimed.setPositionAndUpdate(entityTNTPrimed.posY, a.motionZ, a.prevPosX);
        entityTNTPrimed.posY *= (double)0.98f;
        entityTNTPrimed.motionZ *= (double)0.98f;
        entityTNTPrimed.prevPosX *= (double)0.98f;
        if (entityTNTPrimed.isCollidedHorizontally) {
            EntityTNTPrimed entityTNTPrimed2 = a;
            entityTNTPrimed2.posY *= (double)0.7f;
            entityTNTPrimed2.prevPosX *= (double)0.7f;
            entityTNTPrimed2.motionZ *= -0.5;
        }
        int n = a.fuse;
        a.fuse = n - 1;
        if (n <= 0) {
            EntityTNTPrimed entityTNTPrimed3 = a;
            entityTNTPrimed3.preparePlayerToSpawn();
            if (!entityTNTPrimed3.worldObj.scheduledUpdatesAreImmediate) {
                a.explode();
                return;
            }
        } else {
            a.isInWater();
            a.worldObj.spawnParticle(EnumParticleTypes.SLIME, a.lastTickPosX, a.motionY + 0.5, a.posZ, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public boolean canTriggerWalking() {
        EntityTNTPrimed a;
        if (!a.addedToChunk) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityTNTPrimed(World world, double d, double d2, double d3, EntityLivingBase entityLivingBase) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityTNTPrimed a5;
        EntityTNTPrimed entityTNTPrimed = a5;
        EntityTNTPrimed entityTNTPrimed2 = a5;
        EntityTNTPrimed entityTNTPrimed3 = a5;
        entityTNTPrimed3((World)a4);
        entityTNTPrimed3.setPosition((double)a3, (double)a2, (double)a);
        float a6 = (float)(Math.random() * Math.PI * 2.0);
        entityTNTPrimed2.posY = -((float)Math.sin(a6)) * 0.02f;
        entityTNTPrimed2.motionZ = 0.2f;
        entityTNTPrimed2.prevPosX = -((float)Math.cos(a6)) * 0.02f;
        entityTNTPrimed2.fuse = 80;
        entityTNTPrimed2.posX = a3;
        entityTNTPrimed.entityRiderPitchDelta = a2;
        entityTNTPrimed.entityRiderYawDelta = a;
        entityTNTPrimed.tntPlacedBy = entityLivingBase;
    }

    /*
     * WARNING - void declaration
     */
    public EntityTNTPrimed(World world) {
        super.setWorld((World)a);
        void a;
        EntityTNTPrimed a2;
        a2.noClip = true;
        a2.setAngles(0.98f, 0.98f);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntityTNTPrimed a2;
        a.setByte("Fuse", (byte)a2.fuse);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        a.fuse = a.getByte("Fuse");
    }

    @Override
    public float getEyeHeight() {
        return 0.0f;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    private void explode() {
        EntityTNTPrimed a;
        float a2 = 4.0f;
        EntityTNTPrimed entityTNTPrimed = a;
        EntityTNTPrimed entityTNTPrimed2 = a;
        entityTNTPrimed.worldObj.createExplosion(entityTNTPrimed2, entityTNTPrimed.lastTickPosX, entityTNTPrimed2.motionY + (double)(a.width / 16.0f), a.posZ, a2, true);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityEnderEye
extends Entity {
    private boolean shatterOrDrop;
    private double targetX;
    private double targetY;
    private double targetZ;
    private int despawnTimer;

    @Override
    public void entityInit() {
        EntityEnderEye a;
        EntityEnderEye entityEnderEye = a;
        EntityEnderEye entityEnderEye2 = entityEnderEye;
        entityEnderEye.motionX = entityEnderEye.lastTickPosX;
        entityEnderEye.lastTickPosY = entityEnderEye.motionY;
        entityEnderEye.prevPosZ = entityEnderEye.posZ;
        super.onKillCommand();
        entityEnderEye.lastTickPosX += a.posY;
        entityEnderEye.motionY += a.motionZ;
        entityEnderEye.posZ += a.prevPosX;
        float a2 = MathHelper.sqrt_double(entityEnderEye.posY * a.posY + a.prevPosX * a.prevPosX);
        entityEnderEye.prevDistanceWalkedModified = (float)(MathHelper.abs_max(entityEnderEye.posY, a.prevPosX) * 180.0 / Math.PI);
        entityEnderEye.stepHeight = (float)(MathHelper.abs_max(entityEnderEye.motionZ, a2) * 180.0 / Math.PI);
        while (entityEnderEye2.stepHeight - a.entityCollisionReduction < -180.0f) {
            EntityEnderEye entityEnderEye3 = a;
            entityEnderEye2 = entityEnderEye3;
            entityEnderEye3.entityCollisionReduction -= 360.0f;
        }
        EntityEnderEye entityEnderEye4 = a;
        while (entityEnderEye4.stepHeight - a.entityCollisionReduction >= 180.0f) {
            EntityEnderEye entityEnderEye5 = a;
            entityEnderEye4 = entityEnderEye5;
            entityEnderEye5.entityCollisionReduction += 360.0f;
        }
        EntityEnderEye entityEnderEye6 = a;
        while (entityEnderEye6.prevDistanceWalkedModified - a.prevRotationYaw < -180.0f) {
            EntityEnderEye entityEnderEye7 = a;
            entityEnderEye6 = entityEnderEye7;
            entityEnderEye7.prevRotationYaw -= 360.0f;
        }
        EntityEnderEye entityEnderEye8 = a;
        while (entityEnderEye8.prevDistanceWalkedModified - a.prevRotationYaw >= 180.0f) {
            EntityEnderEye entityEnderEye9 = a;
            entityEnderEye8 = entityEnderEye9;
            entityEnderEye9.prevRotationYaw += 360.0f;
        }
        EntityEnderEye entityEnderEye10 = a;
        EntityEnderEye entityEnderEye11 = a;
        entityEnderEye10.stepHeight = entityEnderEye10.entityCollisionReduction + (entityEnderEye11.stepHeight - a.entityCollisionReduction) * 0.2f;
        EntityEnderEye entityEnderEye12 = a;
        entityEnderEye10.prevDistanceWalkedModified = entityEnderEye11.prevRotationYaw + (entityEnderEye12.prevDistanceWalkedModified - entityEnderEye12.prevRotationYaw) * 0.2f;
        if (!entityEnderEye10.worldObj.scheduledUpdatesAreImmediate) {
            EntityEnderEye entityEnderEye13 = a;
            double a3 = a.targetZ - entityEnderEye13.lastTickPosX;
            double a4 = entityEnderEye13.targetX - a.posZ;
            double d = a3;
            double d2 = a4;
            float a5 = (float)Math.sqrt(d * d + d2 * d2);
            float a6 = (float)MathHelper.abs_max(a4, a3);
            double a7 = (double)a2 + (double)(a5 - a2) * 0.0025;
            if (a5 < 1.0f) {
                a7 *= 0.8;
                a.motionZ *= 0.8;
            }
            EntityEnderEye entityEnderEye14 = a;
            entityEnderEye14.posY = Math.cos(a6) * a7;
            entityEnderEye14.prevPosX = Math.sin(a6) * a7;
            EntityEnderEye entityEnderEye15 = a;
            entityEnderEye15.motionZ = a.motionY < a.targetY ? (entityEnderEye15.motionZ += (1.0 - a.motionZ) * (double)0.015f) : (entityEnderEye15.motionZ += (-1.0 - a.motionZ) * (double)0.015f);
        }
        float a8 = 0.25f;
        if (a.canBeCollidedWith()) {
            int a9;
            int n = a9 = 0;
            while (true) {
                if (n < 4) {
                    a.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.lastTickPosX - a.posY * (double)a8, a.motionY - a.motionZ * (double)a8, a.posZ - a.prevPosX * (double)a8, a.posY, a.motionZ, a.prevPosX, new int[0]);
                    n = ++a9;
                    continue;
                }
                break;
            }
        } else {
            a.worldObj.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, a.lastTickPosX - a.posY * (double)a8 + a.rand.nextDouble() * 0.6 - 0.3, a.motionY - a.motionZ * (double)a8 - 0.5, a.posZ - a.prevPosX * (double)a8 + a.rand.nextDouble() * 0.6 - 0.3, a.posY, a.motionZ, a.prevPosX, new int[0]);
        }
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            EntityEnderEye entityEnderEye16 = a;
            EntityEnderEye entityEnderEye17 = a;
            entityEnderEye17.setPosition(entityEnderEye16.lastTickPosX, entityEnderEye17.motionY, a.posZ);
            ++entityEnderEye16.despawnTimer;
            if (entityEnderEye16.despawnTimer > 80 && !a.worldObj.scheduledUpdatesAreImmediate) {
                EntityEnderEye entityEnderEye18 = a;
                entityEnderEye18.preparePlayerToSpawn();
                EntityEnderEye entityEnderEye19 = a;
                if (entityEnderEye18.shatterOrDrop) {
                    ItemStack itemStack;
                    World world = entityEnderEye19.worldObj;
                    EntityEnderEye entityEnderEye20 = a;
                    double d = entityEnderEye20.lastTickPosX;
                    double d3 = a.motionY;
                    double d4 = a.posZ;
                    itemStack.setItem(Items.clay_ball);
                    world.spawnEntityInWorld(new EntityItem(entityEnderEye20.worldObj, d, d3, d4, itemStack));
                    return;
                }
                entityEnderEye19.worldObj.playAuxSFX(2003, new BlockPos(a), 0);
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        EntityEnderEye a2;
        double a3 = a2.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(a3)) {
            a3 = 4.0;
        }
        double d = a3 *= 64.0;
        if (a < d * d) {
            return true;
        }
        return false;
    }

    public void moveTowards(BlockPos a) {
        EntityEnderEye entityEnderEye;
        float f;
        EntityEnderEye a2;
        BlockPos blockPos = a;
        double a3 = blockPos.getY();
        int a4 = blockPos.getX();
        double a5 = blockPos.getZ();
        double a6 = a3 - a2.lastTickPosX;
        double a7 = a5 - a2.posZ;
        double d = a6;
        double d2 = a7;
        float a8 = MathHelper.sqrt_double(d * d + d2 * d2);
        if (f > 12.0f) {
            EntityEnderEye entityEnderEye2 = a2;
            entityEnderEye = entityEnderEye2;
            entityEnderEye2.targetZ = entityEnderEye2.lastTickPosX + a6 / (double)a8 * 12.0;
            entityEnderEye2.targetX = entityEnderEye2.posZ + a7 / (double)a8 * 12.0;
            entityEnderEye2.targetY = entityEnderEye2.motionY + 8.0;
        } else {
            entityEnderEye = a2;
            EntityEnderEye entityEnderEye3 = a2;
            a2.targetZ = a3;
            entityEnderEye3.targetY = a4;
            entityEnderEye3.targetX = a5;
        }
        entityEnderEye.despawnTimer = 0;
        a2.shatterOrDrop = a2.rand.nextInt(5) > 0;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    /*
     * WARNING - void declaration
     */
    public EntityEnderEye(World world) {
        void a;
        EntityEnderEye a2;
        EntityEnderEye entityEnderEye = a2;
        super.setWorld((World)a);
        entityEnderEye.setAngles(0.25f, 0.25f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setVelocity(double d, double d2, double d3) {
        EntityEnderEye a;
        void a2;
        void a3;
        a.posY = a3;
        a.motionZ = a2;
        a.prevPosX = d3;
        if (a.entityCollisionReduction == 0.0f && a.prevRotationYaw == 0.0f) {
            void a4;
            void v0 = a3;
            void v1 = a4;
            float a5 = MathHelper.sqrt_double((double)(v0 * v0 + v1 * v1));
            EntityEnderEye entityEnderEye = a;
            entityEnderEye.prevRotationYaw = entityEnderEye.prevDistanceWalkedModified = (float)(MathHelper.abs_max((double)a3, (double)a4) * 180.0 / Math.PI);
            EntityEnderEye entityEnderEye2 = a;
            entityEnderEye2.entityCollisionReduction = entityEnderEye2.stepHeight = (float)(MathHelper.abs_max((double)a2, a5) * 180.0 / Math.PI);
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public float getBrightness(float a) {
        return 1.0f;
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityEnderEye(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        EntityEnderEye a4;
        EntityEnderEye entityEnderEye = a4;
        super.setWorld((World)a3);
        a4.despawnTimer = 0;
        entityEnderEye.setAngles(0.25f, 0.25f);
        entityEnderEye.setPosition(d, (double)a2, (double)a);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
    }
}


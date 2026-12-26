/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFireworkRocket
extends Entity {
    private int fireworkAge;
    private int lifetime;

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    @Override
    public void entityInit() {
        EntityFireworkRocket a;
        EntityFireworkRocket entityFireworkRocket = a;
        EntityFireworkRocket entityFireworkRocket2 = entityFireworkRocket;
        entityFireworkRocket.motionX = entityFireworkRocket.lastTickPosX;
        entityFireworkRocket.lastTickPosY = entityFireworkRocket.motionY;
        entityFireworkRocket.prevPosZ = entityFireworkRocket.posZ;
        super.onKillCommand();
        entityFireworkRocket.posY *= 1.15;
        entityFireworkRocket.prevPosX *= 1.15;
        entityFireworkRocket.motionZ += 0.04;
        entityFireworkRocket.setPositionAndUpdate(entityFireworkRocket.posY, a.motionZ, a.prevPosX);
        float a2 = MathHelper.sqrt_double(entityFireworkRocket.posY * a.posY + a.prevPosX * a.prevPosX);
        entityFireworkRocket.prevDistanceWalkedModified = (float)(MathHelper.abs_max(entityFireworkRocket.posY, a.prevPosX) * 180.0 / Math.PI);
        entityFireworkRocket.stepHeight = (float)(MathHelper.abs_max(entityFireworkRocket.motionZ, a2) * 180.0 / Math.PI);
        while (entityFireworkRocket2.stepHeight - a.entityCollisionReduction < -180.0f) {
            EntityFireworkRocket entityFireworkRocket3 = a;
            entityFireworkRocket2 = entityFireworkRocket3;
            entityFireworkRocket3.entityCollisionReduction -= 360.0f;
        }
        EntityFireworkRocket entityFireworkRocket4 = a;
        while (entityFireworkRocket4.stepHeight - a.entityCollisionReduction >= 180.0f) {
            EntityFireworkRocket entityFireworkRocket5 = a;
            entityFireworkRocket4 = entityFireworkRocket5;
            entityFireworkRocket5.entityCollisionReduction += 360.0f;
        }
        EntityFireworkRocket entityFireworkRocket6 = a;
        while (entityFireworkRocket6.prevDistanceWalkedModified - a.prevRotationYaw < -180.0f) {
            EntityFireworkRocket entityFireworkRocket7 = a;
            entityFireworkRocket6 = entityFireworkRocket7;
            entityFireworkRocket7.prevRotationYaw -= 360.0f;
        }
        EntityFireworkRocket entityFireworkRocket8 = a;
        while (entityFireworkRocket8.prevDistanceWalkedModified - a.prevRotationYaw >= 180.0f) {
            EntityFireworkRocket entityFireworkRocket9 = a;
            entityFireworkRocket8 = entityFireworkRocket9;
            entityFireworkRocket9.prevRotationYaw += 360.0f;
        }
        EntityFireworkRocket entityFireworkRocket10 = a;
        EntityFireworkRocket entityFireworkRocket11 = a;
        entityFireworkRocket10.stepHeight = entityFireworkRocket10.entityCollisionReduction + (entityFireworkRocket11.stepHeight - a.entityCollisionReduction) * 0.2f;
        EntityFireworkRocket entityFireworkRocket12 = a;
        entityFireworkRocket10.prevDistanceWalkedModified = entityFireworkRocket11.prevRotationYaw + (entityFireworkRocket12.prevDistanceWalkedModified - entityFireworkRocket12.prevRotationYaw) * 0.2f;
        if (entityFireworkRocket10.fireworkAge == 0 && !a.isSprinting()) {
            a.worldObj.playSoundAtEntity(a, "fireworks.launch", 3.0f, 1.0f);
        }
        EntityFireworkRocket entityFireworkRocket13 = a;
        ++entityFireworkRocket13.fireworkAge;
        if (entityFireworkRocket13.worldObj.scheduledUpdatesAreImmediate) {
            if (a.fireworkAge % 2 < 2) {
                a.worldObj.spawnParticle(EnumParticleTypes.WATER_BUBBLE, a.lastTickPosX, a.motionY - 0.3, a.posZ, a.rand.nextGaussian() * 0.05, -a.motionZ * 0.5, a.rand.nextGaussian() * 0.05, new int[0]);
            }
        }
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            EntityFireworkRocket entityFireworkRocket14 = a;
            if (entityFireworkRocket14.fireworkAge > entityFireworkRocket14.lifetime) {
                EntityFireworkRocket entityFireworkRocket15 = a;
                a.worldObj.setEntityState(entityFireworkRocket15, (byte)17);
                entityFireworkRocket15.preparePlayerToSpawn();
            }
        }
    }

    @Override
    public void onUpdate() {
        EntityFireworkRocket a;
        a.dataWatcher.addObjectByDataType(8, 5);
    }

    @Override
    public float getBrightness(float a) {
        EntityFireworkRocket a2;
        return super.getBrightness(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityFireworkRocket a;
        void a2;
        void v0 = a2;
        v0.setInteger("Life", a.fireworkAge);
        EntityFireworkRocket entityFireworkRocket = a;
        v0.setInteger("LifeTime", entityFireworkRocket.lifetime);
        ItemStack a3 = entityFireworkRocket.dataWatcher.getWatchableObjectItemStack(8);
        if (a3 != null) {
            NBTTagCompound a4 = new NBTTagCompound();
            a3.writeToNBT(a4);
            a2.setTag("FireworksItem", a4);
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityFireworkRocket(World world) {
        void a;
        EntityFireworkRocket a2;
        EntityFireworkRocket entityFireworkRocket = a2;
        super.setWorld((World)a);
        entityFireworkRocket.setAngles(0.25f, 0.25f);
    }

    @Override
    public int getBrightnessForRender(float a) {
        EntityFireworkRocket a2;
        return super.getBrightnessForRender(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setVelocity(double d, double d2, double d3) {
        EntityFireworkRocket a;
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
            EntityFireworkRocket entityFireworkRocket = a;
            entityFireworkRocket.prevRotationYaw = entityFireworkRocket.prevDistanceWalkedModified = (float)(MathHelper.abs_max((double)a3, (double)a4) * 180.0 / Math.PI);
            EntityFireworkRocket entityFireworkRocket2 = a;
            entityFireworkRocket2.entityCollisionReduction = entityFireworkRocket2.stepHeight = (float)(MathHelper.abs_max((double)a2, a5) * 180.0 / Math.PI);
        }
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        if (a < 4096.0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        ItemStack a;
        void a2;
        void v0 = a2;
        a4.fireworkAge = a2.getInteger("Life");
        a4.lifetime = v0.getInteger("LifeTime");
        NBTTagCompound a3 = v0.getCompoundTag("FireworksItem");
        if (a3 != null && (a = ItemStack.loadItemStackFromNBT(a3)) != null) {
            EntityFireworkRocket a4;
            a4.dataWatcher.addObject(8, a);
        }
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityFireworkRocket a2;
        if (a == 17 && a2.worldObj.scheduledUpdatesAreImmediate) {
            ItemStack a3 = a2.dataWatcher.getWatchableObjectItemStack(8);
            NBTTagCompound a4 = null;
            if (a3 != null && a3.isItemEnchantable()) {
                a4 = a3.getTagCompound().getCompoundTag("Fireworks");
            }
            EntityFireworkRocket entityFireworkRocket = a2;
            entityFireworkRocket.worldObj.makeFireworks(entityFireworkRocket.lastTickPosX, a2.motionY, a2.posZ, a2.posY, a2.motionZ, a2.prevPosX, a4);
        }
        super.handleStatusUpdate(a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityFireworkRocket(World world, double d, double d2, double d3, ItemStack itemStack) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityFireworkRocket a6;
        EntityFireworkRocket entityFireworkRocket = a6;
        super.setWorld((World)a5);
        a6.fireworkAge = 0;
        entityFireworkRocket.setAngles(0.25f, 0.25f);
        entityFireworkRocket.setPosition((double)a4, (double)a3, (double)a2);
        int a7 = 1;
        if (itemStack != null && a.isItemEnchantable()) {
            void v1 = a;
            a6.dataWatcher.addObject(8, v1);
            NBTTagCompound a8 = v1.getTagCompound().getCompoundTag("Fireworks");
            if (a8 != null) {
                a7 += a8.getByte("Flight");
            }
        }
        EntityFireworkRocket entityFireworkRocket2 = a6;
        EntityFireworkRocket entityFireworkRocket3 = a6;
        entityFireworkRocket3.posY = entityFireworkRocket3.rand.nextGaussian() * 0.001;
        entityFireworkRocket2.prevPosX = entityFireworkRocket3.rand.nextGaussian() * 0.001;
        entityFireworkRocket2.motionZ = 0.05;
        a6.lifetime = 10 * a7 + a6.rand.nextInt(6) + a6.rand.nextInt(7);
    }
}


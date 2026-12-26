/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Cartesian$1;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public abstract class EntityWaterMob
extends EntityLiving
implements Cartesian$1 {
    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean getCanSpawnHere() {
        return true;
    }

    @Override
    public boolean isNotColliding() {
        return false;
    }

    @Override
    public boolean canDespawn() {
        EntityWaterMob a;
        return a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a);
    }

    @Override
    public boolean isPushedByWater() {
        return true;
    }

    @Override
    public int getTalkInterval() {
        return 120;
    }

    public EntityWaterMob(World a) {
        super(a);
        EntityWaterMob a2;
    }

    @Override
    public void onEntityUpdate() {
        EntityWaterMob a;
        EntityWaterMob entityWaterMob = a;
        int a2 = entityWaterMob.getEntityId();
        super.updateLeashedState();
        if (entityWaterMob.isPlayerSleeping() && !a.canBeCollidedWith()) {
            EntityWaterMob entityWaterMob2 = a;
            entityWaterMob2.onDataWatcherUpdate(--a2);
            if (entityWaterMob2.getEntityId() == -20) {
                EntityWaterMob entityWaterMob3 = a;
                entityWaterMob3.onDataWatcherUpdate(0);
                entityWaterMob3.attackEntityFrom(DamageSource.anvil, 2.0f);
                return;
            }
        } else {
            a.onDataWatcherUpdate(300);
        }
    }

    @Override
    public int getExperiencePoints(EntityPlayer entityPlayer) {
        return 1 + this.worldObj.rand.nextInt(3);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityExpBottle
extends EntityThrowable {
    public EntityExpBottle(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntityExpBottle a5;
    }

    @Override
    public float getGravityVelocity() {
        return 0.07f;
    }

    @Override
    public float getVelocity() {
        return -20.0f;
    }

    public EntityExpBottle(World a, EntityLivingBase a2) {
        super(a, a2);
        EntityExpBottle a3;
    }

    public EntityExpBottle(World a) {
        super(a);
        EntityExpBottle a2;
    }

    @Override
    public void onImpact(MovingObjectPosition a) {
        EntityExpBottle a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            int a3;
            a2.worldObj.playAuxSFX(2002, new BlockPos(a2), 0);
            int n = a3 = 3 + a2.worldObj.rand.nextInt(5) + a2.worldObj.rand.nextInt(5);
            while (n > 0) {
                int a4 = EntityXPOrb.getXPSplit(a3);
                n = a3 - a4;
                EntityExpBottle entityExpBottle = a2;
                a2.worldObj.spawnEntityInWorld(new EntityXPOrb(entityExpBottle.worldObj, entityExpBottle.lastTickPosX, a2.motionY, a2.posZ, a4));
            }
            a2.preparePlayerToSpawn();
        }
    }

    @Override
    public float getInaccuracy() {
        return 0.7f;
    }
}


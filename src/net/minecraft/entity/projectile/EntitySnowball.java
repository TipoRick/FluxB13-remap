/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntitySnowball
extends EntityThrowable {
    @Override
    public void onImpact(MovingObjectPosition a) {
        EntitySnowball a2;
        int a3;
        if (a.entityHit != null) {
            a3 = 0;
            if (a.entityHit instanceof EntityBlaze) {
                a3 = 3;
            }
            EntitySnowball entitySnowball = a2;
            a.entityHit.attackEntityFrom(DamageSource.causeIndirectMagicDamage(entitySnowball, entitySnowball.getThrower()), a3);
        }
        int n = a3 = 0;
        while (true) {
            if (n >= 8) break;
            a2.worldObj.spawnParticle(EnumParticleTypes.FLAME, a2.lastTickPosX, a2.motionY, a2.posZ, 0.0, 0.0, 0.0, new int[0]);
            n = ++a3;
        }
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            a2.preparePlayerToSpawn();
        }
    }

    public EntitySnowball(World a) {
        super(a);
        EntitySnowball a2;
    }

    public EntitySnowball(World a, EntityLivingBase a2) {
        super(a, a2);
        EntitySnowball a3;
    }

    public EntitySnowball(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntitySnowball a5;
    }
}


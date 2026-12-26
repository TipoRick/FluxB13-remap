/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityEgg
extends EntityThrowable {
    public EntityEgg(World a, EntityLivingBase a2) {
        super(a, a2);
        EntityEgg a3;
    }

    public EntityEgg(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntityEgg a5;
    }

    public EntityEgg(World a) {
        super(a);
        EntityEgg a2;
    }

    @Override
    public void onImpact(MovingObjectPosition a) {
        int a2;
        EntityEgg a3;
        if (a.entityHit != null) {
            EntityEgg entityEgg = a3;
            a.entityHit.attackEntityFrom(DamageSource.causeIndirectMagicDamage(entityEgg, entityEgg.getThrower()), 0.0f);
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate) {
            if (a3.rand.nextInt(8) == 0) {
                int a4;
                int a5 = 1;
                if (a3.rand.nextInt(32) == 0) {
                    a5 = 4;
                }
                int n = a4 = 0;
                while (n < a5) {
                    EntityChicken a6 = new EntityChicken(a3.worldObj);
                    EntityEgg entityEgg = a3;
                    a6.setGrowingAge(-24000);
                    a6.setLocationAndAngles(entityEgg.lastTickPosX, a3.motionY, a3.posZ, a3.prevDistanceWalkedModified, 0.0f);
                    entityEgg.worldObj.spawnEntityInWorld(a6);
                    n = ++a4;
                }
            }
        }
        double a7 = 0.08;
        int n = a2 = 0;
        while (true) {
            if (n >= 8) break;
            int[] nArray = new int[1];
            nArray[0] = Item.getIdFromItem(Items.experience_bottle);
            a3.worldObj.spawnParticle(EnumParticleTypes.WATER_WAKE, a3.lastTickPosX, a3.motionY, a3.posZ, ((double)a3.rand.nextFloat() - 0.5) * 0.08, ((double)a3.rand.nextFloat() - 0.5) * 0.08, ((double)a3.rand.nextFloat() - 0.5) * 0.08, nArray);
            n = ++a2;
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate) {
            a3.preparePlayerToSpawn();
        }
    }
}


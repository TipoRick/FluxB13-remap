/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntitySmallFireball
extends EntityFireball {
    /*
     * WARNING - void declaration
     */
    public EntitySmallFireball(World world) {
        void a;
        EntitySmallFireball a2;
        EntitySmallFireball entitySmallFireball = a2;
        super((World)a);
        entitySmallFireball.setAngles(0.3125f, 0.3125f);
    }

    /*
     * WARNING - void declaration
     */
    public EntitySmallFireball(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntitySmallFireball a8;
        EntitySmallFireball entitySmallFireball = a8;
        super((World)a7, (double)a6, (double)a5, (double)a4, (double)a3, (double)a2, (double)a);
        entitySmallFireball.setAngles(0.3125f, 0.3125f);
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public void onImpact(MovingObjectPosition a) {
        EntitySmallFireball a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            if (a.entityHit != null) {
                EntitySmallFireball entitySmallFireball = a2;
                boolean a3 = a.entityHit.attackEntityFrom(DamageSource.causeFireballDamage(entitySmallFireball, entitySmallFireball.shootingEntity), 5.0f);
                if (a3) {
                    EntitySmallFireball entitySmallFireball2 = a2;
                    MovingObjectPosition movingObjectPosition = a;
                    entitySmallFireball2.applyEnchantments(entitySmallFireball2.shootingEntity, movingObjectPosition.entityHit);
                    if (!movingObjectPosition.entityHit.hasCustomName()) {
                        a.entityHit.travelToDimension(5);
                    }
                }
            } else {
                BlockPos a4;
                boolean a5 = true;
                if (a2.shootingEntity != null && a2.shootingEntity instanceof EntityLiving) {
                    a5 = a2.worldObj.getGameRules().getBoolean("mobGriefing");
                }
                if (a5 && a2.worldObj.isBlockFullCube(a4 = a.getBlockPos().offset(a.sideHit))) {
                    a2.worldObj.setBlockState(a4, Blocks.fire.getDefaultState());
                }
            }
            a2.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntitySmallFireball(World world, EntityLivingBase entityLivingBase, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntitySmallFireball a6;
        EntitySmallFireball entitySmallFireball = a6;
        super((World)a5, (EntityLivingBase)a4, (double)a3, (double)a2, (double)a);
        entitySmallFireball.setAngles(0.3125f, 0.3125f);
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        return false;
    }
}


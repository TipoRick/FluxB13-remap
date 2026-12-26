/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.CombatTracker;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityEnderPearl
extends EntityThrowable {
    private EntityLivingBase field_181555_c;

    @Override
    public void onUpdate() {
        EntityEnderPearl a;
        EntityLivingBase a2 = a.getThrower();
        if (a2 != null && a2 instanceof EntityPlayer && !a2.isPlayerSleeping()) {
            a.preparePlayerToSpawn();
            return;
        }
        super.onUpdate();
    }

    /*
     * WARNING - void declaration
     */
    public EntityEnderPearl(World world, EntityLivingBase entityLivingBase) {
        super((World)a2, (EntityLivingBase)a);
        void a;
        void a2;
        EntityEnderPearl a3;
        a3.field_181555_c = entityLivingBase;
    }

    public EntityEnderPearl(World a) {
        super(a);
        EntityEnderPearl a2;
    }

    public EntityEnderPearl(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntityEnderPearl a5;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onImpact(MovingObjectPosition a) {
        int a2;
        EntityEnderPearl a3;
        EntityLivingBase a4 = a3.getThrower();
        if (a.entityHit != null) {
            if (a.entityHit == a3.field_181555_c) {
                return;
            }
            a.entityHit.attackEntityFrom(DamageSource.causeIndirectMagicDamage(a3, a4), 0.0f);
        }
        int n = a2 = 0;
        while (true) {
            if (n >= 32) break;
            a3.worldObj.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, a3.lastTickPosX, a3.motionY + a3.rand.nextDouble() * 2.0, a3.posZ, a3.rand.nextGaussian(), 0.0, a3.rand.nextGaussian(), new int[0]);
            n = ++a2;
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate) {
            if (a4 instanceof EntityPlayerMP) {
                EntityPlayerMP a5 = (EntityPlayerMP)a4;
                if (a5.playerNetServerHandler.getNetworkManager().getIsencrypted() && a5.worldObj == a3.worldObj && !a5.canTriggerWalking()) {
                    if (a3.rand.nextFloat() < 0.05f && a3.worldObj.getGameRules().getBoolean("doMobSpawning")) {
                        void a6;
                        EntityEndermite entityEndermite = new EntityEndermite(a3.worldObj);
                        void v1 = a6;
                        v1.setSpawnedByPlayer(true);
                        EntityLivingBase entityLivingBase = a4;
                        v1.setLocationAndAngles(a4.movedDistance, (double)a4.entityLivingToAttack, a4.limbSwingAmount, entityLivingBase.prevDistanceWalkedModified, (float)entityLivingBase.isJumping);
                        a3.worldObj.spawnEntityInWorld((Entity)a6);
                    }
                    if (a4.isPushedByWater()) {
                        a4.collideWithEntity(null);
                    }
                    a4.setVelocity(a3.lastTickPosX, a3.motionY, a3.posZ);
                    a4._combatTracker = (CombatTracker)0.0f;
                    a4.attackEntityFrom(DamageSource.lava, 5.0f);
                }
            } else if (a4 != null) {
                a4.setVelocity(a3.lastTickPosX, a3.motionY, a3.posZ);
                a4._combatTracker = (CombatTracker)0.0f;
            }
            a3.preparePlayerToSpawn();
        }
    }
}


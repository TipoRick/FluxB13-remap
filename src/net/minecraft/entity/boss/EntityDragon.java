/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.entity.boss;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityDragon
extends EntityLiving
implements IBossDisplayData,
IEntityMultiPart,
IMob {
    public double targetX;
    public EntityDragonPart dragonPartHead;
    public EntityDragonPart dragonPartBody;
    public int ringBufferIndex;
    public EntityDragonPart dragonPartTail1;
    public double targetY;
    public double[][] ringBuffer = new double[64][3];
    public float prevAnimTime;
    public EntityEnderCrystal healingEnderCrystal;
    public boolean forceNewTarget;
    public EntityDragonPart dragonPartTail2;
    public double targetZ;
    public EntityDragonPart[] dragonPartArray;
    public EntityDragonPart dragonPartTail3;
    public EntityDragonPart dragonPartWing1;
    public boolean slowed;
    public float animTime;
    public EntityDragonPart dragonPartWing2;
    public int deathTicks;
    private Entity target;

    private boolean destroyBlocksInAABB(AxisAlignedBB a) {
        EntityDragon a2;
        int a3;
        AxisAlignedBB axisAlignedBB = a;
        int a4 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a6 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a7 = MathHelper.floor_double(axisAlignedBB.minX);
        int a8 = MathHelper.floor_double(axisAlignedBB.minY);
        int a9 = MathHelper.floor_double(axisAlignedBB.maxY);
        boolean a10 = false;
        boolean a11 = false;
        int n = a3 = a4;
        while (n <= a7) {
            int n2 = a5;
            while (n2 <= a8) {
                int a12;
                int n3 = a6;
                while (n3 <= a9) {
                    int a13;
                    BlockPos a14 = new BlockPos(a3, a12, a13);
                    Block a15 = a2.worldObj.getBlockState(a14).getBlock();
                    if (a15.getMaterial() != Material.clay) {
                        if (a15 != Blocks.cake && a15 != Blocks.crafting_table && a15 != Blocks.nether_wart && a15 != Blocks.wooden_button && a15 != Blocks.glass_pane && a2.worldObj.getGameRules().getBoolean("mobGriefing")) {
                            a11 = a2.worldObj.canLightningStrike(a14) || a11;
                        } else {
                            a10 = true;
                        }
                    }
                    n3 = ++a13;
                }
                n2 = ++a12;
            }
            n = ++a3;
        }
        if (a11) {
            AxisAlignedBB axisAlignedBB2 = a;
            double a16 = axisAlignedBB2.maxZ + (a.minX - a.maxZ) * (double)((Random)((Object)a2.healingEnderCrystal)).nextFloat();
            AxisAlignedBB axisAlignedBB3 = a;
            double a17 = axisAlignedBB2.minZ + (axisAlignedBB3.minY - a.minZ) * (double)((Random)((Object)a2.healingEnderCrystal)).nextFloat();
            double a18 = axisAlignedBB3.maxX + (a.maxY - a.maxX) * (double)((Random)((Object)a2.healingEnderCrystal)).nextFloat();
            a2.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, a16, a17, a18, 0.0, 0.0, 0.0, new int[0]);
        }
        return a10;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    private void applyEntityAttributes() {
        if (a.healingEnderCrystal == null) ** GOTO lbl13
        if (a.healingEnderCrystal.addedToChunk) {
            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                v0 = a;
                v0.attackEntityFromPart(v0.dragonPartHead, DamageSource.setExplosionSource(null), 10.0f);
            }
            v1 = a;
            a.healingEnderCrystal = null;
        } else {
            if (a.chunkCoordY % 10 == 0 && a.getMaxHealth() < a.getHealth()) {
                v2 = a;
                v2.setAbsorptionAmount(v2.getMaxHealth() + 1.0f);
            }
lbl13:
            // 4 sources

            v1 = a;
        }
        if (v1.healingEnderCrystal.nextInt(10) == 0) {
            a = 32.0f;
            a = a.worldObj.getEntitiesWithinAABB(EntityEnderCrystal.class, a.getEntityBoundingBox().offset(a, a, a));
            a = null;
            a = 1.7976931348623157E308;
            for (EntityEnderCrystal a : a) {
                a = a.getDistanceSqToEntity(a);
                if (!(v3 < a)) continue;
                a = a;
                a = a;
            }
            a.healingEnderCrystal = a;
        }
    }

    @Override
    public boolean attackEntityFromPart(EntityDragonPart a, DamageSource a2, float a3) {
        EntityDragon a4;
        if (a != a4.dragonPartHead) {
            a3 = a3 / 4.0f + 1.0f;
        }
        EntityDragon entityDragon = a4;
        float a5 = entityDragon.prevDistanceWalkedModified * (float)Math.PI / 180.0f;
        float a6 = MathHelper.cos(a5);
        float a7 = MathHelper.sqrt_float(a5);
        a4.targetX = entityDragon.bodyHelper + (double)(a6 * 5.0f) + (double)((((Random)((Object)a4.healingEnderCrystal)).nextFloat() - 0.5f) * 2.0f);
        entityDragon.targetY = entityDragon.entityLivingToAttack + (double)(((Random)((Object)a4.healingEnderCrystal)).nextFloat() * 3.0f) + 1.0;
        entityDragon.targetZ = entityDragon.limbSwingAmount - (double)(a7 * 5.0f) + (double)((((Random)((Object)a4.healingEnderCrystal)).nextFloat() - 0.5f) * 2.0f);
        entityDragon.target = null;
        if (a2.getSourceOfDamage() instanceof EntityPlayer || a2.canHarmInCreative()) {
            a4.attackEntityFrom(a2, a3);
        }
        return true;
    }

    @Override
    public World getWorld() {
        EntityDragon a;
        return a.worldObj;
    }

    @Override
    public String getLivingSound() {
        return "mob.enderdragon.hit";
    }

    @Override
    public float getSoundVolume() {
        return 5.0f;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityDragon a3;
        return super.attackEntityFrom(a, a2);
    }

    @Override
    private void entityInit() {
        boolean bl;
        boolean a;
        EntityDragon a2;
        a2.slowed = false;
        ArrayList a3 = Lists.newArrayList((Iterable)a2.worldObj.unloadedEntityList);
        Iterator a4 = a3.iterator();
        block0: while (true) {
            Iterator iterator = a4;
            while (iterator.hasNext()) {
                if (!((EntityPlayer)a4.next()).isUser()) continue block0;
                Iterator iterator2 = a4;
                iterator = iterator2;
                iterator2.remove();
            }
            break;
        }
        if (((Random)((Object)a2.healingEnderCrystal)).nextInt(2) == 0 && !a3.isEmpty()) {
            a2.target = (Entity)a3.get(((Random)((Object)a2.healingEnderCrystal)).nextInt(a3.size()));
            return;
        }
        do {
            EntityDragon entityDragon = a2;
            EntityDragon entityDragon2 = a2;
            a2.targetX = 0.0;
            entityDragon2.targetY = 70.0f + ((Random)((Object)a2.healingEnderCrystal)).nextFloat() * 50.0f;
            entityDragon2.targetZ = 0.0;
            entityDragon.targetX += (double)(((Random)((Object)a2.healingEnderCrystal)).nextFloat() * 120.0f - 60.0f);
            entityDragon.targetZ += (double)(((Random)((Object)a2.healingEnderCrystal)).nextFloat() * 120.0f - 60.0f);
            double a5 = entityDragon.bodyHelper - a2.targetX;
            double a6 = entityDragon.entityLivingToAttack - a2.targetY;
            double a7 = entityDragon.limbSwingAmount - a2.targetZ;
            double d = a5;
            double d2 = a6;
            double d3 = a7;
            if (d * d + d2 * d2 + d3 * d3 > 100.0) {
                bl = true;
                continue;
            }
            bl = false;
        } while (!(a = bl));
        a2.target = null;
    }

    @Override
    public String getHurtSound() {
        return "mob.enderdragon.growl";
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    public double[] getMovementOffsets(int a, float a2) {
        EntityDragon a3;
        if (a3.getMaxHealth() <= 0.0f) {
            a2 = 0.0f;
        }
        a2 = 1.0f - a2;
        EntityDragon entityDragon = a3;
        int a4 = entityDragon.ringBufferIndex - a * 1 & 0x3F;
        int a5 = entityDragon.ringBufferIndex - a * 1 - 1 & 0x3F;
        double[] a6 = new double[3];
        double a7 = entityDragon.ringBuffer[a4][0];
        double a8 = MathHelper.func_181161_i(entityDragon.ringBuffer[a5][0] - a7);
        a6[0] = a7 + a8 * (double)a2;
        a7 = entityDragon.ringBuffer[a4][1];
        a8 = entityDragon.ringBuffer[a5][1] - a7;
        double[] dArray = a6;
        dArray[1] = a7 + a8 * (double)a2;
        a6[2] = a3.ringBuffer[a4][2] + (a3.ringBuffer[a5][2] - a3.ringBuffer[a4][2]) * (double)a2;
        return dArray;
    }

    @Override
    public void onLivingUpdate() {
        EntityDragon a;
        super.spawnExplosionParticle();
    }

    public void updateDragonEnderCrystal() {
    }

    public void setNewTarget() {
        int a;
        float a2;
        float a3;
        EntityDragon a4;
        block27: {
            EntityDragon entityDragon;
            block26: {
                double d;
                float f;
                double d2;
                EntityDragon entityDragon2;
                double a5;
                double a6;
                double a7;
                double a8;
                block25: {
                    EntityDragon entityDragon3;
                    float a9;
                    float a10;
                    if (a4.worldObj.scheduledUpdatesAreImmediate) {
                        float f2;
                        EntityDragon entityDragon4 = a4;
                        a10 = MathHelper.sqrt_float(entityDragon4.animTime * (float)Math.PI * 2.0f);
                        a9 = MathHelper.sqrt_float(entityDragon4.prevAnimTime * (float)Math.PI * 2.0f);
                        if (f2 <= -0.3f && a10 >= -0.3f && !a4.isSprinting()) {
                            EntityDragon entityDragon5 = a4;
                            entityDragon5.worldObj.playSound(entityDragon5.bodyHelper, a4.entityLivingToAttack, a4.limbSwingAmount, "mob.enderdragon.wings", 5.0f, 0.8f + ((Random)((Object)a4.healingEnderCrystal)).nextFloat() * 0.3f, false);
                        }
                    }
                    EntityDragon entityDragon6 = a4;
                    entityDragon6.prevAnimTime = entityDragon6.animTime;
                    if (entityDragon6.getMaxHealth() <= 0.0f) {
                        EntityDragon entityDragon7 = a4;
                        a10 = (((Random)((Object)entityDragon7.healingEnderCrystal)).nextFloat() - 0.5f) * 8.0f;
                        a9 = (((Random)((Object)entityDragon7.healingEnderCrystal)).nextFloat() - 0.5f) * 4.0f;
                        float a11 = (((Random)((Object)entityDragon7.healingEnderCrystal)).nextFloat() - 0.5f) * 8.0f;
                        entityDragon7.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, a4.bodyHelper + (double)a10, a4.entityLivingToAttack + 2.0 + (double)a9, a4.limbSwingAmount + (double)a11, 0.0, 0.0, 0.0, new int[0]);
                        return;
                    }
                    a4.applyEntityAttributes();
                    a10 = 0.2f / (MathHelper.sqrt_double(a4.dead * a4.dead + a4.prevPosX * a4.prevPosX) * 10.0f + 1.0f);
                    a10 *= (float)Math.pow(2.0, (double)a4.dragonPartBody);
                    if (a4.forceNewTarget) {
                        EntityDragon entityDragon8 = a4;
                        entityDragon3 = entityDragon8;
                        entityDragon8.animTime += a10 * 0.5f;
                    } else {
                        EntityDragon entityDragon9 = a4;
                        entityDragon3 = entityDragon9;
                        entityDragon9.animTime += a10;
                    }
                    entityDragon3.prevDistanceWalkedModified = MathHelper.sin(a4.prevDistanceWalkedModified);
                    if (a4.canBeSteered()) {
                        a4.animTime = 0.5f;
                        return;
                    }
                    if (a4.ringBufferIndex < 0) {
                        int a12;
                        int n = a12 = 0;
                        while (n < a4.ringBuffer.length) {
                            EntityDragon entityDragon10 = a4;
                            a4.ringBuffer[a12][0] = entityDragon10.prevDistanceWalkedModified;
                            double[] dArray = entityDragon10.ringBuffer[a12];
                            dArray[1] = a4.entityLivingToAttack;
                            n = ++a12;
                        }
                    }
                    if (++a4.ringBufferIndex == a4.ringBuffer.length) {
                        a4.ringBufferIndex = 0;
                    }
                    EntityDragon entityDragon11 = a4;
                    EntityDragon entityDragon12 = a4;
                    entityDragon11.ringBuffer[entityDragon11.ringBufferIndex][0] = entityDragon12.prevDistanceWalkedModified;
                    entityDragon12.ringBuffer[a4.ringBufferIndex][1] = a4.entityLivingToAttack;
                    if (!entityDragon11.worldObj.scheduledUpdatesAreImmediate) break block25;
                    if (a4.arrowHitTimer <= 0) break block26;
                    EntityDragon entityDragon13 = a4;
                    entityDragon = entityDragon13;
                    double a13 = entityDragon13.bodyHelper + (a4.newPosZ - a4.bodyHelper) / (double)a4.arrowHitTimer;
                    EntityDragon entityDragon14 = a4;
                    a8 = entityDragon13.entityLivingToAttack + (entityDragon14.newPosX - a4.entityLivingToAttack) / (double)a4.arrowHitTimer;
                    a7 = entityDragon14.limbSwingAmount + (a4.newPosY - a4.limbSwingAmount) / (double)a4.arrowHitTimer;
                    a6 = MathHelper.func_181161_i((double)(entityDragon13.dragonPartWing1 - (double)a4.prevDistanceWalkedModified));
                    entityDragon13.prevDistanceWalkedModified = (float)((double)entityDragon13.prevDistanceWalkedModified + a6 / (double)a4.arrowHitTimer);
                    entityDragon13.dragonPartArray = (EntityDragonPart[])((float)((double)entityDragon13.dragonPartArray + (a4.forceNewTarget - (double)a4.dragonPartArray) / (double)a4.arrowHitTimer));
                    --entityDragon13.arrowHitTimer;
                    entityDragon13.setPosition(a13, a8, a7);
                    entityDragon13.fall(entityDragon13.prevDistanceWalkedModified, (float)a4.dragonPartArray);
                    break block27;
                }
                EntityDragon entityDragon15 = a4;
                double a13 = entityDragon15.targetX - a4.bodyHelper;
                EntityDragon entityDragon16 = a4;
                a8 = entityDragon15.targetY - entityDragon16.entityLivingToAttack;
                a7 = entityDragon16.targetZ - a4.limbSwingAmount;
                double d3 = a13;
                double d4 = a8;
                double d5 = a7;
                a6 = d3 * d3 + d4 * d4 + d5 * d5;
                if (entityDragon15.target != null) {
                    double d6;
                    EntityDragon entityDragon17 = a4;
                    entityDragon17.targetX = entityDragon17.target.lastTickPosX;
                    entityDragon17.targetZ = entityDragon17.target.posZ;
                    double a14 = entityDragon17.targetX - a4.bodyHelper;
                    double a15 = entityDragon17.targetZ - a4.limbSwingAmount;
                    double d7 = a14;
                    double d8 = a15;
                    double a16 = Math.sqrt(d7 * d7 + d8 * d8);
                    a5 = (double)0.4f + a16 / 80.0 - 1.0;
                    if (d6 > 10.0) {
                        a5 = 10.0;
                    }
                    EntityDragon entityDragon18 = a4;
                    entityDragon2 = entityDragon18;
                    entityDragon18.targetY = entityDragon18.target.getEntityBoundingBox().minZ + a5;
                } else {
                    EntityDragon entityDragon19 = a4;
                    entityDragon2 = entityDragon19;
                    entityDragon19.targetX += ((Random)((Object)a4.healingEnderCrystal)).nextGaussian() * 2.0;
                    entityDragon19.targetZ += ((Random)((Object)a4.healingEnderCrystal)).nextGaussian() * 2.0;
                }
                if (entityDragon2.slowed || a6 < 100.0 || a6 > 22500.0 || a4.experienceValue || a4.prevRenderYawOffset) {
                    a4.entityInit();
                }
                double d9 = a13;
                double d10 = a7;
                a8 /= (double)MathHelper.sqrt_double(d9 * d9 + d10 * d10);
                a3 = 0.6f;
                a8 = MathHelper.func_181160_c(a8, -a3, a3);
                EntityDragon entityDragon20 = a4;
                entityDragon20.dragonPartBody += a8 * (double)0.1f;
                entityDragon20.prevDistanceWalkedModified = MathHelper.sin(entityDragon20.prevDistanceWalkedModified);
                double a17 = 180.0 - MathHelper.abs_max(a13, a7) * 180.0 / Math.PI;
                double a18 = MathHelper.func_181161_i(a17 - (double)a4.prevDistanceWalkedModified);
                if (d2 > 50.0) {
                    a18 = 50.0;
                }
                if (a18 < -50.0) {
                    a18 = -50.0;
                }
                Vec3 a19 = new Vec3(a4.targetX - a4.bodyHelper, a4.targetY - a4.entityLivingToAttack, a4.targetZ - a4.limbSwingAmount).normalize();
                a5 = -MathHelper.sqrt_float(a4.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
                Vec3 a20 = new Vec3(MathHelper.cos(a4.prevDistanceWalkedModified * (float)Math.PI / 180.0f), (double)a4.dragonPartBody, a5).normalize();
                a2 = ((float)a20.squareDistanceTo(a19) + 0.5f) / 1.5f;
                if (f < 0.0f) {
                    a2 = 0.0f;
                }
                EntityDragon entityDragon21 = a4;
                entityDragon21.limbSwingAmount *= 0.8f;
                float a21 = MathHelper.sqrt_double(entityDragon21.dead * a4.dead + a4.prevPosX * a4.prevPosX) * 1.0f + 1.0f;
                double a22 = Math.sqrt(entityDragon21.dead * a4.dead + a4.prevPosX * a4.prevPosX) * 1.0 + 1.0;
                if (d > 40.0) {
                    a22 = 40.0;
                }
                EntityDragon entityDragon22 = a4;
                a4.limbSwingAmount = (float)((double)a4.limbSwingAmount + a18 * ((double)0.7f / a22 / (double)a21));
                entityDragon22.prevDistanceWalkedModified += a4.limbSwingAmount * 0.1f;
                float a23 = (float)(2.0 / (a22 + 1.0));
                float a24 = 0.06f;
                entityDragon22.moveFlying(0.0f, -1.0f, a24 * (a2 * a23 + (1.0f - a23)));
                EntityDragon entityDragon23 = a4;
                if (a4.forceNewTarget) {
                    entityDragon23.setPositionAndUpdate(a4.dead * (double)0.8f, (double)(a4.dragonPartBody * (double)0.8f), a4.prevPosX * (double)0.8f);
                } else {
                    entityDragon23.setPositionAndUpdate(a4.dead, (double)a4.dragonPartBody, a4.prevPosX);
                }
                float a25 = ((float)new Vec3(a4.dead, (double)a4.dragonPartBody, a4.prevPosX).normalize().squareDistanceTo(a20) + 1.0f) / 2.0f;
                a25 = 0.8f + 0.15f * a25;
                EntityDragon entityDragon24 = a4;
                entityDragon24.dead *= (double)a25;
                entityDragon24.prevPosX *= (double)a25;
                entityDragon24.dragonPartBody *= (double)0.91f;
            }
            entityDragon = a4;
        }
        entityDragon.cameraPitch = a4.prevDistanceWalkedModified;
        EntityDragon entityDragon = a4;
        entityDragon.dragonPartHead.width = 3.0f;
        entityDragon.dragonPartHead.fallDistance = 3.0f;
        EntityDragon entityDragon25 = a4;
        entityDragon25.dragonPartTail3.width = 2.0f;
        entityDragon25.dragonPartTail3.fallDistance = 2.0f;
        EntityDragon entityDragon26 = a4;
        entityDragon26.dragonPartTail1.width = 2.0f;
        entityDragon26.dragonPartTail1.fallDistance = 2.0f;
        EntityDragon entityDragon27 = a4;
        entityDragon27.dragonPartWing1.width = 2.0f;
        entityDragon27.dragonPartWing1.fallDistance = 2.0f;
        EntityDragon entityDragon28 = a4;
        EntityDragon entityDragon29 = a4;
        entityDragon29.dragonPartTail2.width = 3.0f;
        entityDragon29.dragonPartTail2.fallDistance = 5.0f;
        entityDragon29.dragonPartBody.width = 2.0f;
        entityDragon29.dragonPartBody.fallDistance = 4.0f;
        entityDragon29.dragonPartWing2.width = 3.0f;
        a4.dragonPartWing2.fallDistance = 4.0f;
        float a26 = (float)(entityDragon28.getMovementOffsets(5, 1.0f)[1] - a4.getMovementOffsets(10, 1.0f)[1]) * 10.0f / 180.0f * (float)Math.PI;
        float a27 = MathHelper.sqrt_float(a26);
        float a28 = -MathHelper.cos(a26);
        float a29 = a4.prevDistanceWalkedModified * (float)Math.PI / 180.0f;
        float a30 = MathHelper.cos(a29);
        float a31 = MathHelper.sqrt_float(a29);
        entityDragon28.dragonPartTail2.onKillCommand();
        entityDragon28.dragonPartTail2.setLocationAndAngles(a4.bodyHelper + (double)(a30 * 0.5f), a4.entityLivingToAttack, a4.limbSwingAmount - (double)(a31 * 0.5f), 0.0f, 0.0f);
        entityDragon28.dragonPartBody.onKillCommand();
        entityDragon28.dragonPartBody.setLocationAndAngles(a4.bodyHelper + (double)(a31 * 4.5f), a4.entityLivingToAttack + 2.0, a4.limbSwingAmount + (double)(a30 * 4.5f), 0.0f, 0.0f);
        entityDragon28.dragonPartWing2.onKillCommand();
        entityDragon28.dragonPartWing2.setLocationAndAngles(a4.bodyHelper - (double)(a31 * 4.5f), a4.entityLivingToAttack + 2.0, a4.limbSwingAmount - (double)(a30 * 4.5f), 0.0f, 0.0f);
        if (!entityDragon28.worldObj.scheduledUpdatesAreImmediate && a4.isLeashed == 0) {
            EntityDragon entityDragon30 = a4;
            EntityDragon entityDragon31 = a4;
            entityDragon30.collideWithEntities(entityDragon30.worldObj.getCollidingBoundingBoxes(entityDragon31, a4.dragonPartBody.getEntityBoundingBox().offset(4.0, 2.0, 4.0).expand(0.0, -2.0, 0.0)));
            EntityDragon entityDragon32 = a4;
            entityDragon30.collideWithEntities(entityDragon31.worldObj.getCollidingBoundingBoxes(entityDragon32, entityDragon32.dragonPartWing2.getEntityBoundingBox().offset(4.0, 2.0, 4.0).expand(0.0, -2.0, 0.0)));
            EntityDragon entityDragon33 = a4;
            entityDragon30.attackEntitiesInList(entityDragon30.worldObj.getCollidingBoundingBoxes(entityDragon33, entityDragon33.dragonPartHead.getEntityBoundingBox().offset(1.0, 1.0, 1.0)));
        }
        EntityDragon entityDragon34 = a4;
        double[] a32 = entityDragon34.getMovementOffsets(5, 1.0f);
        double[] a33 = entityDragon34.getMovementOffsets(0, 1.0f);
        a3 = MathHelper.cos(entityDragon34.prevDistanceWalkedModified * (float)Math.PI / 180.0f - a4.limbSwingAmount * 0.01f);
        float a34 = MathHelper.sqrt_float(entityDragon34.prevDistanceWalkedModified * (float)Math.PI / 180.0f - a4.limbSwingAmount * 0.01f);
        entityDragon34.dragonPartHead.onKillCommand();
        entityDragon34.dragonPartHead.setLocationAndAngles(a4.bodyHelper + (double)(a3 * 5.5f * a27), a4.entityLivingToAttack + (a33[1] - a32[1]) * 1.0 + (double)(a28 * 5.5f), a4.limbSwingAmount - (double)(a34 * 5.5f * a27), 0.0f, 0.0f);
        int n = a = 0;
        while (true) {
            if (n >= 3) break;
            EntityDragonPart a35 = null;
            if (a == 0) {
                a35 = a4.dragonPartTail3;
            }
            if (a == 1) {
                a35 = a4.dragonPartTail1;
            }
            if (a == 2) {
                a35 = a4.dragonPartWing1;
            }
            EntityDragon entityDragon35 = a4;
            double[] a36 = entityDragon35.getMovementOffsets(12 + a * 2, 1.0f);
            float a37 = entityDragon35.prevDistanceWalkedModified * (float)Math.PI / 180.0f + a4.simplifyAngle(a36[0] - a32[0]) * (float)Math.PI / 180.0f * 1.0f;
            float a38 = MathHelper.cos(a37);
            float a39 = MathHelper.sqrt_float(a37);
            float a40 = 1.5f;
            a2 = (float)(a + 1) * 2.0f;
            EntityDragonPart entityDragonPart = a35;
            entityDragonPart.onKillCommand();
            entityDragonPart.setLocationAndAngles(a4.bodyHelper - (double)((a30 * a40 + a38 * a2) * a27), a4.entityLivingToAttack + (a36[1] - a32[1]) * 1.0 - (double)((a2 + a40) * a28) + 1.5, a4.limbSwingAmount + (double)((a31 * a40 + a39 * a2) * a27), 0.0f, 0.0f);
            n = ++a;
        }
        if (!a4.worldObj.scheduledUpdatesAreImmediate) {
            EntityDragon entityDragon36 = a4;
            EntityDragon entityDragon37 = a4;
            entityDragon37.forceNewTarget = entityDragon36.destroyBlocksInAABB(entityDragon36.dragonPartHead.getEntityBoundingBox()) | entityDragon37.destroyBlocksInAABB(entityDragon37.dragonPartTail2.getEntityBoundingBox());
        }
    }

    @Override
    public void onKillCommand() {
        EntityDragon a;
        EntityDragon entityDragon = a;
        ++entityDragon.deathTicks;
        if (entityDragon.deathTicks >= 180) {
            if (a.deathTicks <= 200) {
                EntityDragon entityDragon2 = a;
                float a2 = (((Random)((Object)entityDragon2.healingEnderCrystal)).nextFloat() - 0.5f) * 8.0f;
                float a3 = (((Random)((Object)entityDragon2.healingEnderCrystal)).nextFloat() - 0.5f) * 4.0f;
                float a4 = (((Random)((Object)entityDragon2.healingEnderCrystal)).nextFloat() - 0.5f) * 8.0f;
                entityDragon2.worldObj.spawnParticle(EnumParticleTypes.LAVA, a.bodyHelper + (double)a2, a.entityLivingToAttack + 2.0 + (double)a3, a.limbSwingAmount + (double)a4, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        EntityDragon entityDragon3 = a;
        boolean a5 = entityDragon3.worldObj.getGameRules().getBoolean("doMobLoot");
        if (!entityDragon3.worldObj.scheduledUpdatesAreImmediate) {
            if (a.deathTicks > 150) {
                if (a.deathTicks % 5 == 0 && a5) {
                    int a6;
                    int n = a6 = 1000;
                    while (n > 0) {
                        int a7 = EntityXPOrb.getXPSplit(a6);
                        n = a6 - a7;
                        EntityDragon entityDragon4 = a;
                        a.worldObj.spawnEntityInWorld(new EntityXPOrb(entityDragon4.worldObj, entityDragon4.bodyHelper, a.entityLivingToAttack, a.limbSwingAmount, a7));
                    }
                }
            }
            if (a.deathTicks == 1) {
                a.worldObj.playBroadcastSound(1018, new BlockPos(a), 0);
            }
        }
        EntityDragon entityDragon5 = a;
        entityDragon5.setPositionAndUpdate(0.0, 0.1f, 0.0);
        entityDragon5.cameraPitch = entityDragon5.prevDistanceWalkedModified += 20.0f;
        if (a.deathTicks == 200 && !a.worldObj.scheduledUpdatesAreImmediate) {
            if (a5) {
                int a8;
                int n = a8 = 2000;
                while (n > 0) {
                    int a9 = EntityXPOrb.getXPSplit(a8);
                    n = a8 - a9;
                    EntityDragon entityDragon6 = a;
                    a.worldObj.spawnEntityInWorld(new EntityXPOrb(entityDragon6.worldObj, entityDragon6.bodyHelper, a.entityLivingToAttack, a.limbSwingAmount, a9));
                }
            }
            EntityDragon entityDragon7 = a;
            entityDragon7.generatePortal(new BlockPos(entityDragon7.bodyHelper, 64.0, a.limbSwingAmount));
            a.preparePlayerToSpawn();
        }
    }

    private void collideWithEntities(List list) {
        EntityDragon a;
        EntityDragon entityDragon = a;
        double a2 = (this.dragonPartTail2.getEntityBoundingBox().maxZ + entityDragon.dragonPartTail2.getEntityBoundingBox().minX) / 2.0;
        double a3 = (entityDragon.dragonPartTail2.getEntityBoundingBox().maxX + a.dragonPartTail2.getEntityBoundingBox().maxY) / 2.0;
        for (Entity a4 : list) {
            if (!(a4 instanceof EntityLivingBase)) continue;
            Entity entity = a4;
            double a5 = entity.lastTickPosX - a2;
            double a6 = entity.posZ - a3;
            double d = a5;
            double d2 = a6;
            double a7 = d * d + d2 * d2;
            entity.addVelocity(a5 / a7 * 4.0, 0.2f, a6 / a7 * 4.0);
        }
    }

    private void generatePortal(BlockPos a) {
        EntityDragon a2;
        int a3;
        int a4 = 4;
        double a5 = 12.25;
        double a6 = 6.25;
        int n = a3 = -1;
        while (true) {
            int a7;
            if (n > 32) break;
            int n2 = a7 = -4;
            while (true) {
                int a8;
                if (n2 > 4) break;
                int n3 = a8 = -4;
                while (true) {
                    double d;
                    if (n3 > 4) break;
                    int n4 = a7;
                    int n5 = a8;
                    double a9 = n4 * n4 + n5 * n5;
                    if (d <= 12.25) {
                        BlockPos a10 = a.add(a7, a3, a8);
                        if (a3 < 0) {
                            if (a9 <= 6.25) {
                                a2.worldObj.setBlockState(a10, Blocks.wooden_button.getDefaultState());
                            }
                        } else if (a3 > 0) {
                            a2.worldObj.setBlockState(a10, Blocks.obsidian.getDefaultState());
                        } else {
                            EntityDragon entityDragon = a2;
                            if (a9 > 6.25) {
                                entityDragon.worldObj.setBlockState(a10, Blocks.wooden_button.getDefaultState());
                            } else {
                                entityDragon.worldObj.setBlockState(a10, Blocks.activator_rail.getDefaultState());
                            }
                        }
                    }
                    n3 = ++a8;
                }
                n2 = ++a7;
            }
            n = ++a3;
        }
        a2.worldObj.setBlockState(a, Blocks.wooden_button.getDefaultState());
        a2.worldObj.setBlockState(a.east(), Blocks.wooden_button.getDefaultState());
        BlockPos a22 = a.east(2);
        a2.worldObj.setBlockState(a22, Blocks.wooden_button.getDefaultState());
        a2.worldObj.setBlockState(a22.down(), Blocks.lit_furnace.getDefaultState().withProperty(BlockTorch.FACING, (Comparable)((Object)EnumFacing.EAST)));
        a2.worldObj.setBlockState(a22.west(), Blocks.lit_furnace.getDefaultState().withProperty(BlockTorch.FACING, (Comparable)((Object)EnumFacing.UP)));
        a2.worldObj.setBlockState(a22.north(), Blocks.lit_furnace.getDefaultState().withProperty(BlockTorch.FACING, (Comparable)((Object)EnumFacing.NORTH)));
        a2.worldObj.setBlockState(a22.south(), Blocks.lit_furnace.getDefaultState().withProperty(BlockTorch.FACING, (Comparable)((Object)EnumFacing.WEST)));
        a2.worldObj.setBlockState(a.east(3), Blocks.wooden_button.getDefaultState());
        a2.worldObj.setBlockState(a.east(4), Blocks.coal_ore.getDefaultState());
    }

    @Override
    public Entity[] getParts() {
        EntityDragon a;
        return a.dragonPartArray;
    }

    public boolean attackDragonFrom(DamageSource a, float a2) {
        if (a instanceof EntityDamageSource && ((EntityDamageSource)a).isDifficultyScaled()) {
            EntityDragon a3;
            a3.attackEntityFrom(a, a2);
        }
        return false;
    }

    private void attackEntitiesInList(List a) {
        int a2;
        int n = a2 = 0;
        while (n < a.size()) {
            Entity a3 = (Entity)a.get(a2);
            if (a3 instanceof EntityLivingBase) {
                EntityDragon a4;
                a3.attackEntityFrom(DamageSource.causeMobDamage(a4), 10.0f);
                EntityDragon entityDragon = a4;
                entityDragon.applyEnchantments(entityDragon, a3);
            }
            n = ++a2;
        }
    }

    private float simplifyAngle(double a) {
        return (float)MathHelper.func_181161_i(a);
    }

    @Override
    public void onDeathUpdate() {
        EntityDragon a;
        EntityDragon entityDragon = a;
        super.updateEntityActionState();
        entityDragon.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(200.0);
    }

    @Override
    public void despawnEntity() {
        EntityDragon a;
        a.preparePlayerToSpawn();
    }

    /*
     * WARNING - void declaration
     */
    public EntityDragon(World world) {
        super((World)a);
        void a;
        EntityDragon a2;
        EntityDragon entityDragon = a2;
        entityDragon.ringBufferIndex = -1;
        EntityDragonPart[] entityDragonPartArray = new EntityDragonPart[7];
        EntityDragon entityDragon2 = a2;
        entityDragonPartArray[0] = a2.dragonPartHead = new EntityDragonPart(a2, "head", 6.0f, 6.0f);
        EntityDragon entityDragon3 = a2;
        entityDragonPartArray[1] = a2.dragonPartTail2 = new EntityDragonPart(a2, "body", 8.0f, 8.0f);
        EntityDragon entityDragon4 = a2;
        entityDragonPartArray[2] = a2.dragonPartTail3 = new EntityDragonPart(a2, "tail", 4.0f, 4.0f);
        EntityDragon entityDragon5 = a2;
        entityDragonPartArray[3] = a2.dragonPartTail1 = new EntityDragonPart(a2, "tail", 4.0f, 4.0f);
        EntityDragon entityDragon6 = a2;
        entityDragonPartArray[4] = a2.dragonPartWing1 = new EntityDragonPart(a2, "tail", 4.0f, 4.0f);
        EntityDragon entityDragon7 = a2;
        entityDragonPartArray[5] = a2.dragonPartBody = new EntityDragonPart(a2, "wing", 4.0f, 4.0f);
        EntityDragon entityDragon8 = a2;
        entityDragonPartArray[6] = a2.dragonPartWing2 = new EntityDragonPart(a2, "wing", 4.0f, 4.0f);
        entityDragon.dragonPartArray = entityDragonPartArray;
        EntityDragon entityDragon9 = a2;
        EntityDragon entityDragon10 = a2;
        EntityDragon entityDragon11 = a2;
        entityDragon11.setAbsorptionAmount(entityDragon11.getHealth());
        entityDragon11.setAngles(16.0f, 8.0f);
        entityDragon10.targetZ = 1.0;
        entityDragon10.activePotionsMap = true;
        entityDragon9.targetY = 100.0;
        entityDragon9.deathTime = true;
    }
}


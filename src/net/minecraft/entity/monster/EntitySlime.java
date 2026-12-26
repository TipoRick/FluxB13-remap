/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFindEntityNearest;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySlime$AISlimeAttack;
import net.minecraft.entity.monster.EntitySlime$AISlimeFaceRandom;
import net.minecraft.entity.monster.EntitySlime$AISlimeFloat;
import net.minecraft.entity.monster.EntitySlime$AISlimeHop;
import net.minecraft.entity.monster.EntitySlime$SlimeMoveHelper;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;

public class EntitySlime
extends EntityLiving
implements IMob {
    private boolean wasOnGround;
    public float squishAmount;
    public float squishFactor;
    public float prevSquishFactor;

    @Override
    public void entityInit() {
        EntitySlime a;
        EntitySlime entitySlime = a;
        entitySlime.jumpMovementFactor = 0.42f;
        entitySlime.intValue = true;
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer a) {
        EntitySlime a2;
        if (a2.makesSoundOnLand()) {
            a2.func_175451_e(a);
        }
    }

    @Override
    public float getEyeHeight() {
        EntitySlime a;
        return 0.625f * a.width;
    }

    public int getSlimeSize() {
        return 0;
    }

    @Override
    public void onUpdate() {
        a.squishFactor *= 0.6f;
    }

    public String getJumpSound() {
        EntitySlime a;
        return new StringBuilder().insert(0, "mob.slime.").append(a.getAttackStrength() > 1 ? "big" : "small").toString();
    }

    @Override
    public String getHurtSound() {
        EntitySlime a;
        return new StringBuilder().insert(0, "mob.slime.").append(a.getAttackStrength() > 1 ? "big" : "small").toString();
    }

    public int getJumpDelay() {
        EntitySlime a;
        return a.getAttackStrength();
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntitySlime a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setInteger("Size", a2.getAttackStrength() - 1);
        nBTTagCompound.setBoolean("wasOnGround", a2.wasOnGround);
    }

    public boolean canDamagePlayer() {
        EntitySlime a;
        BlockPos a2 = new BlockPos(MathHelper.floor_double(a.bodyHelper), 0, MathHelper.floor_double(a.limbSwingAmount));
        EntitySlime entitySlime = a;
        Chunk a3 = entitySlime.worldObj.getChunkFromBlockCoords(a2);
        if (entitySlime.worldObj.getWorldInfo().getTerrainType() == WorldType.CUSTOMIZED) {
            if (a.persistenceRequired.nextInt(4) != 1) {
                return false;
            }
        }
        if (a.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL) {
            if (a.worldObj.getBiomeGenForCoords(a2) == BiomeGenBase.ocean && a.entityLivingToAttack > 50.0 && a.entityLivingToAttack < 70.0 && a.persistenceRequired.nextFloat() < 0.5f && a.persistenceRequired.nextFloat() < a.worldObj.getCurrentMoonPhaseFactor()) {
                if (a.worldObj.getLight(new BlockPos(a)) <= a.persistenceRequired.nextInt(8)) {
                    return super.getLeashed();
                }
            }
            if (a.persistenceRequired.nextInt(10) == 0) {
                if (a3.getRandomWithSeed(987234911L).nextInt(10) == 0 && a.entityLivingToAttack < 40.0) {
                    return super.getLeashed();
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntitySlime a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        int a3 = v0.getInteger("Size");
        if (a3 < 0) {
            a3 = 0;
        }
        a.setSlimeSize(a3 + 1);
        a.wasOnGround = a2.getBoolean("wasOnGround");
    }

    public int getAttackStrength() {
        EntitySlime a;
        return a.dataWatcher.getWatchableObjectByte(16);
    }

    public EntitySlime(World a) {
        EntitySlime a2;
        EntitySlime entitySlime = a2;
        super(a);
        entitySlime.wasOnGround = new EntitySlime$SlimeMoveHelper(a2);
        a2.targetTasks.addTask(1, new EntitySlime$AISlimeFloat(a2));
        entitySlime.targetTasks.addTask(2, new EntitySlime$AISlimeAttack(a2));
        entitySlime.targetTasks.addTask(3, new EntitySlime$AISlimeFaceRandom(a2));
        entitySlime.targetTasks.addTask(5, new EntitySlime$AISlimeHop(a2));
        entitySlime.tasks.addTask(1, new EntityAIFindEntityNearestPlayer(a2));
        entitySlime.tasks.addTask(3, new EntityAIFindEntityNearest(a2, EntityIronGolem.class));
    }

    @Override
    public boolean getCanSpawnHere() {
        EntitySlime a;
        if (a.getAttackStrength() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getDeathSound() {
        EntitySlime a;
        return new StringBuilder().insert(0, "mob.slime.").append(a.getAttackStrength() > 1 ? "big" : "small").toString();
    }

    /*
     * WARNING - void declaration
     */
    public void setSlimeSize(int n) {
        void a;
        EntitySlime a2;
        EntitySlime entitySlime = a2;
        EntitySlime entitySlime2 = a2;
        EntitySlime entitySlime3 = a2;
        entitySlime3.dataWatcher.addObject(16, (byte)a);
        entitySlime3.setAngles(0.51000005f * (float)a, 0.51000005f * (float)a);
        EntitySlime entitySlime4 = a2;
        entitySlime4.setPosition(entitySlime2.bodyHelper, entitySlime4.entityLivingToAttack, a2.limbSwingAmount);
        void v4 = a;
        entitySlime2.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue((double)(v4 * v4));
        entitySlime2.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.2f + 0.1f * (float)a);
        entitySlime.setAbsorptionAmount(entitySlime.getAIMoveSpeed());
        entitySlime.livingSoundTime = n;
    }

    /*
     * WARNING - void declaration
     */
    public IAnimals method2403(DifficultyInstance a, IAnimals a2) {
        void a3;
        EntitySlime a4;
        int a5 = a4.persistenceRequired.nextInt(3);
        if (a5 < 2 && a4.persistenceRequired.nextFloat() < 0.5f * a.getAdditionalDifficulty()) {
            ++a5;
        }
        int n = 1 << a5;
        EntitySlime entitySlime = a4;
        entitySlime.setSlimeSize((int)a3);
        return super.method2868(a, a2);
    }

    public boolean makesSoundOnJump() {
        EntitySlime a;
        if (a.getAttackStrength() > 2) {
            return true;
        }
        return false;
    }

    @Override
    public void onDataWatcherUpdate(int a) {
        EntitySlime a2;
        if (a == 16) {
            EntitySlime entitySlime = a2;
            int a3 = entitySlime.getAttackStrength();
            entitySlime.setAngles(0.51000005f * (float)a3, 0.51000005f * (float)a3);
            entitySlime.prevDistanceWalkedModified = entitySlime.equipment;
            entitySlime.cameraPitch = entitySlime.equipment;
            if (entitySlime.canBeCollidedWith()) {
                if (a2.persistenceRequired.nextInt(20) == 0) {
                    a2.updateRidden();
                }
            }
        }
        super.setFire(a);
    }

    public EntitySlime createInstance() {
        EntitySlime a;
        return new EntitySlime(a.worldObj);
    }

    @Override
    public float getSoundVolume() {
        EntitySlime a;
        return 0.4f * (float)a.getAttackStrength();
    }

    @Override
    public void applyEntityCollision(Entity a) {
        EntitySlime a2;
        Entity entity = a;
        super.copyDataFromOld(entity);
        if (entity instanceof EntityIronGolem && a2.makesSoundOnLand()) {
            a2.func_175451_e((EntityLivingBase)a);
        }
    }

    public void alterSquishAmount() {
        EntitySlime entitySlime;
        EntitySlime a;
        if (!a.worldObj.scheduledUpdatesAreImmediate && a.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL && a.getAttackStrength() > 0) {
            a.biomeGenBase = true;
        }
        EntitySlime entitySlime2 = a;
        EntitySlime entitySlime3 = a;
        entitySlime2.prevSquishFactor += (entitySlime3.squishFactor - a.prevSquishFactor) * 0.5f;
        entitySlime2.squishAmount = entitySlime3.prevSquishFactor;
        super.onLivingUpdate();
        if (entitySlime2.prevLimbSwingAmount && !a.wasOnGround) {
            int a2;
            int a3 = a.getAttackStrength();
            int n = a2 = 0;
            while (true) {
                if (n >= a3 * 8) break;
                EntitySlime entitySlime4 = a;
                float a4 = entitySlime4.persistenceRequired.nextFloat() * (float)Math.PI * 2.0f;
                float a5 = entitySlime4.persistenceRequired.nextFloat() * 0.5f + 0.5f;
                float a6 = MathHelper.cos(a4) * (float)a3 * 0.5f * a5;
                float a7 = MathHelper.sqrt_float(a4) * (float)a3 * 0.5f * a5;
                World a8 = entitySlime4.worldObj;
                EnumParticleTypes a9 = entitySlime4.getParticleType();
                double a10 = entitySlime4.bodyHelper + (double)a6;
                double a11 = entitySlime4.limbSwingAmount + (double)a7;
                a8.spawnParticle(a9, a10, a.getEntityBoundingBox().minZ, a11, 0.0, 0.0, 0.0, new int[0]);
                n = ++a2;
            }
            if (a.makesSoundOnJump()) {
                EntitySlime entitySlime5 = a;
                entitySlime5.playSound(a.getHurtSound(), a.getSoundVolume(), ((entitySlime5.persistenceRequired.nextFloat() - a.persistenceRequired.nextFloat()) * 0.2f + 1.0f) / 0.8f);
            }
            entitySlime = a;
            a.squishFactor = -0.5f;
        } else {
            if (!a.prevLimbSwingAmount && a.wasOnGround) {
                a.squishFactor = 1.0f;
            }
            entitySlime = a;
        }
        entitySlime.wasOnGround = a.prevLimbSwingAmount;
        a.onUpdate();
    }

    public void setDead() {
        EntitySlime a;
        EntitySlime entitySlime = a;
        int a2 = entitySlime.getAttackStrength();
        if (!entitySlime.worldObj.scheduledUpdatesAreImmediate) {
            if (a2 > 1 && a.getSoundPitch() <= 0.0f) {
                int a3;
                int a4 = 2 + a.persistenceRequired.nextInt(3);
                int n = a3 = 0;
                while (n < a4) {
                    float a5 = ((float)(a3 % 2) - 0.5f) * (float)a2 / 4.0f;
                    float a6 = ((float)(a3 / 2) - 0.5f) * (float)a2 / 4.0f;
                    EntitySlime entitySlime2 = a;
                    EntitySlime a7 = entitySlime2.createInstance();
                    if (entitySlime2.shouldSetPosAfterLoading()) {
                        a7.setCustomNameTag(a.getEntityString());
                    }
                    if (a.canPickUpLoot()) {
                        a7.despawnEntity();
                    }
                    a7.setSlimeSize(a2 / 2);
                    a7.setLocationAndAngles(a.bodyHelper + (double)a5, a.entityLivingToAttack + 0.5, a.limbSwingAmount + (double)a6, a.persistenceRequired.nextFloat() * 360.0f, 0.0f);
                    a.worldObj.spawnEntityInWorld(a7);
                    n = ++a3;
                }
            }
        }
        super.preparePlayerToSpawn();
    }

    /*
     * WARNING - void declaration
     */
    public void func_175451_e(EntityLivingBase entityLivingBase) {
        void a;
        EntitySlime a2;
        EntitySlime entitySlime = a2;
        int a3 = entitySlime.getAttackStrength();
        if (entitySlime.method1993(entityLivingBase) && a2.getDistanceSqToEntity((Entity)a) < 0.6 * (double)a3 * 0.6 * (double)a3 && a.attackEntityFrom(DamageSource.causeMobDamage(a2), a2.getJumpDelay())) {
            EntitySlime entitySlime2 = a2;
            entitySlime2.playSound("mob.attack", 1.0f, (a2.persistenceRequired.nextFloat() - a2.persistenceRequired.nextFloat()) * 0.2f + 1.0f);
            entitySlime2.applyEnchantments(entitySlime2, (Entity)a);
        }
    }

    @Override
    public Item getDropItem() {
        EntitySlime a;
        if (a.getAttackStrength() == 1) {
            return Items.hopper_minecart;
        }
        return null;
    }

    @Override
    public int getVerticalFaceSpeed() {
        EntitySlime a;
        return a.persistenceRequired.nextInt(20) + 10;
    }

    public boolean makesSoundOnLand() {
        EntitySlime a;
        if (a.getAttackStrength() > 1) {
            return true;
        }
        return false;
    }

    public EnumParticleTypes getParticleType() {
        return EnumParticleTypes.VILLAGER_HAPPY;
    }

    @Override
    public void jump() {
        EntitySlime a;
        EntitySlime entitySlime = a;
        super.spawnExplosionParticle();
        entitySlime.dataWatcher.updateObject(16, (byte)1);
    }
}


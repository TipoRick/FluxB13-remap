/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityBat
extends EntityAmbientCreature {
    private BlockPos spawnPosition;

    @Override
    public void updateFallState(double a, boolean a2, Block a3, BlockPos a4) {
    }

    @Override
    public boolean canBePushed() {
        return true;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityBat a2;
        EntityBat entityBat = a2;
        super.readEntityFromNBT(a);
        entityBat.dataWatcher.addObject(16, a.getByte("BatFlags"));
    }

    @Override
    public void entityInit() {
        EntityBat a;
        EntityBat entityBat = a;
        super.onLivingUpdate();
        if (entityBat.getCanSpawnHere()) {
            EntityBat entityBat2 = a;
            entityBat2.prevPosX = 0.0;
            entityBat2.jumpMovementFactor = 0.0;
            entityBat2.dead = 0.0;
            a.entityLivingToAttack = (double)MathHelper.floor_double(a.entityLivingToAttack) + 1.0 - (double)a.width;
            return;
        }
        a.jumpMovementFactor *= (double)0.6f;
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public float getSoundVolume() {
        return 0.1f;
    }

    public void setIsBatHanging(boolean a) {
        EntityBat a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a2.dataWatcher.addObject(16, (byte)(a3 | 1));
            return;
        }
        a2.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFFE));
    }

    public boolean getIsBatHanging() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityBat(World world) {
        void a;
        EntityBat a2;
        EntityBat entityBat = a2;
        super((World)a);
        entityBat.setAngles(0.5f, 0.9f);
        entityBat.setIsBatHanging(true);
    }

    @Override
    public float getSoundPitch() {
        EntityBat a;
        return super.getMaxHealth() * 0.95f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityBat a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setByte("BatFlags", a.dataWatcher.getWatchableObjectByte(16));
    }

    @Override
    public float getEyeHeight() {
        EntityBat a;
        return a.width / 2.0f;
    }

    @Override
    public void collideWithNearbyEntities() {
    }

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityBat a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate && a3.getCanSpawnHere()) {
            a3.setIsBatHanging(false);
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    public boolean doesEntityNotTriggerPressurePlate() {
        int n;
        EntityBat a;
        BlockPos a2 = new BlockPos(a.bodyHelper, a.getEntityBoundingBox().minZ, a.limbSwingAmount);
        if (a2.getX() >= a.worldObj.getSkylightSubtracted()) {
            return false;
        }
        EntityBat entityBat = a;
        int a3 = entityBat.worldObj.getLight(a2);
        int a4 = 4;
        if (entityBat.isDateAroundHalloween(entityBat.worldObj.getCurrentDate())) {
            a4 = 7;
            n = a3;
        } else {
            if (a.persistenceRequired.nextBoolean()) {
                return false;
            }
            n = a3;
        }
        if (n > a.persistenceRequired.nextInt(a4)) {
            return false;
        }
        return super.getLeashed();
    }

    @Override
    public String getLivingSound() {
        EntityBat a;
        if (a.getCanSpawnHere()) {
            if (a.persistenceRequired.nextInt(4) != 0) {
                return null;
            }
        }
        return "mob.bat.idle";
    }

    @Override
    public String getHurtSound() {
        return "mob.bat.death";
    }

    private boolean isDateAroundHalloween(Calendar a) {
        block4: {
            block3: {
                block2: {
                    if (a.get(2) + 1 != 10) break block2;
                    if (a.get(5) >= 20) break block3;
                }
                if (a.get(2) + 1 != 11) break block4;
                if (a.get(5) > 3) break block4;
            }
            return true;
        }
        return false;
    }

    @Override
    public void collideWithEntity(Entity a) {
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityBat a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void applyEntityAttributes() {
        block13: {
            BlockPos a;
            EntityBat a2;
            block17: {
                block16: {
                    block14: {
                        block15: {
                            block12: {
                                super.entityInit();
                                EntityBat entityBat = a2;
                                BlockPos a3 = new BlockPos(entityBat);
                                a = a3.east();
                                if (!entityBat.getCanSpawnHere()) break block12;
                                if (!a2.worldObj.getBlockState(a).getBlock().func_181623_g()) {
                                    EntityBat entityBat2 = a2;
                                    entityBat2.setIsBatHanging(false);
                                    entityBat2.worldObj.playAuxSFXAtEntity(null, 1015, a3, 0);
                                    return;
                                }
                                if (a2.persistenceRequired.nextInt(200) == 0) {
                                    a2.equipment = a2.persistenceRequired.nextInt(360);
                                }
                                if (a2.worldObj.getClosestPlayerToEntity(a2, 4.0) != null) {
                                    EntityBat entityBat3 = a2;
                                    entityBat3.setIsBatHanging(false);
                                    entityBat3.worldObj.playAuxSFXAtEntity(null, 1015, a3, 0);
                                    return;
                                }
                                break block13;
                            }
                            if (a2.spawnPosition == null) break block14;
                            EntityBat entityBat = a2;
                            if (!entityBat.worldObj.isBlockFullCube(entityBat.spawnPosition)) break block15;
                            if (a2.spawnPosition.getX() >= 1) break block14;
                        }
                        a2.spawnPosition = null;
                    }
                    if (a2.spawnPosition == null) break block16;
                    if (a2.persistenceRequired.nextInt(30) == 0) break block16;
                    EntityBat entityBat = a2;
                    if (!(entityBat.spawnPosition.distanceSq((int)entityBat.bodyHelper, (int)a2.entityLivingToAttack, (int)a2.limbSwingAmount) < 4.0)) break block17;
                }
                a2.spawnPosition = new BlockPos((int)a2.bodyHelper + a2.persistenceRequired.nextInt(7) - a2.persistenceRequired.nextInt(7), (int)a2.entityLivingToAttack + a2.persistenceRequired.nextInt(6) - 2, (int)a2.limbSwingAmount + a2.persistenceRequired.nextInt(7) - a2.persistenceRequired.nextInt(7));
            }
            EntityBat entityBat = a2;
            double a4 = (double)entityBat.spawnPosition.getY() + 0.5 - a2.bodyHelper;
            EntityBat entityBat4 = a2;
            double a5 = (double)entityBat.spawnPosition.getX() + 0.1 - entityBat4.entityLivingToAttack;
            double a6 = (double)entityBat4.spawnPosition.getZ() + 0.5 - a2.limbSwingAmount;
            entityBat.dead += (Math.signum(a4) * 0.5 - a2.dead) * (double)0.1f;
            entityBat.jumpMovementFactor += (Math.signum(a5) * (double)0.7f - a2.jumpMovementFactor) * (double)0.1f;
            entityBat.prevPosX += (Math.signum(a6) * 0.5 - a2.prevPosX) * (double)0.1f;
            float a7 = MathHelper.sin((float)(MathHelper.abs_max(entityBat.prevPosX, a2.dead) * 180.0 / Math.PI) - 90.0f - a2.prevDistanceWalkedModified);
            entityBat.equipmentDropChances = 0.5f;
            entityBat.prevDistanceWalkedModified += a7;
            if (entityBat.persistenceRequired.nextInt(100) == 0 && a2.worldObj.getBlockState(a).getBlock().func_181623_g()) {
                a2.setIsBatHanging(true);
            }
        }
    }

    @Override
    public void onUpdate() {
        EntityBat a;
        EntityBat entityBat = a;
        super.updateEntityActionState();
        entityBat.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(6.0);
    }

    public void updateAITasks() {
        EntityBat a;
        EntityBat entityBat = a;
        super.spawnExplosionParticle();
        entityBat.dataWatcher.updateObject(16, new Byte(0));
    }

    @Override
    public String getDeathSound() {
        return "mob.bat.hurt";
    }
}


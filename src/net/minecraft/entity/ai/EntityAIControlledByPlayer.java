/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.pathfinder.WalkNodeProcessor;

public class EntityAIControlledByPlayer
extends EntityAIBase {
    private int speedBoostTime;
    private final EntityLiving thisEntity;
    private float maxSpeed;
    private int maxSpeedBoostTime;
    private final float currentSpeed;
    private boolean speedBoosted;

    /*
     * WARNING - void declaration
     */
    public EntityAIControlledByPlayer(EntityLiving entityLiving, float f) {
        void a;
        void a2;
        EntityAIControlledByPlayer a3;
        a3.thisEntity = a2;
        a3.currentSpeed = a;
        a3.setMutexBits(7);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void startExecuting() {
        block22: {
            a = (EntityPlayer)a.thisEntity.recentlyHit;
            a = (EntityCreature)a.thisEntity;
            a = MathHelper.sin(a.experienceTotal - a.thisEntity.prevDistanceWalkedModified) * 0.5f;
            if (v0 > 5.0f) {
                a = 5.0f;
            }
            if (a < -5.0f) {
                a = -5.0f;
            }
            v1 = a;
            v1.thisEntity.prevDistanceWalkedModified = MathHelper.sin(v1.thisEntity.prevDistanceWalkedModified + a);
            if (v1.maxSpeed < a.currentSpeed) {
                v2 = a;
                a.maxSpeed += (v2.currentSpeed - v2.maxSpeed) * 0.01f;
            }
            v3 = a;
            if (v3.maxSpeed > v3.currentSpeed) {
                a.maxSpeed = a.currentSpeed;
            }
            v4 = a;
            a = MathHelper.floor_double((double)v4.thisEntity.bodyHelper);
            a = MathHelper.floor_double(v4.thisEntity.entityLivingToAttack);
            a = MathHelper.floor_double(v4.thisEntity.limbSwingAmount);
            a = v4.maxSpeed;
            if (v4.speedBoosted) {
                v5 = a.maxSpeedBoostTime;
                a.maxSpeedBoostTime = v5 + 1;
                if (v5 > a.speedBoostTime) {
                    a.speedBoosted = false;
                }
                v6 = a;
                a = v6 + v6 * 1.15f * MathHelper.cos((float)a.maxSpeedBoostTime / (float)a.speedBoostTime * 3.1415927f);
            }
            a = 0.91f;
            if (a.thisEntity.prevLimbSwingAmount) {
                a = a.thisEntity.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_float((float)((float)a)), (int)(MathHelper.floor_float((float)((float)a)) - 1), (int)MathHelper.floor_float((float)((float)a)))).getBlock().blockParticleGravity * 0.91f;
            }
            v7 = a;
            a = 0.16277136f / (v7 * v7 * a);
            v8 = a;
            a = MathHelper.cos(v8.prevDistanceWalkedModified * 3.1415927f / 180.0f);
            a = MathHelper.sqrt_float(v8.prevDistanceWalkedModified * 3.1415927f / 180.0f);
            a = v8.getHealth() * a;
            a = Math.max(a, 1.0f);
            a = a / a;
            a = a * a;
            a = -(a * a);
            a = a * a;
            if (MathHelper.wrapAngleTo180_float(a) > MathHelper.wrapAngleTo180_float(a)) {
                if (a < 0.0f) {
                    a -= a.thisEntity.senses / 2.0f;
                }
                if (a > 0.0f) {
                    a += a.thisEntity.senses / 2.0f;
                }
                a = 0.0f;
                v9 = a;
            } else {
                a = 0.0f;
                if (a < 0.0f) {
                    a -= a.thisEntity.senses / 2.0f;
                }
                if (a > 0.0f) {
                    a += a.thisEntity.senses / 2.0f;
                }
                v9 = a;
            }
            a = MathHelper.floor_double((double)(v9.thisEntity.bodyHelper + (double)a));
            v10 = a;
            a = MathHelper.floor_double(v10.thisEntity.limbSwingAmount + (double)a);
            a = MathHelper.floor_float((float)(v10.thisEntity.senses + 1.0f));
            a = MathHelper.floor_float(v10.thisEntity.width + a.sleeping + 1.0f);
            a = MathHelper.floor_float((float)(v10.thisEntity.senses + 1.0f));
            if (a == a && a == a) break block22;
            v11 = a;
            a = v11.thisEntity.worldObj.getBlockState(new BlockPos(a, a, a)).getBlock();
            if (v11.isStairOrSlab((Block)a)) ** GOTO lbl-1000
            if (a.getMaterial() != Material.clay) ** GOTO lbl-1000
            v12 = a;
            if (!v12.isStairOrSlab(v12.thisEntity.worldObj.getBlockState(new BlockPos(a, a - 1, a)).getBlock())) lbl-1000:
            // 2 sources

            {
                v13 = true;
            } else lbl-1000:
            // 2 sources

            {
                v13 = false;
            }
            a = v13;
            if (a) {
                if (0 == WalkNodeProcessor.func_176170_a(a.thisEntity.worldObj, a.thisEntity, a, a, a, a, a, a, false, false, true)) {
                    if (1 == WalkNodeProcessor.func_176170_a(a.thisEntity.worldObj, a.thisEntity, a, a + 1, a, a, a, a, false, false, true)) {
                        if (1 == WalkNodeProcessor.func_176170_a(a.thisEntity.worldObj, a.thisEntity, a, a + 1, a, a, a, a, false, false, true)) {
                            a.getJumpHelper().doJump();
                        }
                    }
                }
            }
        }
        if (!a.capabilities.isCreativeMode) {
            v14 = a;
            if (v14.maxSpeed >= v14.currentSpeed * 0.5f && a.thisEntity.getRNG().nextFloat() < 0.006f && !a.speedBoosted && (a = a.getHeldItem()) != null && a.getItem() == Items.stick) {
                v15 = a;
                v15.damageItem(1, a);
                if (v15.itemDamage == 0) {
                    v16.setItem(Items.fishing_rod);
                    a = v16;
                    a.readFromNBT(a.getTagCompound());
                    a.inventory.mainInventory[a.inventory.currentItem] = a;
                }
            }
        }
        a.thisEntity.fall(0.0f, a);
    }

    @Override
    public void resetTask() {
        a.maxSpeed = 0.0f;
    }

    @Override
    public boolean shouldExecute() {
        EntityAIControlledByPlayer a;
        if (a.thisEntity.isPlayerSleeping() && a.thisEntity.recentlyHit != null && a.thisEntity.recentlyHit instanceof EntityPlayer && (a.speedBoosted || a.thisEntity.isNoDespawnRequired())) {
            return true;
        }
        return false;
    }

    public boolean isSpeedBoosted() {
        EntityAIControlledByPlayer a;
        return a.speedBoosted;
    }

    @Override
    public void updateTask() {
        EntityAIControlledByPlayer a;
        EntityAIControlledByPlayer entityAIControlledByPlayer = a;
        entityAIControlledByPlayer.speedBoosted = false;
        entityAIControlledByPlayer.maxSpeed = 0.0f;
    }

    private boolean isStairOrSlab(Block a) {
        if (a instanceof BlockStairs || a instanceof BlockSlab) {
            return true;
        }
        return false;
    }

    public void boostSpeed() {
        EntityAIControlledByPlayer a;
        EntityAIControlledByPlayer entityAIControlledByPlayer = a;
        a.speedBoosted = true;
        entityAIControlledByPlayer.maxSpeedBoostTime = 0;
        entityAIControlledByPlayer.speedBoostTime = a.thisEntity.getRNG().nextInt(841) + 140;
    }

    public boolean isControlledByPlayer() {
        EntityAIControlledByPlayer a;
        if (!a.isSpeedBoosted()) {
            EntityAIControlledByPlayer entityAIControlledByPlayer = a;
            if (entityAIControlledByPlayer.maxSpeed > entityAIControlledByPlayer.currentSpeed * 0.3f) {
                return true;
            }
        }
        return false;
    }
}


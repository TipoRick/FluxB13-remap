/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.block.material.Material;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntitySquid$AIMoveRandom;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySquid
extends EntityWaterMob {
    public float squidPitch;
    private float prevSquidPitch;
    public float squidYaw;
    public float prevSquidYaw;
    private float squidRotation;
    public float prevSquidRotation;
    public float tentacleAngle;
    public float lastTentacleAngle;
    public float randomMotionSpeed;
    private float rotationVelocity;
    private float field_70871_bB;
    private float randomMotionVecX;
    private float randomMotionVecY;
    public float randomMotionVecZ;

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntitySquid a4;
        int a5 = a4.persistenceRequired.nextInt(3 + a2) + 1;
        int n = a3 = 0;
        while (n < a5) {
            a4.entityDropItem(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.SILVER.getDyeDamage()), 0.0f);
            n = ++a3;
        }
    }

    @Override
    public String getLivingSound() {
        return null;
    }

    @Override
    public Item getDropItem() {
        return null;
    }

    @Override
    public void applyEntityAttributes() {
        EntitySquid a;
        EntitySquid entitySquid = a;
        super.updateEntityActionState();
        entitySquid.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(10.0);
    }

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    public static boolean access$000(EntitySquid a) {
        return a.previousEquipment;
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntitySquid a2;
        if (a == 19) {
            a2.tentacleAngle = 0.0f;
            return;
        }
        super.handleStatusUpdate(a);
    }

    /*
     * WARNING - void declaration
     */
    public void func_175568_b(float f, float f2, float f3) {
        void a;
        void a2;
        EntitySquid a3;
        EntitySquid entitySquid = a3;
        a3.squidRotation = a2;
        entitySquid.randomMotionVecX = a;
        entitySquid.field_70871_bB = f3;
    }

    @Override
    public boolean isInWater() {
        EntitySquid a;
        if (a.prevSquidYaw > 45.0 && a.prevSquidYaw < (double)a.worldObj.getSkylightSubtracted() && super.getCanSpawnHere()) {
            return true;
        }
        return false;
    }

    @Override
    public float getEyeHeight() {
        return 0.4f;
    }

    @Override
    public boolean getCanSpawnHere() {
        EntitySquid a;
        return a.worldObj.handleMaterialAcceleration(a.getEntityBoundingBox().offset(0.0, -0.6f, 0.0), Material.coral, a);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onLivingUpdate() {
        v0 = a;
        super.enablePersistence();
        v0.prevSquidRotation = v0.randomMotionVecZ;
        v0.squidPitch = v0.prevSquidYaw;
        v0.lastTentacleAngle = v0.tentacleAngle;
        v0.randomMotionSpeed = v0.squidYaw;
        v0.tentacleAngle += a.rotationVelocity;
        if (!((double)v0.tentacleAngle > 6.283185307179586)) ** GOTO lbl22
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            v1 = a;
            a.tentacleAngle = 6.2831855f;
        } else {
            v2 = a;
            v2.tentacleAngle = (float)((double)v2.tentacleAngle - 6.283185307179586);
            if (v2.persistenceRequired.nextInt(10) == 0) {
                a.rotationVelocity = 1.0f / (a.persistenceRequired.nextFloat() + 1.0f) * 0.2f;
            }
            a.worldObj.setEntityState(a, (byte)19);
lbl22:
            // 2 sources

            v1 = a;
        }
        if (v1.previousEquipment) {
            if (a.tentacleAngle < 3.1415927f) {
                a = a.tentacleAngle / 3.1415927f;
                a.squidYaw = MathHelper.cos(a * a * 3.1415927f) * 3.1415927f * 0.25f;
                if ((double)a > 0.75) {
                    v3 = a;
                    v3.randomMotionVecY = 1.0f;
                    v3.prevSquidPitch = 1.0f;
                } else {
                    a.prevSquidPitch *= 0.8f;
                }
            } else {
                v4 = a;
                v4.squidYaw = 0.0f;
                v4.randomMotionVecY *= 0.9f;
                v4.prevSquidPitch *= 0.99f;
            }
            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                v5 = a;
                v6 = a;
                v5.dead = v5.squidRotation * v6.randomMotionVecY;
                v5.jumpMovementFactor = v6.randomMotionVecX * a.randomMotionVecY;
                v5.prevPosX = v5.field_70871_bB * a.randomMotionVecY;
            }
            v7 = a;
            a = MathHelper.sqrt_double(v7.dead * a.dead + a.prevPosX * a.prevPosX);
            v8 = a;
            v7.cameraPitch += (-((float)MathHelper.abs_max(v8.dead, a.prevPosX)) * 180.0f / 3.1415927f - a.cameraPitch) * 0.1f;
            v7.prevDistanceWalkedModified = v8.cameraPitch;
            v7.prevSquidYaw = (float)((double)v7.prevSquidYaw + 3.141592653589793 * (double)a.prevSquidPitch * 1.5);
            v7.randomMotionVecZ += (-((float)MathHelper.abs_max(a, a.jumpMovementFactor)) * 180.0f / 3.1415927f - a.randomMotionVecZ) * 0.1f;
            return;
        }
        v9 = a;
        v9.squidYaw = MathHelper.wrapAngleTo180_float(MathHelper.cos(v9.tentacleAngle)) * 3.1415927f * 0.25f;
        if (!v9.worldObj.scheduledUpdatesAreImmediate) {
            a.dead = 0.0;
            a.jumpMovementFactor -= 0.08;
            a.jumpMovementFactor *= 0.9800000190734863;
            a.prevPosX = 0.0;
        }
        a.randomMotionVecZ = (float)((double)a.randomMotionVecZ + (double)(-90.0f - a.randomMotionVecZ) * 0.02);
    }

    @Override
    public void moveEntityWithHeading(float f, float f2) {
        EntitySquid a;
        EntitySquid entitySquid = a;
        entitySquid.setPositionAndUpdate(this.dead, entitySquid.jumpMovementFactor, a.prevPosX);
    }

    public boolean func_175567_n() {
        EntitySquid a;
        if (a.squidRotation != 0.0f || a.randomMotionVecX != 0.0f || a.field_70871_bB != 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public String getHurtSound() {
        return null;
    }

    @Override
    public float getSoundVolume() {
        EntitySquid a;
        return a.width * 0.5f;
    }

    /*
     * WARNING - void declaration
     */
    public EntitySquid(World world) {
        void a;
        EntitySquid a2;
        EntitySquid entitySquid = a2;
        EntitySquid entitySquid2 = a2;
        super((World)a);
        entitySquid2.setAngles(0.95f, 0.95f);
        entitySquid.persistenceRequired.setSeed(1 + a2.getPortalCooldown());
        entitySquid.rotationVelocity = 1.0f / (a2.persistenceRequired.nextFloat() + 1.0f) * 0.2f;
        entitySquid.field_70871_bB.addTask(0, new EntitySquid$AIMoveRandom(a2));
    }

    @Override
    public String getDeathSound() {
        return null;
    }
}


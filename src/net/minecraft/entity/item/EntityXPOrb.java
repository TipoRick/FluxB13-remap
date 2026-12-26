/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityXPOrb
extends Entity {
    public int xpColor;
    public int xpOrbAge;
    private int delayBeforeCanPickup;
    public int xpOrbHealth;
    private int xpValue;
    private int xpTargetColor;
    private EntityPlayer closestPlayer;

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityXPOrb a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        EntityXPOrb entityXPOrb = a3;
        entityXPOrb.setOnFireFromLava();
        entityXPOrb.xpTargetColor = (int)((float)entityXPOrb.xpTargetColor - a2);
        if (entityXPOrb.xpTargetColor <= 0) {
            a3.preparePlayerToSpawn();
        }
        return false;
    }

    @Override
    public void entityInit() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityXPOrb a2;
        EntityXPOrb entityXPOrb = a2;
        void v1 = a;
        a2.xpTargetColor = v1.getShort("Health") & 0xFF;
        entityXPOrb.xpColor = v1.getShort("Age");
        entityXPOrb.xpValue = nBTTagCompound.getShort("Value");
    }

    public int getXpValue() {
        EntityXPOrb a;
        if (a.xpValue >= 2477) {
            return 10;
        }
        if (a.xpValue >= 1237) {
            return 9;
        }
        if (a.xpValue >= 617) {
            return 8;
        }
        if (a.xpValue >= 307) {
            return 7;
        }
        if (a.xpValue >= 149) {
            return 6;
        }
        if (a.xpValue >= 73) {
            return 5;
        }
        if (a.xpValue >= 37) {
            return 4;
        }
        if (a.xpValue >= 17) {
            return 3;
        }
        if (a.xpValue >= 7) {
            return 2;
        }
        if (a.xpValue >= 3) {
            return 1;
        }
        return 0;
    }

    public int getTextureByXP() {
        EntityXPOrb a;
        return a.xpValue;
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer a) {
        EntityXPOrb a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && a2.xpOrbHealth == 0 && a.xpCooldown == 0) {
            EntityXPOrb entityXPOrb = a2;
            EntityXPOrb entityXPOrb2 = a2;
            a.xpCooldown = 2;
            entityXPOrb2.worldObj.playSoundAtEntity(a, "random.orb", 0.1f, 0.5f * ((a2.rand.nextFloat() - a2.rand.nextFloat()) * 0.7f + 1.8f));
            a.onItemPickup(entityXPOrb2, 1);
            a.addExperienceLevel(entityXPOrb.xpValue);
            entityXPOrb.preparePlayerToSpawn();
        }
    }

    public static int getXPSplit(int a) {
        if (a >= 2477) {
            return 2477;
        }
        if (a >= 1237) {
            return 1237;
        }
        if (a >= 617) {
            return 617;
        }
        if (a >= 307) {
            return 307;
        }
        if (a >= 149) {
            return 149;
        }
        if (a >= 73) {
            return 73;
        }
        if (a >= 37) {
            return 37;
        }
        if (a >= 17) {
            return 17;
        }
        if (a >= 7) {
            return 7;
        }
        if (a >= 3) {
            return 3;
        }
        return 1;
    }

    @Override
    public boolean handleWaterMovement() {
        return false;
    }

    @Override
    public boolean canAttackWithItem() {
        EntityXPOrb a;
        return a.worldObj.handleMaterialAcceleration(a.getEntityBoundingBox(), Material.coral, a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityXPOrb(World world, double d, double d2, double d3, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityXPOrb a5;
        EntityXPOrb entityXPOrb = a5;
        EntityXPOrb entityXPOrb2 = a5;
        EntityXPOrb entityXPOrb3 = a5;
        super.setWorld((World)a4);
        a5.xpTargetColor = 5;
        entityXPOrb3.setAngles(0.5f, 0.5f);
        entityXPOrb3.setPosition((double)a3, (double)a2, (double)a);
        entityXPOrb2.prevDistanceWalkedModified = (float)(Math.random() * 360.0);
        entityXPOrb2.posY = (float)(Math.random() * (double)0.2f - (double)0.1f) * 2.0f;
        entityXPOrb.motionZ = (float)(Math.random() * 0.2) * 2.0f;
        entityXPOrb.prevPosX = (float)(Math.random() * (double)0.2f - (double)0.1f) * 2.0f;
        entityXPOrb.xpValue = n;
    }

    /*
     * WARNING - void declaration
     */
    public EntityXPOrb(World world) {
        super.setWorld((World)a);
        void a;
        EntityXPOrb a2;
        a2.xpTargetColor = 5;
        a2.setAngles(0.25f, 0.25f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityXPOrb a;
        void a2;
        void v0 = a2;
        a2.setShort("Health", (byte)a.xpTargetColor);
        v0.setShort("Age", (short)a.xpColor);
        v0.setShort("Value", (short)a.xpValue);
    }

    @Override
    public void onUpdate() {
        double a;
        EntityXPOrb a2;
        block11: {
            block13: {
                block12: {
                    EntityXPOrb entityXPOrb = a2;
                    super.onKillCommand();
                    if (entityXPOrb.xpOrbHealth > 0) {
                        --a2.xpOrbHealth;
                    }
                    EntityXPOrb entityXPOrb2 = a2;
                    entityXPOrb2.posX = entityXPOrb2.lastTickPosX;
                    entityXPOrb2.xpOrbAge = (int)entityXPOrb2.motionY;
                    entityXPOrb2.xpValue = (int)entityXPOrb2.posZ;
                    entityXPOrb2.motionZ -= (double)0.03f;
                    if (entityXPOrb2.worldObj.getBlockState(new BlockPos(a2)).getBlock().getMaterial() == Material.carpet) {
                        EntityXPOrb entityXPOrb3 = a2;
                        a2.motionZ = 0.2f;
                        a2.posY = (a2.rand.nextFloat() - a2.rand.nextFloat()) * 0.2f;
                        entityXPOrb3.prevPosX = (entityXPOrb3.rand.nextFloat() - a2.rand.nextFloat()) * 0.2f;
                        entityXPOrb3.playSound("random.fizz", 0.4f, 2.0f + a2.rand.nextFloat() * 0.4f);
                    }
                    EntityXPOrb entityXPOrb4 = a2;
                    EntityXPOrb entityXPOrb5 = a2;
                    entityXPOrb5.isOffsetPositionInLiquid(entityXPOrb4.lastTickPosX, (entityXPOrb5.getEntityBoundingBox().minZ + a2.getEntityBoundingBox().minY) / 2.0, a2.posZ);
                    a = 8.0;
                    if (entityXPOrb4.delayBeforeCanPickup >= a2.xpOrbAge - 20 + a2.getPortalCooldown() % 100) break block11;
                    if (a2.closestPlayer == null) break block12;
                    double d = a;
                    if (!(a2.closestPlayer.getDistanceSqToEntity(a2) > d * d)) break block13;
                }
                a2.closestPlayer = a2.worldObj.getClosestPlayerToEntity(a2, a);
            }
            a2.delayBeforeCanPickup = a2.xpOrbAge;
        }
        if (a2.closestPlayer != null && a2.closestPlayer.isUser()) {
            a2.closestPlayer = null;
        }
        if (a2.closestPlayer != null) {
            double d;
            EntityXPOrb entityXPOrb = a2;
            double a3 = (entityXPOrb.closestPlayer.movedDistance - a2.lastTickPosX) / a;
            EntityXPOrb entityXPOrb6 = a2;
            float a4 = (entityXPOrb.closestPlayer.renderOffsetY + (double)entityXPOrb6.closestPlayer.getAbsorptionAmount() - a2.motionY) / a;
            double a5 = (entityXPOrb6.closestPlayer.limbSwingAmount - a2.posZ) / a;
            double d2 = a3;
            float f = a4;
            double d3 = a5;
            double a6 = Math.sqrt(d2 * d2 + f * f + d3 * d3);
            double a7 = 1.0 - a6;
            if (d > 0.0) {
                double d4 = a7;
                a7 = d4 * d4;
                EntityXPOrb entityXPOrb7 = a2;
                entityXPOrb7.posY += a3 / a6 * a7 * 0.1;
                entityXPOrb7.motionZ += a4 / a6 * a7 * 0.1;
                entityXPOrb7.prevPosX += a5 / a6 * a7 * 0.1;
            }
        }
        EntityXPOrb entityXPOrb = a2;
        entityXPOrb.setPositionAndUpdate(a2.posY, entityXPOrb.motionZ, a2.prevPosX);
        float a8 = 0.98f;
        if (a2.isCollidedHorizontally) {
            a8 = a2.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a2.lastTickPosX), (int)(MathHelper.floor_double((double)a2.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a2.posZ))).getBlock().blockParticleGravity * 0.98f;
        }
        EntityXPOrb entityXPOrb8 = a2;
        entityXPOrb8.posY *= (double)a8;
        entityXPOrb8.motionZ *= (double)0.98f;
        entityXPOrb8.prevPosX *= (double)a8;
        if (entityXPOrb8.isCollidedHorizontally) {
            a2.motionZ *= (double)-0.9f;
        }
        EntityXPOrb entityXPOrb9 = a2;
        ++entityXPOrb9.xpOrbAge;
        ++entityXPOrb9.xpColor;
        if (entityXPOrb9.xpColor >= 6000) {
            a2.preparePlayerToSpawn();
        }
    }

    @Override
    public int getBrightnessForRender(float a) {
        EntityXPOrb a2;
        float a3 = 0.5f;
        a3 = MathHelper.clamp_float(0.5f, 0.0f, 1.0f);
        int a4 = super.getBrightnessForRender(a);
        int a5 = a4 & 0xFF;
        int a6 = a4 >> 16 & 0xFF;
        if ((a5 += (int)(a3 * 15.0f * 16.0f)) > 240) {
            a5 = 240;
        }
        return a5 | a6 << 16;
    }

    @Override
    public void dealFireDamage(int a) {
        EntityXPOrb a2;
        a2.attackEntityFrom(DamageSource.generic, a);
    }
}


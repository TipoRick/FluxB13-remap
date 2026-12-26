/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityThrowable
extends Entity
implements IProjectile {
    private String throwerName;
    private EntityLivingBase thrower;
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    public boolean inGround;
    private int throwableShake;
    public int ticksInGround;
    private int ticksInAir;

    public EntityThrowable(World a, EntityLivingBase a2) {
        EntityThrowable a3;
        EntityThrowable entityThrowable = a3;
        EntityThrowable entityThrowable2 = a3;
        EntityThrowable entityThrowable3 = a3;
        EntityThrowable entityThrowable4 = a3;
        EntityThrowable entityThrowable5 = a3;
        EntityThrowable entityThrowable6 = a3;
        super.setWorld(a);
        entityThrowable6.zTile = -1;
        entityThrowable6.throwableShake = -1;
        entityThrowable5.xTile = -1;
        entityThrowable5.thrower = a2;
        entityThrowable4.setAngles(0.25f, 0.25f);
        EntityLivingBase entityLivingBase = a2;
        entityThrowable3.setLocationAndAngles(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount, entityLivingBase.prevDistanceWalkedModified, (float)entityLivingBase.isJumping);
        entityThrowable4.lastTickPosX -= (double)(MathHelper.sqrt_float(a3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityThrowable3.motionY -= (double)0.1f;
        entityThrowable3.posZ -= (double)(MathHelper.cos(a3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityThrowable2.setPosition(entityThrowable2.lastTickPosX, a3.motionY, a3.posZ);
        float a4 = 0.4f;
        EntityThrowable entityThrowable7 = a3;
        entityThrowable.posY = -MathHelper.cos(entityThrowable2.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float((float)(entityThrowable7.thrower / 180.0f * (float)Math.PI)) * a4;
        entityThrowable.prevPosX = MathHelper.sqrt_float(entityThrowable7.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float((float)(a3.thrower / 180.0f * (float)Math.PI)) * a4;
        entityThrowable.motionZ = -MathHelper.cos((float)((entityThrowable.thrower + a3.getVelocity()) / 180.0f * (float)Math.PI)) * a4;
        entityThrowable.setThrowableHeading(entityThrowable.posY, a3.motionZ, a3.prevPosX, a3.getInaccuracy(), 1.0f);
    }

    @Override
    public void entityInit() {
    }

    @Override
    public void setThrowableHeading(double a, double a2, double a3, float a4, float a5) {
        EntityThrowable a6;
        double d = a;
        double d2 = a2;
        double d3 = a3;
        float a7 = MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
        a /= (double)a7;
        a2 /= (double)a7;
        a3 /= (double)a7;
        a += a6.rand.nextGaussian() * (double)0.0075f * (double)a5;
        a2 += a6.rand.nextGaussian() * (double)0.0075f * (double)a5;
        a3 += a6.rand.nextGaussian() * (double)0.0075f * (double)a5;
        EntityThrowable entityThrowable = a6;
        EntityThrowable entityThrowable2 = a6;
        entityThrowable2.posY = a *= (double)a4;
        entityThrowable2.motionZ = a2 *= (double)a4;
        entityThrowable.prevPosX = a3 *= (double)a4;
        double d4 = a3;
        float a8 = MathHelper.sqrt_double(a * a + d4 * d4);
        entityThrowable.prevRotationYaw = entityThrowable.prevDistanceWalkedModified = (float)(MathHelper.abs_max(a, a3) * 180.0 / Math.PI);
        EntityThrowable entityThrowable3 = a6;
        float f = (float)(MathHelper.abs_max(a2, a8) * 180.0 / Math.PI);
        entityThrowable3.thrower = (EntityLivingBase)f;
        entityThrowable3.yTile = (int)f;
        a6.ticksInAir = 0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityThrowable entityThrowable;
        EntityThrowable a;
        void a2;
        void v0 = a2;
        EntityThrowable entityThrowable2 = a;
        entityThrowable2.zTile = a2.getShort("xTile");
        entityThrowable2.throwableShake = a2.getShort("yTile");
        a.xTile = v0.getShort("zTile");
        if (v0.hasKey("inTile", 8)) {
            entityThrowable = a;
            a.inTile = Block.getBlockFromName(a2.getString("inTile"));
        } else {
            entityThrowable = a;
            a.inTile = Block.getBlockById(a2.getByte("inTile") & 0xFF);
        }
        entityThrowable.ticksInGround = a2.getByte("shake") & 0xFF;
        a.inGround = a2.getByte("inGround") == 1;
        a.thrower = null;
        a.throwerName = a2.getString("ownerName");
        if (a.throwerName != null && a.throwerName.length() == 0) {
            a.throwerName = null;
        }
        a.thrower = a.getThrower();
    }

    /*
     * WARNING - void declaration
     */
    public EntityThrowable(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        EntityThrowable a4;
        EntityThrowable entityThrowable = a4;
        EntityThrowable entityThrowable2 = a4;
        EntityThrowable entityThrowable3 = a4;
        super.setWorld((World)a3);
        entityThrowable3.zTile = -1;
        entityThrowable3.throwableShake = -1;
        entityThrowable2.xTile = -1;
        entityThrowable2.ticksInAir = 0;
        entityThrowable.setAngles(0.25f, 0.25f);
        entityThrowable.setPosition(d, (double)a2, (double)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setVelocity(double d, double d2, double d3) {
        EntityThrowable a;
        void a2;
        void a3;
        a.posY = a3;
        a.motionZ = a2;
        a.prevPosX = d3;
        if (a.yTile == 0.0f && a.prevRotationYaw == 0.0f) {
            void a4;
            void v0 = a3;
            void v1 = a4;
            float a5 = MathHelper.sqrt_double((double)(v0 * v0 + v1 * v1));
            EntityThrowable entityThrowable = a;
            entityThrowable.prevRotationYaw = entityThrowable.prevDistanceWalkedModified = (float)(MathHelper.abs_max((double)a3, (double)a4) * 180.0 / Math.PI);
            EntityThrowable entityThrowable2 = a;
            float f = (float)(MathHelper.abs_max((double)a2, a5) * 180.0 / Math.PI);
            entityThrowable2.thrower = (EntityLivingBase)f;
            entityThrowable2.yTile = (int)f;
        }
    }

    public float getVelocity() {
        return 0.0f;
    }

    public EntityLivingBase getThrower() {
        EntityThrowable a;
        if (a.thrower == null && a.throwerName != null && a.throwerName.length() > 0) {
            EntityThrowable entityThrowable = a;
            a.thrower = a.worldObj.getPlayerEntityByName(entityThrowable.throwerName);
            if (entityThrowable.thrower == null && a.worldObj instanceof WorldServer) {
                try {
                    Entity a2 = ((WorldServer)a.worldObj).getEntityFromUuid(UUID.fromString(a.throwerName));
                    if (a2 instanceof EntityLivingBase) {
                        a.thrower = (EntityLivingBase)a2;
                    }
                }
                catch (Throwable a3) {
                    a.thrower = null;
                }
            }
        }
        return a.thrower;
    }

    public float getInaccuracy() {
        return 1.5f;
    }

    public abstract void onImpact(MovingObjectPosition var1);

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityThrowable a;
        void a2;
        void v0 = a2;
        a2.setShort("xTile", (short)a.zTile);
        v0.setShort("yTile", (short)a.throwableShake);
        v0.setShort("zTile", (short)a.xTile);
        ResourceLocation a3 = (ResourceLocation)Block.blockRegistry.getNameForObject(a.inTile);
        a2.setString("inTile", a3 == null ? "" : a3.getResourcePath());
        void v1 = a2;
        v1.setByte("shake", (byte)a.ticksInGround);
        v1.setByte("inGround", (byte)(a.inGround ? 1 : 0));
        if ((a.throwerName == null || a.throwerName.length() == 0) && a.thrower instanceof EntityPlayer) {
            a.throwerName = a.thrower.getSplashSound();
        }
        a2.setString("ownerName", a.throwerName == null ? "" : a.throwerName);
    }

    public float getGravityVelocity() {
        return 0.03f;
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        EntityThrowable a2;
        double a3 = a2.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(a3)) {
            a3 = 4.0;
        }
        double d = a3 *= 64.0;
        if (a < d * d) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityThrowable(World world) {
        void a;
        EntityThrowable a2;
        EntityThrowable entityThrowable = a2;
        super.setWorld((World)a);
        entityThrowable.zTile = -1;
        entityThrowable.throwableShake = -1;
        a2.xTile = -1;
        a2.setAngles(0.25f, 0.25f);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onUpdate() {
        block20: {
            v0 = a;
            v0.motionX = v0.lastTickPosX;
            v0.lastTickPosY = v0.motionY;
            v0.prevPosZ = v0.posZ;
            super.onKillCommand();
            if (v0.ticksInGround > 0) {
                --a.ticksInGround;
            }
            if (a.inGround) {
                v1 = a;
                if (a.worldObj.getBlockState(new BlockPos(v1.zTile, v1.throwableShake, a.xTile)).getBlock() == a.inTile) {
                    v2 = a;
                    ++v2.ticksInAir;
                    if (v2.ticksInAir == 1200) {
                        a.preparePlayerToSpawn();
                    }
                    return;
                }
                v3 = a;
                a.inGround = false;
                a.posY *= (double)(a.rand.nextFloat() * 0.2f);
                v3.motionZ *= (double)(a.rand.nextFloat() * 0.2f);
                v3.prevPosX *= (double)(a.rand.nextFloat() * 0.2f);
                v3.ticksInAir = 0;
                a.yTile = 0;
            } else {
                ++a.yTile;
            }
            a = new Vec3(a.lastTickPosX, a.motionY, a.posZ);
            a = new Vec3(a.lastTickPosX + a.posY, a.motionY + a.motionZ, a.posZ + a.prevPosX);
            a = a.worldObj.rayTraceBlocks(a, a);
            a = new Vec3(a.lastTickPosX, a.motionY, a.posZ);
            a = new Vec3(a.lastTickPosX + a.posY, a.motionY + a.motionZ, a.posZ + a.prevPosX);
            if (a != null) {
                a = new Vec3(a.hitVec.zCoord, a.hitVec.yCoord, a.hitVec.xCoord);
            }
            if (a.worldObj.scheduledUpdatesAreImmediate) break block20;
            var4_4 = null;
            v4 = a;
            a = a.worldObj.getCollidingBoundingBoxes(v4, v4.getEntityBoundingBox().contract(a.posY, a.motionZ, a.prevPosX).offset(1.0, 1.0, 1.0));
            a = 0.0;
            a = v4.getThrower();
            v5 = a = 0;
            while (v5 < a.size()) {
                block21: {
                    block22: {
                        a = (Entity)a.get(a);
                        if (!a.isImmuneToExplosions()) break block21;
                        if (a != a) break block22;
                        if (a.yTile < 5) break block21;
                    }
                    a = 0.3f;
                    a = a.getEntityBoundingBox().offset(a, a, a).calculateIntercept(a, a);
                    if (a != null && ((a = a.dotProduct(a.hitVec)) < a || a == 0.0)) {
                        a = a;
                        a = a;
                    }
                }
                v5 = ++a;
            }
            if (a != null) {
                a = new MovingObjectPosition(a);
            }
        }
        if (a == null) ** GOTO lbl79
        if (a.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY && a.worldObj.getBlockState(a.getBlockPos()).getBlock() == Blocks.portal) {
            v6 = a;
            v7 = v6;
            v6.setPortal(a.getBlockPos());
        } else {
            a.onImpact(a);
lbl79:
            // 2 sources

            v7 = a;
        }
        v7.lastTickPosX += a.posY;
        v8 = a;
        v9 = v8;
        v8.motionY += a.motionZ;
        v8.posZ += a.prevPosX;
        a = MathHelper.sqrt_double(v8.posY * a.posY + a.prevPosX * a.prevPosX);
        v8.prevDistanceWalkedModified = (float)(MathHelper.abs_max(v8.posY, a.prevPosX) * 180.0 / 3.141592653589793);
        v8.thrower = (EntityLivingBase)((float)(MathHelper.abs_max(v8.motionZ, a) * 180.0 / 3.141592653589793));
        while (v9.thrower - a.yTile < -180.0f) {
            v10 = a;
            v9 = v10;
            v10.yTile -= 360.0f;
        }
        v11 = a;
        while (v11.thrower - a.yTile >= 180.0f) {
            v12 = a;
            v11 = v12;
            v12.yTile += 360.0f;
        }
        v13 = a;
        while (v13.prevDistanceWalkedModified - a.prevRotationYaw < -180.0f) {
            v14 = a;
            v13 = v14;
            v14.prevRotationYaw -= 360.0f;
        }
        v15 = a;
        while (v15.prevDistanceWalkedModified - a.prevRotationYaw >= 180.0f) {
            v16 = a;
            v15 = v16;
            v16.prevRotationYaw += 360.0f;
        }
        v17 = a;
        v18 = a;
        a.thrower = (EntityLivingBase)(v18.yTile + (v18.thrower - a.yTile) * 0.2f);
        v19 = a;
        v17.prevDistanceWalkedModified = v17.prevRotationYaw + (v19.prevDistanceWalkedModified - v19.prevRotationYaw) * 0.2f;
        a = 0.99f;
        a = v17.getGravityVelocity();
        if (a.canBeCollidedWith()) {
            v20 = a = 0;
            while (true) {
                if (v20 >= 4) break;
                a = 0.25f;
                a.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.lastTickPosX - a.posY * (double)a, a.motionY - a.motionZ * (double)a, a.posZ - a.prevPosX * (double)a, a.posY, a.motionZ, a.prevPosX, new int[0]);
                v20 = ++a;
            }
            a = 0.8f;
        }
        v21 = a;
        v21.posY *= (double)a;
        v21.motionZ *= (double)a;
        v21.prevPosX *= (double)a;
        v21.motionZ -= (double)a;
        v21.setPosition(v21.lastTickPosX, a.motionY, a.posZ);
    }
}


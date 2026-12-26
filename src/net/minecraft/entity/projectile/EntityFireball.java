/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public abstract class EntityFireball
extends Entity {
    public double accelerationX;
    private Block inTile;
    private int xTile;
    public EntityLivingBase shootingEntity;
    private boolean inGround;
    private int yTile;
    private int zTile;
    private int ticksAlive;
    public double accelerationY;
    public double accelerationZ;
    private int ticksInAir;

    @Override
    public void entityInit() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityFireball entityFireball;
        EntityFireball a;
        void a2;
        void v0 = a2;
        EntityFireball entityFireball2 = a;
        entityFireball2.yTile = a2.getShort("xTile");
        entityFireball2.zTile = a2.getShort("yTile");
        a.ticksAlive = v0.getShort("zTile");
        if (v0.hasKey("inTile", 8)) {
            entityFireball = a;
            a.inTile = Block.getBlockFromName(a2.getString("inTile"));
        } else {
            entityFireball = a;
            a.inTile = Block.getBlockById(a2.getByte("inTile") & 0xFF);
        }
        entityFireball.inGround = a2.getByte("inGround") == 1;
        if (a2.hasKey("direction", 9)) {
            NBTTagList a3 = a2.getTagList("direction", 6);
            EntityFireball entityFireball3 = a;
            NBTTagList nBTTagList = a3;
            a.posY = nBTTagList.getDoubleAt(0);
            entityFireball3.motionZ = nBTTagList.getDoubleAt(1);
            entityFireball3.prevPosX = a3.getDoubleAt(2);
            return;
        }
        a.preparePlayerToSpawn();
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    public float getMotionFactor() {
        return 1.0f;
    }

    public EntityFireball(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        EntityFireball a8;
        EntityFireball entityFireball = a8;
        double d = a2;
        EntityFireball entityFireball2 = a8;
        super.setWorld(a);
        entityFireball2.yTile = -1;
        entityFireball2.zTile = -1;
        a8.ticksAlive = -1;
        a8.setAngles(1.0f, 1.0f);
        EntityFireball entityFireball3 = a8;
        a8.setLocationAndAngles(d, a3, a4, entityFireball3.prevDistanceWalkedModified, (float)entityFireball3.shootingEntity);
        a8.setPosition(d, a3, a4);
        double d2 = a6;
        double d3 = a7;
        double a9 = MathHelper.sqrt_double(a5 * a5 + d2 * d2 + d3 * d3);
        a8.accelerationZ = a5 / a9 * 0.1;
        entityFireball.accelerationY = a6 / a9 * 0.1;
        entityFireball.accelerationX = a7 / a9 * 0.1;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityFireball a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        a3.setOnFireFromLava();
        if (a.getSourceOfDamage() != null) {
            Vec3 a4 = a.getSourceOfDamage().getLookVec();
            if (a4 != null) {
                EntityFireball entityFireball = a3;
                Vec3 vec3 = a4;
                a3.posY = vec3.zCoord;
                a3.motionZ = vec3.yCoord;
                entityFireball.prevPosX = a4.xCoord;
                entityFireball.accelerationZ = a3.posY * 0.1;
                entityFireball.accelerationY = entityFireball.motionZ * 0.1;
                entityFireball.accelerationX = entityFireball.prevPosX * 0.1;
            }
            if (a.getSourceOfDamage() instanceof EntityLivingBase) {
                a3.shootingEntity = (EntityLivingBase)a.getSourceOfDamage();
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityFireball(World world) {
        void a;
        EntityFireball a2;
        EntityFireball entityFireball = a2;
        super.setWorld((World)a);
        entityFireball.yTile = -1;
        entityFireball.zTile = -1;
        a2.ticksAlive = -1;
        a2.setAngles(1.0f, 1.0f);
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        EntityFireball a2;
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

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    public abstract void onImpact(MovingObjectPosition var1);

    @Override
    public float getBrightness(float a) {
        return 1.0f;
    }

    @Override
    public float getCollisionBorderSize() {
        return 0.95f;
    }

    @Override
    public void onUpdate() {
        EntityFireball a;
        block18: {
            int a2;
            if (!a.worldObj.scheduledUpdatesAreImmediate && (a.shootingEntity != null && a.shootingEntity.prevMovedDistance != false || !a.worldObj.isWater(new BlockPos(a)))) break block18;
            EntityFireball entityFireball = a;
            super.onKillCommand();
            entityFireball.travelToDimension(1);
            if (a.inGround) {
                EntityFireball entityFireball2 = a;
                if (a.worldObj.getBlockState(new BlockPos(entityFireball2.yTile, entityFireball2.zTile, a.ticksAlive)).getBlock() == a.inTile) {
                    EntityFireball entityFireball3 = a;
                    ++entityFireball3.ticksInAir;
                    if (entityFireball3.ticksInAir == 600) {
                        a.preparePlayerToSpawn();
                    }
                    return;
                }
                EntityFireball entityFireball4 = a;
                a.inGround = false;
                a.posY *= (double)(a.rand.nextFloat() * 0.2f);
                entityFireball4.motionZ *= (double)(a.rand.nextFloat() * 0.2f);
                entityFireball4.prevPosX *= (double)(a.rand.nextFloat() * 0.2f);
                entityFireball4.ticksInAir = 0;
                a.xTile = 0;
            } else {
                ++a.xTile;
            }
            Vec3 a3 = new Vec3(a.lastTickPosX, a.motionY, a.posZ);
            Vec3 a4 = new Vec3(a.lastTickPosX + a.posY, a.motionY + a.motionZ, a.posZ + a.prevPosX);
            MovingObjectPosition a5 = a.worldObj.rayTraceBlocks(a3, a4);
            a3 = new Vec3(a.lastTickPosX, a.motionY, a.posZ);
            a4 = new Vec3(a.lastTickPosX + a.posY, a.motionY + a.motionZ, a.posZ + a.prevPosX);
            if (a5 != null) {
                a4 = new Vec3(a5.hitVec.zCoord, a5.hitVec.yCoord, a5.hitVec.xCoord);
            }
            Entity a6 = null;
            EntityFireball entityFireball5 = a;
            List a7 = a.worldObj.getCollidingBoundingBoxes(entityFireball5, a.getEntityBoundingBox().contract(entityFireball5.posY, a.motionZ, a.prevPosX).offset(1.0, 1.0, 1.0));
            double a8 = 0.0;
            int n = a2 = 0;
            while (n < a7.size()) {
                block19: {
                    double a9;
                    Entity a10;
                    block20: {
                        a10 = (Entity)a7.get(a2);
                        if (!a10.isImmuneToExplosions()) break block19;
                        if (!a10.isEntityEqual(a.shootingEntity)) break block20;
                        if (a.xTile < 25) break block19;
                    }
                    float a11 = 0.3f;
                    AxisAlignedBB a12 = a10.getEntityBoundingBox().offset(a11, a11, a11);
                    MovingObjectPosition a13 = a12.calculateIntercept(a3, a4);
                    if (a13 != null && ((a9 = a3.dotProduct(a13.hitVec)) < a8 || a8 == 0.0)) {
                        a6 = a10;
                        a8 = a9;
                    }
                }
                n = ++a2;
            }
            if (a6 != null) {
                a5 = new MovingObjectPosition(a6);
            }
            if (a5 != null) {
                a.onImpact(a5);
            }
            EntityFireball entityFireball6 = a;
            EntityFireball entityFireball7 = entityFireball6;
            entityFireball6.lastTickPosX += a.posY;
            entityFireball6.motionY += a.motionZ;
            entityFireball6.posZ += a.prevPosX;
            float a22 = MathHelper.sqrt_double(entityFireball6.posY * a.posY + a.prevPosX * a.prevPosX);
            entityFireball6.prevDistanceWalkedModified = (float)(MathHelper.abs_max(entityFireball6.prevPosX, a.posY) * 180.0 / Math.PI) + 90.0f;
            entityFireball6.shootingEntity = (EntityLivingBase)((float)(MathHelper.abs_max(a22, a.motionZ) * 180.0 / Math.PI) - 90.0f);
            while (entityFireball7.shootingEntity - a.yTile < -180.0f) {
                EntityFireball entityFireball8 = a;
                entityFireball7 = entityFireball8;
                entityFireball8.yTile -= 360.0f;
            }
            EntityFireball entityFireball9 = a;
            while (entityFireball9.shootingEntity - a.yTile >= 180.0f) {
                EntityFireball entityFireball10 = a;
                entityFireball9 = entityFireball10;
                entityFireball10.yTile += 360.0f;
            }
            EntityFireball entityFireball11 = a;
            while (entityFireball11.prevDistanceWalkedModified - a.prevRotationYaw < -180.0f) {
                EntityFireball entityFireball12 = a;
                entityFireball11 = entityFireball12;
                entityFireball12.prevRotationYaw -= 360.0f;
            }
            EntityFireball entityFireball13 = a;
            while (entityFireball13.prevDistanceWalkedModified - a.prevRotationYaw >= 180.0f) {
                EntityFireball entityFireball14 = a;
                entityFireball13 = entityFireball14;
                entityFireball14.prevRotationYaw += 360.0f;
            }
            EntityFireball entityFireball15 = a;
            EntityFireball entityFireball16 = a;
            entityFireball15.shootingEntity = (EntityLivingBase)(entityFireball15.yTile + (entityFireball16.shootingEntity - a.yTile) * 0.2f);
            EntityFireball entityFireball17 = a;
            entityFireball15.prevDistanceWalkedModified = entityFireball16.prevRotationYaw + (entityFireball17.prevDistanceWalkedModified - entityFireball17.prevRotationYaw) * 0.2f;
            float a14 = entityFireball15.getCollisionBorderSize();
            if (entityFireball15.canBeCollidedWith()) {
                int a15;
                int n2 = a15 = 0;
                while (true) {
                    if (n2 >= 4) break;
                    float a16 = 0.25f;
                    a.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.lastTickPosX - a.posY * (double)a16, a.motionY - a.motionZ * (double)a16, a.posZ - a.prevPosX * (double)a16, a.posY, a.motionZ, a.prevPosX, new int[0]);
                    n2 = ++a15;
                }
                a14 = 0.8f;
            }
            EntityFireball entityFireball18 = a;
            entityFireball18.posY += a.accelerationZ;
            entityFireball18.motionZ += a.accelerationY;
            entityFireball18.prevPosX += a.accelerationX;
            entityFireball18.posY *= (double)a14;
            entityFireball18.motionZ *= (double)a14;
            entityFireball18.prevPosX *= (double)a14;
            entityFireball18.worldObj.spawnParticle(EnumParticleTypes.SLIME, a.lastTickPosX, a.motionY + 0.5, a.posZ, 0.0, 0.0, 0.0, new int[0]);
            entityFireball18.setPosition(entityFireball18.lastTickPosX, a.motionY, a.posZ);
            return;
        }
        a.preparePlayerToSpawn();
    }

    /*
     * WARNING - void declaration
     */
    public EntityFireball(World a, EntityLivingBase a2, double a3, double a4, double a5) {
        void a6;
        EntityFireball a7;
        EntityFireball entityFireball = a7;
        EntityFireball entityFireball2 = a7;
        EntityFireball entityFireball3 = a7;
        EntityFireball entityFireball4 = a7;
        super.setWorld(a);
        entityFireball4.yTile = -1;
        entityFireball4.zTile = -1;
        entityFireball3.ticksAlive = -1;
        entityFireball3.shootingEntity = a2;
        entityFireball2.setAngles(1.0f, 1.0f);
        EntityLivingBase entityLivingBase = a2;
        entityFireball2.setLocationAndAngles(a2.movedDistance, (double)a2.entityLivingToAttack, a2.limbSwingAmount, entityLivingBase.prevDistanceWalkedModified, (float)entityLivingBase.isJumping);
        a7.setPosition(entityFireball2.lastTickPosX, a7.motionY, a7.posZ);
        a7.prevPosX = 0.0;
        entityFireball.motionZ = 0.0;
        entityFireball.posY = 0.0;
        double d = a3 += a7.rand.nextGaussian() * 0.4;
        double d2 = a4 += a7.rand.nextGaussian() * 0.4;
        double d3 = a5 += a7.rand.nextGaussian() * 0.4;
        double d4 = MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
        EntityFireball entityFireball5 = a7;
        a7.accelerationZ = a3 / a6 * 0.1;
        entityFireball5.accelerationY = a4 / a6 * 0.1;
        entityFireball5.accelerationX = a5 / a6 * 0.1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityFireball a;
        void a2;
        void v0 = a2;
        a2.setShort("xTile", (short)a.yTile);
        v0.setShort("yTile", (short)a.zTile);
        v0.setShort("zTile", (short)a.ticksAlive);
        ResourceLocation a3 = (ResourceLocation)Block.blockRegistry.getNameForObject(a.inTile);
        a2.setString("inTile", a3 == null ? "" : a3.getResourcePath());
        a2.setByte("inGround", (byte)(a.inGround ? 1 : 0));
        double[] dArray = new double[3];
        dArray[0] = a.posY;
        dArray[1] = a.motionZ;
        dArray[2] = a.prevPosX;
        a2.setTag("direction", a.newDoubleNBTList(dArray));
    }
}


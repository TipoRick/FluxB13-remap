/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityArrow
extends Entity
implements IProjectile {
    private int xTile;
    public int yTile;
    private int zTile;
    private int inData;
    private int canBePickedUp;
    private int arrowShake;
    private Block inTile;
    private double damage;
    public int ticksInGround;
    private boolean inGround;
    public Entity shootingEntity;
    private int ticksInAir;
    private int knockbackStrength;

    /*
     * Unable to fully structure code
     */
    @Override
    public void onCollideWithPlayer(EntityPlayer a) {
        block5: {
            if (a.worldObj.scheduledUpdatesAreImmediate || !a.inGround || a.ticksInGround > 0) break block5;
            if (a.yTile == 1) ** GOTO lbl-1000
            if (a.yTile == 2 && a.capabilities.isCreativeMode) lbl-1000:
            // 2 sources

            {
                v0 = true;
            } else {
                v0 = false;
            }
            a = v0;
            if (a.yTile == 1) {
                if (!a.inventory.addItemStackToInventory(new ItemStack(Items.repeater, 1))) {
                    a = false;
                }
            }
            if (a) {
                v1 = a;
                v1.playSound("random.pop", 0.2f, ((a.zTile.nextFloat() - a.zTile.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                a.onItemPickup(v1, 1);
                v1.preparePlayerToSpawn();
            }
        }
    }

    public void setKnockbackStrength(int a) {
        a.xTile = a;
    }

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void entityInit() {
        block44: {
            Object a;
            float a22;
            Object a3;
            int a4;
            Object a5;
            EntityArrow a6;
            block42: {
                block43: {
                    EntityArrow entityArrow = a6;
                    super.onKillCommand();
                    if (entityArrow.damage == 0.0f && a6.prevRotationYaw == 0.0f) {
                        void a7;
                        EntityArrow entityArrow2 = a6;
                        float f = MathHelper.sqrt_double(entityArrow2.posY * a6.posY + a6.prevPosX * a6.prevPosX);
                        entityArrow2.prevRotationYaw = a6.prevDistanceWalkedModified = (float)(MathHelper.abs_max(entityArrow2.posY, a6.prevPosX) * 180.0 / Math.PI);
                        float f2 = (float)(MathHelper.abs_max(a6.motionZ, (double)a7) * 180.0 / Math.PI);
                        a6.arrowShake = (int)f2;
                        a6.damage = f2;
                    }
                    EntityArrow entityArrow3 = a6;
                    BlockPos a8 = new BlockPos(entityArrow3.ticksInAir, entityArrow3.canBePickedUp, a6.zTile);
                    IBlockState a9 = a6.worldObj.getBlockState(a8);
                    Block a10 = a9.getBlock();
                    if (a10.getMaterial() != Material.clay) {
                        Block block = a10;
                        block.setBlockBoundsBasedOnState(a6.worldObj, a8);
                        a5 = block.getCollisionBoundingBox(a6.worldObj, a8, a9);
                        if (a5 != null) {
                            if (((AxisAlignedBB)a5).isVecInside(new Vec3(a6.lastTickPosX, a6.motionY, a6.posZ))) {
                                a6.inGround = true;
                            }
                        }
                    }
                    if (a6.ticksInGround > 0) {
                        --a6.ticksInGround;
                    }
                    if (!a6.inGround) break block42;
                    Block block = a10;
                    int a11 = block.getStateId(a9);
                    if (block != a6.inTile || a11 != a6.knockbackStrength) break block43;
                    EntityArrow entityArrow4 = a6;
                    ++entityArrow4.arrowShake;
                    if (entityArrow4.arrowShake >= 1200) {
                        a6.preparePlayerToSpawn();
                        return;
                    }
                    break block44;
                }
                EntityArrow entityArrow = a6;
                a6.inGround = false;
                a6.posY *= (double)(a6.zTile.nextFloat() * 0.2f);
                entityArrow.motionZ *= (double)(a6.zTile.nextFloat() * 0.2f);
                entityArrow.prevPosX *= (double)(a6.zTile.nextFloat() * 0.2f);
                entityArrow.arrowShake = 0;
                a6.inData = 0;
                return;
            }
            EntityArrow entityArrow = a6;
            ++entityArrow.inData;
            a5 = new Vec3(a6.lastTickPosX, a6.motionY, a6.posZ);
            Vec3 a12 = new Vec3(a6.lastTickPosX + a6.posY, a6.motionY + a6.motionZ, a6.posZ + a6.prevPosX);
            MovingObjectPosition a13 = entityArrow.worldObj.rayTraceBlocks((Vec3)a5, a12, false, true, false);
            a5 = new Vec3(a6.lastTickPosX, a6.motionY, a6.posZ);
            a12 = new Vec3(a6.lastTickPosX + a6.posY, a6.motionY + a6.motionZ, a6.posZ + a6.prevPosX);
            if (a13 != null) {
                a12 = new Vec3(a13.hitVec.zCoord, a13.hitVec.yCoord, a13.hitVec.xCoord);
            }
            Object a14 = null;
            EntityArrow entityArrow5 = a6;
            List a15 = a6.worldObj.getCollidingBoundingBoxes(entityArrow5, a6.getEntityBoundingBox().contract(entityArrow5.posY, a6.motionZ, a6.prevPosX).offset(1.0, 1.0, 1.0));
            double a16 = 0.0;
            int n = a4 = 0;
            while (n < a15.size()) {
                block45: {
                    double a17;
                    block46: {
                        a3 = (Entity)a15.get(a4);
                        if (!((Entity)a3).isImmuneToExplosions()) break block45;
                        if (a3 != a6.shootingEntity) break block46;
                        if (a6.inData < 5) break block45;
                    }
                    a22 = 0.3f;
                    a = ((Entity)a3).getEntityBoundingBox().offset(a22, a22, a22);
                    MovingObjectPosition a18 = ((AxisAlignedBB)a).calculateIntercept((Vec3)a5, a12);
                    if (a18 != null && ((a17 = ((Vec3)a5).dotProduct(a18.hitVec)) < a16 || a16 == 0.0)) {
                        a14 = a3;
                        a16 = a17;
                    }
                }
                n = ++a4;
            }
            if (a14 != null) {
                a13 = new MovingObjectPosition((Entity)a14);
            }
            if (a13 != null && a13.entityHit != null && a13.entityHit instanceof EntityPlayer) {
                EntityPlayer a19 = (EntityPlayer)a13.entityHit;
                if (a19.capabilities.allowFlying || a6.shootingEntity instanceof EntityPlayer && !((EntityPlayer)a6.shootingEntity).canAttackPlayer(a19)) {
                    a13 = null;
                }
            }
            if (a13 != null) {
                if (a13.entityHit != null) {
                    EntityArrow entityArrow6;
                    DamageSource a22;
                    EntityArrow entityArrow7 = a6;
                    float a20 = MathHelper.sqrt_double(a6.posY * entityArrow7.posY + a6.motionZ * a6.motionZ + a6.prevPosX * a6.prevPosX);
                    int a21 = MathHelper.ceiling_double_int((double)a20 * a6.damage);
                    if (entityArrow7.getIsCritical()) {
                        int n2 = a21;
                        a21 = n2 + a6.zTile.nextInt(n2 / 2 + 2);
                    }
                    EntityArrow entityArrow8 = a6;
                    if (a6.shootingEntity == null) {
                        a22 = DamageSource.causeArrowDamage(entityArrow8, a6);
                        entityArrow6 = a6;
                    } else {
                        a22 = DamageSource.causeArrowDamage(entityArrow8, a6.shootingEntity);
                        entityArrow6 = a6;
                    }
                    if (entityArrow6.getAlwaysRenderNameTag() && !(a13.entityHit instanceof EntityEnderman)) {
                        a13.entityHit.travelToDimension(5);
                    }
                    if (a13.entityHit.attackEntityFrom(a22, a21)) {
                        if (a13.entityHit instanceof EntityLivingBase) {
                            a = (EntityLivingBase)a13.entityHit;
                            if (!a6.worldObj.scheduledUpdatesAreImmediate) {
                                Object object = a;
                                ((EntityLivingBase)object).removePotionEffectClient(((EntityLivingBase)object).method1994() + 1);
                            }
                            if (a6.xTile > 0) {
                                float f;
                                float a23 = MathHelper.sqrt_double(a6.posY * a6.posY + a6.prevPosX * a6.prevPosX);
                                if (f > 0.0f) {
                                    a13.entityHit.addVelocity(a6.posY * (double)a6.xTile * (double)0.6f / (double)a23, 0.1, a6.prevPosX * (double)a6.xTile * (double)0.6f / (double)a23);
                                }
                            }
                            if (a6.shootingEntity instanceof EntityLivingBase) {
                                EntityArrow entityArrow9 = a6;
                                EnchantmentHelper.applyThornEnchantments((EntityLivingBase)a, entityArrow9.shootingEntity);
                                EnchantmentHelper.applyArthropodEnchantments((EntityLivingBase)entityArrow9.shootingEntity, (Entity)a);
                            }
                            if (a6.shootingEntity != null && a13.entityHit != a6.shootingEntity && a13.entityHit instanceof EntityPlayer && a6.shootingEntity instanceof EntityPlayerMP) {
                                ((EntityPlayerMP)a6.shootingEntity).playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(6, 0.0f));
                            }
                        }
                        a6.playSound("random.bowhit", 1.0f, 1.2f / (a6.zTile.nextFloat() * 0.2f + 0.9f));
                        if (!(a13.entityHit instanceof EntityEnderman)) {
                            a6.preparePlayerToSpawn();
                        }
                    } else {
                        EntityArrow entityArrow10 = a6;
                        entityArrow10.posY *= (double)-0.1f;
                        entityArrow10.motionZ *= (double)-0.1f;
                        entityArrow10.prevPosX *= (double)-0.1f;
                        entityArrow10.prevDistanceWalkedModified += 180.0f;
                        entityArrow10.prevRotationYaw += 180.0f;
                        a6.inData = 0;
                    }
                } else {
                    BlockPos a24 = a13.getBlockPos();
                    EntityArrow entityArrow11 = a6;
                    BlockPos blockPos = a24;
                    a6.ticksInAir = blockPos.getY();
                    a6.canBePickedUp = blockPos.getX();
                    entityArrow11.zTile = a24.getZ();
                    a3 = a6.worldObj.getBlockState(a24);
                    entityArrow11.inTile = a3.getBlock();
                    entityArrow11.knockbackStrength = entityArrow11.inTile.getStateId((IBlockState)a3);
                    entityArrow11.posY = (float)(a13.hitVec.zCoord - a6.lastTickPosX);
                    entityArrow11.motionZ = (float)(a13.hitVec.yCoord - a6.motionY);
                    entityArrow11.prevPosX = (float)(a13.hitVec.xCoord - a6.posZ);
                    a22 = MathHelper.sqrt_double(entityArrow11.posY * a6.posY + a6.motionZ * a6.motionZ + a6.prevPosX * a6.prevPosX);
                    entityArrow11.lastTickPosX -= a6.posY / (double)a22 * (double)0.05f;
                    entityArrow11.motionY -= a6.motionZ / (double)a22 * (double)0.05f;
                    entityArrow11.posZ -= a6.prevPosX / (double)a22 * (double)0.05f;
                    entityArrow11.playSound("random.bowhit", 1.0f, 1.2f / (a6.zTile.nextFloat() * 0.2f + 0.9f));
                    entityArrow11.inGround = true;
                    entityArrow11.ticksInGround = 7;
                    entityArrow11.setIsCritical(false);
                    if (entityArrow11.inTile.getMaterial() != Material.clay) {
                        EntityArrow entityArrow12 = a6;
                        entityArrow12.inTile.onEntityCollidedWithBlock(entityArrow12.worldObj, a24, (IBlockState)a3, a6);
                    }
                }
            }
            if (a6.getIsCritical()) {
                int n3 = a4 = 0;
                while (true) {
                    if (n3 >= 4) break;
                    double d = a6.lastTickPosX + a6.posY * (double)a4 / 4.0;
                    double d2 = a6.motionY + a6.motionZ * (double)a4 / 4.0;
                    double d3 = a6.posZ + a6.prevPosX * (double)a4 / 4.0;
                    a6.worldObj.spawnParticle(EnumParticleTypes.BARRIER, d, d2, d3, -a6.posY, -a6.motionZ + 0.2, -a6.prevPosX, new int[0]);
                    n3 = ++a4;
                }
            }
            EntityArrow entityArrow13 = a6;
            EntityArrow entityArrow14 = entityArrow13;
            entityArrow13.lastTickPosX += a6.posY;
            entityArrow13.motionY += a6.motionZ;
            entityArrow13.posZ += a6.prevPosX;
            float a25 = MathHelper.sqrt_double(entityArrow13.posY * a6.posY + a6.prevPosX * a6.prevPosX);
            entityArrow13.prevDistanceWalkedModified = (float)(MathHelper.abs_max(entityArrow13.posY, a6.prevPosX) * 180.0 / Math.PI);
            entityArrow13.arrowShake = (int)(MathHelper.abs_max(entityArrow13.motionZ, a25) * 180.0 / Math.PI);
            while (entityArrow14.arrowShake - a6.damage < -180.0f) {
                EntityArrow entityArrow15 = a6;
                entityArrow14 = entityArrow15;
                entityArrow15.damage -= 360.0f;
            }
            EntityArrow entityArrow16 = a6;
            while (entityArrow16.arrowShake - a6.damage >= 180.0f) {
                EntityArrow entityArrow17 = a6;
                entityArrow16 = entityArrow17;
                entityArrow17.damage += 360.0f;
            }
            EntityArrow entityArrow18 = a6;
            while (entityArrow18.prevDistanceWalkedModified - a6.prevRotationYaw < -180.0f) {
                EntityArrow entityArrow19 = a6;
                entityArrow18 = entityArrow19;
                entityArrow19.prevRotationYaw -= 360.0f;
            }
            EntityArrow entityArrow20 = a6;
            while (entityArrow20.prevDistanceWalkedModified - a6.prevRotationYaw >= 180.0f) {
                EntityArrow entityArrow21 = a6;
                entityArrow20 = entityArrow21;
                entityArrow21.prevRotationYaw += 360.0f;
            }
            EntityArrow entityArrow22 = a6;
            a6.arrowShake = (int)(a6.damage + (entityArrow22.arrowShake - a6.damage) * 0.2f);
            EntityArrow entityArrow23 = a6;
            a6.prevDistanceWalkedModified = entityArrow22.prevRotationYaw + (entityArrow23.prevDistanceWalkedModified - entityArrow23.prevRotationYaw) * 0.2f;
            float a26 = 0.99f;
            float a27 = 0.05f;
            if (a6.canBeCollidedWith()) {
                int a28;
                int n4 = a28 = 0;
                while (true) {
                    if (n4 >= 4) break;
                    float a29 = 0.25f;
                    a6.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a6.lastTickPosX - a6.posY * (double)a29, a6.motionY - a6.motionZ * (double)a29, a6.posZ - a6.prevPosX * (double)a29, a6.posY, a6.motionZ, a6.prevPosX, new int[0]);
                    n4 = ++a28;
                }
                a26 = 0.6f;
            }
            if (a6.isBurning()) {
                a6.updateRiderPosition();
            }
            EntityArrow entityArrow24 = a6;
            entityArrow24.posY *= (double)a26;
            entityArrow24.motionZ *= (double)a26;
            entityArrow24.prevPosX *= (double)a26;
            entityArrow24.motionZ -= (double)a27;
            entityArrow24.setPosition(entityArrow24.lastTickPosX, a6.motionY, a6.posZ);
            entityArrow24.onEntityUpdate();
        }
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    public boolean getIsCritical() {
        EntityArrow a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    public EntityArrow(World a, EntityLivingBase a2, float a3) {
        EntityArrow a4;
        EntityArrow entityArrow = a4;
        EntityArrow entityArrow2 = a4;
        super.setWorld(a);
        a4.ticksInAir = -1;
        entityArrow2.canBePickedUp = -1;
        entityArrow2.zTile = -1;
        entityArrow.damage = 2.0;
        entityArrow.renderDistanceWeight = 10.0;
        a4.shootingEntity = a2;
        if (a4.shootingEntity instanceof EntityPlayer) {
            a4.yTile = 1;
        }
        EntityArrow entityArrow3 = a4;
        EntityArrow entityArrow4 = a4;
        entityArrow4.setAngles(0.5f, 0.5f);
        EntityLivingBase entityLivingBase = a2;
        entityArrow3.setLocationAndAngles(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount, entityLivingBase.prevDistanceWalkedModified, (float)entityLivingBase.isJumping);
        entityArrow4.lastTickPosX -= (double)(MathHelper.sqrt_float(a4.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityArrow3.motionY -= (double)0.1f;
        entityArrow3.posZ -= (double)(MathHelper.cos(a4.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityArrow3.setPosition(entityArrow3.lastTickPosX, a4.motionY, a4.posZ);
        entityArrow3.posY = -MathHelper.cos(entityArrow3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(a4.arrowShake / 180.0f * (float)Math.PI);
        entityArrow3.prevPosX = MathHelper.sqrt_float(entityArrow3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(a4.arrowShake / 180.0f * (float)Math.PI);
        entityArrow3.motionZ = -MathHelper.cos(entityArrow3.arrowShake / 180.0f * (float)Math.PI);
        entityArrow3.setThrowableHeading(entityArrow3.posY, a4.motionZ, a4.prevPosX, a3 * 1.5f, 1.0f);
    }

    @Override
    public void onUpdate() {
        EntityArrow a;
        a.dataWatcher.updateObject(16, (byte)0);
    }

    @Override
    public float getEyeHeight() {
        return 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public EntityArrow(World world) {
        void a;
        EntityArrow a2;
        EntityArrow entityArrow = a2;
        EntityArrow entityArrow2 = a2;
        super.setWorld((World)a);
        entityArrow2.ticksInAir = -1;
        entityArrow2.canBePickedUp = -1;
        entityArrow.zTile = -1;
        entityArrow.damage = 2.0;
        a2.renderDistanceWeight = 10.0;
        a2.setAngles(0.5f, 0.5f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setVelocity(double d, double d2, double d3) {
        EntityArrow a;
        void a2;
        void a3;
        a.posY = a3;
        a.motionZ = a2;
        a.prevPosX = d3;
        if (a.damage == 0.0f && a.prevRotationYaw == 0.0f) {
            void a4;
            void v0 = a3;
            void v1 = a4;
            float a5 = MathHelper.sqrt_double((double)(v0 * v0 + v1 * v1));
            EntityArrow entityArrow = a;
            entityArrow.prevRotationYaw = entityArrow.prevDistanceWalkedModified = (float)(MathHelper.abs_max((double)a3, (double)a4) * 180.0 / Math.PI);
            EntityArrow entityArrow2 = a;
            float f = (float)(MathHelper.abs_max((double)a2, a5) * 180.0 / Math.PI);
            entityArrow2.arrowShake = (int)f;
            entityArrow2.damage = f;
            EntityArrow entityArrow3 = a;
            EntityArrow entityArrow4 = a;
            entityArrow4.damage = entityArrow4.arrowShake;
            entityArrow4.prevRotationYaw = entityArrow4.prevDistanceWalkedModified;
            EntityArrow entityArrow5 = a;
            entityArrow3.setLocationAndAngles(entityArrow3.lastTickPosX, a.motionY, a.posZ, entityArrow5.prevDistanceWalkedModified, entityArrow5.arrowShake);
            entityArrow3.arrowShake = 0;
        }
    }

    public double getDamage() {
        EntityArrow a;
        return a.damage;
    }

    @Override
    public void setThrowableHeading(double a, double a2, double a3, float a4, float a5) {
        EntityArrow a6;
        double d = a;
        double d2 = a2;
        double d3 = a3;
        float a7 = MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
        a /= (double)a7;
        a2 /= (double)a7;
        a3 /= (double)a7;
        a += a6.zTile.nextGaussian() * (double)(a6.zTile.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)a5;
        a2 += a6.zTile.nextGaussian() * (double)(a6.zTile.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)a5;
        a3 += a6.zTile.nextGaussian() * (double)(a6.zTile.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)a5;
        EntityArrow entityArrow = a6;
        EntityArrow entityArrow2 = a6;
        entityArrow2.posY = a *= (double)a4;
        entityArrow2.motionZ = a2 *= (double)a4;
        entityArrow.prevPosX = a3 *= (double)a4;
        double d4 = a3;
        float a8 = MathHelper.sqrt_double(a * a + d4 * d4);
        entityArrow.prevRotationYaw = entityArrow.prevDistanceWalkedModified = (float)(MathHelper.abs_max(a, a3) * 180.0 / Math.PI);
        EntityArrow entityArrow3 = a6;
        float f = (float)(MathHelper.abs_max(a2, a8) * 180.0 / Math.PI);
        entityArrow3.arrowShake = (int)f;
        entityArrow3.damage = f;
        a6.arrowShake = 0;
    }

    public void setIsCritical(boolean a) {
        EntityArrow a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a2.dataWatcher.addObject(16, (byte)(a3 | 1));
            return;
        }
        a2.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFFE));
    }

    public void setDamage(double a) {
        a.damage = a;
    }

    /*
     * WARNING - void declaration
     */
    public EntityArrow(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        EntityArrow a4;
        EntityArrow entityArrow = a4;
        EntityArrow entityArrow2 = a4;
        EntityArrow entityArrow3 = a4;
        super.setWorld((World)a3);
        a4.ticksInAir = -1;
        entityArrow3.canBePickedUp = -1;
        entityArrow3.zTile = -1;
        entityArrow2.damage = 2.0;
        entityArrow2.renderDistanceWeight = 10.0;
        entityArrow.setAngles(0.5f, 0.5f);
        entityArrow.setPosition(d, (double)a2, (double)a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityArrow(World a, EntityLivingBase a2, EntityLivingBase a3, float a4, float a5) {
        double d;
        EntityArrow a6;
        EntityArrow entityArrow = a6;
        EntityArrow entityArrow2 = a6;
        super.setWorld(a);
        a6.ticksInAir = -1;
        entityArrow2.canBePickedUp = -1;
        entityArrow2.zTile = -1;
        entityArrow.damage = 2.0;
        entityArrow.renderDistanceWeight = 10.0;
        a6.shootingEntity = a2;
        if (a6.shootingEntity instanceof EntityPlayer) {
            a6.yTile = 1;
        }
        a6.motionY = (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight() - (double)0.1f);
        EntityLivingBase entityLivingBase = a3;
        float a7 = entityLivingBase.movedDistance - a2.movedDistance;
        EntityLivingBase entityLivingBase2 = a3;
        double a8 = entityLivingBase.getEntityBoundingBox().minZ + (double)(entityLivingBase2.width / 3.0f) - a6.motionY;
        float a9 = entityLivingBase2.limbSwingAmount - a2.limbSwingAmount;
        float f = a7;
        float f2 = a9;
        double a10 = MathHelper.sqrt_double(f * f + f2 * f2);
        if (d >= 1.0E-7) {
            void a11;
            float a12 = (float)(MathHelper.abs_max(a9, a7) * 180.0 / Math.PI) - 90.0f;
            float a13 = (float)(-(MathHelper.abs_max(a8, a10) * 180.0 / Math.PI));
            float a14 = a7 / a10;
            float f3 = a9 / a10;
            EntityArrow entityArrow3 = a6;
            entityArrow3.setLocationAndAngles(a2.movedDistance + a14, a6.motionY, a2.limbSwingAmount + a11, a12, a13);
            float a15 = (float)(a10 * (double)0.2f);
            entityArrow3.setThrowableHeading(a7, a8 + (double)a15, a9, a4, a5);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityArrow entityArrow;
        EntityArrow a;
        void a2;
        void v0 = a2;
        EntityArrow entityArrow2 = a;
        void v2 = a2;
        a.ticksInAir = v2.getShort("xTile");
        entityArrow2.canBePickedUp = v2.getShort("yTile");
        entityArrow2.zTile = a2.getShort("zTile");
        a.arrowShake = v0.getShort("life");
        if (v0.hasKey("inTile", 8)) {
            entityArrow = a;
            a.inTile = Block.getBlockFromName(a2.getString("inTile"));
        } else {
            entityArrow = a;
            a.inTile = Block.getBlockById(a2.getByte("inTile") & 0xFF);
        }
        entityArrow.knockbackStrength = a2.getByte("inData") & 0xFF;
        EntityArrow entityArrow3 = a;
        entityArrow3.ticksInGround = a2.getByte("shake") & 0xFF;
        entityArrow3.inGround = a2.getByte("inGround") == 1;
        if (a2.hasKey("damage", 99)) {
            a.damage = a2.getDouble("damage");
        }
        if (a2.hasKey("pickup", 99)) {
            a.yTile = a2.getByte("pickup");
            return;
        }
        if (a2.hasKey("player", 99)) {
            a.yTile = a2.getBoolean("player") ? 1 : 0;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setPositionAndRotation2(double d, double d2, double d3, float f, float f2, int n, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityArrow a5;
        EntityArrow entityArrow = a5;
        entityArrow.setPosition((double)a4, (double)a3, (double)a2);
        entityArrow.fall(f, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityArrow a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        v1.setShort("xTile", (short)a.ticksInAir);
        v1.setShort("yTile", (short)a.canBePickedUp);
        v0.setShort("zTile", (short)a.zTile);
        v0.setShort("life", (short)a.arrowShake);
        ResourceLocation a3 = (ResourceLocation)Block.blockRegistry.getNameForObject(a.inTile);
        a2.setString("inTile", a3 == null ? "" : a3.getResourcePath());
        void v2 = a2;
        a2.setByte("inData", (byte)a.knockbackStrength);
        v2.setByte("shake", (byte)a.ticksInGround);
        v2.setByte("inGround", (byte)(a.inGround ? 1 : 0));
        void v3 = a2;
        v3.setByte("pickup", (byte)a.yTile);
        v3.setDouble("damage", a.damage);
    }
}


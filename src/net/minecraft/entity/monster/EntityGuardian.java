/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityGuardian$1;
import net.minecraft.entity.monster.EntityGuardian$AIGuardianAttack;
import net.minecraft.entity.monster.EntityGuardian$GuardianMoveHelper;
import net.minecraft.entity.monster.EntityGuardian$GuardianTargetSelector;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFishFood$FishType;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomFishable;
import net.minecraft.world.World;

public class EntityGuardian
extends EntityMob {
    private float field_175482_b;
    private EntityLivingBase targetedEntity;
    private float field_175484_c;
    private EntityAIWander wander;
    private float field_175483_bk;
    private int field_175479_bo;
    private float field_175485_bl;
    private float field_175486_bm;
    private boolean field_175480_bp;

    private boolean isSyncedFlagSet(int a) {
        EntityGuardian a2;
        if ((a2.dataWatcher.getWatchableObjectInt(16) & a) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getLivingSound() {
        EntityGuardian a;
        if (!a.canBeCollidedWith()) {
            return "mob.guardian.land.hit";
        }
        if (a.canTriggerWalking()) {
            return "mob.guardian.elder.hit";
        }
        return "mob.guardian.hit";
    }

    public boolean func_175472_n() {
        EntityGuardian a;
        if ((a.persistenceRequired.nextInt(20) == 0 || !a.worldObj.isValid(new BlockPos(a))) && super.isValidLightLevel()) {
            return true;
        }
        return false;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        boolean bl;
        EntityGuardian a3;
        int a4 = a3.persistenceRequired.nextInt(3) + a3.persistenceRequired.nextInt(a2 + 1);
        if (a4 > 0) {
            a3.entityDropItem(new ItemStack(Items.emerald, a4, 0), 1.0f);
        }
        if (a3.persistenceRequired.nextInt(3 + a2) > 1) {
            bl = a;
            a3.entityDropItem(new ItemStack(Items.brick, 1, ItemFishFood$FishType.COD.getUncookedHealAmount()), 1.0f);
        } else {
            if (a3.persistenceRequired.nextInt(3 + a2) > 1) {
                a3.entityDropItem(new ItemStack(Items.cooked_rabbit, 1, 0), 1.0f);
            }
            bl = a;
        }
        if (bl && a3.canTriggerWalking()) {
            a3.entityDropItem(new ItemStack(Blocks.red_mushroom_block, 1, 1), 1.0f);
        }
    }

    private void setTargetedEntity(int a) {
        EntityGuardian a2;
        a2.dataWatcher.addObject(17, a);
    }

    public EntityLivingBase getTargetedEntity() {
        EntityGuardian a;
        if (!a.isElder()) {
            return null;
        }
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            if (a.targetedEntity != null) {
                return a.targetedEntity;
            }
            EntityGuardian entityGuardian = a;
            Entity a2 = entityGuardian.worldObj.getEntityByID(entityGuardian.dataWatcher.getWatchableObjectInt(17));
            if (a2 instanceof EntityLivingBase) {
                a.targetedEntity = (EntityLivingBase)a2;
                return a.targetedEntity;
            }
            return null;
        }
        return a.getAttackTarget();
    }

    public float func_175471_a(float a) {
        EntityGuardian a2;
        EntityGuardian entityGuardian = a2;
        return entityGuardian.field_175483_bk + (entityGuardian.field_175482_b - a2.field_175483_bk) * a;
    }

    @Override
    public float getEyeHeight() {
        EntityGuardian a;
        return a.width * 0.5f;
    }

    public EntityGuardian(World a) {
        EntityGuardian a2;
        EntityGuardian entityGuardian = a2;
        super(a);
        a2.livingSoundTime = 10;
        entityGuardian.setAngles(0.85f, 0.85f);
        a2.field_175483_bk.addTask(4, new EntityGuardian$AIGuardianAttack(a2));
        EntityAIMoveTowardsRestriction a3 = new EntityAIMoveTowardsRestriction(a2, 1.0);
        entityGuardian.field_175483_bk.addTask(5, a3);
        EntityGuardian entityGuardian2 = a2;
        a2.wander = new EntityAIWander(a2, 1.0, 80);
        entityGuardian.field_175483_bk.addTask(7, a2.wander);
        EntityGuardian entityGuardian3 = a2;
        EntityGuardian entityGuardian4 = a2;
        EntityGuardian entityGuardian5 = a2;
        entityGuardian5.field_175483_bk.addTask(8, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityGuardian5.field_175483_bk.addTask(8, new EntityAIWatchClosest(a2, EntityGuardian.class, 12.0f, 0.01f));
        entityGuardian5.field_175483_bk.addTask(9, new EntityAILookIdle(a2));
        entityGuardian4.wander.setMutexBits(3);
        a3.setMutexBits(3);
        entityGuardian4.tasks.addTask(1, new EntityAINearestAttackableTarget(a2, EntityLivingBase.class, 10, true, false, new EntityGuardian$GuardianTargetSelector(a2)));
        entityGuardian3.field_175479_bo = (int)new EntityGuardian$GuardianMoveHelper(a2);
        entityGuardian3.field_175483_bk = entityGuardian3.field_175482_b = a2.persistenceRequired.nextFloat();
    }

    public boolean isElder() {
        EntityGuardian a;
        if (a.dataWatcher.getWatchableObjectInt(17) != 0) {
            return true;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void moveEntityWithHeading(float a, float a2) {
        EntityGuardian a3;
        if (a3.method2869()) {
            if (a3.canBeCollidedWith()) {
                EntityGuardian entityGuardian = a3;
                entityGuardian.moveFlying(a, a2, 0.1f);
                EntityGuardian entityGuardian2 = a3;
                entityGuardian2.setPositionAndUpdate(entityGuardian.dead, entityGuardian2.jumpMovementFactor, a3.prevPosX);
                entityGuardian.dead *= (double)0.9f;
                entityGuardian.jumpMovementFactor *= (double)0.9f;
                entityGuardian.prevPosX *= (double)0.9f;
                if (entityGuardian.isNotColliding() || a3.getAttackTarget() != null) return;
                a3.jumpMovementFactor -= 0.005;
                return;
            }
            super.fall(a, a2);
            return;
        }
        super.fall(a, a2);
    }

    @Override
    public float getBlockPathWeight(BlockPos a) {
        EntityGuardian a2;
        if (a2.worldObj.getBlockState(a).getBlock().getMaterial() == Material.coral) {
            return 10.0f + a2.worldObj.getLightBrightness(a) - 0.5f;
        }
        return super.getBlockPathWeight(a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void applyEntityAttributes() {
        block21: {
            block23: {
                block22: {
                    if (!a.worldObj.scheduledUpdatesAreImmediate) break block21;
                    v0 = a;
                    v0.field_175483_bk = v0.field_175482_b;
                    if (v0.canBeCollidedWith()) break block22;
                    a.field_175484_c = 2.0f;
                    if (v1.jumpMovementFactor > 0.0 && a.field_175480_bp && !a.isSprinting()) {
                        v2 = a;
                        v2.worldObj.playSound(v2.bodyHelper, a.entityLivingToAttack, a.limbSwingAmount, "mob.guardian.flop", 1.0f, 1.0f, false);
                    }
                    if (!(v3.jumpMovementFactor < 0.0)) ** GOTO lbl-1000
                    if (a.worldObj.isBlockNormalCube(new BlockPos(a).up(), false)) {
                        v4 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v4 = false;
                    }
                    a.field_175480_bp = v4;
                    v5 = a;
                    break block23;
                }
                if (a.isNotColliding()) {
                    if (a.field_175484_c < 0.5f) {
                        a.field_175484_c = 4.0f;
                        v5 = a;
                    } else {
                        a.field_175484_c += (0.5f - a.field_175484_c) * 0.1f;
                        v5 = a;
                    }
                } else {
                    v6 = a;
                    v5 = v6;
                    v6.field_175484_c += (0.125f - a.field_175484_c) * 0.2f;
                }
            }
            v5.field_175482_b += a.field_175484_c;
            v7 = a;
            v7.field_175486_bm = v7.field_175485_bl;
            if (!v7.canBeCollidedWith()) {
                a.field_175485_bl = a.persistenceRequired.nextFloat();
                v8 = a;
            } else {
                v9 = a;
                if (a.isNotColliding()) {
                    v9.field_175485_bl += (0.0f - a.field_175485_bl) * 0.25f;
                    v8 = a;
                } else {
                    v9.field_175485_bl += (1.0f - a.field_175485_bl) * 0.06f;
                    v8 = a;
                }
            }
            if (v8.isNotColliding() && a.canBeCollidedWith()) {
                a = a.getLook(0.0f);
                v10 = a = 0;
                while (true) {
                    if (v10 >= 2) break;
                    a.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.bodyHelper + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses - a.zCoord * 1.5, a.entityLivingToAttack + a.persistenceRequired.nextDouble() * (double)a.width - a.yCoord * 1.5, a.limbSwingAmount + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses - a.xCoord * 1.5, 0.0, 0.0, 0.0, new int[0]);
                    v10 = ++a;
                }
            }
            if (a.isElder()) {
                if (a.field_175479_bo < a.getVerticalFaceSpeed()) {
                    ++a.field_175479_bo;
                }
                if ((a = a.getTargetedEntity()) != null) {
                    v11 = a;
                    v11.getLookHelper().setLookPositionWithEntity((Entity)a, 90.0f, 90.0f);
                    v11.getLookHelper().onUpdateLook();
                    a = v11.func_175477_p(0.0f);
                    v12 = a;
                    a = v12.movedDistance - a.bodyHelper;
                    a = v12.entityLivingToAttack + (double)(a.width * 0.5f) - (a.entityLivingToAttack + (double)a.getEyeHeight());
                    v13 = a;
                    a = a.limbSwingAmount - v13.limbSwingAmount;
                    v14 = a;
                    v15 = a;
                    v16 = a;
                    a = Math.sqrt(v14 * v14 + v15 * v15 + v16 * v16);
                    a /= a;
                    a /= a;
                    a /= a;
                    v17 = a = v13.persistenceRequired.nextDouble();
                    while (v17 < a) {
                        v17 = a + (1.8 - a + a.persistenceRequired.nextDouble() * (1.7 - a));
                        a.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.bodyHelper + a * a, a.entityLivingToAttack + a * a + (double)a.getEyeHeight(), a.limbSwingAmount + a * a, 0.0, 0.0, 0.0, new int[0]);
                    }
                }
            }
        }
        v18 = a;
        if (a.previousEquipment) {
            v18.onDataWatcherUpdate(300);
            v19 = a;
        } else {
            if (v18.prevLimbSwingAmount) {
                v20 = a;
                v21 = a;
                v21.jumpMovementFactor += 0.5;
                v21.dead += (double)((a.persistenceRequired.nextFloat() * 2.0f - 1.0f) * 0.4f);
                v21.prevPosX += (double)((a.persistenceRequired.nextFloat() * 2.0f - 1.0f) * 0.4f);
                v21.prevDistanceWalkedModified = v21.persistenceRequired.nextFloat() * 360.0f;
                v20.prevLimbSwingAmount = false;
                v20.VISIBLE_MOB_SELECTOR = true;
            }
            v19 = a;
        }
        if (v19.isElder()) {
            a.prevDistanceWalkedModified = (float)a.wander;
        }
        super.applyEntityAttributes();
    }

    @Override
    public void entityInit() {
        EntityGuardian a;
        EntityGuardian entityGuardian = a;
        super.onUpdate();
        entityGuardian.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(6.0);
        entityGuardian.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.5);
        entityGuardian.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(16.0);
        entityGuardian.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(30.0);
    }

    @Override
    public PathNavigate getNewNavigator(World a) {
        EntityGuardian a2;
        return new PathNavigateSwimmer(a2, a);
    }

    public boolean hasTargetedEntity() {
        return true;
    }

    public float func_175469_o(float a) {
        EntityGuardian a2;
        EntityGuardian entityGuardian = a2;
        return entityGuardian.field_175486_bm + (entityGuardian.field_175485_bl - a2.field_175486_bm) * a;
    }

    @Override
    public String getHurtSound() {
        EntityGuardian a;
        if (!a.canBeCollidedWith()) {
            return "mob.guardian.land.idle";
        }
        if (a.canTriggerWalking()) {
            return "mob.guardian.elder.idle";
        }
        return "mob.guardian.idle";
    }

    public static void access$200(EntityGuardian a, boolean a2) {
        a.setElder(a2);
    }

    public void setElder() {
        EntityGuardian a;
        a.func_175476_l(true);
        a.field_175485_bl = 1.0f;
        a.field_175486_bm = 1.0f;
    }

    @Override
    public String getDeathSound() {
        EntityGuardian a;
        if (!a.canBeCollidedWith()) {
            return "mob.guardian.land.death";
        }
        if (a.canTriggerWalking()) {
            return "mob.guardian.elder.death";
        }
        return "mob.guardian.death";
    }

    @Override
    public boolean canTriggerWalking() {
        EntityGuardian a;
        return a.isSyncedFlagSet(4);
    }

    @Override
    public void onLivingUpdate() {
        EntityGuardian a;
        EntityGuardian entityGuardian = a;
        super.entityInit();
        if (entityGuardian.canTriggerWalking()) {
            int a2 = 1200;
            int a3 = 1200;
            int a4 = 6000;
            int a5 = 2;
            if ((a.chunkCoordY + a.getPortalCooldown()) % 1200 == 0) {
                Potion a6 = Potion.poison;
                for (EntityPlayerMP a7 : a.worldObj.getEntities(EntityPlayerMP.class, new EntityGuardian$1(a))) {
                    if (a7.isPotionActive(a6)) {
                        if (a7.getActivePotionEffect(a6).getAmplifier() >= 2) {
                            if (a7.getActivePotionEffect(a6).getPotionID() >= 1200) continue;
                        }
                    }
                    EntityPlayerMP entityPlayerMP = a7;
                    entityPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(10, 0.0f));
                    EntityPlayerMP entityPlayerMP2 = a7;
                    entityPlayerMP.onFinishedPotionEffect(new PotionEffect(a6.id, 6000, 2));
                }
            }
            if (!a.getCanSpawnHere()) {
                EntityGuardian entityGuardian2 = a;
                EntityGuardian entityGuardian3 = a;
                entityGuardian3.setHomePosAndDistance(new BlockPos(entityGuardian3), 16);
            }
        }
    }

    @Override
    public boolean isValidLightLevel() {
        return false;
    }

    public float func_175477_p(float a) {
        EntityGuardian a2;
        return ((float)a2.field_175479_bo + a) / (float)a2.getVerticalFaceSpeed();
    }

    public void func_175476_l(boolean a) {
        EntityGuardian a2;
        boolean bl = a;
        a2.setSyncedFlag(4, bl);
        if (bl) {
            EntityGuardian entityGuardian = a2;
            entityGuardian.setAngles(1.9975f, 1.9975f);
            entityGuardian.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.3f);
            entityGuardian.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(8.0);
            entityGuardian.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(80.0);
            entityGuardian.despawnEntity();
            entityGuardian.wander.setExecutionChance(400);
        }
    }

    public static EntityAIWander access$100(EntityGuardian a) {
        return a.wander;
    }

    @Override
    public boolean isNotColliding() {
        EntityGuardian a;
        return a.isSyncedFlagSet(2);
    }

    @Override
    public void onDataWatcherUpdate(int a) {
        EntityGuardian a2;
        int n = a;
        super.setFire(n);
        if (n == 16) {
            if (a2.canTriggerWalking() && a2.senses < 1.0f) {
                a2.setAngles(1.9975f, 1.9975f);
                return;
            }
        } else if (a == 17) {
            EntityGuardian entityGuardian = a2;
            entityGuardian.field_175479_bo = 0;
            entityGuardian.targetedEntity = null;
        }
    }

    public void updateAITasks() {
        EntityGuardian a;
        EntityGuardian entityGuardian = a;
        super.spawnExplosionParticle();
        entityGuardian.dataWatcher.updateObject(16, 0);
        entityGuardian.dataWatcher.updateObject(17, 0);
    }

    public int func_175464_ck() {
        return 160;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityGuardian a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setBoolean("Elder", a.canTriggerWalking());
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityGuardian a3;
        if (!a3.isNotColliding() && !a.isFireDamage() && a.getEntity() instanceof EntityLivingBase) {
            EntityLivingBase a4 = (EntityLivingBase)a.getEntity();
            if (!a.canHarmInCreative()) {
                a4.attackEntityFrom(DamageSource.causeThornsDamage(a3), 2.0f);
                a4.playSound("damage.thorns", 0.5f, 1.0f);
            }
        }
        a3.wander.makeUpdate();
        return super.attackEntityFrom(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityGuardian a2;
        EntityGuardian entityGuardian = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        entityGuardian.func_175476_l(nBTTagCompound.getBoolean("Elder"));
    }

    public static void access$000(EntityGuardian a, int a2) {
        a.setTargetedEntity(a2);
    }

    @Override
    public int getTalkInterval() {
        return 180;
    }

    private void setSyncedFlag(int a, boolean a2) {
        EntityGuardian a3;
        int a4 = a3.dataWatcher.getWatchableObjectInt(16);
        if (a2) {
            a3.dataWatcher.addObject(16, a4 | a);
            return;
        }
        a3.dataWatcher.addObject(16, a4 & ~a);
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityGuardian a;
        if (a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a)) {
            EntityGuardian entityGuardian = a;
            if (a.worldObj.getEntitiesWithinAABBExcludingEntity(entityGuardian, entityGuardian.getEntityBoundingBox()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addRandomDrop() {
        EntityGuardian a;
        ItemStack a2 = ((WeightedRandomFishable)WeightedRandom.getRandomItem(a.persistenceRequired, EntityFishHook.func_174855_j())).getItemStack(a.persistenceRequired);
        a.entityDropItem(a2, 1.0f);
    }

    private void setElder(boolean a) {
        EntityGuardian a2;
        a2.setSyncedFlag(2, a);
    }

    @Override
    public int getVerticalFaceSpeed() {
        EntityGuardian a;
        if (a.canTriggerWalking()) {
            return 60;
        }
        return 80;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIFollowOwner;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIOcelotAttack;
import net.minecraft.entity.ai.EntityAIOcelotSit;
import net.minecraft.entity.ai.EntityAISit;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITargetNonTamed;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.StatCollector;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityOcelot
extends EntityTameable {
    private EntityAITempt aiTempt;
    private EntityAIAvoidEntity avoidEntity;

    /*
     * WARNING - void declaration
     */
    public EntityOcelot(World world) {
        void a;
        EntityOcelot a2;
        EntityOcelot entityOcelot = a2;
        super((World)a);
        entityOcelot.setSize(0.6f, 0.7f);
        ((PathNavigateGround)entityOcelot.getNavigator()).setAvoidSun(true);
        EntityOcelot entityOcelot2 = a2;
        entityOcelot2.ageWidth.addTask(1, new EntityAISwimming(a2));
        EntityOcelot entityOcelot3 = a2;
        entityOcelot2.ageWidth.addTask(2, entityOcelot3.avoidEntity);
        EntityOcelot entityOcelot4 = a2;
        a2.aiTempt = new EntityAITempt(a2, 0.6, Items.brick, true);
        entityOcelot3.ageWidth.addTask(3, a2.aiTempt);
        EntityOcelot entityOcelot5 = a2;
        entityOcelot5.ageWidth.addTask(5, new EntityAIFollowOwner(a2, 1.0, 10.0f, 5.0f));
        entityOcelot5.ageWidth.addTask(6, new EntityAIOcelotSit(a2, 0.8));
        entityOcelot5.ageWidth.addTask(7, new EntityAILeapAtTarget(a2, 0.3f));
        entityOcelot5.ageWidth.addTask(8, new EntityAIOcelotAttack(a2));
        entityOcelot5.ageWidth.addTask(9, new EntityAIMate(a2, 0.8));
        entityOcelot5.ageWidth.addTask(10, new EntityAIWander(a2, 0.8));
        entityOcelot5.ageWidth.addTask(11, new EntityAIWatchClosest(a2, EntityPlayer.class, 10.0f));
        entityOcelot5.tasks.addTask(1, new EntityAITargetNonTamed(a2, EntityChicken.class, false, null));
    }

    @Override
    public void entityInit() {
        EntityOcelot a;
        EntityOcelot entityOcelot = a;
        super.entityInit();
        entityOcelot.dataWatcher.updateObject(18, (byte)0);
    }

    @Override
    public void updateAITasks() {
        EntityOcelot a;
        if (a.getMoveHelper().isUpdating()) {
            double a2 = a.getMoveHelper().getY();
            if (a2 == 0.6) {
                EntityOcelot entityOcelot = a;
                entityOcelot.setSilent(true);
                entityOcelot.setJumping(false);
                return;
            }
            if (a2 == 1.33) {
                EntityOcelot entityOcelot = a;
                entityOcelot.setSilent(false);
                entityOcelot.setJumping(true);
                return;
            }
            a.setSilent(false);
            a.setJumping(false);
            return;
        }
        a.setSilent(false);
        a.setJumping(false);
    }

    @Override
    public String getLivingSound() {
        EntityOcelot a;
        if (a.shouldSetPosAfterLoading()) {
            return a.getEntityString();
        }
        if (a.isTamed()) {
            return StatCollector.translateToLocal("entity.Cat.name");
        }
        return super.getSplashSound();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityOcelot a2;
        EntityOcelot entityOcelot = a2;
        super.writeEntityToNBT((NBTTagCompound)a);
        entityOcelot.setTameSkin(nBTTagCompound.getInteger("CatType"));
    }

    @Override
    public String getHurtSound() {
        return "mob.cat.hitt";
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityOcelot a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        ((EntityAISit)((Object)a3.avoidEntity)).setSitting(false);
        return super.attackEntityFrom(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public IAnimals method2795(DifficultyInstance a, IAnimals a2) {
        EntityOcelot a3;
        EntityOcelot entityOcelot = a3;
        a2 = super.method2868(a, a2);
        if (entityOcelot.worldObj.rand.nextInt(7) == 0) {
            int a4;
            int n = a4 = 0;
            while (true) {
                void a5;
                if (n >= 2) break;
                EntityOcelot entityOcelot2 = new EntityOcelot(a3.worldObj);
                void v2 = a5;
                v2.setLocationAndAngles(a3.bodyHelper, a3.entityLivingToAttack, a3.limbSwingAmount, a3.prevDistanceWalkedModified, 0.0f);
                v2.setGrowingAge(-24000);
                a3.worldObj.spawnEntityInWorld((Entity)a5);
                n = ++a4;
            }
        }
        return a2;
    }

    @Override
    public EntityOcelot createChild(EntityAgeable a) {
        EntityOcelot a2;
        EntityOcelot a3 = new EntityOcelot(a2.worldObj);
        if (a2.isTamed()) {
            EntityOcelot entityOcelot = a3;
            a3.setOwnerId(a2.getOwnerId());
            entityOcelot.setTamed(true);
            entityOcelot.setTameSkin(a2.getTameSkin());
        }
        return a3;
    }

    @Override
    public float getSoundVolume() {
        return 0.4f;
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public boolean canDespawn() {
        EntityOcelot a;
        if (!a.isTamed()) {
            if (a.chunkCoordY > 2400) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Item getDropItem() {
        return Items.nether_star;
    }

    @Override
    public boolean isBreedingItem(ItemStack a) {
        if (a != null && a.getItem() == Items.brick) {
            return true;
        }
        return false;
    }

    public void setTameSkin(int a) {
        EntityOcelot a2;
        a2.dataWatcher.addObject(18, (byte)a);
    }

    @Override
    public void applyEntityAttributes() {
        EntityOcelot a;
        EntityOcelot entityOcelot = a;
        super.updateEntityActionState();
        entityOcelot.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(10.0);
        entityOcelot.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.3f);
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityOcelot a;
        if (a.worldObj.rand.nextInt(3) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canMateWith(EntityAnimal a) {
        EntityOcelot a2;
        if (a == a2) {
            return false;
        }
        if (!a2.isTamed()) {
            return false;
        }
        if (!(a instanceof EntityOcelot)) {
            return false;
        }
        EntityOcelot a3 = (EntityOcelot)a;
        if (!a3.isTamed()) {
            return false;
        }
        if (a2.canDespawn() && a3.canDespawn()) {
            return true;
        }
        return false;
    }

    @Override
    public void setupTamedAI() {
        EntityOcelot a;
        if (a.avoidEntity == null) {
            EntityOcelot entityOcelot = a;
            a.avoidEntity = new EntityAIAvoidEntity(a, EntityPlayer.class, 16.0f, 0.8, 1.33);
        }
        EntityOcelot entityOcelot = a;
        entityOcelot.ageWidth.removeTask(entityOcelot.avoidEntity);
        if (!entityOcelot.isTamed()) {
            a.ageWidth.addTask(4, a.avoidEntity);
        }
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntityOcelot entityOcelot;
        block8: {
            EntityOcelot a2;
            block7: {
                ItemStack a3;
                block6: {
                    a3 = a.inventory.getItemStack();
                    if (!a2.isTamed()) break block6;
                    if (!a2.isOnSameTeam(a) || a2.worldObj.scheduledUpdatesAreImmediate || a2.isBreedingItem(a3)) break block7;
                    ((EntityAISit)((Object)a2.avoidEntity)).setSitting(!a2.isSitting());
                    entityOcelot = a2;
                    break block8;
                }
                if (a2.aiTempt.isRunning() && a3 != null && a3.getItem() == Items.brick && a.getDistanceSqToEntity(a2) < 9.0) {
                    if (!a.capabilities.isCreativeMode) {
                        --a3.itemDamage;
                    }
                    if (a3.itemDamage <= 0) {
                        EntityPlayer entityPlayer = a;
                        entityPlayer.inventory.setInventorySlotContents(entityPlayer.inventory.currentItem, null);
                    }
                    if (!a2.worldObj.scheduledUpdatesAreImmediate) {
                        EntityOcelot entityOcelot2 = a2;
                        if (a2.persistenceRequired.nextInt(3) == 0) {
                            entityOcelot2.setTamed(true);
                            EntityOcelot entityOcelot3 = a2;
                            EntityOcelot entityOcelot4 = a2;
                            EntityOcelot entityOcelot5 = a2;
                            entityOcelot5.setTameSkin(1 + entityOcelot5.worldObj.rand.nextInt(3));
                            entityOcelot4.setOwnerId(a.getUniqueID().toString());
                            entityOcelot3.setSitting(true);
                            ((EntityAISit)((Object)entityOcelot4.avoidEntity)).setSitting(true);
                            entityOcelot3.worldObj.setEntityState(a2, (byte)7);
                        } else {
                            entityOcelot2.setSitting(false);
                            a2.worldObj.setEntityState(a2, (byte)6);
                        }
                    }
                    return true;
                }
            }
            entityOcelot = a2;
        }
        return super.interact(a);
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
    }

    @Override
    public boolean isNotColliding() {
        EntityOcelot a;
        if (a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a)) {
            EntityOcelot entityOcelot = a;
            if (a.worldObj.getEntitiesWithinAABBExcludingEntity(entityOcelot, entityOcelot.getEntityBoundingBox()).isEmpty() && !a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox())) {
                BlockPos a2 = new BlockPos(a.bodyHelper, a.getEntityBoundingBox().minZ, a.limbSwingAmount);
                if (a2.getX() < a.worldObj.getSkylightSubtracted()) {
                    return false;
                }
                Block a3 = a.worldObj.getBlockState(a2.up()).getBlock();
                if (a3 == Blocks.grass || a3.getMaterial() == Material.redstoneLight) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String getDeathSound() {
        EntityOcelot a;
        if (a.isTamed()) {
            if (a.canDespawn()) {
                return "mob.cat.purr";
            }
            if (a.persistenceRequired.nextInt(4) == 0) {
                return "mob.cat.purreow";
            }
            return "mob.cat.meow";
        }
        return "";
    }

    @Override
    public boolean attackEntityAsMob(Entity a) {
        EntityOcelot a2;
        return a.attackEntityFrom(DamageSource.causeMobDamage(a2), 3.0f);
    }

    @Override
    public void setTamed(boolean a) {
        EntityOcelot a2;
        super.playTameEffect(a);
    }

    public int getTameSkin() {
        EntityOcelot a;
        return a.dataWatcher.getWatchableObjectByte(18);
    }

    @Override
    public String getName() {
        return "mob.cat.hitt";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityOcelot a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        v0.setInteger("CatType", a.getTameSkin());
    }
}


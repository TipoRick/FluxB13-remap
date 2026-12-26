/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIControlledByPlayer;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityPig
extends EntityAnimal {
    private final EntityAIControlledByPlayer aiControlledByPlayer;

    /*
     * WARNING - void declaration
     */
    public EntityPig(World world) {
        void a;
        EntityPig a2;
        EntityPig entityPig = a2;
        super((World)a);
        entityPig.setSize(0.9f, 0.9f);
        ((PathNavigateGround)entityPig.getNavigator()).setAvoidSun(true);
        EntityPig entityPig2 = a2;
        entityPig2.ageWidth.addTask(0, new EntityAISwimming(a2));
        entityPig2.ageWidth.addTask(1, new EntityAIPanic(a2, 1.25));
        EntityPig entityPig3 = a2;
        a2.aiControlledByPlayer = new EntityAIControlledByPlayer(a2, 0.3f);
        entityPig2.ageWidth.addTask(2, a2.aiControlledByPlayer);
        EntityPig entityPig4 = a2;
        entityPig4.ageWidth.addTask(3, new EntityAIMate(a2, 1.0));
        entityPig4.ageWidth.addTask(4, new EntityAITempt(a2, 1.2, Items.stick, false));
        entityPig4.ageWidth.addTask(4, new EntityAITempt(a2, 1.2, Items.flower_pot, false));
        entityPig4.ageWidth.addTask(5, new EntityAIFollowParent(a2, 1.1));
        entityPig4.ageWidth.addTask(6, new EntityAIWander(a2, 1.0));
        entityPig4.ageWidth.addTask(7, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entityPig4.ageWidth.addTask(8, new EntityAILookIdle(a2));
    }

    public void setSaddled(boolean a) {
        EntityPig a2;
        if (a) {
            a2.dataWatcher.addObject(16, (byte)1);
            return;
        }
        a2.dataWatcher.addObject(16, (byte)0);
    }

    @Override
    public EntityPig createChild(EntityAgeable a) {
        EntityPig a2;
        return new EntityPig(a2.worldObj);
    }

    @Override
    public String getLivingSound() {
        return "mob.pig.say";
    }

    @Override
    public void onStruckByLightning(EntityLightningBolt a) {
        EntityPig a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && !a2.biomeGenBase) {
            ItemStack itemStack;
            EntityPigZombie a3 = new EntityPigZombie(a2.worldObj);
            EntityPig entityPig = a2;
            EntityPigZombie entityPigZombie = a3;
            itemStack.setItem(Items.glowstone_dust);
            entityPigZombie.setCurrentItemOrArmor(0, itemStack);
            EntityPig entityPig2 = a2;
            entityPigZombie.setLocationAndAngles(a2.bodyHelper, a2.entityLivingToAttack, a2.limbSwingAmount, entityPig2.prevDistanceWalkedModified, entityPig2.blockPos);
            a3.setCanPickUpLoot(entityPig.canBeSteered());
            if (entityPig.shouldSetPosAfterLoading()) {
                EntityPigZombie entityPigZombie2 = a3;
                entityPigZombie2.setCustomNameTag(a2.getEntityString());
                entityPigZombie2.setAlwaysRenderNameTag(a2.handleWaterMovement());
            }
            a2.worldObj.spawnEntityInWorld(a3);
            a2.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityPig a2;
        EntityPig entityPig = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        entityPig.setSaddled(nBTTagCompound.getBoolean("Saddle"));
    }

    @Override
    public void applyEntityAttributes() {
        EntityPig a;
        EntityPig entityPig = a;
        super.updateEntityActionState();
        entityPig.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(10.0);
        entityPig.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntityPig a3;
        a3.playSound("mob.pig.step", 0.15f, 1.0f);
    }

    @Override
    public void fall(float a, float a2) {
        EntityPig a3;
        float f = a;
        super.moveEntityWithHeading(f, a2);
        if (f > 5.0f && a3.recentlyHit instanceof EntityPlayer) {
            ((EntityPlayer)a3.recentlyHit).triggerAchievement(AchievementList.flyPig);
        }
    }

    @Override
    public String getHurtSound() {
        return "mob.pig.death";
    }

    @Override
    public String getDeathSound() {
        return "mob.pig.say";
    }

    @Override
    public Item getDropItem() {
        EntityPig a;
        if (a.getAlwaysRenderNameTag()) {
            return Items.diamond;
        }
        return Items.writable_book;
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntityPig a2;
        if (super.interact(a)) {
            return true;
        }
        if (!a2.canBeSteered() || a2.worldObj.scheduledUpdatesAreImmediate || a2.recentlyHit != null && a2.recentlyHit != a) {
            return false;
        }
        a.collideWithEntity(a2);
        return true;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityPig a4;
        int a5 = a4.persistenceRequired.nextInt(3) + 1 + a4.persistenceRequired.nextInt(1 + a2);
        int n = a3 = 0;
        while (n < a5) {
            if (a4.getAlwaysRenderNameTag()) {
                a4.dropItem(Items.diamond, 1);
            } else {
                a4.dropItem(Items.writable_book, 1);
            }
            n = ++a3;
        }
        if (a4.canBeSteered()) {
            a4.dropItem(Items.oak_door, 1);
        }
    }

    @Override
    public boolean canBeSteered() {
        EntityPig a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    public EntityAIControlledByPlayer getAIControlledByPlayer() {
        EntityPig a;
        return a.aiControlledByPlayer;
    }

    @Override
    public boolean isBreedingItem(ItemStack a) {
        if (a != null && a.getItem() == Items.flower_pot) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityPig a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setBoolean("Saddle", a.canBeSteered());
    }

    public boolean getSaddled() {
        EntityPig a;
        ItemStack a2 = ((EntityPlayer)a.recentlyHit).getHeldItem();
        if (a2 != null && a2.getItem() == Items.stick) {
            return true;
        }
        return false;
    }

    @Override
    public void entityInit() {
        EntityPig a;
        EntityPig entityPig = a;
        super.onGrowingAdult();
        entityPig.dataWatcher.updateObject(16, (byte)0);
    }
}


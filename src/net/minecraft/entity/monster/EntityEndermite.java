/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityEndermite
extends EntityMob {
    private int lifetime;
    private boolean playerSpawned;

    @Override
    public String getLivingSound() {
        return "mob.silverfish.kill";
    }

    @Override
    public void applyEntityAttributes() {
        EntityEndermite a;
        EntityEndermite entityEndermite = a;
        entityEndermite.cameraPitch = entityEndermite.prevDistanceWalkedModified;
        super.onLivingUpdate();
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    @Override
    public Item getDropItem() {
        return null;
    }

    public void setSpawnedByPlayer(boolean a) {
        a.playerSpawned = a;
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntityEndermite a3;
        a3.playSound("mob.silverfish.step", 0.15f, 1.0f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityEndermite a2;
        EntityEndermite entityEndermite = a2;
        void v1 = a;
        super.readEntityFromNBT((NBTTagCompound)v1);
        entityEndermite.lifetime = v1.getInteger("Lifetime");
        entityEndermite.playerSpawned = nBTTagCompound.getBoolean("PlayerSpawned");
    }

    @Override
    public float getEyeHeight() {
        return 0.1f;
    }

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    @Override
    public void onUpdate() {
        EntityEndermite a;
        EntityEndermite entityEndermite = a;
        super.onUpdate();
        entityEndermite.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(8.0);
        entityEndermite.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
        entityEndermite.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(2.0);
    }

    public boolean isSpawnedByPlayer() {
        return true;
    }

    @Override
    public boolean isValidLightLevel() {
        EntityEndermite a;
        return a.playerSpawned;
    }

    public EntityEndermite(World a) {
        EntityEndermite a2;
        EntityEndermite entityEndermite = a2;
        EntityEndermite entityEndermite2 = a2;
        super(a);
        entityEndermite2.lifetime = 0;
        entityEndermite2.playerSpawned = false;
        a2.livingSoundTime = 3;
        entityEndermite.setAngles(0.4f, 0.3f);
        a2.maximumHomeDistance.addTask(1, new EntityAISwimming(a2));
        entityEndermite.maximumHomeDistance.addTask(2, new EntityAIAttackOnCollide(a2, EntityPlayer.class, 1.0, false));
        entityEndermite.maximumHomeDistance.addTask(3, new EntityAIWander(a2, 1.0));
        entityEndermite.maximumHomeDistance.addTask(7, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityEndermite.maximumHomeDistance.addTask(8, new EntityAILookIdle(a2));
        entityEndermite.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, true, new Class[0]));
        a2.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntityEndermite a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setInteger("Lifetime", a2.lifetime);
        nBTTagCompound.setBoolean("PlayerSpawned", a2.playerSpawned);
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityEndermite a;
        if (super.isValidLightLevel()) {
            if (a.worldObj.getClosestPlayerToEntity(a, 5.0) == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public String getHurtSound() {
        return "mob.silverfish.hit";
    }

    @Override
    public String getDeathSound() {
        return "mob.silverfish.say";
    }

    @Override
    public void onLivingUpdate() {
        EntityEndermite a;
        EntityEndermite entityEndermite = a;
        super.applyEntityAttributes();
        if (entityEndermite.worldObj.scheduledUpdatesAreImmediate) {
            int a2;
            int n = a2 = 0;
            while (true) {
                if (n < 2) {
                    a.worldObj.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, a.bodyHelper + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses, a.entityLivingToAttack + a.persistenceRequired.nextDouble() * (double)a.width, a.limbSwingAmount + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses, (a.persistenceRequired.nextDouble() - 0.5) * 2.0, -a.persistenceRequired.nextDouble(), (a.persistenceRequired.nextDouble() - 0.5) * 2.0, new int[0]);
                    n = ++a2;
                    continue;
                }
                break;
            }
        } else {
            if (!a.canPickUpLoot()) {
                ++a.lifetime;
            }
            if (a.lifetime >= 2400) {
                a.preparePlayerToSpawn();
            }
        }
    }
}


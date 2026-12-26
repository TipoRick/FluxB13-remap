/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityFlying;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.monster.EntityGhast$AIFireballAttack;
import net.minecraft.entity.monster.EntityGhast$AILookAround;
import net.minecraft.entity.monster.EntityGhast$AIRandomFly;
import net.minecraft.entity.monster.EntityGhast$GhastMoveHelper;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityGhast
extends EntityFlying
implements IMob {
    private int explosionStrength;

    public int getFireballStrength() {
        EntityGhast a;
        return a.explosionStrength;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityGhast a4;
        int a5 = a4.persistenceRequired.nextInt(2) + a4.persistenceRequired.nextInt(1 + a2);
        int n = a3 = 0;
        while (n < a5) {
            a4.dropItem(Items.wheat_seeds, 1);
            n = ++a3;
        }
        a5 = a4.persistenceRequired.nextInt(3) + a4.persistenceRequired.nextInt(1 + a2);
        int n2 = a3 = 0;
        while (n2 < a5) {
            a4.dropItem(Items.speckled_melon, 1);
            n2 = ++a3;
        }
    }

    @Override
    public float getSoundVolume() {
        return 2.6f;
    }

    @Override
    public float getEyeHeight() {
        return 10.0f;
    }

    @Override
    public String getLivingSound() {
        return "mob.ghast.scream";
    }

    public void setAttacking(boolean a) {
        EntityGhast a2;
        a2.dataWatcher.addObject(16, (byte)(a ? (char)'\u0001' : '\u0000'));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityGhast a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        if (v0.hasKey("ExplosionPower", 99)) {
            a.explosionStrength = a2.getInteger("ExplosionPower");
        }
    }

    @Override
    public String getHurtSound() {
        return "mob.ghast.death";
    }

    @Override
    public void onUpdate() {
        EntityGhast a;
        EntityGhast entityGhast = a;
        super.onLivingUpdate();
        if (!entityGhast.worldObj.scheduledUpdatesAreImmediate && a.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL) {
            a.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityGhast a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setInteger("ExplosionPower", a.explosionStrength);
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityGhast a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if ("fireball".equals(a.getDamageType()) && a.getSourceOfDamage() instanceof EntityPlayer) {
            DamageSource damageSource = a;
            super.attackEntityFrom(damageSource, 1000.0f);
            ((EntityPlayer)damageSource.getSourceOfDamage()).triggerAchievement(AchievementList.buildSword);
            return true;
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    public void entityInit() {
        EntityGhast a;
        EntityGhast entityGhast = a;
        super.spawnExplosionParticle();
        entityGhast.dataWatcher.updateObject(16, (byte)0);
    }

    @Override
    public Item getDropItem() {
        return Items.speckled_melon;
    }

    @Override
    public int getMaxSpawnedInChunk() {
        return 1;
    }

    @Override
    public void applyEntityAttributes() {
        EntityGhast a;
        EntityGhast entityGhast = a;
        super.updateEntityActionState();
        entityGhast.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(10.0);
        entityGhast.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(100.0);
    }

    public boolean isAttacking() {
        EntityGhast a;
        if (a.dataWatcher.getWatchableObjectByte(16) != 0) {
            return true;
        }
        return false;
    }

    public EntityGhast(World a) {
        EntityGhast a2;
        EntityGhast entityGhast = a2;
        EntityGhast entityGhast2 = a2;
        super(a);
        a2.explosionStrength = 1;
        a2.setAngles(4.0f, 4.0f);
        entityGhast2.activePotionsMap = true;
        entityGhast2.livingSoundTime = 5;
        entityGhast.moveHelper = new EntityGhast$GhastMoveHelper(a2);
        a2.targetTasks.addTask(5, new EntityGhast$AIRandomFly(a2));
        entityGhast.targetTasks.addTask(7, new EntityGhast$AILookAround(a2));
        entityGhast.targetTasks.addTask(7, new EntityGhast$AIFireballAttack(a2));
        entityGhast.tasks.addTask(1, new EntityAIFindEntityNearestPlayer(a2));
    }

    @Override
    public String getDeathSound() {
        return "mob.ghast.moan";
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityGhast a;
        if (a.persistenceRequired.nextInt(20) == 0 && super.getLeashed() && a.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL) {
            return true;
        }
        return false;
    }
}


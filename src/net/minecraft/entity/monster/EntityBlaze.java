/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityBlaze$AIFireballAttack;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityBlaze
extends EntityMob {
    private int heightOffsetUpdateTime;
    private float heightOffset;

    @Override
    public Item getDropItem() {
        return Items.bucket;
    }

    @Override
    public void applyEntityAttributes() {
        EntityLivingBase a;
        EntityBlaze a2;
        if (a2.isBurning()) {
            a2.attackEntityFrom(DamageSource.anvil, 1.0f);
        }
        EntityBlaze entityBlaze = a2;
        --entityBlaze.heightOffsetUpdateTime;
        if (entityBlaze.heightOffsetUpdateTime <= 0) {
            a2.heightOffsetUpdateTime = 100;
            a2.heightOffset = 0.5f + (float)a2.persistenceRequired.nextGaussian() * 3.0f;
        }
        if ((a = a2.getAttackTarget()) != null && a.entityLivingToAttack + (double)a.getEyeHeight() > a2.entityLivingToAttack + (double)a2.getEyeHeight() + (double)a2.heightOffset) {
            a2.jumpMovementFactor += ((double)0.3f - a2.jumpMovementFactor) * (double)0.3f;
            a2.VISIBLE_MOB_SELECTOR = true;
        }
        super.entityInit();
    }

    @Override
    public void entityInit() {
        EntityBlaze a;
        if (!a.prevLimbSwingAmount && a.jumpMovementFactor < 0.0) {
            a.jumpMovementFactor *= 0.6;
        }
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            int a2;
            if (a.persistenceRequired.nextInt(24) == 0 && !a.isSprinting()) {
                EntityBlaze entityBlaze = a;
                entityBlaze.worldObj.playSound(entityBlaze.bodyHelper + 0.5, a.entityLivingToAttack + 0.5, a.limbSwingAmount + 0.5, "fire.fire", 1.0f + a.persistenceRequired.nextFloat(), a.persistenceRequired.nextFloat() * 0.7f + 0.3f, false);
            }
            int n = a2 = 0;
            while (true) {
                if (n >= 2) break;
                a.worldObj.spawnParticle(EnumParticleTypes.ITEM_CRACK, a.bodyHelper + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses, a.entityLivingToAttack + a.persistenceRequired.nextDouble() * (double)a.width, a.limbSwingAmount + (a.persistenceRequired.nextDouble() - 0.5) * (double)a.senses, 0.0, 0.0, 0.0, new int[0]);
                n = ++a2;
            }
        }
        super.applyEntityAttributes();
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        if (a) {
            int a3;
            EntityBlaze a4;
            int a5 = a4.persistenceRequired.nextInt(2 + a2);
            int n = a3 = 0;
            while (n < a5) {
                a4.dropItem(Items.bucket, 1);
                n = ++a3;
            }
        }
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public String getLivingSound() {
        return "mob.blaze.death";
    }

    public void setOnFire(boolean a) {
        EntityBlaze entityBlaze;
        EntityBlaze a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a3 = (byte)(a3 | 1);
            entityBlaze = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFFE);
            entityBlaze = a2;
        }
        entityBlaze.dataWatcher.addObject(16, a3);
    }

    @Override
    public float getBrightness(float a) {
        return 1.0f;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    @Override
    public void onLivingUpdate() {
        EntityBlaze a;
        EntityBlaze entityBlaze = a;
        super.onUpdate();
        entityBlaze.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(6.0);
        entityBlaze.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.23f);
        entityBlaze.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(48.0);
    }

    @Override
    public boolean isBurning() {
        return true;
    }

    @Override
    public String getHurtSound() {
        return "mob.blaze.breathe";
    }

    public boolean func_70845_n() {
        EntityBlaze a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    public EntityBlaze(World a) {
        EntityBlaze a2;
        EntityBlaze entityBlaze = a2;
        super(a);
        a2.heightOffset = 0.5f;
        a2.activePotionsMap = true;
        entityBlaze.livingSoundTime = 10;
        a2.maximumHomeDistance.addTask(4, new EntityBlaze$AIFireballAttack(a2));
        entityBlaze.maximumHomeDistance.addTask(5, new EntityAIMoveTowardsRestriction(a2, 1.0));
        entityBlaze.maximumHomeDistance.addTask(7, new EntityAIWander(a2, 1.0));
        entityBlaze.maximumHomeDistance.addTask(8, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityBlaze.maximumHomeDistance.addTask(8, new EntityAILookIdle(a2));
        entityBlaze.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, true, new Class[0]));
        a2.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
    }

    @Override
    public boolean isValidLightLevel() {
        EntityBlaze a;
        return a.func_70845_n();
    }

    @Override
    public String getDeathSound() {
        return "mob.blaze.hit";
    }

    public void updateAITasks() {
        EntityBlaze a;
        EntityBlaze entityBlaze = a;
        super.spawnExplosionParticle();
        entityBlaze.dataWatcher.updateObject(16, new Byte(0));
    }
}


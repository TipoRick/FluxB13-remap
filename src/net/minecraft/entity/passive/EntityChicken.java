/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityChicken
extends EntityAnimal {
    public float wingRotation;
    public float destPos;
    public float field_70884_g;
    public float field_70888_h;
    public boolean chickenJockey;
    public float wingRotDelta;
    public int timeUntilNextEgg;

    public EntityChicken(World a) {
        EntityChicken a2;
        EntityChicken entityChicken = a2;
        super(a);
        a2.field_70888_h = 1.0f;
        entityChicken.setSize(0.4f, 0.7f);
        entityChicken.timeUntilNextEgg = a2.persistenceRequired.nextInt(6000) + 6000;
        entityChicken.wingRotDelta.addTask(0, new EntityAISwimming(a2));
        entityChicken.wingRotDelta.addTask(1, new EntityAIPanic(a2, 1.4));
        entityChicken.wingRotDelta.addTask(2, new EntityAIMate(a2, 1.0));
        entityChicken.wingRotDelta.addTask(3, new EntityAITempt(a2, 1.0, Items.mushroom_stew, false));
        entityChicken.wingRotDelta.addTask(4, new EntityAIFollowParent(a2, 1.1));
        entityChicken.wingRotDelta.addTask(5, new EntityAIWander(a2, 1.0));
        entityChicken.wingRotDelta.addTask(6, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entityChicken.wingRotDelta.addTask(7, new EntityAILookIdle(a2));
    }

    @Override
    public int getExperiencePoints(EntityPlayer a) {
        EntityChicken a2;
        if (a2.isChickenJockey()) {
            return 10;
        }
        return super.getExperiencePoints(a);
    }

    @Override
    public void applyEntityAttributes() {
        EntityChicken a;
        EntityChicken entityChicken = a;
        super.entityInit();
        float a2 = MathHelper.cos(entityChicken.cameraPitch * (float)Math.PI / 180.0f);
        float a3 = MathHelper.sqrt_float(entityChicken.cameraPitch * (float)Math.PI / 180.0f);
        float a4 = 0.1f;
        float a5 = 0.0f;
        entityChicken.recentlyHit.setPosition(a.wingRotation + (double)(a4 * a2), a.entityLivingToAttack + (double)(a.width * 0.5f) + a.recentlyHit.getYOffset() + (double)a5, a.limbSwingAmount - (double)(a4 * a3));
        if (entityChicken.recentlyHit instanceof EntityLivingBase) {
            ((EntityLivingBase)a.recentlyHit).cameraPitch = a.cameraPitch;
        }
    }

    @Override
    public EntityChicken createChild(EntityAgeable a) {
        EntityChicken a2;
        return new EntityChicken(a2.worldObj);
    }

    @Override
    public boolean isBreedingItem(ItemStack a) {
        if (a != null && a.getItem() == Items.mushroom_stew) {
            return true;
        }
        return false;
    }

    @Override
    public String getLivingSound() {
        return "mob.chicken.hurt";
    }

    @Override
    public void fall(float a, float a2) {
    }

    public void setChickenJockey(boolean a) {
        a.chickenJockey = a;
    }

    @Override
    public float getEyeHeight() {
        EntityChicken a;
        return a.width;
    }

    @Override
    public void onLivingUpdate() {
        EntityChicken a;
        EntityChicken entityChicken = a;
        super.updateEntityActionState();
        entityChicken.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(4.0);
        entityChicken.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
    }

    @Override
    public String getHurtSound() {
        return "mob.chicken.say";
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntityChicken a3;
        a3.playSound("mob.chicken.step", 0.15f, 1.0f);
    }

    @Override
    public boolean canDespawn() {
        EntityChicken a;
        if (a.isChickenJockey() && a.recentlyHit == null) {
            return true;
        }
        return false;
    }

    public boolean isChickenJockey() {
        EntityChicken a;
        return a.chickenJockey;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityChicken a4;
        int a5 = a4.persistenceRequired.nextInt(3) + a4.persistenceRequired.nextInt(1 + a2);
        int n = a3 = 0;
        while (n < a5) {
            a4.dropItem(Items.apple, 1);
            n = ++a3;
        }
        if (a4.getAlwaysRenderNameTag()) {
            a4.dropItem(Items.cake, 1);
            return;
        }
        a4.dropItem(Items.water_bucket, 1);
    }

    @Override
    public Item getDropItem() {
        return Items.apple;
    }

    @Override
    public void updateRiderPosition() {
        EntityChicken a;
        EntityChicken entityChicken = a;
        super.onLivingUpdate();
        entityChicken.destPos = entityChicken.wingRotDelta;
        entityChicken.wingRotation = entityChicken.field_70884_g;
        entityChicken.field_70884_g = (float)((double)entityChicken.field_70884_g + (double)(a.prevLimbSwingAmount ? -1 : 4) * 0.3);
        EntityChicken entityChicken2 = a;
        entityChicken2.field_70884_g = MathHelper.clamp_float(entityChicken2.field_70884_g, 0.0f, 1.0f);
        if (!entityChicken2.prevLimbSwingAmount && a.field_70888_h < 1.0f) {
            a.field_70888_h = 1.0f;
        }
        EntityChicken entityChicken3 = a;
        entityChicken3.field_70888_h = (float)((double)entityChicken3.field_70888_h * 0.9);
        if (!entityChicken3.prevLimbSwingAmount && a.jumpMovementFactor < 0.0) {
            a.jumpMovementFactor *= 0.6;
        }
        EntityChicken entityChicken4 = a;
        entityChicken4.wingRotDelta += a.field_70888_h * 2.0f;
        if (!(entityChicken4.worldObj.scheduledUpdatesAreImmediate || a.isChild() || a.isChickenJockey())) {
            if (--a.timeUntilNextEgg <= 0) {
                EntityChicken entityChicken5 = a;
                entityChicken5.playSound("mob.chicken.plop", 1.0f, (entityChicken5.persistenceRequired.nextFloat() - a.persistenceRequired.nextFloat()) * 0.2f + 1.0f);
                entityChicken5.dropItem(Items.experience_bottle, 1);
                a.timeUntilNextEgg = a.persistenceRequired.nextInt(6000) + 6000;
            }
        }
    }

    @Override
    public String getDeathSound() {
        return "mob.chicken.hurt";
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityChicken a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setBoolean("IsChickenJockey", a2.chickenJockey);
        nBTTagCompound.setInteger("EggLayTime", a2.timeUntilNextEgg);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityChicken a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)a2);
        a.chickenJockey = v0.getBoolean("IsChickenJockey");
        if (v0.hasKey("EggLayTime")) {
            a.timeUntilNextEgg = a2.getInteger("EggLayTime");
        }
    }
}


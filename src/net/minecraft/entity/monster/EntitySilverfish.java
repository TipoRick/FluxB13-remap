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
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySilverfish$AIHideInStone;
import net.minecraft.entity.monster.EntitySilverfish$AISummonSilverfish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.world.World;

public class EntitySilverfish
extends EntityMob {
    private EntitySilverfish$AISummonSilverfish summonSilverfish;

    @Override
    public void applyEntityAttributes() {
        EntitySilverfish a;
        EntitySilverfish entitySilverfish = a;
        entitySilverfish.cameraPitch = entitySilverfish.prevDistanceWalkedModified;
        super.onLivingUpdate();
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    @Override
    public void onUpdate() {
        EntitySilverfish a;
        EntitySilverfish entitySilverfish = a;
        super.onUpdate();
        entitySilverfish.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(8.0);
        entitySilverfish.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
        entitySilverfish.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(1.0);
    }

    @Override
    public float getBlockPathWeight(BlockPos a) {
        EntitySilverfish a2;
        if (a2.worldObj.getBlockState(a.up()).getBlock() == Blocks.torch) {
            return 10.0f;
        }
        return super.getBlockPathWeight(a);
    }

    @Override
    public boolean canTriggerWalking() {
        return true;
    }

    public EntitySilverfish(World a) {
        EntitySilverfish a2;
        EntitySilverfish entitySilverfish = a2;
        EntitySilverfish entitySilverfish2 = a2;
        super(a);
        entitySilverfish.setAngles(0.4f, 0.3f);
        entitySilverfish2.maximumHomeDistance.addTask(1, new EntityAISwimming(a2));
        EntitySilverfish entitySilverfish3 = a2;
        a2.summonSilverfish = new EntitySilverfish$AISummonSilverfish(a2);
        entitySilverfish.maximumHomeDistance.addTask(3, a2.summonSilverfish);
        EntitySilverfish entitySilverfish4 = a2;
        entitySilverfish4.maximumHomeDistance.addTask(4, new EntityAIAttackOnCollide(a2, EntityPlayer.class, 1.0, false));
        entitySilverfish4.maximumHomeDistance.addTask(5, new EntitySilverfish$AIHideInStone(a2));
        entitySilverfish4.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, true, new Class[0]));
        a2.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
    }

    @Override
    public String getLivingSound() {
        return "mob.silverfish.say";
    }

    @Override
    public String getHurtSound() {
        return "mob.silverfish.kill";
    }

    @Override
    public float getEyeHeight() {
        return 0.1f;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntitySilverfish a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (a instanceof EntityDamageSource || a == DamageSource.outOfWorld) {
            a3.summonSilverfish.updateTask();
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    public boolean isValidLightLevel() {
        EntitySilverfish a;
        if (super.isValidLightLevel()) {
            if (a.worldObj.getClosestPlayerToEntity(a, 5.0) == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntitySilverfish a3;
        a3.playSound("mob.silverfish.step", 0.15f, 1.0f);
    }

    @Override
    public boolean getCanSpawnHere() {
        return false;
    }

    @Override
    public String getDeathSound() {
        return "mob.silverfish.hit";
    }

    @Override
    public double getYOffset() {
        return 0.2;
    }

    @Override
    public Item getDropItem() {
        return null;
    }
}


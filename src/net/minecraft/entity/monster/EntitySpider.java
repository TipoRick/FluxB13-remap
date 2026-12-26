/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySpider$AISpiderAttack;
import net.minecraft.entity.monster.EntitySpider$AISpiderTarget;
import net.minecraft.entity.monster.EntitySpider$GroupData;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateClimber;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntitySpider
extends EntityMob {
    @Override
    public void entityInit() {
    }

    @Override
    public String getLivingSound() {
        return "mob.spider.say";
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntitySpider a3;
        a3.playSound("mob.spider.step", 0.15f, 1.0f);
    }

    public EntitySpider(World a) {
        EntitySpider a2;
        EntitySpider entitySpider = a2;
        EntitySpider entitySpider2 = a2;
        super(a);
        entitySpider.setAngles(1.4f, 0.9f);
        entitySpider2.maximumHomeDistance.addTask(1, new EntityAISwimming(a2));
        entitySpider.maximumHomeDistance.addTask(3, new EntityAILeapAtTarget(a2, 0.4f));
        entitySpider.maximumHomeDistance.addTask(4, new EntitySpider$AISpiderAttack(a2, EntityPlayer.class));
        entitySpider.maximumHomeDistance.addTask(4, new EntitySpider$AISpiderAttack(a2, EntityIronGolem.class));
        entitySpider.maximumHomeDistance.addTask(5, new EntityAIWander(a2, 0.8));
        entitySpider.maximumHomeDistance.addTask(6, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entitySpider.maximumHomeDistance.addTask(6, new EntityAILookIdle(a2));
        entitySpider.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
        EntitySpider entitySpider3 = a2;
        entitySpider3.tasks.addTask(2, new EntitySpider$AISpiderTarget(a2, EntityPlayer.class));
        entitySpider3.tasks.addTask(3, new EntitySpider$AISpiderTarget(a2, EntityIronGolem.class));
    }

    /*
     * WARNING - void declaration
     */
    public IAnimals method2265(DifficultyInstance a, IAnimals a2) {
        int a3;
        EntitySpider a4;
        EntitySpider entitySpider = a4;
        a2 = super.method2868(a, a2);
        if (entitySpider.worldObj.rand.nextInt(100) == 0) {
            void a5;
            EntitySkeleton entitySkeleton = new EntitySkeleton(a4.worldObj);
            void v1 = a5;
            v1.setLocationAndAngles(a4.bodyHelper, a4.entityLivingToAttack, a4.limbSwingAmount, a4.prevDistanceWalkedModified, 0.0f);
            v1.method0(a, null);
            a4.worldObj.spawnEntityInWorld((Entity)a5);
            a5.collideWithEntity(a4);
        }
        if (a2 == null) {
            a2 = new EntitySpider$GroupData();
            if (a4.worldObj.getDifficulty() == EnumDifficulty.HARD && a4.worldObj.rand.nextFloat() < 0.1f * a.getAdditionalDifficulty()) {
                ((EntitySpider$GroupData)a2).func_111104_a(a4.worldObj.rand);
            }
        }
        if (a2 instanceof EntitySpider$GroupData && (a3 = ((EntitySpider$GroupData)a2).potionEffectId) > 0 && Potion.potionTypes[a3] != null) {
            a4.onFinishedPotionEffect(new PotionEffect(a3, Integer.MAX_VALUE));
        }
        return a2;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        block2: {
            EntitySpider a3;
            block3: {
                boolean bl = a;
                super.dropFewItems(bl, a2);
                if (!bl) break block2;
                if (a3.persistenceRequired.nextInt(3) == 0) break block3;
                if (a3.persistenceRequired.nextInt(1 + a2) <= 0) break block2;
            }
            a3.dropItem(Items.golden_hoe, 1);
        }
    }

    @Override
    public boolean isOnLadder() {
        EntitySpider a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    public void setBesideClimbableBlock(boolean a) {
        EntitySpider entitySpider;
        EntitySpider a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a3 = (byte)(a3 | 1);
            entitySpider = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFFE);
            entitySpider = a2;
        }
        entitySpider.dataWatcher.addObject(16, a3);
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    @Override
    public double getMountedYOffset() {
        EntitySpider a;
        return a.width * 0.5f;
    }

    @Override
    public void onUpdate() {
        EntitySpider a;
        EntitySpider entitySpider = a;
        super.spawnExplosionParticle();
        entitySpider.dataWatcher.updateObject(16, new Byte(0));
    }

    @Override
    public Item getDropItem() {
        return Items.acacia_door;
    }

    @Override
    public boolean isPotionApplicable(PotionEffect a) {
        EntitySpider a2;
        if (a.getDuration() == Potion.field_180146_G.id) {
            return false;
        }
        return super.isPotionApplicable(a);
    }

    @Override
    public void applyEntityAttributes() {
        EntitySpider a;
        EntitySpider entitySpider = a;
        super.onLivingUpdate();
        if (!entitySpider.worldObj.scheduledUpdatesAreImmediate) {
            EntitySpider entitySpider2 = a;
            entitySpider2.setBesideClimbableBlock(entitySpider2.experienceValue);
        }
    }

    public boolean isBesideClimbableBlock() {
        EntitySpider a;
        return a.isOnLadder();
    }

    @Override
    public PathNavigate getNewNavigator(World a) {
        EntitySpider a2;
        return new PathNavigateClimber(a2, a);
    }

    @Override
    public float getEyeHeight() {
        return 0.65f;
    }

    @Override
    public void setInWeb() {
        EntitySpider a;
        EntitySpider entitySpider = a;
        super.onUpdate();
        entitySpider.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0);
        entitySpider.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.3f);
    }

    @Override
    public String getHurtSound() {
        return "mob.spider.death";
    }

    @Override
    public String getDeathSound() {
        return "mob.spider.say";
    }
}

